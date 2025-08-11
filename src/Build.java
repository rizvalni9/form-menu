import lib.mitem;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import javax.swing.JFrame;

public class Build extends javax.swing.JFrame {

    private void addMenu(mitem...menu){
        for(int i=0;i<menu.length;i++){
            panel2.add(menu[i]);
            ArrayList<mitem> subMenu = menu[i].getSubMenu();
            for(mitem m : subMenu){
                addMenu(m);
            }
        }
        panel2.revalidate();
    }
    
    private void pics(){
        ImageIcon icon = new ImageIcon(getClass().getResource("/img/lofoten semi.jpg"));
        Image imgScale = icon.getImage().getScaledInstance(1311, 723, Image.SCALE_SMOOTH);
        ImageIcon iconScaled = new ImageIcon(imgScale);
        texample.setIcon(iconScaled);
    }
    
    private void execute(){
        //Untuk list menu
        ImageIcon imgtest1 = new ImageIcon(getClass().getResource("/img/image1.png"));

        //Untuk sub list menu
        ImageIcon imgtest2 = new ImageIcon(getClass().getResource("/img/image1.png"));
        
        mitem test7 = new mitem(null,true,imgtest2,"IMAGES",new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                pn_Content.removeAll();
                pn_Content.add(texample);
                ImageIcon icon = new ImageIcon(getClass().getResource("/img/lofoten semi.jpg"));
                Image imgScale = icon.getImage().getScaledInstance(texample.getWidth(), texample.getHeight(), Image.SCALE_SMOOTH);
                ImageIcon iconScaled = new ImageIcon(imgScale);
                texample.setIcon(iconScaled);
                pn_Content.repaint();
                pn_Content.revalidate();
            }
        });
        mitem test8 = new mitem(null,true,imgtest2,"SUB MENU",null);
        mitem test9 = new mitem(null,true,imgtest2,"SUB MENU",null);
        mitem test10 = new mitem(null,true,imgtest2,"SUB MENU",null);
        mitem test11 = new mitem(null,true,imgtest2,"SUB MENU",null);
        mitem test12 = new mitem(null,true,imgtest2,"SUB MENU",null);
        mitem test13 = new mitem(null,true,imgtest2,"SUB MENU",null);
        mitem test14 = new mitem(null,true,imgtest2,"SUB MENU",null);
        mitem test15 = new mitem(null,true,imgtest2,"SUB MENU",null);
        mitem test16 = new mitem(null,true,imgtest2,"SUB MENU",null);
        mitem test17 = new mitem(null,true,imgtest2,"SUB MENU",null);
        mitem test18 = new mitem(null,true,imgtest2,"SUB MENU",null);
        
        mitem test1 = new mitem(imgtest1,false,null,"MENU",null,test7,test8,test9,test10);
        mitem test2 = new mitem(imgtest1,false,null,"MENU",null,test11,test12,test13,test14);
        mitem test3 = new mitem(imgtest1,false,null,"MENU",null,test15,test16,test17,test18);
        
        addMenu(test1,test2,test3);
    }    
    public Build() {
        initComponents();
        this.setMinimumSize(new Dimension (800 ,600));
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        execute();
        pics();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Header = new javax.swing.JPanel();
        lbtitle = new javax.swing.JLabel();
        Side = new javax.swing.JPanel();
        sc_Side = new javax.swing.JScrollPane();
        sub_scSide = new javax.swing.JPanel();
        panel1 = new javax.swing.JPanel();
        ticon = new javax.swing.JLabel();
        tname = new javax.swing.JLabel();
        panel2 = new javax.swing.JPanel();
        pn_Side = new javax.swing.JPanel();
        tcopyright = new javax.swing.JLabel();
        Content = new javax.swing.JScrollPane();
        pn_Content = new javax.swing.JPanel();
        texample = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        Header.setBackground(new java.awt.Color(255, 51, 51));
        Header.setPreferredSize(new java.awt.Dimension(800, 70));

        lbtitle.setFont(new java.awt.Font("Lucida Handwriting", 1, 18)); // NOI18N
        lbtitle.setForeground(new java.awt.Color(51, 255, 0));
        lbtitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbtitle.setText("FORM MENU");

        javax.swing.GroupLayout HeaderLayout = new javax.swing.GroupLayout(Header);
        Header.setLayout(HeaderLayout);
        HeaderLayout.setHorizontalGroup(
            HeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lbtitle, javax.swing.GroupLayout.DEFAULT_SIZE, 800, Short.MAX_VALUE)
        );
        HeaderLayout.setVerticalGroup(
            HeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(HeaderLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbtitle, javax.swing.GroupLayout.DEFAULT_SIZE, 58, Short.MAX_VALUE)
                .addContainerGap())
        );

        getContentPane().add(Header, java.awt.BorderLayout.PAGE_START);
        Header.getAccessibleContext().setAccessibleName("");

        Side.setPreferredSize(new java.awt.Dimension(225, 100));
        Side.setLayout(new java.awt.BorderLayout());

        sc_Side.setBorder(null);

        sub_scSide.setLayout(new java.awt.BorderLayout());

        panel1.setBackground(new java.awt.Color(255, 255, 51));
        panel1.setPreferredSize(new java.awt.Dimension(100, 70));
        panel1.setLayout(new java.awt.BorderLayout());

        ticon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ticon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/image1.png"))); // NOI18N
        ticon.setPreferredSize(new java.awt.Dimension(24, 45));
        panel1.add(ticon, java.awt.BorderLayout.PAGE_START);

        tname.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        tname.setText("e.g : Owner/Candidate");
        tname.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        tname.setPreferredSize(new java.awt.Dimension(118, 30));
        panel1.add(tname, java.awt.BorderLayout.PAGE_END);

        sub_scSide.add(panel1, java.awt.BorderLayout.PAGE_START);

        panel2.setBackground(new java.awt.Color(255, 255, 255));
        panel2.setLayout(new javax.swing.BoxLayout(panel2, javax.swing.BoxLayout.Y_AXIS));
        sub_scSide.add(panel2, java.awt.BorderLayout.CENTER);

        sc_Side.setViewportView(sub_scSide);

        Side.add(sc_Side, java.awt.BorderLayout.CENTER);

        pn_Side.setBackground(new java.awt.Color(51, 255, 255));
        pn_Side.setPreferredSize(new java.awt.Dimension(100, 40));
        pn_Side.setLayout(new java.awt.CardLayout());

        tcopyright.setFont(new java.awt.Font("Tahoma", 3, 10)); // NOI18N
        tcopyright.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        tcopyright.setText("Project by @Rizvalni Dev, 2025");
        pn_Side.add(tcopyright, "card2");

        Side.add(pn_Side, java.awt.BorderLayout.PAGE_END);

        getContentPane().add(Side, java.awt.BorderLayout.LINE_START);

        Content.setBorder(null);

        pn_Content.setBackground(new java.awt.Color(255, 255, 255));
        pn_Content.setLayout(new java.awt.BorderLayout());
        pn_Content.add(texample, java.awt.BorderLayout.CENTER);

        Content.setViewportView(pn_Content);

        getContentPane().add(Content, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Build().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane Content;
    private javax.swing.JPanel Header;
    private javax.swing.JPanel Side;
    private javax.swing.JLabel lbtitle;
    private javax.swing.JPanel panel1;
    private javax.swing.JPanel panel2;
    private javax.swing.JPanel pn_Content;
    private javax.swing.JPanel pn_Side;
    private javax.swing.JScrollPane sc_Side;
    private javax.swing.JPanel sub_scSide;
    private javax.swing.JLabel tcopyright;
    private javax.swing.JLabel texample;
    private javax.swing.JLabel ticon;
    private javax.swing.JLabel tname;
    // End of variables declaration//GEN-END:variables
}
