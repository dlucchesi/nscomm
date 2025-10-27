-- Database: db_dpl

-- DROP DATABASE IF EXISTS db_dpl;

CREATE DATABASE nscommcatalogdb
    WITH
    OWNER = dbcataloguser
    ENCODING = 'UTF8'
    TABLESPACE = pg_default
    CONNECTION LIMIT = -1
    IS_TEMPLATE = False;



-- Database: db_dpl_test

-- DROP DATABASE IF EXISTS db_dpl_test;

CREATE DATABASE nscommcatalogdb_test
    WITH
    OWNER = dbcataloguser
    ENCODING = 'UTF8'
    TABLESPACE = pg_default
    CONNECTION LIMIT = -1
    IS_TEMPLATE = False;