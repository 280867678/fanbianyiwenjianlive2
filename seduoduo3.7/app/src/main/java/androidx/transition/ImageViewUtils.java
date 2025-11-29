package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public class ImageViewUtils {

    /* renamed from: a */
    public static boolean f6031a = true;

    /* renamed from: b */
    public static Field f6032b;

    /* renamed from: c */
    public static boolean f6033c;

    /* renamed from: a */
    public static void m36549a(@NonNull ImageView imageView, @Nullable Matrix matrix) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            imageView.animateTransform(matrix);
        } else if (matrix == null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable != null) {
                drawable.setBounds(0, 0, (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight(), (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom());
                imageView.invalidate();
            }
        } else if (i >= 21) {
            m36548b(imageView, matrix);
        } else {
            Drawable drawable2 = imageView.getDrawable();
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
                Matrix matrix2 = null;
                m36550a();
                Field field = f6032b;
                if (field != null) {
                    try {
                        Matrix matrix3 = (Matrix) field.get(imageView);
                        if (matrix3 == null) {
                            try {
                                matrix2 = new Matrix();
                                f6032b.set(imageView, matrix2);
                            } catch (IllegalAccessException unused) {
                            }
                        }
                        matrix2 = matrix3;
                    } catch (IllegalAccessException unused2) {
                    }
                }
                if (matrix2 != null) {
                    matrix2.set(matrix);
                }
                imageView.invalidate();
            }
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    public static void m36548b(@NonNull ImageView imageView, @Nullable Matrix matrix) {
        if (f6031a) {
            try {
                imageView.animateTransform(matrix);
            } catch (NoSuchMethodError unused) {
                f6031a = false;
            }
        }
    }

    /* renamed from: a */
    public static void m36550a() {
        if (!f6033c) {
            try {
                f6032b = ImageView.class.getDeclaredField("mDrawMatrix");
                f6032b.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f6033c = true;
        }
    }
}
