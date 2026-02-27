--$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$&&&
-- Suppression de toutes les tables existantes
-- Pour l'utilisateur connecté
--$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$
SET SERVEROUTPUT ON

DECLARE

    -- tables
    CURSOR cur_tables IS
        SELECT table_name FROM user_tables;

    -- sequences utilisateur seulement
    CURSOR cur_sequences IS
        SELECT sequence_name
        FROM user_sequences
        WHERE sequence_name NOT LIKE 'ISEQ$$_%';

    sql_stmt VARCHAR2(200);

BEGIN

    -- ====================
    -- suppression tables
    -- ====================
    FOR t IN cur_tables LOOP
        sql_stmt := 'DROP TABLE ' || t.table_name || ' CASCADE CONSTRAINTS';
        EXECUTE IMMEDIATE sql_stmt;

        DBMS_OUTPUT.PUT_LINE('Table supprimée : ' || t.table_name);
    END LOOP;


    -- ====================
    -- suppression sequences
    -- ====================
    FOR s IN cur_sequences LOOP
        sql_stmt := 'DROP SEQUENCE ' || s.sequence_name;
        EXECUTE IMMEDIATE sql_stmt;

        DBMS_OUTPUT.PUT_LINE('Sequence supprimée : ' || s.sequence_name);
    END LOOP;

END;
/

-- =========================
-- Création de la table supplier
-- =========================
CREATE TABLE supplier(
    id NUMBER PRIMARY KEY,
    name VARCHAR2(50) NOT NULL,
    address VARCHAR2(500),
    email VARCHAR2(100)
);


-- SEQUENCE pour générer automatiquement les IDs des fournisseurs
CREATE SEQUENCE supplier_seq
START WITH 120
INCREMENT BY 1
NOCACHE
NOCYCLE;


-- =========================
-- Création de la table article
-- =========================
CREATE TABLE article(
    reference VARCHAR2(15) PRIMARY KEY,
    designation VARCHAR2(50) NOT NULL,
    upet NUMBER(10) CONSTRAINT CK_upet CHECK (upet BETWEEN 1 AND 1000),
    qtystock NUMBER(10),
    idsupplier NUMBER,
    CONSTRAINT fk_idsupplier FOREIGN KEY(idsupplier) REFERENCES supplier(id)
);

-- =========================
-- Insertion des fournisseurs (ID généré automatiquement)
-- =========================
INSERT INTO supplier (id, name, address, email) VALUES (supplier_seq.NEXTVAL, 'TechSupply', '12 Rue de Paris, Lyon', 'contact@techsupply.com');
INSERT INTO supplier (id, name, address, email) VALUES (supplier_seq.NEXTVAL, 'Global Parts', '45 Avenue Victor Hugo, Marseille', 'info@globalparts.com');
INSERT INTO supplier (id, name, address, email) VALUES (supplier_seq.NEXTVAL, 'Alpha Distribution', '8 Rue Nationale, Lille', 'contact@alphadistribution.fr');
INSERT INTO supplier (id, name, address, email) VALUES (supplier_seq.NEXTVAL, 'Nova Logistics', '22 Boulevard Saint-Michel, Paris', 'service@novalogistics.fr');
INSERT INTO supplier (id, name, address, email) VALUES (supplier_seq.NEXTVAL, 'Hexa Supplies', '5 Rue de la République, Nantes', 'support@hexasupplies.fr');

INSERT INTO supplier (id, name, address, email) VALUES (supplier_seq.NEXTVAL, 'Delta Equipement', '19 Rue Pasteur, Toulouse', 'contact@deltaequipement.fr');
INSERT INTO supplier (id, name, address, email) VALUES (supplier_seq.NEXTVAL, 'ProTech Materials', '3 Rue Lafayette, Bordeaux', 'info@protechmaterials.com');
INSERT INTO supplier (id, name, address, email) VALUES (supplier_seq.NEXTVAL, 'Sigma Industrial', '17 Rue Voltaire, Grenoble', 'contact@sigmaindustrial.fr');
INSERT INTO supplier (id, name, address, email) VALUES (supplier_seq.NEXTVAL, 'Optima Solutions', '29 Rue des Fleurs, Nice', 'contact@optimasolutions.fr');
INSERT INTO supplier (id, name, address, email) VALUES (supplier_seq.NEXTVAL, 'Prime Components', '11 Rue des Lilas, Strasbourg', 'sales@primecomponents.com');

