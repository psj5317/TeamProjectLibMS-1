import java.util.ArrayList;

/**
 * 반납객체를 저장하는 클래스
 *
 * @author (2023320012 강성하,202332010박성준,202332029정지후,202332006정준영)
 * @version (2026/11/29)
 */
public class ReturnDB
{   
    private ArrayList<Return> db;
    /**
     * ReturnDB 클래스의 객체 생성자
     */
    public ReturnDB()
    {

    }

    /**
     * 반남 객체를 저장할 데이터베이스를 초기화하는 메소드
     *
     */
    public void setReturnDB()
    {
        this.db = new ArrayList<Return>();
    }

    /**
     * 반납객체를 returnDB에 추가하는 메소드
     *
     * @param  returnData : DB에 추가할 반납객체
     */
    public void addReturn(Return returnData)
    {
        db.add(returnData);
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void userHistory()
    {
        for(Return returnObj : this.db){
            returnObj.display();
        }
    }

}