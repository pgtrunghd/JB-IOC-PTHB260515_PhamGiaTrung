CREATE DATABASE db_library_management;

CREATE TABLE borrow_cards
(
    card_id         SERIAL PRIMARY KEY,
    book_title      VARCHAR(150) NOT NULL,
    borrower_name   VARCHAR(100) NOT NULL,
    borrow_date     TIMESTAMP    NOT NULL,
    return_deadline TIMESTAMP    NOT NULL,
    quantity        INT          NOT NULL,
    status          VARCHAR(30)  NOT NULL
);

CREATE OR REPLACE FUNCTION get_all_borrow_card()
    RETURNS TABLE
            (
                card_id         INT,
                book_title      VARCHAR,
                borrower_name   VARCHAR,
                borrow_date     TIMESTAMP,
                return_deadline TIMESTAMP,
                quantity        INT,
                status          VARCHAR
            )
AS
$$
BEGIN
RETURN QUERY SELECT b.card_id, b.book_title, b.borrower_name, b.borrow_date, b.return_deadline, b.quantity, b.status
                 FROM borrow_cards b;
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE PROCEDURE add_borrow_card(
    p_book_title VARCHAR,
    p_borrower_name VARCHAR,
    p_borrow_date TIMESTAMP,
    p_return_deadline TIMESTAMP,
    p_quantity INT,
    p_status VARCHAR)
    LANGUAGE plpgsql AS
$$
BEGIN
INSERT INTO borrow_cards(book_title, borrower_name, borrow_date, return_deadline, quantity, status)
VALUES (p_book_title, p_borrower_name, p_borrow_date, p_return_deadline, p_quantity, p_status);
END;
$$;

CREATE OR REPLACE FUNCTION get_cards_by_borrower(p_borrower_name VARCHAR)
    RETURNS TABLE
            (
                card_id         INT,
                book_title      VARCHAR,
                borrower_name   VARCHAR,
                borrow_date     TIMESTAMP,
                return_deadline TIMESTAMP,
                quantity        INT,
                status          VARCHAR
            )
AS
$$
BEGIN
RETURN QUERY SELECT b.card_id, b.book_title, b.borrower_name, b.borrow_date, b.return_deadline, b.quantity, b.status
                 FROM borrow_cards b
                 WHERE b.borrower_name ILIKE '%' || p_borrower_name || '%';
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE PROCEDURE update_borrow_card(
    p_card_id INT,
    p_book_title VARCHAR,
    p_borrower_name VARCHAR,
    p_borrow_date TIMESTAMP,
    p_return_deadline TIMESTAMP,
    p_quantity INT,
    p_status VARCHAR
)
    LANGUAGE plpgsql AS
$$
BEGIN
UPDATE borrow_cards
SET book_title      = p_book_title,
    borrower_name   = p_borrower_name,
    borrow_date     = p_borrow_date,
    return_deadline = p_return_deadline,
    quantity        = p_quantity,
    status          = p_status
WHERE card_id = p_card_id;
END;
$$;

CREATE OR REPLACE PROCEDURE delete_borrow_card(
    p_card_id INT
)
    LANGUAGE plpgsql AS
$$
BEGIN
DELETE FROM borrow_cards WHERE card_id = p_card_id;
END;
$$;

CREATE OR REPLACE FUNCTION search_cards_by_book_title(p_book_title VARCHAR)
    RETURNS TABLE
            (
                card_id         INT,
                book_title      VARCHAR,
                borrower_name   VARCHAR,
                borrow_date     TIMESTAMP,
                return_deadline TIMESTAMP,
                quantity        INT,
                status          VARCHAR
            )
AS
$$
BEGIN
RETURN QUERY SELECT b.card_id, b.book_title, b.borrower_name, b.borrow_date, b.return_deadline, b.quantity, b.status
                 FROM borrow_cards b
                 WHERE b.book_title ILIKE '%' || p_book_title || '%';
END;
$$ LANGUAGE plpgsql;

