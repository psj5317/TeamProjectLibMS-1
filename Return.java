import java.time.LocalDate;

/**
 * 반납객체의 속성이 담겨있는 클래스
 *
 * @author (2023320012 강성하,202332010박성준,202332029정지후,202332006정준영)
 * @version (2026/11/29)
 */
public class Return
{
    private Book returnedBook;
    private User returner;
    private LocalDate loanDate;
    private LocalDate returnDate;
    private boolean overdue;

    /**
     * Return 클래스의 객체 생성자
     */
    public Return(Loan loan)
    {
        this.returnDate = LocalDate.now();
        this.returnedBook = loan.borrowedBook;
        this.returner = loan.borrower;
        this.loanDate = loan.getLoanDate();
        if(loan.checkOverdue()){
            this.overdue = loan.checkOverdue();
        }
    } 

    /**
     * 반납정보를 출력하는 메서드
     *
     */
    public void display()
    {
        String returnStatusDisplay = "";
        if(overdue == true){
            returnStatusDisplay = "연체반납";
        }
        else{
            returnStatusDisplay = "정상반납";
        }
        System.out.println("대출된 책 정보"); 
        this.returnedBook.display();
        System.out.println("대출 이용자 정보");
        this.returner.display();
        System.out.println("대출일자 : " + this.loanDate);
        System.out.println("반납일자 : " + this.returnDate);
        System.out.println("반납유형 : " + returnStatusDisplay);
    }
}