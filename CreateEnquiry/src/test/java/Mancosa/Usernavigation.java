package Mancosa;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import base.BasePage;



public class Usernavigation extends BasePage {
	

	public Usernavigation(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
//	WebDriver driver = DriverFactory.getDriver();
//	protected WebDriver Driver; // Note: not private
    
    
    // Constructor to receive Driver


    public void navi(String Surname, String Firstname, String Email, String Number) throws InterruptedException {
     
    	//Click on Enquiry
    	WebElement A = driver.findElement(By.xpath("//i[@class='fas fa-headset']"));
//    	Actions actions = new Actions(driver);
//        actions.moveToElement(A).perform();
    	click(A);
    	WebElement Enquiry = driver.findElement(By.xpath("//a[normalize-space()='Enquiries']"));
    	click(Enquiry);
    	//Click on new Enquiry
    	WebElement B = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[1]/div[3]/a[1]"));
    	click(B);
    	//Click on Intake dropdown
    	WebElement C = driver.findElement(By.name("CreateEnquiryIntake"));
    	Select selectC = new Select(C);
    	selectC.selectByValue("number:53");
    	 
    	//Click on mode of study drop down
    	WebElement D = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[10]/form[1]/div[1]/div[2]/div[1]/div[2]/div[1]/select[1]"));
    	Select selectD = new Select(D);
    	selectD.selectByValue("number:1");
    	 
    	//Click on programme category
    	WebElement E = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[10]/form[1]/div[1]/div[2]/div[1]/div[3]/div[1]/select[1]"));
    	Select selectE = new Select(E);
    	selectE.selectByValue("number:56");
    	 
    	//Click on programme sub category
    	WebElement F = driver.findElement(By.xpath("//select[@ng-model='EnqCtrl.NewEnquiry.ProgramSubCategoryId']"));
    	Select selectF = new Select(F);
    	selectF.selectByValue("number:16");
    	 
    	//Click on programme
    	WebElement G = driver.findElement(By.name("ddlCreateEnquiryPrograme"));
    	Select selectG = new Select(G);
    	selectG.selectByValue("number:2281");
    	 
    	//Click on name
    	WebElement H = driver.findElement(By.name("txtCreateEnquirySurname"));
    	Type(H, Surname);
    	 
    	//Click on first name
    	WebElement I = driver.findElement(By.name("txtCreateEnquiryFirstName"));
    	Type(I, Firstname);
    	 
    	//Click on Email
    	WebElement J = driver.findElement(By.name("txtCreateEnquiryEmail"));
    	Type(J, Email);
    	 
    	//Click on country drop down
    	WebElement K = driver.findElement(By.name("ddlCountryCreate"));
    	Select selectK = new Select(K);
    	selectK.selectByValue("number:33");
    	 
    	//Click on cell
    	WebElement L = driver.findElement(By.name("txtCreateEnquiryCell"));
    	Type(L, Number);
    	 
    	//Click on create Enquiry
    	WebElement M = driver.findElement(By.className("pop-full-btn"));
    	click(M);

    	 
    	//Click on Okay button
    	WebElement N = driver.findElement(By.xpath("//button[contains(text(),'OK')]"));
    	click(N);

    	 
    	WebElement O = driver.findElement(By.xpath("//select[@name='ddlBasicInfoPrefixId']"));
    	Select selectO = new Select(O);
    	selectO.selectByValue("number:1");
    	 
    	WebElement P = driver.findElement(By.name("CampusId"));
    	Select selectP = new Select(P);
    	selectP.selectByValue("number:4");
    	 
    	WebElement Q = driver.findElement(By.name("ddlRuralOrUrban"));
    	Select selectQ = new Select(Q);
    	selectQ.selectByValue("R");
    	 
    	WebElement R = driver.findElement(By.name("ddlBasicInfoRegion"));
    	Select selectR = new Select(R);
    	selectR.selectByValue("number:1573");
    	 
    	WebElement S = driver.findElement(By.name("ddlBasicInfoIdType"));
    	Select selectS = new Select(S);
    	selectS.selectByValue("number:21");
    	 
    	//Passport
    	WebElement T = driver.findElement(By.name("ddlBasicInfoIDNumber"));
    	Type(T, "Number");
    	 
    	//Calendar
    	WebElement U = driver.findElement(By.xpath("//input[@name=\"ddlBasicInfoDOB\"]"));
    	click(U);

    	WebElement V = driver.findElement(By.xpath("//th[@class='month-year-heading']"));
    	while(!V.getText().equals("September 2000"))
    	{
    	    WebElement W = driver.findElement(By.xpath("//tbody/tr[1]/th[1]/button[1]/i[1]"));
    	    click(W);
    	    V = driver.findElement(By.xpath("//th[@class='month-year-heading']"));
    	}
    	WebElement X = driver.findElement(By.xpath("//tbody/tr[3]/td[4]/button[1]/span[1]"));
    	click(X);
    	 
    	//Gender
    	WebElement Y = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[1]/ng-form[1]/div[2]/div[1]/div[1]/div[23]/div[1]/select[1]"));
    	Select selectY = new Select(Y);
    	selectY.selectByValue("number:16");
    	 
    	//Mode of enquire
    	WebElement Z = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[1]/ng-form[1]/div[2]/div[1]/div[1]/div[24]/div[1]/select[1]"));
    	Select selectZ = new Select(Z);
    	selectZ.selectByValue("number:4858");
    	 
    	//Known medium
    	WebElement AA = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[1]/ng-form[1]/div[2]/div[1]/div[1]/div[25]/div[1]/select[1]"));
    	Select selectAA = new Select(AA);
    	selectAA.selectByValue("number:73");
    	 
    	//Save&next
    	WebElement AB = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[1]/ng-form[1]/div[2]/div[1]/div[2]/button[2]"));
    	click(AB);
    	 

    	//Continuing after AB

    	WebElement AC = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[2]/div[7]/div[1]/div[1]/div[1]"));
    	click(AC);

    	WebElement AD = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[6]/ng-form[1]/div[1]/div[4]/div[1]/div[1]/div[1]/select[1]"));
    	Select selectAD = new Select(AD);
    	selectAD.selectByValue("number:301");

    	WebElement AE = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[6]/ng-form[1]/div[1]/div[4]/div[2]/div[1]/div[1]/input[1]"));
    	Type(AE, "14-22/100");

    	WebElement AF = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[6]/ng-form[1]/div[1]/div[4]/div[2]/div[5]/div[1]/select[1]"));
    	Select selectAF = new Select(AF);
    	selectAF.selectByValue("number:33");

    	WebElement AG = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[6]/ng-form[1]/div[1]/div[4]/div[2]/div[6]/div[1]/select[1]"));
    	Select selectAG = new Select(AG);
    	selectAG.selectByValue("number:4");

    	WebElement AH = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[6]/ng-form[1]/div[1]/div[4]/div[2]/div[7]/div[1]/select[1]"));
    	Select selectAH = new Select(AH);
    	selectAH.selectByValue("number:8");

    	WebElement AI = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[6]/ng-form[1]/div[1]/div[4]/div[2]/div[8]/div[1]/input[1]"));
    	Type(AI, "4001");

    	WebElement AJ = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[6]/ng-form[1]/div[1]/div[5]/button[2]"));
    	click(AJ);

    	WebElement AK = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[2]/div[19]/button[2]"));
    	click(AK);

    	WebElement AL = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[3]/ng-form[1]/div[1]/div[1]/div[1]/div[1]/select[1]"));
    	Select selectAL = new Select(AL);
    	selectAL.selectByValue("number:5394");

    	WebElement AM = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[3]/div[6]/button[2]"));
    	click(AM);

    	WebElement AN = driver.findElement(By.xpath("//select[@id='ExamCentreId']"));
    	Select selectAN = new Select(AN);
    	selectAN.selectByValue("number:9");

    	WebElement AO = driver.findElement(By.xpath("//select[@id='WorkshopId']"));
    	Select selectAO = new Select(AO);
    	selectAO.selectByValue("number:47");

    	WebElement AP = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[4]/div[3]/ng-form[1]/div[1]/div[1]/div[3]/div[1]/select[1]"));
    	Select selectAP = new Select(AP);
    	selectAP.selectByValue("N");

    	WebElement AQ = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[4]/div[3]/ng-form[1]/div[1]/div[1]/div[4]/div[1]/select[1]"));
    	Select selectAQ = new Select(AQ);
    	selectAQ.selectByValue("Y");

    	WebElement AR = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[4]/div[3]/div[1]/ng-form[1]/div[1]/div[1]/div[1]/div[1]/select[1]"));
    	Select selectAR = new Select(AR);
    	selectAR.selectByValue("number:27760");

    	WebElement AS = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[4]/div[3]/div[1]/ng-form[1]/div[1]/div[3]/div[1]/div[1]/input[1]"));
    	Type(AS, "public institution");

    	WebElement AT = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[4]/div[3]/div[1]/ng-form[1]/div[1]/div[3]/div[2]/div[1]/input[1]"));
    	Type(AT, "programer");

    	WebElement AU = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[4]/div[3]/div[1]/ng-form[1]/div[1]/div[3]/div[3]/div[1]/input[1]"));
    	Type(AU, "new module");

    	WebElement AV = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[4]/div[3]/div[1]/ng-form[1]/div[1]/div[3]/div[4]/div[1]/select[1]"));
    	Select selectAV = new Select(AV);
    	selectAV.selectByValue("number:285");

    	WebElement AW = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[4]/div[3]/div[1]/ng-form[1]/div[1]/div[3]/div[5]/div[1]/input[1]"));
    	Type(AW, "80");

    	WebElement AX = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[4]/div[3]/div[1]/ng-form[1]/div[1]/div[3]/div[6]/div[1]/select[1]"));
    	Select selectAX = new Select(AX);
    	selectAX.selectByValue("N");

    	WebElement AY = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[4]/div[3]/div[1]/ng-form[1]/div[1]/div[3]/div[7]/div[1]/button[1]"));
    	click(AY);

    	WebElement AZ = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[4]/div[3]/div[3]/button[2]"));
    	click(AZ);

    	WebElement BA = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[5]/form[1]/div[1]/div[3]/ng-form[1]/div[1]/div[1]/div[1]/div[1]/input[1]"));
    	click(BA);

    	//save&next
    	WebElement BB = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[1]/ul[1]/li[5]/span[1]"));
    	click(BB);

    	//Calendar
    	WebElement BC = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[5]/form[1]/div[1]/div[3]/ng-form[1]/div[1]/div[1]/div[1]/div[1]/input[1]"));
    	click(BC);

    	//Today button
    	WebElement BD = driver.findElement(By.xpath("//button[contains(text(),'Today')]"));
    	click(BD);

    	//country
    	WebElement BE = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[5]/form[1]/div[1]/div[3]/ng-form[1]/div[1]/div[2]/div[1]/select[1]"));
    	Select selectBE = new Select(BE);
    	selectBE.selectByValue("number:33");

    	//province
    	WebElement BF = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[5]/form[1]/div[1]/div[3]/ng-form[1]/div[1]/div[3]/div[1]/select[1]"));
    	Select selectBF = new Select(BF);
    	selectBF.selectByValue("number:2");

    	//Nationality
    	WebElement BG = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[5]/form[1]/div[1]/div[3]/ng-form[1]/div[1]/div[4]/div[1]/select[1]"));
    	Select selectBG = new Select(BG);
    	selectBG.selectByValue("number:57");

    	//Race
    	WebElement BH = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[5]/form[1]/div[1]/div[3]/ng-form[1]/div[1]/div[6]/div[1]/select[1]"));
    	Select selectBH = new Select(BH);
    	selectBH.selectByValue("number:13502");

    	//Calendar
    	WebElement BI = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[5]/form[1]/div[1]/div[7]/ng-form[1]/div[1]/div[1]/div[1]/div[1]/input[1]"));
    	click(BI);

    	WebElement BJ = driver.findElement(By.xpath("//button[contains(text(),'Today')]"));
    	click(BJ);

    	//Payment of fee
    	WebElement BK = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[5]/form[1]/div[1]/div[7]/ng-form[1]/div[1]/div[2]/div[1]/select[1]"));
    	Select selectBK = new Select(BK);
    	selectBK.selectByValue("number:359");

    	//Payment plan
    	WebElement BL = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[5]/form[1]/div[1]/div[7]/ng-form[1]/div[1]/div[3]/div[1]/select[1]"));
    	Select selectBL = new Select(BL);
    	selectBL.selectByValue("number:1");

    	//Payment Method
    	WebElement BM = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[5]/form[1]/div[1]/div[7]/ng-form[1]/div[1]/div[4]/div[1]/select[1]"));
    	Select selectBM = new Select(BM);
    	selectBM.selectByValue("number:1");

    	//Preferred day of payment
    	WebElement BN = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[5]/form[1]/div[1]/div[7]/ng-form[1]/div[1]/div[5]/div[1]/select[1]"));
    	Select selectBN = new Select(BN);
    	selectBN.selectByValue("number:5290");

    	//Save&next
    	WebElement BO = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[5]/form[1]/div[2]/button[2]"));
    	click(BO);

    	//Document Type Curriculum vitae
    	WebElement BP = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[6]/form[1]/div[1]/div[3]/div[1]/div[1]/div[1]/select[1]"));
    	Select selectBP = new Select(BP);
    	selectBP.selectByValue("number:5300");

    	//Upload
    	WebElement BQ = driver.findElement(By.xpath("//input[@id='FlagUploadBrowse']"));
    	Type(BQ, "C:\\Users\\fm194\\Desktop\\Sample.pdf");

    	//Add
    	WebElement BR = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[6]/form[1]/div[1]/div[3]/div[1]/div[4]/div[1]/button[1]"));
    	click(BR);

    	//Document Type ID
    	WebElement BS = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[6]/form[1]/div[1]/div[3]/div[1]/div[1]/div[1]/select[1]"));
    	Select selectBS = new Select(BS);
    	selectBS.selectByValue("number:5301");

    	//Upload
    	WebElement BT = driver.findElement(By.xpath("//input[@id='FlagUploadBrowse']"));
    	Type(BT, "C:\\Users\\fm194\\Desktop\\Sample.pdf");

    	//Add
    	WebElement BU = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[6]/form[1]/div[1]/div[3]/div[1]/div[4]/div[1]/button[1]"));
    	click(BU);

    	//Document Type Program
    	WebElement BV = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[6]/form[1]/div[1]/div[3]/div[1]/div[1]/div[1]/select[1]"));
    	Select selectBV = new Select(BV);
    	selectBV.selectByValue("number:21460");

    	//Upload
    	WebElement BW = driver.findElement(By.xpath("//input[@id='FlagUploadBrowse']"));
    	Type(BW, "C:\\Users\\fm194\\Desktop\\Sample.pdf");

    	//Add
    	WebElement BX = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[6]/form[1]/div[1]/div[3]/div[1]/div[4]/div[1]/button[1]"));
    	click(BX);

    	//check box
    	WebElement BY = driver.findElement(By.xpath("//tbody/tr[1]/td[6]/div[1]/label[1]/input[1]"));
    	click(BY);

    	//check box
    	WebElement BZ = driver.findElement(By.xpath("//tbody/tr[2]/td[6]/div[1]/label[1]/input[1]"));
    	click(BZ);

    	//check box
    	WebElement CA = driver.findElement(By.xpath("//tbody/tr[3]/td[6]/div[1]/label[1]/input[1]"));
    	click(CA);

    	//Save & next
    	WebElement CB = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[6]/form[1]/div[1]/div[6]/button[2]"));
    	click(CB);

    	//Race
    	WebElement CC = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[7]/div[1]/div[11]/ng-form[1]/div[1]/div[1]/div[1]/select[1]"));
    	Select selectCC = new Select(CC);
    	selectCC.selectByValue("number:5310");

    	//Upload
    	WebElement CD = driver.findElement(By.xpath("//input[@id='PopUploadBrowse']"));
    	Type(CD, "C:\\Users\\fm194\\Desktop\\Sample.pdf");

    	//Add
    	WebElement CE = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[7]/div[1]/div[11]/ng-form[1]/div[1]/div[4]/div[1]/button[1]"));
    	click(CE);

    	//press ok
    	WebElement CF = driver.findElement(By.xpath("//button[contains(text(),'OK')]"));
    	click(CF);

    	//check box
    	WebElement CG = driver.findElement(By.xpath("//body[1]/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[7]/div[1]/div[11]/div[2]/div[1]/table[1]/tbody[1]/tr[1]/td[6]/div[1]/label[1]/input[1]"));
    	click(CG);

    	//verify
    	WebElement CH = driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[7]/div[1]/div[11]/div[4]/div[2]/a[1]/i[1]"));
    	click(CH);

    	//send to selection community
    	WebElement CI = driver.findElement(By.xpath("//button[contains(text(),'Send to Selection Committee')]"));
    	click(CI);

	}
}
