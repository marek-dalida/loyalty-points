CREATE TABLE transactions
(
    id               BIGSERIAL PRIMARY KEY,
    user_id          BIGINT      NOT NULL,
    amount           NUMERIC(19, 2),
    refund_amount    NUMERIC(19, 2),
    transaction_date TIMESTAMP(6),
    partner_type     VARCHAR(20) NOT NULL,
    CONSTRAINT fk_transactions_user
        FOREIGN KEY (user_id) REFERENCES users (id)
);