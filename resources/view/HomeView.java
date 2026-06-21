package resources.view;

import main.services.ICampaignService;
import main.services.impl.CampaignServiceImpl;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.text.DecimalFormat;

public class HomeView extends JPanel {
    private final ICampaignService campaignService = new CampaignServiceImpl();
    private JLabel lblTotalRaised, lblTotalDisbursed, lblBalance, lblCount;
    private DecimalFormat formatter = new DecimalFormat("#,### VNĐ");

    public HomeView() {
        initComponent();
        refreshData();
    }

    private void initComponent() {
        setBackground(new Color(242, 245, 248));
        setLayout(new BorderLayout(0, 25));
        setBorder(new EmptyBorder(40, 40, 40, 40));

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        
        JLabel lblWelcome = new JLabel("Bảng thống kê tổng quan");
        lblWelcome.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblWelcome.setForeground(new Color(33, 37, 41));
        
        JLabel lblSubTitle = new JLabel("Hệ thống quản lý quyên góp Đông Ấm Vùng Cao");
        lblSubTitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSubTitle.setForeground(new Color(108, 117, 125));
        
        headerPanel.add(lblWelcome, BorderLayout.NORTH);
        headerPanel.add(lblSubTitle, BorderLayout.SOUTH);
        add(headerPanel, BorderLayout.NORTH);

        JPanel cardPanel = new JPanel(new GridLayout(1, 4, 25, 0));
        cardPanel.setOpaque(false);

        cardPanel.add(createStatCard("TỔNG QUYÊN GÓP", "0 VNĐ", new Color(40, 167, 69), "raised"));
        cardPanel.add(createStatCard("TỔNG GIẢI NGÂN", "0 VNĐ", new Color(220, 53, 69), "disbursed"));
        cardPanel.add(createStatCard("SỐ DƯ QUỸ", "0 VNĐ", new Color(0, 123, 255), "balance"));
        cardPanel.add(createStatCard("LƯỢT QUYÊN GÓP", "0", new Color(111, 66, 193), "count"));

        add(cardPanel, BorderLayout.CENTER);

        JPanel footerSpacer = new JPanel();
        footerSpacer.setOpaque(false);
        footerSpacer.setPreferredSize(new Dimension(0, 200));
        add(footerSpacer, BorderLayout.SOUTH);
    }

    private JPanel createStatCard(String title, String value, Color themeColor, String type) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(new Color(0, 0, 0, 15));
                g2.fill(new RoundRectangle2D.Double(2, 2, getWidth() - 4, getHeight() - 4, 20, 20));

                g2.setColor(Color.WHITE);
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth() - 3, getHeight() - 3, 20, 20));

                g2.setColor(themeColor);
                g2.fillRoundRect(0, 20, 5, getHeight() - 43, 5, 5);
                
                g2.dispose();
            }
        };
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(25, 25, 25, 20));
        card.setOpaque(false);

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblTitle.setForeground(new Color(108, 117, 125));

        JLabel lblValue = new JLabel(value);
        lblValue.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblValue.setForeground(new Color(33, 37, 41));
        lblValue.setHorizontalAlignment(SwingConstants.LEFT);

        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 8));
        textPanel.setOpaque(false);
        textPanel.add(lblTitle);
        textPanel.add(lblValue);

        card.add(textPanel, BorderLayout.CENTER);

        switch (type) {
            case "raised" -> lblTotalRaised = lblValue;
            case "disbursed" -> lblTotalDisbursed = lblValue;
            case "balance" -> lblBalance = lblValue;
            case "count" -> lblCount = lblValue;
        }

        return card;
    }

    public void refreshData() {
        double raised = campaignService.getTotalRaised();
        double disbursed = campaignService.getTotalDisbursed();
        int count = campaignService.getTotalDonationCount();

        lblTotalRaised.setText(formatter.format(raised));
        lblTotalDisbursed.setText(formatter.format(disbursed));
        lblBalance.setText(formatter.format(raised - disbursed));
        lblCount.setText(String.valueOf(count));

        if ((raised - disbursed) < 0) {
            lblBalance.setForeground(Color.RED);
        }
    }
}