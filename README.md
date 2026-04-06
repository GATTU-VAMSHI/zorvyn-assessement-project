### **Finance Dashboard Backend**





#### **Features:**

##### 

* User \& Role Management (Admin, Analyst, Viewer)
* Financial Record CRUD
* Dashboard Analytics (income, expense, balance)
* Implementing Role-Based Access Control





#### **Tech Stack:**



* springboot
* MySQL
* Spring Security (JWT)
* JPA/Hibernate





#### **API Endpoints:**







**POST    /auth/register/user/admin   ---->  to register as a ADMIN**

**POST    /auth/register   ---->  to register as a ANALYST \& VIEWER**

**POST    /auth/login   ---->  to Login then a token is generated**

**POST    /api/records/add   ---->  to ADD records (ADMIN and ANALYST can add records)**

**GET     /api/records/get-all   ---->  fetching all financial records (ANALYST \& VIEWER can access this route)**

**DELETE  /api/records/3   ---->  deleting a financial record with record id(ONLY ADMIN can access this route)**

**GET     /api/dashboard/summary   ---->  dashboard summary (income, expense, balance) will be accessed by all user roles(ADMIN,VIEWER AND ANALYST)**

**GET     /user/create   ---->  ADMIN can create a Users(ANALYST \& VIEWER) and he can also create another ADMIN through this route**

**GET     /user/get-all-users   ---->  to fetch all users (ADMIN and ANALYST can access)**

**GET     /user/{id}   ---->  fetching user details by id (ADMIN and ANALYST can access)**

**PUT     /user/{id}   ---->  Only ADMIN can update user details**

**DELETE  /user/{id}   ---->  only ADMIN can delete a User**

**PATCH   /user/{id}/toggle-status   ---->  Only ADMIN can change the active status of Users**









#### **Roles Explanation:**







ADMIN  -------->    Full control



ANALYST  -------->  Control on Creating \& Viewing of Financial Records  AND  also Viewing User Records and Dashboard



VIEWER  -------->    Dashboard only









#### 

#### **Sample Request:**





**Test samples postman Link:**

[Download Collection (Raw)](https://raw.githubusercontent.com/GATTU-VAMSHI/zorvyn-assessement-project/main/DataProcessing.postman_collection.json)











**END**

