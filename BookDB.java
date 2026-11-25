import java.util.TreeSet;

/**
 * 책 객체를 저장하는 클래스.
 *
 * @author (2023320012 강성하,202332010박성준,202332029정지후,202332006정준영)
 * @version (2026/11/09)
 */
public class BookDB
{      
    private int nextID = 0;
    TreeSet<Book> db;
    /**
     * BookDB 클래스의 객체 생성자
     *
     */
    public BookDB()
    {
        this.db = new TreeSet<Book>();
    }

    /**
     * 책 찾는 메소드
     *
     * @param    bookID : 찾을 책 아이다
     * @return   찾은 책
     */
    public Book search(int bookID)
    {   
        for(Book book : db){
            if(book.getBookID() == bookID){
                return book;
            }
        }
        return null;
    }

    /**
     * bookID를 할당하는 메소드
     *
     */
    public int getNewID()
    {
        nextID += 1;
        return nextID;
    }

    /**
     * 책을 bookDB에 추가하는 메소드
     *
     * @param  book : bookDB에 추가할 책
     */
    public void addBook(Book book)
    {
        db.add(book);
    }
}