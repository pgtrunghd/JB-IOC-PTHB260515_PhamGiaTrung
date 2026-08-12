package config;

public class AppConfig {
    public static final String DB_URL = "jdbc:postgresql://localhost:5432/db_library_management";
    public static final String DB_USER = "postgres";
    public static final String DB_PASS = "271297";

    public static final String GET_ALL = "SELECT * FROM get_all_borrow_card()";
    public static final String ADD = "CALL add_borrow_card(?, ?, ?, ?, ?, ?)";
    public static final String UPDATE = "CALL update_borrow_card(?, ?, ?, ?, ?, ?, ?)";
    public static final String DELETE = "CALL delete_borrow_card(?)";
    public static final String SEARCH_BORROWER = "SELECT * FROM get_cards_by_borrower(?)";
    public static final String SEARCH_BOOK = "SELECT * FROM search_cards_by_book_title(?)";
}
