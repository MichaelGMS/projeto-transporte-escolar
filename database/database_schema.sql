--
-- PostgreSQL database dump
--

\restrict WjhM4ZQ1cKbmOTvCXHbNOO6PkoIXyqoa8ZUt2pEdOqm5rGr6HO1rB2o4MJG0MGk

-- Dumped from database version 18.0
-- Dumped by pg_dump version 18.0

-- Started on 2025-11-21 21:48:22

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- TOC entry 224 (class 1259 OID 17114)
-- Name: aluno; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.aluno (
    id integer NOT NULL,
    nome_aluno character varying(100) NOT NULL,
    endereco_aluno character varying(255) NOT NULL,
    destino_colegio character varying(255) NOT NULL,
    presenca_confirmada boolean DEFAULT false,
    motorista_id integer,
    responsavel_id integer
);


ALTER TABLE public.aluno OWNER TO postgres;

--
-- TOC entry 223 (class 1259 OID 17113)
-- Name: aluno_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.aluno_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.aluno_id_seq OWNER TO postgres;

--
-- TOC entry 5040 (class 0 OID 0)
-- Dependencies: 223
-- Name: aluno_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.aluno_id_seq OWNED BY public.aluno.id;


--
-- TOC entry 220 (class 1259 OID 17088)
-- Name: motorista; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.motorista (
    id integer NOT NULL,
    nome character varying(100) NOT NULL,
    email character varying(100) NOT NULL,
    senha character varying(100) NOT NULL
);


ALTER TABLE public.motorista OWNER TO postgres;

--
-- TOC entry 219 (class 1259 OID 17087)
-- Name: motorista_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.motorista_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.motorista_id_seq OWNER TO postgres;

--
-- TOC entry 5041 (class 0 OID 0)
-- Dependencies: 219
-- Name: motorista_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.motorista_id_seq OWNED BY public.motorista.id;


--
-- TOC entry 222 (class 1259 OID 17101)
-- Name: responsavel; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.responsavel (
    id integer NOT NULL,
    nome character varying(100) NOT NULL,
    email character varying(100) NOT NULL,
    senha character varying(100) NOT NULL
);


ALTER TABLE public.responsavel OWNER TO postgres;

--
-- TOC entry 221 (class 1259 OID 17100)
-- Name: responsavel_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.responsavel_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.responsavel_id_seq OWNER TO postgres;

--
-- TOC entry 5042 (class 0 OID 0)
-- Dependencies: 221
-- Name: responsavel_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.responsavel_id_seq OWNED BY public.responsavel.id;


--
-- TOC entry 4868 (class 2604 OID 17117)
-- Name: aluno id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.aluno ALTER COLUMN id SET DEFAULT nextval('public.aluno_id_seq'::regclass);


--
-- TOC entry 4866 (class 2604 OID 17091)
-- Name: motorista id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.motorista ALTER COLUMN id SET DEFAULT nextval('public.motorista_id_seq'::regclass);


--
-- TOC entry 4867 (class 2604 OID 17104)
-- Name: responsavel id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.responsavel ALTER COLUMN id SET DEFAULT nextval('public.responsavel_id_seq'::regclass);


--
-- TOC entry 5034 (class 0 OID 17114)
-- Dependencies: 224
-- Data for Name: aluno; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.aluno (id, nome_aluno, endereco_aluno, destino_colegio, presenca_confirmada, motorista_id, responsavel_id) FROM stdin;
1	Joaozinho	Nordeste de Amaralina	Alipio Franco	t	1	1
2	Alanzinho	Lobato	Alipio Franco	t	1	2
\.


--
-- TOC entry 5030 (class 0 OID 17088)
-- Dependencies: 220
-- Data for Name: motorista; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.motorista (id, nome, email, senha) FROM stdin;
1	Michael Santana	michael@gmail.com	123
\.


--
-- TOC entry 5032 (class 0 OID 17101)
-- Dependencies: 222
-- Data for Name: responsavel; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.responsavel (id, nome, email, senha) FROM stdin;
1	Jose	jose@gmail	123
2	Julival	julival@gmail.com	123
\.


--
-- TOC entry 5043 (class 0 OID 0)
-- Dependencies: 223
-- Name: aluno_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.aluno_id_seq', 2, true);


--
-- TOC entry 5044 (class 0 OID 0)
-- Dependencies: 219
-- Name: motorista_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.motorista_id_seq', 1, true);


--
-- TOC entry 5045 (class 0 OID 0)
-- Dependencies: 221
-- Name: responsavel_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.responsavel_id_seq', 2, true);


--
-- TOC entry 4879 (class 2606 OID 17126)
-- Name: aluno aluno_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.aluno
    ADD CONSTRAINT aluno_pkey PRIMARY KEY (id);


--
-- TOC entry 4871 (class 2606 OID 17099)
-- Name: motorista motorista_email_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.motorista
    ADD CONSTRAINT motorista_email_key UNIQUE (email);


--
-- TOC entry 4873 (class 2606 OID 17097)
-- Name: motorista motorista_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.motorista
    ADD CONSTRAINT motorista_pkey PRIMARY KEY (id);


--
-- TOC entry 4875 (class 2606 OID 17112)
-- Name: responsavel responsavel_email_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.responsavel
    ADD CONSTRAINT responsavel_email_key UNIQUE (email);


--
-- TOC entry 4877 (class 2606 OID 17110)
-- Name: responsavel responsavel_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.responsavel
    ADD CONSTRAINT responsavel_pkey PRIMARY KEY (id);


--
-- TOC entry 4880 (class 2606 OID 17127)
-- Name: aluno aluno_motorista_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.aluno
    ADD CONSTRAINT aluno_motorista_id_fkey FOREIGN KEY (motorista_id) REFERENCES public.motorista(id);


--
-- TOC entry 4881 (class 2606 OID 17132)
-- Name: aluno aluno_responsavel_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.aluno
    ADD CONSTRAINT aluno_responsavel_id_fkey FOREIGN KEY (responsavel_id) REFERENCES public.responsavel(id);


-- Completed on 2025-11-21 21:48:22

--
-- PostgreSQL database dump complete
--

\unrestrict WjhM4ZQ1cKbmOTvCXHbNOO6PkoIXyqoa8ZUt2pEdOqm5rGr6HO1rB2o4MJG0MGk

