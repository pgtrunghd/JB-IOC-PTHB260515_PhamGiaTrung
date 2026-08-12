package dao;

import config.AppConfig;
import entity.BorrowCard;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BorrowCardDAO {
    public List<BorrowCard> getAll() {
        List<BorrowCard> list = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(AppConfig.GET_ALL);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                list.add(mapResultSetToEntity(resultSet));
            }
        } catch (SQLException e) {
            System.out.println("Lỗi (getAll): " + e.getMessage());
        }

        return list;
    }

    public boolean add(BorrowCard card) {
        try (Connection connection = DBConnection.getConnection();
             CallableStatement callableStatement = connection.prepareCall(AppConfig.ADD)) {
            callableStatement.setString(1, card.getBookTitle());
            callableStatement.setString(2, card.getBorrowerName());
            callableStatement.setTimestamp(3, Timestamp.valueOf(card.getBorrowDate()));
            callableStatement.setTimestamp(4, Timestamp.valueOf(card.getReturnDeadline()));
            callableStatement.setInt(5, card.getQuantity());
            callableStatement.setString(6, card.getStatus());

            callableStatement.execute();
            return true;
        } catch (SQLException e) {
            System.out.println("Lỗi (add): " + e.getMessage());
            return false;
        }
    }

    public boolean update(BorrowCard card) {
        try (Connection connection = DBConnection.getConnection();
             CallableStatement callableStatement = connection.prepareCall(AppConfig.UPDATE)) {
            callableStatement.setInt(1, card.getCardId());
            callableStatement.setString(2, card.getBookTitle());
            callableStatement.setString(3, card.getBorrowerName());
            callableStatement.setTimestamp(4, Timestamp.valueOf(card.getBorrowDate()));
            callableStatement.setTimestamp(5, Timestamp.valueOf(card.getReturnDeadline()));
            callableStatement.setInt(6, card.getQuantity());
            callableStatement.setString(7, card.getStatus());

            callableStatement.execute();
            return true;
        } catch (SQLException e) {
            System.out.println("Lỗi (update): " + e.getMessage());
            return false;
        }
    }

    public boolean delete(int cardId) {
        try (Connection connection = DBConnection.getConnection();
             CallableStatement callableStatement = connection.prepareCall(AppConfig.DELETE)) {
            callableStatement.setInt(1, cardId);

            callableStatement.execute();
            return true;
        } catch (SQLException e) {
            System.out.println("Lỗi (delete): " + e.getMessage());
            return false;
        }
    }

    public List<BorrowCard> searchByBorrower(String borrowerName) {
        List<BorrowCard> list = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(AppConfig.SEARCH_BORROWER)) {

            preparedStatement.setString(1, borrowerName);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    list.add(mapResultSetToEntity(resultSet));
                }
            }
        } catch (SQLException e) {
            System.out.println("Lỗi (searchByBorrower): " + e.getMessage());
        }
        return list;
    }

    public List<BorrowCard> searchByBookTitle(String bookTitle) {
        List<BorrowCard> list = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(AppConfig.SEARCH_BOOK)) {

            preparedStatement.setString(1, bookTitle);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    list.add(mapResultSetToEntity(resultSet));
                }
            }
        } catch (SQLException e) {
            System.out.println("Lỗi (searchByBookTitle): " + e.getMessage());
        }
        return list;
    }

    public boolean existsById(int cardId) {
        String sql = "SELECT 1 FROM borrow_cards WHERE card_id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, cardId);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                return resultSet.next();
            }
        } catch (SQLException e) {
            return false;
        }
    }

    private BorrowCard mapResultSetToEntity(ResultSet rs) throws SQLException {
        return new BorrowCard(
                rs.getInt("card_id"),
                rs.getString("book_title"),
                rs.getString("borrower_name"),
                rs.getTimestamp("borrow_date").toLocalDateTime(),
                rs.getTimestamp("return_deadline").toLocalDateTime(),
                rs.getInt("quantity"),
                rs.getString("status")
        );
    }
}
