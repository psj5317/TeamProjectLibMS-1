import java.util.HashMap;

/**
 * 이용자 객체를 저장하는 클래스
 *
 * @author (2023320012 강성하,202332010박성준,202332029정지후,202332006정준영)
 * @version (2026/11/09)
 */
public class UserDB
{
    private HashMap<String, User> db;
    /**
     * UserDB 클래스의 객체 생성자
     *
     */
    public UserDB()
    {
        this.db = new HashMap<String, User>();                
    }

    /**
     * 이용자를 찾는 메소드
     *
     * @param  stID : 찾을 이용자의 학번
     * @return User : 찾은 이용자
     */
    public User search(String stID)
    {
        db.get(stID);
    }

    /**
     * 이용자를 userDB에 추가하는 메소드
     *
     * @param  user : userDB에 추가할 이용자
     */
    public void addUser(User user)
    {
        db.put(user.getStID(), user);
    }

}