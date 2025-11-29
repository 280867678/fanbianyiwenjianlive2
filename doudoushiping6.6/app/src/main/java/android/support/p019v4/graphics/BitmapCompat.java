package android.support.p019v4.graphics;

import android.graphics.Bitmap;
import android.os.Build;
import android.support.annotation.AbstractC0208af;

/* renamed from: android.support.v4.graphics.BitmapCompat */
/* loaded from: classes3.dex */
public final class BitmapCompat {
    public static boolean hasMipMap(@AbstractC0208af Bitmap bitmap) {
        if (Build.VERSION.SDK_INT >= 18) {
            return bitmap.hasMipMap();
        }
        return false;
    }

    public static void setHasMipMap(@AbstractC0208af Bitmap bitmap, boolean z) {
        if (Build.VERSION.SDK_INT >= 18) {
            bitmap.setHasMipMap(z);
        }
    }

    public static int getAllocationByteCount(@AbstractC0208af Bitmap bitmap) {
        if (Build.VERSION.SDK_INT >= 19) {
            return bitmap.getAllocationByteCount();
        }
        return bitmap.getByteCount();
    }

    private BitmapCompat() {
    }
}
