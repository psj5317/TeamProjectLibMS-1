import java.util.HashMap;

/**
 * 대출 객체를 저장하는 클래스.
 *
 * @author (2023320012 강성하,202332010박성준,202332029정지후,202332006정준영)
 * @version (2026/11/09)
 */
public class LoanDB
{   
    private HashMap<Integer,Loan> db;
    /**
     * LoanDB 클래스의 객체 생성자
     *
     */
    public LoanDB()
    {
        this.db = new HashMap<Integer,Loan>();
    }

    /**
     * 대출 객체를 loanDB에 추가하는 메소드
     *
     * @param  loan : LoanDB에 추가할 대출 객체
     */
    public void addLoan(Loan loan)
    {   
        db.put(loan.bookData.getBookID(),loan);
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public Loan search(int bookID)
    {
        db.get(bookID);
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void deleteLoan(int bookID)
    {
        db.remove(bookID);
    }


}