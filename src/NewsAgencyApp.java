import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Customer {
    private int customerId;
    private String customerName;
    private String address;
    private String phoneNo;
    private String emailId;
    private double currentDues;
    private boolean isActiveCustomer;
    private int noOfMonthsOverdue;
    private static int idCounter=1;

    public Customer(String name,String addr,String ph,String email){
        this.customerId=idCounter;
        idCounter++;
        this.customerName=name;
        this.address=addr;
        this.phoneNo=ph;
        this.emailId=email;
        this.currentDues=0.0;
        this.isActiveCustomer=true;
        this.noOfMonthsOverdue=0;
    }
    public int getCustomerId(){ return this.customerId; }
    public String getCustomerName(){ return customerName; }
    public String getAddress(){ return address; }
    public String getPhoneNo(){ return phoneNo; }
    public String getEmailId(){ return emailId; }
    public double getCurrentDues(){ return currentDues; }
    public void setCurrentDues(double d){ this.currentDues=d; }
    public boolean getIsActiveCustomer(){ return isActiveCustomer; }
    public void setIsActiveCustomer(boolean status){ this.isActiveCustomer=status; }
    public int getNoOfMonthsOverdue(){ return noOfMonthsOverdue; }
    public void setNoOfMonthsOverdue(int o){ this.noOfMonthsOverdue=o; }

    @Override
    public String toString(){
        return this.customerName;
    }
}

class Publication{
    int pubId;
    String pubName;
    String pubType;
    double pricePerCopy;
    static int pubCounter=1;
    public Publication(String name,String type,double price){
        this.pubId=pubCounter;
        pubCounter++;
        this.pubName=name;
        this.pubType=type;
        this.pricePerCopy=price;
    }
    @Override
    public String toString(){
        return this.pubName;
    }
}

class DeliveryPerson {
    int id;
    String name;
    String deliveryArea;
    String mobileNumber;
    static int dpCounter=1;
    public DeliveryPerson(String n,String area,String mob){
        this.id=dpCounter;
        dpCounter++;
        this.name=n;
        this.deliveryArea=area;
        this.mobileNumber=mob;
    }
    @Override
    public String toString(){
        return name;
    }
}

class Subscription{
    private int subId;
    private Customer cust;
    private Publication pub;
    private int noOfCopies;
    private LocalDate startDate;
    private boolean activeStatus;
    ArrayList<LocalDate> pauseStarts;
    ArrayList<LocalDate> pauseEnds;
    private static int subCounter=1;
    public Subscription(Customer c,Publication p,int copies){
        this.subId=subCounter;
        subCounter++;
        this.cust=c;
        this.pub=p;
        this.noOfCopies=copies;
        this.startDate=LocalDate.now();
        this.activeStatus=true;
        this.pauseStarts=new ArrayList<LocalDate>();
        this.pauseEnds=new ArrayList<LocalDate>();
    }
    public int getSubId(){ return subId; }
    public Customer getCust(){ return cust; }
    public Publication getPub(){ return pub; }
    public int getNoOfCopies(){ return noOfCopies; }
    public boolean getActiveStatus(){ return activeStatus; }
    public void setActiveStatus(boolean s){ this.activeStatus=s; }
    public void addPause(LocalDate fromDate,LocalDate toDate){
        pauseStarts.add(fromDate);
        pauseEnds.add(toDate);
    }
    public boolean checkIsPausedOnDate(LocalDate checkDate){
        for(int i=0;i<pauseStarts.size();i++){
            if(checkDate.compareTo(pauseStarts.get(i))>=0 && checkDate.compareTo(pauseEnds.get(i))<=0){
                return true; 
            }
        }
        return false;
    }
}

class Bill{
    private int billId;
    private Customer customer;
    private int billMonth;
    private int billYear;
    private double finalTotalAmount;
    private boolean isPaid;
    private Payment paymentRecord;
    ArrayList<Publication> billedPubs;
    ArrayList<Integer> billedCopies;
    private static int billCounter=1;
    public Bill(Customer c,int m,int y){
        this.billId=billCounter;
        billCounter++;
        this.customer=c;
        this.billMonth=m;
        this.billYear=y;
        this.finalTotalAmount=0.0;
        this.isPaid=false;
        this.paymentRecord=null;
        this.billedPubs=new ArrayList<Publication>();
        this.billedCopies=new ArrayList<Integer>();
    }
    public void addBillItem(Publication p, int copies){
        billedPubs.add(p);
        billedCopies.add(copies);
        finalTotalAmount=finalTotalAmount+(copies*p.pricePerCopy);
    }
    public int getBillId(){ return billId; }
    public Customer getCustomer(){ return customer; }
    public int getBillMonth(){ return billMonth; }
    public int getBillYear(){ return billYear; }
    public double getFinalTotalAmount(){ return finalTotalAmount; }
    public boolean getIsPaid(){ return isPaid; }
    public void setIsPaid(boolean p){ this.isPaid=p; }
    public void setPaymentRecord(Payment p){ this.paymentRecord=p; }
    @Override
    public String toString(){
        return "Bill ID:"+billId+" | "+customer.getCustomerName()+" | Rs. "+finalTotalAmount;
    }
}

