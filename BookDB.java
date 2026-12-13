import java.util.*;

/**
 * 책 객체를 저장하는 클래스.
 *
 * @author (2023320012 강성하,202332010박성준,202332029정지후,202332006정준영)
 * @version (2026/12/13)
 */
public class BookDB 
{      
    private int nextID = 0;
    TreeSet<Book> db;
    boolean updateAllBooksOnLoan = false;

    /**
     * 책을 저장할 데이터베이스를 초기화하는 메소드
     *
     */
    public void setBookDB()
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
        this.nextID += 1;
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

    /**
     * 책 객체를 삭제하는 메소드
     *
     * @param  bookID : 삭제할 책의 책 등록번호
     */
    public void deleteBook(int bookID)
    {
        Book book = search(bookID);
        if(book != null){
            db.remove(book);
        }
    }

    /**
     * 현재 대출 가능한 책을 출력하는 메서드
     *
     */
    public void displayForLoanBookList()
    {   
        updateAllBooksOnLoan = false;
        for(Book borrowedBook : this.db){
            boolean checkResult = borrowedBook.check();
            if(checkResult == true){
                borrowedBook.display();
                updateAllBooksOnLoan = true;
            }
        }
        if(updateAllBooksOnLoan == false){
            System.out.print("대출 가능한 책이 없습니다.");
        }
    }

    /**
     * 현재 대출중인 책을 출력하는 메서드
     *
     */
    public void displayOnLoanBookList(){   
        updateAllBooksOnLoan = true;
        for(Book book : this.db){
            boolean checkResult = book.check();
            if(checkResult == false){
                book.display();
                updateAllBooksOnLoan = false;
            }
        }
        if(updateAllBooksOnLoan == true){
            System.out.print("대출 중인 책이 없습니다.");
        }
    } 

}