package main.services.impl;

import main.model.Donation.DonationStatus;
import main.constant.MessageConstant;
import main.dao.CampaignDAO;
import main.dao.DonationDAO;
import main.exception.AppException;
import main.model.Campaign.Campaign;
import main.model.Donation.Donation;
import main.model.User.Role;
import main.model.User.User;
import main.controllers.AuthController;
import main.services.IDonationService;
import java.util.List;

public class DonationServiceImpl implements IDonationService {

    private final DonationDAO donationDAO;
    private final CampaignDAO campaignDAO;

    public DonationServiceImpl() {
        this.donationDAO = new DonationDAO();
        this.campaignDAO = new CampaignDAO();
    }

    @Override
    public List<Donation> getAllDonations() {
        if (AuthController.currentUser.getRole() != Role.ADMIN) {
            throw new AppException("Bạn không có quyền truy cập danh sách quyên góp tổng thể.");
        }
        return donationDAO.getAll();
    }

    @Override
    public List<Donation> getDonationsByCampaign(int campaignId) {
        return donationDAO.findByCampaignId(campaignId);
    }

    @Override
    public List<Donation> getDonationsByUser(int userId) {
        User current = AuthController.currentUser;
        if (current.getRole() != Role.ADMIN && current.getId() != userId) {
            throw new AppException("Bạn không có quyền xem lịch sử quyên góp của người khác.");
        }
        return donationDAO.findByUserId(userId);
    }

    @Override
    public Donation getDonationById(int id) {
        Donation donation = donationDAO.findById(id);
        if (donation == null) {
            throw new AppException(MessageConstant.ERR_DONATION_NOT_FOUND);
        }
        return donation;
    }

    @Override
    public void addDonation(Donation donation) {
        donation.setStatus(DonationStatus.CHO_DUYET);
        donationDAO.save(donation);
    }

    @Override
    public void approveDonation(int donationId) {
        if (AuthController.currentUser.getRole() != Role.ADMIN) {
            throw new AppException("Chỉ Quản trị viên mới có quyền phê duyệt quyên góp.");
        }

        Donation donation = getDonationById(donationId);

        if (donation.getStatus() == DonationStatus.DA_NHAN) {
            throw new AppException(MessageConstant.ERR_DONATION_ALREADY_APPROVED);
        }
        if (donation.getStatus() == DonationStatus.TU_CHOI) {
            throw new AppException(MessageConstant.ERR_DONATION_ALREADY_REJECTED);
        }

        donation.setStatus(DonationStatus.DA_NHAN);
        donationDAO.update(donation);

        Campaign campaign = campaignDAO.findById(donation.getCampaignId());
        if (campaign != null) {
            double newAmount = campaign.getCurrentAmount() + donation.getAmount();
            campaign.setCurrentAmount(newAmount);
            campaignDAO.update(campaign);
        }
    }

    @Override
    public void rejectDonation(int donationId) {
        if (AuthController.currentUser.getRole() != Role.ADMIN) {
            throw new AppException("Chỉ Quản trị viên mới có quyền từ chối quyên góp.");
        }

        Donation donation = getDonationById(donationId);

        if (donation.getStatus() == DonationStatus.DA_NHAN) {
            Campaign campaign = campaignDAO.findById(donation.getCampaignId());
            if (campaign != null) {
                double rollbackAmount = campaign.getCurrentAmount() - donation.getAmount();
                campaign.setCurrentAmount(Math.max(0, rollbackAmount)); 
                campaignDAO.update(campaign);
            }
        }

        donation.setStatus(DonationStatus.TU_CHOI);
        donationDAO.update(donation);
    }
}
