package main.controllers;

import main.model.Campaign.CampaignStatus;
import main.constant.MessageConstant;
import main.exception.AppException;
import main.exception.UIExceptionHandler;
import main.model.Campaign.Campaign;
import main.services.ICampaignService;
import javax.swing.JOptionPane;
import java.awt.Component;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class CampaignController {

    private final ICampaignService campaignService;

    public CampaignController(ICampaignService campaignService) {
        this.campaignService = campaignService;
    }

    public List<Campaign> loadAllCampaigns(Component parent) {
        try {
            return campaignService.getAllCampaigns();
        } catch (Exception e) {
            UIExceptionHandler.handleError(parent, e);
            return null;
        }
    }

    public boolean createCampaign(Component parent, String title, String description, 
                                  String targetAmountStr, String startDateStr, String endDateStr, int createdByUserId) {
        try {
            double targetAmount;
            try {
                targetAmountStr = targetAmountStr.replace(",", "").trim();
                targetAmount = Double.parseDouble(targetAmountStr);
            } catch (NumberFormatException | NullPointerException e) {
                throw new AppException(MessageConstant.ERR_NUMBER_FORMAT);
            }

            LocalDate startDate, endDate;
            try {
                startDate = LocalDate.parse(startDateStr.trim());
                endDate = LocalDate.parse(endDateStr.trim());
            } catch (DateTimeParseException | NullPointerException e) {
                throw new AppException(MessageConstant.ERR_DATE_FORMAT);
            }

            Campaign newCampaign = new Campaign(
                0, title, description, targetAmount, 
                startDate, endDate, CampaignStatus.DANG_GAY_QUY, createdByUserId
            );

            campaignService.addCampaign(newCampaign);

            JOptionPane.showMessageDialog(parent, MessageConstant.SUCCESS_CREATE_CAMPAIGN, "Thành công", JOptionPane.INFORMATION_MESSAGE);
            return true;

        } catch (Exception e) {
            UIExceptionHandler.handleError(parent, e);
            return false;
        }
    }

    public boolean changeCampaignStatus(Component parent, int campaignId, CampaignStatus newStatus) {
        try {
            if (newStatus == null) {
                throw new AppException("Vui lòng chọn trạng thái mới.");
            }

            campaignService.updateStatus(campaignId, newStatus);

            JOptionPane.showMessageDialog(parent, MessageConstant.SUCCESS_UPDATE_STATUS, "Thành công", JOptionPane.INFORMATION_MESSAGE);
            return true;

        } catch (Exception e) {
            UIExceptionHandler.handleError(parent, e);
            return false;
        }
    }
    
    public boolean updateCampaign(Component parent, Campaign existingCampaign, String title, String description, 
                              String targetAmountStr, String startDateStr, String endDateStr) {
    try {
        double targetAmount;
        try {
            targetAmountStr = targetAmountStr.replace(",", "").trim();
            targetAmount = Double.parseDouble(targetAmountStr);
        } catch (NumberFormatException | NullPointerException e) {
            throw new AppException(MessageConstant.ERR_NUMBER_FORMAT);
        }

        LocalDate startDate, endDate;
        try {
            startDate = LocalDate.parse(startDateStr.trim());
            endDate = LocalDate.parse(endDateStr.trim());
        } catch (DateTimeParseException | NullPointerException e) {
            throw new AppException(MessageConstant.ERR_DATE_FORMAT);
        }

        existingCampaign.setTitle(title);
        existingCampaign.setDescription(description);
        existingCampaign.setTargetAmount(targetAmount);
        existingCampaign.setDates(startDate, endDate);

        campaignService.updateCampaign(existingCampaign);

        JOptionPane.showMessageDialog(parent, "Cập nhật chiến dịch thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
        return true;

    } catch (Exception e) {
        UIExceptionHandler.handleError(parent, e);
        return false;
    }
}

    public boolean deleteCampaign(Component parent, int campaignId) {
        try {
            int confirm = JOptionPane.showConfirmDialog(
                parent, 
                "Bạn có chắc chắn muốn xóa chiến dịch này không?\nHành động này không thể hoàn tác.", 
                "Xác nhận xóa", 
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );

            if (confirm != JOptionPane.YES_OPTION) {
                return false; 
            }

            campaignService.deleteCampaign(campaignId);

            JOptionPane.showMessageDialog(parent, MessageConstant.SUCCESS_DELETE_CAMPAIGN, "Thành công", JOptionPane.INFORMATION_MESSAGE);
            return true;

        } catch (Exception e) {
            UIExceptionHandler.handleError(parent, e);
            return false;
        }
    }
}