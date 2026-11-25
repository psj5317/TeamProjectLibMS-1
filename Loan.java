import java.time.LocalDate;

/**
 * 대출 정보가 담겨있는 클래스.
 *
 * @author (2023320012 강성하,202332010박성준,202332029정지후,202332006정준영)
 * @version (2026/11/09)
 */
public class Loan
{
    Book bookData;
    User borrower;
    private LocalDate dueDate;
    private LocalDate loanDate;

    /**
     * Loan 클래스의 객체 생성자
     */
    public Loan(User user, Book book)
    {
        this.borrower = user;
        this.bookData = book;
        this.loanDate = loanDate.now();
        this.dueDate = loanDate.plusDays(15);
        book.loanData = this;
    }

    /**
     * Loan객체를 출력하는 메소드
     *
     */
    public void display()
    {

    }
    
    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void connect(Book book, User user)
    {
        this.borrower = user;
        this.bookData = book;
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public boolean CheckOverdue()
    {
        
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public int getOverdueDays()
    {

    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void disconnet()
    {
        this.bookData = null;
        this.borrower = null;
    }

}