import java.util.ArrayList;

/**
 * ReturnDB 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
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
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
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
}