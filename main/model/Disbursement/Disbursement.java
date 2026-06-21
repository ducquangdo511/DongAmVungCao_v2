package main.model.Disbursement;

import main.constant.MessageConstant;
import main.exception.AppException;
import java.io.Serializable;
import java.time.LocalDate;

public class Disbursement implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private int campaignId;
    private String stageName;
    private double amount;
    private LocalDate disbursementDate;
    private String evidencePath;
    private String note;

    public Disbursement() {
    }

    public Disbursement(int id, int campaignId, String stageName, double amount, 
                        LocalDate disbursementDate, String evidencePath, String note) {
        this.id = id;
        this.campaignId = campaignId;
        setStageName(stageName);
        setAmount(amount);
        setDisbursementDate(disbursementDate);
        setEvidencePath(evidencePath);
        this.note = note;
    }
    
    public int getId() { 
        return id; 
    }
    
    public void setId(int id) { 
        this.id = id; 
    }

    public int getCampaignId() { 
        return campaignId; 
    }
    
    public void setCampaignId(int campaignId) { 
        this.campaignId = campaignId; 
    }

    public String getStageName() { 
        return stageName; 
    }
    
    public void setStageName(String stageName) {
        if (stageName == null || stageName.trim().isEmpty()) {
            throw new AppException(MessageConstant.ERR_DISBURSEMENT_STAGE_EMPTY);
        }
        this.stageName = stageName.trim();
    }

    public double getAmount() { 
        return amount; 
    }
    
    public void setAmount(double amount) {
        if (amount <= 0) {
            throw new AppException(MessageConstant.ERR_DISBURSEMENT_AMOUNT_INVALID);
        }
        this.amount = amount;
    }

    public LocalDate getDisbursementDate() { 
        return disbursementDate; 
    }
    
    public void setDisbursementDate(LocalDate disbursementDate) {
        if (disbursementDate == null) {
            throw new AppException(MessageConstant.ERR_DISBURSEMENT_DATE_NULL);
        }
        this.disbursementDate = disbursementDate;
    }

    public String getEvidencePath() { 
        return evidencePath; 
    }
    
    public void setEvidencePath(String evidencePath) {
        if (evidencePath == null || evidencePath.trim().isEmpty()) {
            throw new AppException(MessageConstant.ERR_DISBURSEMENT_EVIDENCE_EMPTY);
        }
        this.evidencePath = evidencePath.trim();
    }

    public String getNote() { 
        return note; 
    }
    public void setNote(String note) { 
        this.note = note; 
    }

    public static String printTitle() {
        return String.format("%-5s | %-12s | %-25s | %-15s | %-15s | %-30s", 
                "ID", "ID Chiến dịch", "Tên đợt giải ngân", "Số tiền (VNĐ)", "Ngày giải ngân", "Minh chứng (File)");
    }

    public String printData() {
        String amountStr = String.format("%,.0f", amount);

        String displayEvidence = evidencePath;
        if (displayEvidence.length() > 25) {
            displayEvidence = "..." + displayEvidence.substring(displayEvidence.length() - 22);
        }

        return String.format("%-5d | %-12d | %-25s | %-15s | %-15s | %-30s", 
                id, 
                campaignId, 
                (stageName.length() > 20 ? stageName.substring(0, 20) + "..." : stageName), 
                amountStr, 
                disbursementDate.toString(), 
                displayEvidence);
    }
}