class Payment{
    int paymentId;
    Bill relatedBill;
    double amountPaid;
    String paymentMode;
    String chequeNumber;
    LocalDate paymentDate;
    static int payCounter=1;
    public Payment(Bill b,double a,String mode,String chequeNo){
        this.paymentId=payCounter;
        payCounter++;
        this.relatedBill=b;
        this.amountPaid=a;
        this.paymentMode=mode;
        this.chequeNumber=chequeNo;
        this.paymentDate=LocalDate.now();
    }
}

class GlobalDatabase{
    public static ArrayList<Customer>customerList=new ArrayList<Customer>();
    public static ArrayList<Publication>publicationList=new ArrayList<Publication>();
    public static ArrayList<DeliveryPerson>deliveryBoysList=new ArrayList<DeliveryPerson>();
    public static ArrayList<Subscription>subscriptionList=new ArrayList<Subscription>();
    public static ArrayList<Bill>billList=new ArrayList<Bill>();
    public static ArrayList<Payment>paymentList=new ArrayList<Payment>();
}

public class NewsAgencyApp extends JFrame{
    private JTabbedPane mainTabbedPane;
    
    public NewsAgencyApp(){
        System.out.println("Starting application...");
        this.setTitle("Newspaper Agency Automation System");
        this.setSize(1000,750);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainTabbedPane=new JTabbedPane();
        mainTabbedPane.addTab("Customers",buildCustomerPanel());
        mainTabbedPane.addTab("Publications",buildPublicationPanel());
        mainTabbedPane.addTab("Subscriptions",buildSubscriptionPanel());
        mainTabbedPane.addTab("Delivery Boys",buildDeliveryBoysPanel());
        mainTabbedPane.addTab("Delivery Route",buildDeliveryPanel());
        mainTabbedPane.addTab("Billing",buildBillingPanel());
        mainTabbedPane.addTab("Payments",buildPaymentPanel());
        mainTabbedPane.addTab("Reports",buildReportsPanel());
        this.add(mainTabbedPane);
    }
    
