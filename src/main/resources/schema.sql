DROP TABLE IF EXISTS "randomshit";

DROP SEQUENCE IF EXISTS randomshit_id_seq;
CREATE SEQUENCE randomshit_id_seq INCREMENT 1 MINVALUE 1 MAXVALUE 999999999 CACHE 1;

CREATE TABLE "randomshit"
(
    "id"      bigint DEFAULT nextval('randomshit_id_seq') NOT NULL,
    "name"    text,
    "purpose" text,
    CONSTRAINT "randomshit_pkey" PRIMARY KEY ("id")
);