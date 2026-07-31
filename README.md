# รายงานผลทดสอบ — Coffee Menu Service
**รายวิชา:** CP353002 Principles of Software Design and Development  
**โปรเจกต์:** My First REST API — Coffee Menu Service
**จัดทำโดย:** ธนกร ทองศรี 673380040-2 Sec 2

## ผลทดสอบ Endpoints

### 1. GET /coffees — ดูเมนูทั้งหมด
```
GET http://localhost:8080/coffees
```
<img src="screenshot/GET ทั้งหมด.png" width="800">

### 2. GET /coffees/{id} — ดูเมนูตาม id
```
GET http://localhost:8080/coffees/1
```
<img src="screenshot/GET ตาม id.png" width="800">

### 3. POST /coffees — เพิ่มเมนูใหม่
```
POST http://localhost:8080/coffees
```
<img src="screenshot/POST เพิ่มเมนู.png" width="800">

**GET หลังจากเพิ่มเมนูใหม่**

<img src="screenshot/GET หลังจากเพิ่มเมนู.png" width="800">

### 4. PUT /coffees/{id} — แก้ไขเมนู
```
PUT http://localhost:8080/coffees/2
Body: { "name": "Latte", "price": 50.0 }
```
<img src="screenshot/PUT แก้ไข.png" width="800">

### 5. DELETE /coffees/{id} — ลบเมนู
```
DELETE http://localhost:8080/coffees/3
```
<img src="screenshot/DELETE.png" width="800">

**GET หลังจากลบเมนู**

<img src="screenshot/GET หลังจาก DELETE.png" width="800">

### กรณีที่หาเมนูไม่เจอ
```
GET http://localhost:8080/coffees/99
```
<img src="screenshot/GET 404.png" width="800">


## Discussion
### ข้อ 1. HTTP method แต่ละตัวต่างกันอย่างไร

HTTP method บอกความตั้งใจของ request ว่าต้องการทำอะไรกับข้อมูลบน server
- **GET** — อ่านข้อมูลโดยไม่เปลี่ยนแปลงสถานะ เช่น `GET /coffees` ดูรายการเมนูทั้งหมด
- **POST** — สร้างข้อมูลใหม่ โดยส่ง JSON body มาด้วย เช่น `POST /coffees` เพิ่มเมนูกาแฟ
- **PUT** — แก้ไขข้อมูลที่มีอยู่แล้ว เช่น `PUT /coffees/2` อัปเดตราคา Latte
- **DELETE** — ลบข้อมูลออก เช่น `DELETE /coffees/3` ลบ Cappuccino ออกจากเมนู

---

### ข้อ 2. ทำไมต้องแยก Controller กับ Service ออกจากกัน

การแยกทำให้แต่ละชั้นมีหน้าที่ชัดเจนตามหลัก Single Responsibility Principle โดย Controller รับหน้าที่จัดการ HTTP เท่านั้น ส่วน Service ดูแล business logic และข้อมูล ถ้าโปรแกรมโตขึ้นและต้องแก้ logic เช่น เปลี่ยนวิธีคำนวณราคา ก็แก้แค่ใน CoffeeService โดยไม่ต้องแตะ Controller เลย นอกจากนี้ยังเขียน unit test สำหรับ Service ได้โดยตรงโดยไม่ต้องสตาร์ท HTTP server และถ้าวันหน้าต้องการเพิ่ม endpoint แบบอื่น เช่น GraphQL ก็ reuse CoffeeService เดิมได้ทันที

---

### ข้อ 3. ข้อมูลใน List หายไปตอนไหน และถ้าไม่อยากให้หายควรทำอย่างไร

ข้อมูลที่เก็บใน `List<Coffee>` อยู่ใน heap memory ของ JVM จะหายไปทันทีที่แอปถูกปิดหรือรีสตาร์ท เพราะ OS จะคืน memory ทั้งหมดกลับไป ถ้าต้องการให้ข้อมูลคงอยู่ข้ามการรีสตาร์ทต้องนำข้อมูลออกไปเก็บไว้นอก memory เช่น ใช้ฐานข้อมูล relational อย่าง MySQL หรือ PostgreSQL ร่วมกับ Spring Data JPA หรือจะใช้ฐานข้อมูล embedded อย่าง H2 ที่ Spring Boot รองรับได้ทันทีโดยไม่ต้องติดตั้งแยก

---

### ข้อ 4. Annotations แต่ละตัวทำหน้าที่อะไร

- **`@RestController`** — รวม `@Controller` และ `@ResponseBody` ไว้ในตัว บอก Spring ว่าคลาสนี้เป็น HTTP handler และทุก method คืนค่าเป็น JSON อัตโนมัติ
- **`@GetMapping`** — ผูก method กับ HTTP GET request บน path ที่ระบุ เช่น `@GetMapping("/coffees")` รับ `GET /coffees`
- **`@PostMapping`** — เหมือน `@GetMapping` แต่สำหรับ HTTP POST ใช้เมื่อต้องการรับข้อมูลใหม่เข้าระบบ
- **`@PathVariable`** — ดึงค่าจาก URL path เช่น `/coffees/{id}` Spring จะแปลง `{id}` ในลิงก์มาใส่ใน parameter ให้อัตโนมัติ
- **`@RequestBody`** — บอกให้ Spring แปลง JSON body ใน request มาเป็น Java object โดยใช้ Jackson เช่น รับ `{"name":"Latte","price":55}` แล้วแปลงเป็น `Coffee` object