INSERT INTO supplier (id, name, address, email) VALUES (supplier_seq.NEXTVAL, 'EuroTech Supply', '7 Avenue Jean Jaurès, Montpellier', 'info@eurotechsupply.eu');
INSERT INTO supplier (id, name, address, email) VALUES (supplier_seq.NEXTVAL, 'Atlas Fournitures', '14 Rue Gambetta, Rennes', 'contact@atlasfournitures.fr');
INSERT INTO supplier (id, name, address, email) VALUES (supplier_seq.NEXTVAL, 'BlueWave Industries', '9 Rue Carnot, Dijon', 'contact@bluewaveind.com');
INSERT INTO supplier (id, name, address, email) VALUES (supplier_seq.NEXTVAL, 'Vertex Distribution', '2 Rue des Alpes, Annecy', 'info@vertexdist.com');
INSERT INTO supplier (id, name, address, email) VALUES (supplier_seq.NEXTVAL, 'Fusion Supply', '31 Rue Nationale, Tours', 'contact@fusionsupply.com');

INSERT INTO supplier (id, name, address, email) VALUES (supplier_seq.NEXTVAL, 'Rapid Parts', '6 Rue Victor Basch, Clermont-Ferrand', 'support@rapidparts.fr');
INSERT INTO supplier (id, name, address, email) VALUES (supplier_seq.NEXTVAL, 'Titan Equipements', '18 Rue Alsace Lorraine, Metz', 'contact@titanequipements.fr');
INSERT INTO supplier (id, name, address, email) VALUES (supplier_seq.NEXTVAL, 'Smart Components', '24 Rue Jean Moulin, Reims', 'info@smartcomponents.fr');
INSERT INTO supplier (id, name, address, email) VALUES (supplier_seq.NEXTVAL, 'Omega Supplies', '13 Rue des Arts, Angers', 'contact@omegasupplies.fr');
INSERT INTO supplier (id, name, address, email) VALUES (supplier_seq.NEXTVAL, 'NextGen Materials', '27 Rue Franklin, Le Havre', 'info@nextgenmaterials.com');




INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART001','Clavier mécanique',120,50,120);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART002','Souris optique',35,120,121);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART003','Ecran 24 pouces',250,30,122);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART004','Ecran 27 pouces',320,20,123);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART005','Casque audio USB',85,70,124);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART006','Webcam HD',95,40,125);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART007','Disque SSD 500Go',140,60,126);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART008','Disque SSD 1To',220,35,127);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART009','Disque dur 2To',160,45,128);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART010','Clé USB 64Go',25,200,129);

INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART011','Clé USB 128Go',35,180,130);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART012','Station d’accueil USB-C',110,25,131);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART013','Chargeur USB-C',30,150,132);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART014','Adaptateur HDMI',18,160,133);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART015','Adaptateur VGA',15,120,134);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART016','Hub USB 4 ports',28,110,135);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART017','Hub USB 7 ports',45,95,136);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART018','Routeur Wifi',180,30,137);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART019','Switch réseau 8 ports',90,40,138);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART020','Switch réseau 16 ports',150,25,139);

INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART021','Câble Ethernet 1m',5,500,140);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART022','Câble Ethernet 5m',8,420,120);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART023','Câble Ethernet 10m',12,300,121);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART024','Câble HDMI 1m',10,260,122);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART025','Câble HDMI 3m',15,210,123);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART026','Support écran',70,40,124);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART027','Chaise bureau ergonomique',320,12,125);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART028','Lampe bureau LED',45,60,126);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART029','Tablette graphique',210,18,127);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART030','Microphone USB',130,25,128);

INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART031','Enceinte Bluetooth',95,55,129);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART032','Powerbank 10000mAh',40,90,130);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART033','Powerbank 20000mAh',65,70,131);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART034','Support smartphone',12,150,132);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART035','Ventilateur PC',22,130,133);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART036','Pâte thermique',9,200,134);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART037','Barrette RAM 8Go',75,65,135);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART038','Barrette RAM 16Go',130,45,136);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART039','Carte réseau PCIe',55,35,137);
INSERT INTO article(reference, designation, upet, qtystock, idsupplier) VALUES ('ART040','Carte son externe USB',80,20,138);

COMMIT;