    //---------------------------------------------------------
    // Customers Panel
    //---------------------------------------------------------
    private JPanel buildCustomerPanel(){
        JPanel custPanel=new JPanel(new BorderLayout());
        String[] columnNames={"Cust ID","Name","Address","Phone","Email","Dues","Is Active"};
        DefaultTableModel custTableModel=new DefaultTableModel(columnNames,0);
        JTable custTable=new JTable(custTableModel);
        custTable.setRowHeight(25);
        JScrollPane scrollPane=new JScrollPane(custTable);
        custPanel.add(scrollPane,BorderLayout.CENTER);
        
        JPanel formContainer=new JPanel(new BorderLayout());
        formContainer.setBorder(BorderFactory.createTitledBorder("Add New Customer"));
        JPanel formGrid=new JPanel(new GridLayout(2,4,10,10));
        formGrid.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        
        JTextField nameField=new JTextField();
        JTextField addressField=new JTextField();
        JTextField phoneField=new JTextField();
        JTextField emailField=new JTextField();
        
        formGrid.add(new JLabel("Name:"));
        formGrid.add(nameField);
        formGrid.add(new JLabel("Address:"));
        formGrid.add(addressField);
        formGrid.add(new JLabel("Phone:"));
        formGrid.add(phoneField);
        formGrid.add(new JLabel("Email:"));
        formGrid.add(emailField);
        
        JPanel btnPanel=new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton addCustomerBtn=new JButton("Save Customer");
        btnPanel.add(addCustomerBtn);
        formContainer.add(formGrid,BorderLayout.CENTER);
        formContainer.add(btnPanel,BorderLayout.SOUTH);
        custPanel.add(formContainer,BorderLayout.SOUTH);
        
        addCustomerBtn.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                String n=nameField.getText();
                String a=addressField.getText();
                String p=phoneField.getText();
                String em=emailField.getText();
                Customer newCust=new Customer(n,a,p,em);
                GlobalDatabase.customerList.add(newCust);
                nameField.setText("");
                addressField.setText("");
                phoneField.setText("");
                emailField.setText("");
                custTableModel.setRowCount(0);
                for(int i=0;i<GlobalDatabase.customerList.size();i++){
                    Customer c=GlobalDatabase.customerList.get(i);
                    Object[] rowData={c.getCustomerId(),c.getCustomerName(),c.getAddress(),c.getPhoneNo(),c.getEmailId(),c.getCurrentDues(),c.getIsActiveCustomer()};
                    custTableModel.addRow(rowData);
                }
            }
        });
        mainTabbedPane.addChangeListener(new ChangeListener(){
            public void stateChanged(ChangeEvent e){
                custTableModel.setRowCount(0);
                for(Customer c:GlobalDatabase.customerList){
                    Object[] rowData={c.getCustomerId(),c.getCustomerName(),c.getAddress(),c.getPhoneNo(),c.getEmailId(),c.getCurrentDues(),c.getIsActiveCustomer()};
                    custTableModel.addRow(rowData);
                }
            }
        });
        return custPanel;
    }
    
    //---------------------------------------------------------
    // Publications Panel
    //---------------------------------------------------------
    private JPanel buildPublicationPanel(){
        JPanel pubPanel=new JPanel(new BorderLayout());
        String[] cols={"Pub ID","Publication Name","Type","Price Rs."};
        DefaultTableModel pubModel=new DefaultTableModel(cols,0);
        JTable pubTable=new JTable(pubModel);
        pubTable.setRowHeight(25);
        JScrollPane sp=new JScrollPane(pubTable);
        pubPanel.add(sp,BorderLayout.CENTER);
        
        JPanel formContainer=new JPanel(new BorderLayout());
        formContainer.setBorder(BorderFactory.createTitledBorder("Add New Publication"));
        JPanel formGrid=new JPanel(new GridLayout(2,4,10,10));
        formGrid.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        JTextField nField=new JTextField();
        JComboBox<String>typeCombo=new JComboBox<>(new String[]{"Newspaper","Magazine"});
        JTextField pField=new JTextField();
        formGrid.add(new JLabel("Publication Name:"));
        formGrid.add(nField);
        formGrid.add(new JLabel("Type:"));
        formGrid.add(typeCombo);
        formGrid.add(new JLabel("Price Per Copy:"));
        formGrid.add(pField);
        formGrid.add(new JLabel(""));
        formGrid.add(new JLabel(""));
        JPanel btnPanel=new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton savePubBtn=new JButton("Add Publication");
        btnPanel.add(savePubBtn);
        formContainer.add(formGrid,BorderLayout.CENTER);
        formContainer.add(btnPanel,BorderLayout.SOUTH);
        pubPanel.add(formContainer,BorderLayout.SOUTH);
        
        savePubBtn.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                String name=nField.getText();
                String type=(String)typeCombo.getSelectedItem();
                double price=Double.parseDouble(pField.getText());
                Publication pub=new Publication(name,type,price);
                GlobalDatabase.publicationList.add(pub);
                nField.setText("");
                pField.setText("");
                pubModel.setRowCount(0);
                for(Publication p:GlobalDatabase.publicationList){
                    Object[] row={p.pubId,p.pubName,p.pubType,p.pricePerCopy};
                    pubModel.addRow(row);
                }
            }
        });
        mainTabbedPane.addChangeListener(new ChangeListener(){
            public void stateChanged(ChangeEvent e){
                pubModel.setRowCount(0);
                for(Publication p:GlobalDatabase.publicationList){
                    Object[] row={p.pubId,p.pubName,p.pubType,p.pricePerCopy};
                    pubModel.addRow(row);
                }
            }
        });
        return pubPanel;
    }
    
    //---------------------------------------------------------
    // Subscriptions Panel
    //---------------------------------------------------------
    private JPanel buildSubscriptionPanel(){
        JPanel subPanel=new JPanel(new BorderLayout());
        String[] cols={"Sub ID","Customer Name","Publication","Copies","Active?"};
        DefaultTableModel subModel=new DefaultTableModel(cols,0);
        JTable subTable=new JTable(subModel);
        subTable.setRowHeight(25);
        subPanel.add(new JScrollPane(subTable),BorderLayout.CENTER);
        JPanel splitBottom=new JPanel(new GridLayout(1,2,10,0));
        splitBottom.setBorder(BorderFactory.createEmptyBorder(5,5,5,5));
        JPanel createFormContainer=new JPanel(new BorderLayout());
        createFormContainer.setBorder(BorderFactory.createTitledBorder("New Subscription"));
        JPanel createGrid=new JPanel(new GridLayout(3,2,10,10));
        createGrid.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        JComboBox<Customer>custCombo=new JComboBox<>();
        JComboBox<Publication>pubCombo=new JComboBox<>();
        JTextField copyField=new JTextField("1");
        createGrid.add(new JLabel("Select Customer:"));
        createGrid.add(custCombo);
        createGrid.add(new JLabel("Select Publication:"));
        createGrid.add(pubCombo);
        createGrid.add(new JLabel("Copies:"));
        createGrid.add(copyField);
        JPanel createBtnPanel=new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton subBtn=new JButton("Create Subscription");
        createBtnPanel.add(subBtn);
        createFormContainer.add(createGrid,BorderLayout.CENTER);
        createFormContainer.add(createBtnPanel,BorderLayout.SOUTH);
        
        JPanel pauseFormContainer=new JPanel(new BorderLayout());
        pauseFormContainer.setBorder(BorderFactory.createTitledBorder("Pause Subscription(Select Row Above)"));
        JPanel pauseGrid=new JPanel(new GridLayout(2,2,10,10));
        pauseGrid.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        JTextField pauseFromField=new JTextField();
        JTextField pauseToField=new JTextField();
        pauseGrid.add(new JLabel("Pause From(yyyy-mm-dd):"));
        pauseGrid.add(pauseFromField);
        pauseGrid.add(new JLabel("Pause To(yyyy-mm-dd):"));
        pauseGrid.add(pauseToField);
        JPanel pauseBtnPanel=new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton pauseBtn=new JButton("Pause Selected Subscription");
        JButton cancelBtn=new JButton("Cancel Subscription");
        pauseBtnPanel.add(pauseBtn);
        pauseBtnPanel.add(cancelBtn);
        pauseFormContainer.add(pauseGrid,BorderLayout.CENTER);
        pauseFormContainer.add(pauseBtnPanel,BorderLayout.SOUTH);
        splitBottom.add(createFormContainer);
        splitBottom.add(pauseFormContainer);
        subPanel.add(splitBottom,BorderLayout.SOUTH);
        
        subBtn.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                Customer c=(Customer)custCombo.getSelectedItem();
                Publication p=(Publication)pubCombo.getSelectedItem();
                if(c == null || p == null) return;
                int copies=Integer.parseInt(copyField.getText());
                Subscription sub=new Subscription(c,p,copies);
                GlobalDatabase.subscriptionList.add(sub);
                subModel.setRowCount(0);
                for(Subscription s:GlobalDatabase.subscriptionList){
                    Object[] row={s.getSubId(),s.getCust().getCustomerName(),s.getPub().pubName,s.getNoOfCopies(),s.getActiveStatus()};
                    subModel.addRow(row);
                }
            }
        });
        pauseBtn.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                int selectedRow=subTable.getSelectedRow();
                if(selectedRow>=0){
                    Subscription selectedSub=GlobalDatabase.subscriptionList.get(selectedRow);
                    String fDate=pauseFromField.getText();
                    String tDate=pauseToField.getText();
                    try{
                        LocalDate start=LocalDate.parse(fDate);
                        LocalDate end=LocalDate.parse(tDate);
                        if(start.isBefore(LocalDate.now().plusDays(7))){
                            JOptionPane.showMessageDialog(null,"Error:One week's advance notice is required.");
                            return;
                        }
                        selectedSub.addPause(start,end);
                        JOptionPane.showMessageDialog(null,"Subscription paused successfully!");
                        pauseFromField.setText("");
                        pauseToField.setText("");
                    }catch(Exception ex){
                        JOptionPane.showMessageDialog(null,"Please enter valid dates.");
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"Please select a row first!");
                }
            }
        });
        cancelBtn.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                int selectedRow=subTable.getSelectedRow();
                if(selectedRow>=0){
                    Subscription selectedSub=GlobalDatabase.subscriptionList.get(selectedRow);
                    int confirm=JOptionPane.showConfirmDialog(null,"Cancel subscription?(Assumes one week's notice given)","Confirm",JOptionPane.YES_NO_OPTION);
                    if(confirm==JOptionPane.YES_OPTION){
                        selectedSub.setActiveStatus(false);
                        JOptionPane.showMessageDialog(null,"Subscription cancelled.");
                        subModel.setRowCount(0);
                        for(Subscription s:GlobalDatabase.subscriptionList){
                            Object[] row={s.getSubId(),s.getCust().getCustomerName(),s.getPub().pubName,s.getNoOfCopies(),s.getActiveStatus()};
                            subModel.addRow(row);
                        }
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"Please select a row first!");
                }
            }
        });
        mainTabbedPane.addChangeListener(new ChangeListener(){
            public void stateChanged(ChangeEvent e){
                custCombo.removeAllItems();
                for(Customer c:GlobalDatabase.customerList){
                    if(c.getIsActiveCustomer()){
                        custCombo.addItem(c);
                    }
                }
                pubCombo.removeAllItems();
                for(Publication p:GlobalDatabase.publicationList){
                    pubCombo.addItem(p);
                }
                subModel.setRowCount(0);
                for(Subscription s:GlobalDatabase.subscriptionList){
                    Object[] row={s.getSubId(),s.getCust().getCustomerName(),s.getPub().pubName,s.getNoOfCopies(),s.getActiveStatus()};
                    subModel.addRow(row);
                }
            }
        });
        return subPanel;
    }
    
    //---------------------------------------------------------
    // Delivery Boys Panel
    //---------------------------------------------------------
    private JPanel buildDeliveryBoysPanel(){
        JPanel dbPanel=new JPanel(new BorderLayout());
        String[] cols={"ID","Name","Area","Mobile"};
        DefaultTableModel dbModel=new DefaultTableModel(cols,0);
        JTable dbTable=new JTable(dbModel);
        dbTable.setRowHeight(25);
        dbPanel.add(new JScrollPane(dbTable),BorderLayout.CENTER);
        JPanel formContainer=new JPanel(new BorderLayout());
        formContainer.setBorder(BorderFactory.createTitledBorder("Add New Delivery Boy"));
        JPanel formGrid=new JPanel(new GridLayout(2,4,10,10));
        formGrid.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        JTextField nameField=new JTextField();
        JTextField areaField=new JTextField();
        JTextField mobField=new JTextField();
        formGrid.add(new JLabel("Name:"));
        formGrid.add(nameField);
        formGrid.add(new JLabel("Delivery Area:"));
        formGrid.add(areaField);
        formGrid.add(new JLabel("Mobile Num:"));
        formGrid.add(mobField);
        formGrid.add(new JLabel(""));
        formGrid.add(new JLabel(""));
        JPanel btnPanel=new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton addDbBtn=new JButton("Add Delivery Boy");
        btnPanel.add(addDbBtn);
        formContainer.add(formGrid,BorderLayout.CENTER);
        formContainer.add(btnPanel,BorderLayout.SOUTH);
        dbPanel.add(formContainer,BorderLayout.SOUTH);
        
        addDbBtn.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                String n=nameField.getText();
                String a=areaField.getText();
                String m=mobField.getText();
                if(n.isEmpty()||a.isEmpty()||m.isEmpty()){
                    JOptionPane.showMessageDialog(null,"Please fill all fields.");
                    return;
                }
                DeliveryPerson dp=new DeliveryPerson(n,a,m);
                GlobalDatabase.deliveryBoysList.add(dp);
                Object[] row={dp.id,dp.name,dp.deliveryArea,dp.mobileNumber};
                dbModel.addRow(row);
                nameField.setText("");
                areaField.setText("");
                mobField.setText("");
                JOptionPane.showMessageDialog(null,"Delivery Boy Added!");
            }
        });
        mainTabbedPane.addChangeListener(new ChangeListener(){
            public void stateChanged(ChangeEvent e){
                dbModel.setRowCount(0);
                for(int i=0;i<GlobalDatabase.deliveryBoysList.size();i++){
                    DeliveryPerson dp=GlobalDatabase.deliveryBoysList.get(i);
                    Object[] row={dp.id,dp.name,dp.deliveryArea,dp.mobileNumber};
                    dbModel.addRow(row);
                }
            }
        });
        return dbPanel;
    }
    
    //---------------------------------------------------------
    // Delivery Route Panel
    //---------------------------------------------------------
    private JPanel buildDeliveryPanel(){
        JPanel delPanel=new JPanel(new BorderLayout());
        String[] cols={"Delivery Address","Customer","Publication","Quantity"};
        DefaultTableModel delModel=new DefaultTableModel(cols,0);
        JTable delTable=new JTable(delModel);
        delTable.setRowHeight(25);
        JPanel topForm=new JPanel(new FlowLayout(FlowLayout.LEFT,15,10));
        topForm.setBorder(BorderFactory.createTitledBorder("Route Generation Options"));
        JComboBox<DeliveryPerson>dBoyCombo=new JComboBox<>();
        JTextField dateField=new JTextField(LocalDate.now().toString(),10);
        JButton genRouteBtn=new JButton("Generate Delivery Route");
        topForm.add(new JLabel("Select Delivery Boy:"));
        topForm.add(dBoyCombo);
        topForm.add(new JLabel("Date(yyyy-mm-dd):"));
        topForm.add(dateField);
        topForm.add(genRouteBtn);
        delPanel.add(topForm,BorderLayout.NORTH);
        delPanel.add(new JScrollPane(delTable),BorderLayout.CENTER);
        
        genRouteBtn.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                delModel.setRowCount(0);
                DeliveryPerson boy=(DeliveryPerson)dBoyCombo.getSelectedItem();
                if(boy==null)return;
                String dateString=dateField.getText();
                LocalDate targetDate;
                try {
                    targetDate=LocalDate.parse(dateString);
                } catch(Exception ex) {
                    JOptionPane.showMessageDialog(null,"Invalid Date.");
                    return;
                }
                ArrayList<Object[]>rowsList=new ArrayList<>();
                for(int i=0;i<GlobalDatabase.subscriptionList.size();i++){
                    Subscription s=GlobalDatabase.subscriptionList.get(i);
                    if(s.getActiveStatus()==true && s.getCust().getIsActiveCustomer()==true){
                        if(s.getCust().getAddress().toLowerCase().contains(boy.deliveryArea.toLowerCase())){
                            if(s.checkIsPausedOnDate(targetDate)==false){
                                Object[] rowData={s.getCust().getAddress(),s.getCust().getCustomerName(),s.getPub().pubName,s.getNoOfCopies()};
                                rowsList.add(rowData);
                            }
                        }
                    }
                }
                Collections.sort(rowsList,new Comparator<Object[]>(){
                    public int compare(Object[] o1,Object[] o2){
                        String addr1=(String)o1[0];
                        String addr2=(String)o2[0];
                        return addr1.compareToIgnoreCase(addr2);
                    }
                });
                for(int j=0;j<rowsList.size();j++){
                    delModel.addRow(rowsList.get(j));
                }
            }
        });
        mainTabbedPane.addChangeListener(new ChangeListener(){
            public void stateChanged(ChangeEvent e){
                dBoyCombo.removeAllItems();
                for(DeliveryPerson dp:GlobalDatabase.deliveryBoysList){
                    dBoyCombo.addItem(dp);
                }
            }
        });
        return delPanel;
    }
    
    //---------------------------------------------------------
    // Billing Panel
    //---------------------------------------------------------
    private JPanel buildBillingPanel(){
        JPanel billPanel=new JPanel(new BorderLayout());
        String[] cols={"Bill Num","Customer","Month/Year","Total Rs","Is Paid"};
        DefaultTableModel billModel=new DefaultTableModel(cols,0);
        JTable billTable=new JTable(billModel);
        billTable.setRowHeight(25);
        JPanel topForm=new JPanel(new FlowLayout(FlowLayout.LEFT,15,10));
        topForm.setBorder(BorderFactory.createTitledBorder("Billing Operations"));
        JTextField mField=new JTextField(String.valueOf(LocalDate.now().getMonthValue()),3);
        JTextField yField=new JTextField(String.valueOf(LocalDate.now().getYear()),4);
        JButton gBillBtn=new JButton("Compute Bills");
        JButton processOverdueBtn=new JButton("Process Overdue Accounts");
        topForm.add(new JLabel("Month(1-12):"));
        topForm.add(mField);
        topForm.add(new JLabel("Year:"));
        topForm.add(yField);
        topForm.add(gBillBtn);
        topForm.add(processOverdueBtn);
        billPanel.add(topForm,BorderLayout.NORTH);
        billPanel.add(new JScrollPane(billTable),BorderLayout.CENTER);
        
        gBillBtn.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                int month=Integer.parseInt(mField.getText());
                int year=Integer.parseInt(yField.getText());
                int daysInMonth=30; // assuming 30 days per month
                for(int i=0;i<GlobalDatabase.customerList.size();i++){
                    Customer c=GlobalDatabase.customerList.get(i);
                    if(c.getIsActiveCustomer()==false)continue;
                    boolean exists=false;
                    for(Bill oldBill:GlobalDatabase.billList){
                        if(oldBill.getCustomer()==c && oldBill.getBillMonth()==month && oldBill.getBillYear()==year){
                            exists=true;
                        }
                    }
                    if(exists)continue;
                    Bill newBill=new Bill(c,month,year);
                    for(int j=0;j<GlobalDatabase.subscriptionList.size();j++){
                        Subscription s=GlobalDatabase.subscriptionList.get(j);
                        if(s.getCust()==c && s.getActiveStatus()==true){
                            int pauseDays=0;
                            // Naive calculation for paused days
                            for(int p=0; p<s.pauseStarts.size(); p++){
                                if(s.pauseStarts.get(p).getMonthValue() == month && s.pauseStarts.get(p).getYear() == year){
                                    pauseDays = pauseDays + 5; // rough estimate for pause duration
                                }
                            }
                            int deliveredDaysCount=daysInMonth - pauseDays;
                            if(deliveredDaysCount>0){
                                int totalCopiesForMonth=deliveredDaysCount*s.getNoOfCopies();
                                newBill.addBillItem(s.getPub(),totalCopiesForMonth);
                            }
                        }
                    }
                    if(newBill.getFinalTotalAmount()>0){
                        GlobalDatabase.billList.add(newBill);
                        double newDues=c.getCurrentDues()+newBill.getFinalTotalAmount();
                        c.setCurrentDues(newDues);
                    }
                }
                billModel.setRowCount(0);
                for(Bill b:GlobalDatabase.billList){
                    Object[] row={b.getBillId(),b.getCustomer().getCustomerName(),b.getBillMonth()+"/"+b.getBillYear(),b.getFinalTotalAmount(),b.getIsPaid()};
                    billModel.addRow(row);
                }
                JOptionPane.showMessageDialog(null,"Bills computed successfully for the month!");
            }
        });
        
        processOverdueBtn.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                String message="Overdue Processing Results:\n";
                for(Customer c:GlobalDatabase.customerList){
                    if(c.getIsActiveCustomer()==false)continue;
                    int unpaidCount=0;
                    for(Bill b:GlobalDatabase.billList){
                        if(b.getCustomer()==c && b.getIsPaid()==false){
                            unpaidCount++;
                        }
                    }
                    c.setNoOfMonthsOverdue(unpaidCount);
                    if(unpaidCount==1){
                        message=message+c.getCustomerName()+":Sent polite reminder message.\n";
                    }else if(unpaidCount>=2){
                        message=message+c.getCustomerName()+":Discontinued subscription due to>2 months overdue!\n";
                        c.setIsActiveCustomer(false);
                        for(Subscription s:GlobalDatabase.subscriptionList){
                            if(s.getCust()==c){
                                s.setActiveStatus(false);
                            }
                        }
                    }
                }
                JOptionPane.showMessageDialog(null,message);
                billModel.setRowCount(0);
                for(Bill b:GlobalDatabase.billList){
                    Object[] row={b.getBillId(),b.getCustomer().getCustomerName(),b.getBillMonth()+"/"+b.getBillYear(),b.getFinalTotalAmount(),b.getIsPaid()};
                    billModel.addRow(row);
                }
            }
        });
        
        mainTabbedPane.addChangeListener(new ChangeListener(){
            public void stateChanged(ChangeEvent e){
                billModel.setRowCount(0);
                for(Bill b:GlobalDatabase.billList){
                    Object[] row={b.getBillId(),b.getCustomer().getCustomerName(),b.getBillMonth()+"/"+b.getBillYear(),b.getFinalTotalAmount(),b.getIsPaid()};
                    billModel.addRow(row);
                }
            }
        });
        return billPanel;
    }
    
    //---------------------------------------------------------
    // Payments Panel
    //---------------------------------------------------------
    private JPanel buildPaymentPanel(){
        JPanel payPanel=new JPanel(new BorderLayout());
        JPanel upperFormContainer=new JPanel(new BorderLayout());
        upperFormContainer.setBorder(BorderFactory.createTitledBorder("Process Payment"));
        JPanel upperGrid=new JPanel(new GridLayout(2,4,10,10));
        upperGrid.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        JComboBox<Bill>billCombo=new JComboBox<>();
        JComboBox<String>modeCombo=new JComboBox<>(new String[]{"Cash","Cheque"});
        JTextField cField=new JTextField();
        upperGrid.add(new JLabel("Select Unpaid Bill:"));
        upperGrid.add(billCombo);
        upperGrid.add(new JLabel("Payment Mode:"));
        upperGrid.add(modeCombo);
        upperGrid.add(new JLabel("Cheque Number:"));
        upperGrid.add(cField);
        upperGrid.add(new JLabel(""));//empty
        upperGrid.add(new JLabel(""));
        JPanel btnPanel=new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton submitPayBtn=new JButton("Submit Payment & Generate Receipt");
        btnPanel.add(submitPayBtn);
        upperFormContainer.add(upperGrid,BorderLayout.CENTER);
        upperFormContainer.add(btnPanel,BorderLayout.SOUTH);
        
        JTextArea receiptArea=new JTextArea();
        receiptArea.setEditable(false);
        receiptArea.setFont(new Font("Courier New",Font.PLAIN,14));
        receiptArea.setBorder(BorderFactory.createTitledBorder("Generated Receipt"));
        payPanel.add(upperFormContainer,BorderLayout.NORTH);
        payPanel.add(new JScrollPane(receiptArea),BorderLayout.CENTER);
        
        submitPayBtn.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                Bill selectedBill=(Bill)billCombo.getSelectedItem();
                if(selectedBill!=null){
                    String mode=(String)modeCombo.getSelectedItem();
                    String chq=cField.getText();
                    Payment newPay=new Payment(selectedBill,selectedBill.getFinalTotalAmount(),mode,chq);
                    GlobalDatabase.paymentList.add(newPay);
                    selectedBill.setIsPaid(true);
                    selectedBill.setPaymentRecord(newPay);
                    Customer cust=selectedBill.getCustomer();
                    cust.setCurrentDues(cust.getCurrentDues()-selectedBill.getFinalTotalAmount());
                    String receipt="---------------------------------------------------\n";
                    receipt+="                    RECEIPT                    \n";
                    receipt+="---------------------------------------------------\n";
                    receipt+="Bill Number:"+selectedBill.getBillId()+"\n";
                    receipt+="Customer Name:"+cust.getCustomerName()+"\n";
                    receipt+="Amount Paid:Rs. "+selectedBill.getFinalTotalAmount()+"\n";
                    receipt+="Payment Mode:"+mode+"\n";
                    if(mode.equals("Cheque")){
                        receipt+="Cheque Number:"+chq+"\n";
                    }
                    receipt+="Date of Payment:"+newPay.paymentDate+"\n";
                    receipt+="---------------------------------------------------\n";
                    receipt+="Thank you for your business!\n";
                    receiptArea.setText(receipt);
                    billCombo.removeItem(selectedBill);
                    cField.setText("");
                }
            }
        });
        mainTabbedPane.addChangeListener(new ChangeListener(){
            public void stateChanged(ChangeEvent e){
                billCombo.removeAllItems();
                for(Bill b:GlobalDatabase.billList){
                    if(b.getIsPaid()==false){
                        billCombo.addItem(b);
                    }
                }
            }
        });
        return payPanel;
    }
    
    //---------------------------------------------------------
    // Reports Panel
    //---------------------------------------------------------
    private JPanel buildReportsPanel(){
        JPanel repPanel=new JPanel(new BorderLayout());
        JPanel topControls=new JPanel(new FlowLayout(FlowLayout.LEFT,15,10));
        topControls.setBorder(BorderFactory.createTitledBorder("Report Options"));
        JTextField monthField=new JTextField(String.valueOf(LocalDate.now().getMonthValue()),3);
        JTextField yearField=new JTextField(String.valueOf(LocalDate.now().getYear()),4);
        JButton sumBtn=new JButton("View Monthly Summary");
        JButton boyPayBtn=new JButton("Calculate Delivery Boy Pay");
        topControls.add(new JLabel("Month:"));
        topControls.add(monthField);
        topControls.add(new JLabel("Year:"));
        topControls.add(yearField);
        topControls.add(sumBtn);
        topControls.add(boyPayBtn);
        JTextArea reportArea=new JTextArea();
        reportArea.setEditable(false);
        reportArea.setFont(new Font("Monospaced",Font.PLAIN,13));
        reportArea.setBorder(BorderFactory.createTitledBorder("Generated Report Output"));
        repPanel.add(topControls,BorderLayout.NORTH);
        repPanel.add(new JScrollPane(reportArea),BorderLayout.CENTER);
        
        sumBtn.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                int m=Integer.parseInt(monthField.getText());
                int y=Integer.parseInt(yearField.getText());
                String reportText="MONTHLY SUMMARY REPORT FOR "+m+"/"+y+"\n";
                reportText+="================================================\n\n";
                for(Bill b:GlobalDatabase.billList){
                    if(b.getBillMonth()==m && b.getBillYear()==y){
                        reportText+="Customer:"+b.getCustomer().getCustomerName()+"\n";
                        reportText+="Total Billed:Rs. "+b.getFinalTotalAmount()+"\n";
                        reportText+="Payment Status:"+(b.getIsPaid()? "Paid":"Unpaid")+"\n";
                        reportText+="Publications Delivered:\n";
                        for(int i=0;i<b.billedPubs.size();i++){
                            reportText+="- "+b.billedPubs.get(i).pubName+" ("+b.billedCopies.get(i)+" copies)\n";
                        }
                        reportText+="------------------------------------------------\n";
                    }
                }
                reportArea.setText(reportText);
            }
        });
        
        boyPayBtn.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                int m=Integer.parseInt(monthField.getText());
                int y=Integer.parseInt(yearField.getText());
                String reportText="DELIVERY BOY PAY CALCULATION FOR "+m+"/"+y+"\n";
                reportText+="Commission Rate: 2.5% of delivered publications value\n";
                reportText+="================================================\n\n";
                for(DeliveryPerson dp:GlobalDatabase.deliveryBoysList){
                    double totalValueDelivered=0.0;
                    for(Bill b:GlobalDatabase.billList){
                        if(b.getBillMonth()==m && b.getBillYear()==y){
                            String custAddress=b.getCustomer().getAddress().toLowerCase();
                            String boyArea=dp.deliveryArea.toLowerCase();
                            if(custAddress.contains(boyArea)){
                                totalValueDelivered+=b.getFinalTotalAmount();
                            }
                        }
                    }
                    double boyPay=totalValueDelivered*0.025;//2.5%
                    reportText+="Delivery Person:"+dp.name+" (Area:"+dp.deliveryArea+")\n";
                    reportText+="Total Value Delivered:Rs. "+totalValueDelivered+"\n";
                    reportText+="Calculated Pay(2.5%):Rs. "+boyPay+"\n";
                    reportText+="------------------------------------------------\n";
                }
                reportArea.setText(reportText);
            }
        });
        return repPanel;
    }
    
    //---------------------------------------------------------
    // Main Method
    //---------------------------------------------------------
    public static void main(String[] args){
        System.out.println("Inside Main method");
        try{
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        }catch(Exception ex){
            System.out.println("Could not set look and feel.");
        }
        NewsAgencyApp myApp=new NewsAgencyApp();
        myApp.setVisible(true);
    }
}
