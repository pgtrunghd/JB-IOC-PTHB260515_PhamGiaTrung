package business;

import dao.BorrowCardDAO;
import entity.BorrowCard;

import java.util.List;

public class BorrowCardService {
    private final BorrowCardDAO borrowCardDAO = new BorrowCardDAO();

    public List<BorrowCard> getAllCard() {
        return borrowCardDAO.getAll();
    }

    public boolean addCard(BorrowCard card) {
        return borrowCardDAO.add(card);
    }

    public boolean updateCard(BorrowCard card) {
        if (!borrowCardDAO.existsById(card.getCardId())) {
            System.out.println("Không tìm thấy phiếu mượn với ID = " + card.getCardId());
            return false;
        }
        return borrowCardDAO.update(card);
    }

    public boolean deleteCard(int cardId) {
        if (!borrowCardDAO.existsById(cardId)) {
            System.out.println("Không tìm thấy phiếu mượn với ID = " + cardId);
            return false;
        }
        return borrowCardDAO.delete(cardId);
    }

    public List<BorrowCard> searchByBorrower(String name) {
        return borrowCardDAO.searchByBorrower(name);
    }

    public List<BorrowCard> searchByBookTitle(String title) {
        return borrowCardDAO.searchByBookTitle(title);
    }

    public boolean existById(int cardId) {
        return borrowCardDAO.existsById(cardId);
    }
}
