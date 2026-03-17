-- ============================================================================
-- MIGRAÇÃO CONSOLIDADA: Schema inicial com todas as tabelas e correções
-- ============================================================================

-- Limpar tudo se existir (para reset completo)
DROP TABLE IF EXISTS compras CASCADE;
DROP TABLE IF EXISTS cartoes CASCADE;
DROP TABLE IF EXISTS clientes CASCADE;
DROP INDEX IF EXISTS idx_compras_cartao_id CASCADE;
DROP INDEX IF EXISTS idx_cartoes_cliente_id CASCADE;
DROP INDEX IF EXISTS idx_cartoes_cliente CASCADE;

-- ============================================================================
-- CRIAÇÃO DAS TABELAS
-- ============================================================================

-- Tabela: CLIENTES
CREATE TABLE clientes (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(11) NOT NULL UNIQUE,
    email VARCHAR(150) NOT NULL UNIQUE,
    criado_em TIMESTAMP NOT NULL DEFAULT NOW()
);

-- Tabela: CARTÕES
CREATE TABLE cartoes (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    cliente_id UUID NOT NULL REFERENCES clientes(id),
    numero_cartao VARCHAR(19) NOT NULL UNIQUE,
    limite_total NUMERIC(15, 2) NOT NULL,
    limite_disponivel NUMERIC(15, 2) NOT NULL,
    data_vencimento DATE NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'ATIVO',
    criado_em TIMESTAMP NOT NULL DEFAULT NOW()
);

-- Tabela: COMPRAS
CREATE TABLE compras (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    cartao_id UUID NOT NULL REFERENCES cartoes(id),
    descricao VARCHAR(200) NOT NULL,
    valor NUMERIC(15, 2) NOT NULL,
    categoria VARCHAR(50) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'APROVADA',
    realizada_em TIMESTAMP NOT NULL DEFAULT NOW()
);

-- ============================================================================
-- ÍNDICES
-- ============================================================================

CREATE INDEX idx_cartoes_cliente_id ON cartoes(cliente_id);
CREATE INDEX idx_compras_cartao_id ON compras(cartao_id);
