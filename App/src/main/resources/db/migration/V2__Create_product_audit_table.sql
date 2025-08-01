CREATE TABLE product_audit (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    product_id BIGINT,
    modified_by BIGINT,
    modified_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    change_type VARCHAR(50),
    FOREIGN KEY (product_id) REFERENCES product(id),
    FOREIGN KEY (modified_by) REFERENCES user(id)
);
