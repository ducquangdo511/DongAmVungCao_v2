package main.model.Post;

import main.constant.MessageConstant;
import main.exception.AppException;
import java.io.Serializable;
import java.time.LocalDate;

public class Post implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private int campaignId;
    private int authorId;
    private String title;
    private String content;
    private String imagePath;
    private LocalDate createdAt;
    private boolean isPublished;

    public Post() {
    }

    public Post(int id, int campaignId, int authorId, String title, 
                String content, String imagePath, LocalDate createdAt, boolean isPublished) {
        this.id = id;
        this.campaignId = campaignId;
        this.authorId = authorId;
        setTitle(title);
        setContent(content);
        this.imagePath = imagePath;
        setCreatedAt(createdAt);
        this.isPublished = isPublished;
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

    public int getAuthorId() { 
        return authorId; 
    }
    
    public void setAuthorId(int authorId) { 
        this.authorId = authorId;
    }

    public String getTitle() { 
        return title; 
    }
    
    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new AppException(MessageConstant.ERR_POST_TITLE_EMPTY);
        }
        this.title = title.trim();
    }

    public String getContent() { 
        return content; 
    }
    
    public void setContent(String content) {
        if (content == null || content.trim().isEmpty()) {
            throw new AppException(MessageConstant.ERR_POST_CONTENT_EMPTY);
        }
        this.content = content.trim();
    }

    public String getImagePath() { 
        return imagePath; 
    }
    
    public void setImagePath(String imagePath) { 
        this.imagePath = imagePath;
    }

    public LocalDate getCreatedAt() { 
        return createdAt; 
    }
    
    public void setCreatedAt(LocalDate createdAt) {
        if (createdAt == null) {
            throw new AppException(MessageConstant.ERR_POST_DATE_NULL);
        }
        this.createdAt = createdAt;
    }

    public boolean isPublished() { 
        return isPublished; 
    }
    
    public void setPublished(boolean published) { 
        isPublished = published; 
    }

    public static String printTitle() {
        return String.format("%-5s | %-12s | %-35s | %-15s | %-10s", 
                "ID", "ID Chiến dịch", "Tiêu đề bài viết", "Ngày đăng", "Trạng thái");
    }

    public String printData() {
        String displayTitle = title.length() > 30 ? title.substring(0, 30) + "..." : title;
        String statusStr = isPublished ? "Đã đăng" : "Bản nháp";

        return String.format("%-5d | %-12d | %-35s | %-15s | %-10s", 
                id, campaignId, displayTitle, createdAt.toString(), statusStr);
    }
}
