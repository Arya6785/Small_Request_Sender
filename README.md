برنامه ی requester از طریق endpoint های زیر اطلاعات دانشجو را در h2 ثبت میکند و میگیرد
POST http://localhost:8080/students
Content-Type: application/json

{
  "name": "",
  "lastName": "",
  "nationalId": ""
}

GET http://localhost:8080/students

برنامه ی processor از طریق RabbitMQ که باید روی سیستم باز باشد (پورت 5672) کد ملی را از requester میگیرد و بررسی میکند و سپس از همان
روش با یک صف دیگه نتایج را به requester بر میگرداند
هنگام اجرا اول requester ران شود بعد processor 
از طریق لینک http://localhost:8080/h2-console میتوانید مستقیما اطلاعات را مشاهده کنید
سید آریا حسینی
