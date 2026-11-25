
/**
 * 사용자 객체의 속성과 메소드가 담겨있는 User클래스.
 *
 * @author (2023320012 강성하,202332010박성준,202332029정지후,202332006정준영)
 * @version (2026/11/09)
 */
public class User 
{
    private String name;
    private String stID;
    Loan loanData;
    /**
     * User 클래스의 객체 생성자
     */
    public User(String stID, String name)
    {
        this.stID = stID;
        this.name = name;
        loanData.borrower = this;
    }

    /**
     * User객체를 출력하는 메소드
     *
     */
    public void display()
    {
        
    }

    /**
     * 이용자가 대출 가능한지 알려주는 메소드
     *
     * @return  boolean : 이용자가 대출 가능하다면 true 그렇지 않다면 false
     */
    public boolean check()
    {
        if(this.loanData != null){
            return true;
        }
        return false;
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public String getStID()
    {
        return stID;
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void connect(Loan loan)
    {
        this.loanData = loan;
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void setBan(int overdueDays)
    {

    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void disconnect()
    {
        this.loanData = null;
    }

}
