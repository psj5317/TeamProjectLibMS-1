import java.util.*;

/**
 * 도서관 관리 시스템 클래스
 *
 * @author (2023320012 강성하,202332010박성준,202332029정지후,202332006정준영)
 * @version (2026/12/13)
 */
public class NewLibMS
{
    private String libName;
    private BookDB bookDB;
    private LoanDB loanDB;
    private UserDB userDB;
    private ReturnDB returnDB;

    /**
     * NewLibMS 클래스의 객체 생성자
     *
     */
    public NewLibMS(){
        this.libName = "";
        this.bookDB = new BookDB();
        bookDB.setBookDB();
        this.loanDB = new LoanDB();
        loanDB.setLoanDB();
        this.userDB = new UserDB();
        userDB.setUserDB();
        this.returnDB = new ReturnDB();
        returnDB.setReturnDB();
    }

    /**
     * 책을 빌리는 메소드
     *
     * @param  stID : 학생의 학번
     *         bookID : 책 등록번호
     * 
     */
    public void borrowBook(String stID,int bookID)
    {
        Book borrowedBook = bookDB.search(bookID);
        User borrower = userDB.search(stID);

        if(borrower != null && borrowedBook != null){
            System.out.println("이용자를 찾을 수 없음!");
            return;
        }
        else if(borrower != null && borrowedBook == null){
            System.out.println("책을 찾을 수 없음!");
            return;
        }
        else if(borrower == null && borrowedBook == null){
            System.out.println("이용자와 책을 찾을 수 없음!");
            return;
        }
        boolean resultBook = borrowedBook.check();
        boolean resultUser = borrower.check();

        if(resultBook == false && resultUser==false){
            System.out.println("책과 이용자 모두 대출 불가능한 상태입니다!");
            return;
        }
        else if(resultBook == true && resultUser == false){
            System.out.println("이용자가 대출 불가능한 상태입니다!");
            return;
        }
        else if(resultBook == false && resultUser == true){
            System.out.println("책이 대출 불가능한 상태입니다!");
            return;
        }
        else{
            Loan loanData = new Loan(borrower, borrowedBook);

            loanData.connect(borrowedBook,borrower);
            borrowedBook.connect(loanData);
            borrower.connect(loanData);

            loanData.display();
            loanDB.addLoan(loanData);
        }
    }

    /**
     * 책을 등록하는 메소드
     *
     * @param  title : 책의 제목
     *         author : 책의 저자
     * 
     */
    public void registerNewBook(String title, String author)
    {
        int bookID = bookDB.getNewID();
        Book book = new Book(bookID, title, author);
        bookDB.addBook(book);
        System.out.println("신규 책 등록이 완료되었습니다!");
    }

    /**
     * 이용자를 신규 등록하는 메소드 
     *
     * @param   stID : 이용자의 학번
     *          name : 이용자의 이름
     */
    public void registerNewBorrower(String stID, String name)
    {   
        boolean alreadyUser = userDB.contains(stID);
        if(alreadyUser == true){
            System.out.println("이미 등록된 이용자 입니다 !");
            return;
        } 
        User user = new User(stID,name);
        userDB.addUser(user);
        System.out.println("신규 이용자 등록이 완료되었습니다.");
    }

    /**
     * 책을 반납하는 메소드
     *
     * @param  bookID  반납할 책 등록번호
     */
    public void returnBook(int bookID)
    {
        Book returnedBook = bookDB.search(bookID);
        if(returnedBook.loanData == null){
            System.out.println("대출 중인 책이 아님!");
            return;
        }
        Loan loanData = returnedBook.loanData;
        User returner = loanData.borrower;

        boolean overdue = loanData.checkOverdue();
        if(overdue == true){
            long overdueDays = loanData.getOverdueDays();
            returner.setBan(overdueDays);
        }
        Return returnData = new Return(loanData);

        returnDB.addReturn(returnData);

        returner.disconnect(loanData);
        returnedBook.disconnect();
        loanData.disconnect();

        loanDB.deleteLoan(bookID);

        System.out.println("반납이 완료되었습니다!");
    }

