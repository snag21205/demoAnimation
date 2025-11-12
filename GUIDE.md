## Hướng dẫn chạy ứng dụng

### Cấu trúc Project:

**Kotlin Files:**
- `MainActivity.kt` - Activity chính với TabLayout và ViewPager2
- `AnimationPagerAdapter.kt` - Adapter quản lý 3 fragments
- `PropertyAnimationFragment.kt` - Demo Property Animation
- `ViewAnimationFragment.kt` - Demo View Animation
- `DrawableAnimationFragment.kt` - Demo Drawable Animation

**Layout Files:**
- `activity_main.xml` - Layout chính với TabLayout + ViewPager2
- `fragment_property_animation.xml` - Layout cho Property Animation
- `fragment_view_animation.xml` - Layout cho View Animation
- `fragment_drawable_animation.xml` - Layout cho Drawable Animation

**Animation Files (res/anim):**
- `slide_in_right.xml` - Hiệu ứng trượt vào từ phải
- `slide_out_left.xml` - Hiệu ứng trượt ra bên trái
- `rotate.xml` - Hiệu ứng xoay
- `zoom_in.xml` - Hiệu ứng phóng to
- `bounce.xml` - Hiệu ứng nảy

**Drawable Files (res/drawable):**
- `frame_1.xml` đến `frame_7.xml` - Các frame cho animation
- `frame_animation.xml` - Animation-list kết hợp các frames

### Cách chạy:
1. Mở project trong Android Studio
2. Sync Gradle files
3. Chạy ứng dụng trên emulator hoặc thiết bị thật
4. Chuyển đổi giữa các tab để xem demo từng loại animation
5. Nhấn vào các nút để xem các hiệu ứng khác nhau

### Tính năng:
✅ Sử dụng ViewBinding cho code gọn gàng
✅ 3 tabs riêng biệt cho từng loại animation
✅ Property Animation với ObjectAnimator và AnimatorSet
✅ View Animation với XML animation files
✅ Drawable Animation với frame animation
✅ Material Design Components

Enjoy! 🎉

