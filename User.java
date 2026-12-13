import java.time.LocalDate;
import java.util.ArrayList;

/**
 * 사용자 객체의 속성과 메소드가 담겨있는 User클래스.
 *
 * @author (2023320012 강성하,202332010박성준,202332029정지후,202332006정준영)
 * @version (2026/12/13)
 */
public class User 
{
    private String name;
    private String stID;
    Loan loanData;
    private LocalDate banDate;
    private ArrayList<Loan> loanList;
    /**
     * User 클래스의 객체 생성자
     */
    public User(String stID, String name)
    {
        this.stID = stID;
        this.name = name;
        this.loanList = new ArrayList<Loan>();
    }

    /**
     * User객체를 출력하는 메소드
     *
     */
    public void display()
    {
        System.out.println("학번[" + stID + "] , " + "이름 : " + name);
    }

    /**
     * 이용자가 대출 가능한지 알려주는 메소드
     *
     * @return  boolean : 이용자가 대출 가능하다면 true 그렇지 않다면 false
     */
    public boolean check()
    {
        return this.loanList.size() < 3;
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public boolean checkMaxLoan()
    {
        return true;
    }

    /**
     * 이용자의 학번을 반환하는 메소드
     *
     * @return   이용자의 학번
     */
    public String getStID()
    {
        return stID;
    }

    /**
     * 대출 객체와 링크하는 메소드
     *
     * @param  loan : 링크할 대출 객체
     */
    public void connect(Loan loan)
    {
        loanList.add(loan);
    }

    /**
     * 이용자의 대출제한 일자를 설정하는 메소드
     *
     * @param  overdueDays : 대출 제한 일 수
     */
    public void setBan(long overdueDays)
    {
        LocalDate today = LocalDate.now();
        this.banDate = today.plusDays(overdueDays);
    }

    /**
     * 대출 객체와 링크를 끊는 메소드
     *
     */
    public void disconnect(Loan loan)
    {
        loanList.remove(loan);
    }

    /**
     * 이용자의 현재 대출목록을 출력한다.
     *
     */
    public void printLoanList()
    {
        for(Loan loanData : loanList){
            loanData.display();
        }
        if(loanList.size() == 0){
            System.out.println("대출중인 책이 없습니다~!");
        }
    }
}
