CREATE TABLE tb_scheduling (
    id UUID NOT NULL,
    title VARCHAR(120) NOT NULL,
    description TEXT,
    start_date TIMESTAMP NOT NULL,
    end_date TIMESTAMP NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'AGENDADO',
    "user" VARCHAR(80) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMP NOT NULL DEFAULT NOW(),
    CONSTRAINT pk_tb_scheduling PRIMARY KEY (id)
);

CREATE INDEX idx_sch_user_start_end
ON tb_scheduling ("user", start_date, end_date);

CREATE OR REPLACE FUNCTION set_updated_at_column()
RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at := NOW();
    RETURN NEW;
END;
$$ language 'plpgsql';

CREATE TRIGGER trg_set_updated_at_scheduling
BEFORE UPDATE ON tb_scheduling
FOR EACH ROW
EXECUTE FUNCTION set_updated_at_column();
