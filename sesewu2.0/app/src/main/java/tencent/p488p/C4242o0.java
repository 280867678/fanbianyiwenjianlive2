package tencent.p488p;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p458o0.ViewCompat;

/* compiled from: ViewUtils.java */
/* renamed from: tencent.p.o0 */
/* loaded from: classes.dex */
public class C4242o0 {

    /* renamed from: a */
    public static Method f16778a;

    static {
        try {
            Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
            f16778a = declaredMethod;
            if (!declaredMethod.isAccessible()) {
                f16778a.setAccessible(true);
            }
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method computeFitSystemWindows. Oh well.");
        }
    }

    /* renamed from: a */
    public static void m5131a(View view, Rect rect, Rect rect2) {
        Method method = f16778a;
        if (method != null) {
            try {
                method.invoke(view, rect, rect2);
            } catch (Exception e) {
                Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
            }
        }
    }

    /* renamed from: b */
    public static boolean m5130b(View view) {
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        return view.getLayoutDirection() == 1;
    }
}
