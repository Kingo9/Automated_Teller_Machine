-- Disposable local development database only. Not production banking software.
CREATE DATABASE IF NOT EXISTS atm_demo;
USE atm_demo;

CREATE TABLE IF NOT EXISTS SignUp (
  formno VARCHAR(30), name VARCHAR(100), father_name VARCHAR(100), dob VARCHAR(50),
  gender VARCHAR(30), marital VARCHAR(30), email VARCHAR(150), address VARCHAR(255),
  city VARCHAR(100), state VARCHAR(100), pincode VARCHAR(20)
);

CREATE TABLE IF NOT EXISTS SignUpTwo (
  formno VARCHAR(30), religion VARCHAR(100), category VARCHAR(100), income VARCHAR(100),
  qualification VARCHAR(100), occupation VARCHAR(100), pan_number VARCHAR(30),
  adhaar_number VARCHAR(30), senior_citizen VARCHAR(20), existing_acc VARCHAR(20)
);

CREATE TABLE IF NOT EXISTS SignUpThree (
  formno VARCHAR(30), acc_type VARCHAR(100), CardNumber VARCHAR(30),
  PinNumber VARCHAR(20), facilities TEXT
);

CREATE TABLE IF NOT EXISTS login (
  formno VARCHAR(30), Card_Num VARCHAR(30), Pin VARCHAR(20)
);

CREATE TABLE IF NOT EXISTS bank (
  pin VARCHAR(20), date1 VARCHAR(64), amount INT, type_of_transac VARCHAR(30)
);