    /**
     * DB에서 이용자를 삭제하는 메소드
     *
     * @param  stID : 삭제할 이용자의 학번
     */
    public void deleteUser(String stID)
    {
        User user = userDB. search(stID);
        if(user == null){
            System.out.println("등록된 이용자가 아님!");
            return;
        }

        boolean emptyLoanResult = user.check();
        if(emptyLoanResult == true){
            System.out.println("대출중인 책이 있으므로 삭제할 수 없습니다.");
            return;
        }
        else{
            userDB.deleteUser(stID);
        }
        System.out.println("이용자 삭제가 완료되었습니다.");
    }

    /**
     * DB에서 책을 삭제하는 메소드
     *
     * @param  bookID : 삭제할 책의 책 등록번호
     */
    public void deleteBook(int bookID)
    {
        Book book = bookDB.search(bookID);
        if(book == null){
            System.out.println("등록된 책이 아님!");
            return;
        }

        boolean checkResult = book.check();
        if(checkResult == false){
            System.out.println("대출중인 책 이므로 삭제할 수 없습니다!");
            return;
        }
        else{
            bookDB.deleteBook(bookID);
        }
        System.out.println("책 삭제가 완료되었습니다");
    }

    /**
     * 현재 대출 가능한 책을 출력하는 메서드
     *
     */
    public void displayBooksForLoan()
    {
        bookDB.displayForLoanBookList();
    }

    /**
     * 현재 대출중인 책을 출력하는 메서드
     *
     */
    public void displayBooksOnLoan()
    {
        bookDB.displayOnLoanBookList();
    }

    /**
     * 책을 장기대출하는 메소드
     *
     * @param  stID : 학생의 학번
     *         bookID : 책 등록번호
     */
    public void longTermBorrowBook(String stID,int bookID)
    {
        Book borrowedBook = bookDB.search(bookID);
        User borrower = userDB.search(stID);

        if(borrower != null && borrowedBook != null){
            System.out.println("이용자를 찾을 수 없음!");
            return;
        }
        else if(borrower != null && borrowedBook == null){
            System.out.println("책을 찾을 수 없음!");
            return;
        }
        else if(borrower == null && borrowedBook == null){
            System.out.println("이용자와 책을 찾을 수 없음!");
            return;
        }
        boolean resultBook = borrowedBook.check();
        boolean resultUser = borrower.check();

        if(resultBook == false && resultUser==false){
            System.out.println("책과 이용자 모두 대출 불가능한 상태입니다!");
            return;
        }
        else if(resultBook == true && resultUser == false){
            System.out.println("이용자가 대출 불가능한 상태입니다!");
            return;
        }
        else if(resultBook == false && resultUser == true){
            System.out.println("책이 대출 불가능한 상태입니다!");
            return;
        }

        Loan loanData = new Loan(borrower, borrowedBook);

        loanData.connect(borrowedBook,borrower);
        borrowedBook.connect(loanData);
        borrower.connect(loanData);

        loanData.setLongTermBorrowDueDate();

        loanData.display();
        loanDB.addLoan(loanData);

    }

    /**
     * 지금까지 수행된 모든 대출, 반납기록을 본다.
     *
     */
    public void usedHistory()
    {
        returnDB.usedHistory();
    }

    /**
     * 대출현황을 조회할 학생이 현재 어떤 책을 대출하고 있는지 출력하는 메서드
     *
     * @param  stID : 대출현황을 조회할 학생의 학번
     */
    public void borrowerLoanStatus(String stID)
    {
        User borrower = userDB.search(stID);
        if(borrower == null){
            System.out.println("등록되지 않은 이용자입니다~!");
            return;
        }

        borrower.printLoanList();
    }
}
