-- Inserindo carros na tabela TBL_CLIENTE
INSERT INTO TBL_CLIENTE (NAME, TELEFONE) VALUES
('Bruno', '11932950874' ),
('Leticia', '11932330874' );

-- Inserindo carros na tabela TBL_PRODUTO
INSERT INTO TBL_PRODUTO (NAME, PRECO) VALUES
('Camiseta', '50.00' ),
('Calça', '80.00' ),
('Blusa', '150.00' );

-- Inserindo pedidos
INSERT INTO TBL_PEDIDO (NUMERO, QUANTIDADE, ENDERECO, FORMAPAGAMENTO, DESCRICAO, DATAPEDIDO)
VALUES ('1', '5', 'Rua dos Malangobangos 25 Rio de Janeiro', 'pix', 'cinco camiseta branca com estampa', '2025-10-10');

INSERT INTO TBL_PEDIDO (NUMERO, QUANTIDADE, ENDERECO, FORMAPAGAMENTO, DESCRICAO, DATAPEDIDO)
VALUES ('2', '2', 'Rua dos Malangobangos 27 Rio de Janeiro', 'pix', 'duas camiseta preta sem estampa', '2025-10-08');


