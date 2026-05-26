Phân tích
1. Không lưu thay đổi vào database
Code hiện tại:
product.setStockQuantity(newStock);
// productRepository.save(product);
Vấn đề
Sau khi cập nhật tồn kho, hệ thống không gọi:
productRepository.save(product);
dữ liệu chỉ thay đổi trên object trong memory
database không được cập nhật.
2. Sai loại Exception cho lỗi nghiệp vụ
Code hiện tại:throw new IllegalStateException("Resulting stock would be negative");
Vấn đề
Theo business rule:
Không cho phép tồn kho âm
Đây là lỗi do input không hợp lệ từ người dùng/nghiệp vụ.
dùng:IllegalArgumentException
