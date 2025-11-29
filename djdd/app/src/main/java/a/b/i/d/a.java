package a.b.i.d;

import a.b.a.o0;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: CanvasCompat.java */
@o0({o0.a.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class a {
    private a() {
    }

    public static int a(Canvas canvas, RectF rectF, int i2) {
        if (Build.VERSION.SDK_INT > 21) {
            return canvas.saveLayerAlpha(rectF, i2);
        }
        return canvas.saveLayerAlpha(rectF, i2, 31);
    }

    public static int a(Canvas canvas, float f2, float f3, float f4, float f5, int i2) {
        if (Build.VERSION.SDK_INT > 21) {
            return canvas.saveLayerAlpha(f2, f3, f4, f5, i2);
        }
        return canvas.saveLayerAlpha(f2, f3, f4, f5, i2, 31);
    }
}
