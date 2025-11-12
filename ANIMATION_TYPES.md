# Animation Types Overview

## 1. Property Animation (ObjectAnimator & AnimatorSet)

Property Animation là loại animation mạnh nhất trong Android, **thay đổi giá trị thực** của thuộc tính object.

### Đặc điểm:
- ✅ Thay đổi giá trị thật của object
- ✅ Có thể animate bất kỳ thuộc tính nào có getter/setter
- ✅ Hoạt động trên mọi object, không chỉ View
- ✅ Hiệu suất tốt, mượt mà

### Các hiệu ứng đã implement:
- **Rotation**: Xoay object 360 độ
- **Translation**: Di chuyển object theo trục X
- **Scale**: Phóng to/thu nhỏ object
- **Alpha**: Thay đổi độ trong suốt
- **Combined**: Kết hợp nhiều hiệu ứng cùng lúc

### Code example:
```kotlin
ObjectAnimator.ofFloat(view, "rotation", 0f, 360f).apply {
    duration = 1000
    start()
}
```

---

## 2. View Animation (Tween Animation)

View Animation là hệ thống animation cổ điển, chỉ thay đổi **cách hiển thị** chứ không thay đổi vị trí/thuộc tính thực.

### Đặc điểm:
- ⚠️ Chỉ thay đổi visual, không thay đổi vị trí thật
- ⚠️ Chỉ áp dụng cho View
- ✅ Dễ định nghĩa trong XML
- ✅ Phù hợp cho UI transitions đơn giản

### Các hiệu ứng đã implement:
- **Slide In**: Trượt vào từ phải với fade in
- **Slide Out**: Trượt ra bên trái với fade out
- **Rotate**: Xoay 360 độ
- **Zoom In**: Phóng to view
- **Bounce**: Hiệu ứng nảy với bounce interpolator

### XML example:
```xml
<set xmlns:android="http://schemas.android.com/apk/res/android">
    <translate
        android:fromXDelta="100%"
        android:toXDelta="0%"
        android:duration="500" />
    <alpha
        android:fromAlpha="0.0"
        android:toAlpha="1.0"
        android:duration="500" />
</set>
```

---

## 3. Drawable Animation (Frame Animation)

Drawable Animation hiển thị chuỗi hình ảnh liên tiếp, giống như flipbook hay GIF.

### Đặc điểm:
- ✅ Đơn giản, dễ hiểu
- ✅ Tốt cho animation phức tạp không thể làm bằng property
- ⚠️ Tốn bộ nhớ nếu có nhiều frame lớn
- ⚠️ Không linh hoạt như các loại khác

### Implementation:
- 7 frames với các hình oval và rectangle màu sắc khác nhau
- Duration: 150ms/frame
- Loop: Infinite

### XML example:
```xml
<animation-list xmlns:android="http://schemas.android.com/apk/res/android"
    android:oneshot="false">
    <item android:drawable="@drawable/frame_1" android:duration="150" />
    <item android:drawable="@drawable/frame_2" android:duration="150" />
    ...
</animation-list>
```

### Code example:
```kotlin
val frameAnimation = imageView.background as AnimationDrawable
frameAnimation.start()
```

---

## So sánh ba loại Animation:

| Loại | Thay đổi thực | Áp dụng cho | Hiệu suất | Độ linh hoạt |
|------|---------------|-------------|-----------|--------------|
| Property Animation | ✅ Có | Mọi Object | ⭐⭐⭐⭐⭐ | ⭐⭐⭐⭐⭐ |
| View Animation | ❌ Không | Chỉ View | ⭐⭐⭐⭐ | ⭐⭐⭐ |
| Drawable Animation | N/A | Drawable | ⭐⭐⭐ | ⭐⭐ |

---

## Khi nào dùng loại nào?

### Property Animation:
- ✅ Khi cần thay đổi vị trí/thuộc tính thật
- ✅ Animation phức tạp, nhiều bước
- ✅ Animate non-View objects

### View Animation:
- ✅ Transitions đơn giản
- ✅ Splash screens, intro screens
- ✅ Khi không quan tâm vị trí thật

### Drawable Animation:
- ✅ Loading indicators
- ✅ Character animations
- ✅ Khi cần animation phức tạp không thể code được

