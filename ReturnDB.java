import java.util.ArrayList;

/**
 * 반납객체를 저장하는 클래스
 *
 * @author (2023320012 강성하,202332010박성준,202332029정지후,202332006정준영)
 * @version (2026/12/13)
 */
public class ReturnDB
{   
    private ArrayList<Return> db;
    /**
     * 반납 객체를 저장할 데이터베이스를 초기화하는 메소드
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
     * 반납db에 있는 반납 객체를 하나씩 출력하는 메서드
     *
     */
    public void usedHistory()
    {
        for(Return returnObj : this.db){
            returnObj.display();
        }
        if(this.db.size() == 0){
            System.out.println("조회할 기록이 없습니다");
        }
    }
}