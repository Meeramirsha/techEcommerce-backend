# Tecmi E-commerce Backend

Spring Boot backend (MySQL).

## Quick start

1. Import DB:
   ```bash
   mysql -u root -p tecmiDB < db/schema-and-data.sql
Copy example properties:

bash
Copy code
cp src/main/resources/application.properties.example src/main/resources/application.properties
# edit the DB password
Build & run:

powershell
Copy code
.\mvnw -DskipTests clean package
.\mvnw spring-boot:run
Import Postman collection: postman/tecmi-ecommerce-collection.json

yaml
Copy code

Save all files.

---

## 4) Verify files are in place
In PowerShell run:

```powershell
# list the db and postman files
Get-ChildItem -Path .\db
Get-ChildItem -Path .\postman
You should see schema-and-data.sql and tecmi-ecommerce-collection.json.

5) Initialize Git (or use existing git) and commit
If you have not already initialized:

powershell
Copy code
git init
git checkout -b main
git add .
git commit -m "Add project, DB export and Postman collection, example config and README"
If .gitignore was added after sensitive file(s) were accidentally tracked, remove cached secrets:

powershell
Copy code
git rm --cached src/main/resources/application.properties -r
git commit -m "Remove tracked application.properties from repository"
6) Create repo on GitHub and push
If you created a repo on github.com, push:

powershell
Copy code
git remote add origin https://github.com/YOUR_USERNAME/tecmi-ecommerce-backend.git
git push -u origin main
If you use gh CLI:

powershell
Copy code
gh repo create YOUR_USERNAME/tecmi-ecommerce-backend --public --source=. --remote=origin
git push -u origin main
(Use your GitHub username and token when requested.)

7) Quick tests after pushing
Open your GitHub repo in a browser, verify db/ and postman/ appear, README displays.

On another machine you (or others) can clone and run:

bash
Copy code
git clone https://github.com/YOUR_USERNAME/tecmi-ecommerce-backend.git
cd tecmi-ecommerce-backend
mysql -u root -p tecmiDB < db/schema-and-data.sql
cp src/main/resources/application.properties.example src/main/resources/application.properties
# edit properties then run:
./mvnw spring-boot:run
Troubleshooting quick tips
If mysqldump/Workbench export included CREATE DATABASE, you can import file directly without pre-creating DB. If not, run CREATE DATABASE tecmiDB; first.