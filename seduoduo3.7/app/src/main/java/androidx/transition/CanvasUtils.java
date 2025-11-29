package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.os.Build;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class CanvasUtils {

    /* renamed from: a */
    public static Method f5926a;

    /* renamed from: b */
    public static Method f5927b;

    /* renamed from: c */
    public static boolean f5928c;

    @SuppressLint({"SoonBlockedPrivateApi"})
    /* renamed from: a */
    public static void m36644a(@NonNull Canvas canvas, boolean z) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            if (i >= 29) {
                if (z) {
                    canvas.enableZ();
                } else {
                    canvas.disableZ();
                }
            } else if (i != 28) {
                if (!f5928c) {
                    try {
                        f5926a = Canvas.class.getDeclaredMethod("insertReorderBarrier", new Class[0]);
                        f5926a.setAccessible(true);
                        f5927b = Canvas.class.getDeclaredMethod("insertInorderBarrier", new Class[0]);
                        f5927b.setAccessible(true);
                    } catch (NoSuchMethodException unused) {
                    }
                    f5928c = true;
                }
                if (z) {
                    try {
                        if (f5926a != null) {
                            f5926a.invoke(canvas, new Object[0]);
                        }
                    } catch (IllegalAccessException unused2) {
                        return;
                    } catch (InvocationTargetException e) {
                        throw new RuntimeException(e.getCause());
                    }
                }
                if (!z && f5927b != null) {
                    f5927b.invoke(canvas, new Object[0]);
                }
            } else {
                throw new IllegalStateException("This method doesn't work on Pie!");
            }
        }
    }
}
