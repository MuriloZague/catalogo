ALTER TABLE tb_produto ADD COLUMN IF NOT EXISTS quantidade INTEGER;

UPDATE tb_produto
SET quantidade = 0
WHERE quantidade IS NULL;

ALTER TABLE tb_produto ALTER COLUMN quantidade SET DEFAULT 0;
ALTER TABLE tb_produto ALTER COLUMN quantidade SET NOT NULL;
