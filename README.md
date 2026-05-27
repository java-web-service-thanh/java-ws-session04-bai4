# Bai 4 - Cap nhat va xoa san pham

## Phan 1 - Phan tich loi

Junior dev viet:

```java
@PostMapping("/products/{productId}")
public Product updateProduct(@PathVariable String productId, @RequestBody Product p) { ... }
```

Co cac loi chinh:

- Dung sai HTTP method. Cap nhat toan bo san pham theo ID phai dung `PUT`, khong phai `POST`. `POST` phu hop de tao tai nguyen moi.
- Endpoint bi lap/sai cap path neu controller da co base path. Chuan RESTful nen la `PUT /api/v1/products/{productId}`.
- Chua the hien xu ly truong hop `productId` khong ton tai. API can tra ve loi phu hop thay vi cap nhat im lang.

## Phan 2 - Thuc thi

Da trien khai:

```http
PUT /api/v1/products/{productId}
DELETE /api/v1/products/{productId}
```

Neu ID khong ton tai, API tra ve HTTP 404 voi message JSON. Sau khi xoa thanh cong, API tra ve message xac nhan thay vi body rong.

Vi du DELETE thanh cong:

```json
{
  "message": "Deleted product with id P001 successfully"
}
```
