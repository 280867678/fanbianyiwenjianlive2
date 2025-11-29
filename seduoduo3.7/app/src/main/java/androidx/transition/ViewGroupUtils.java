package androidx.transition;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class ViewGroupUtils {

    /* renamed from: a */
    public static boolean f6152a = true;

    /* renamed from: b */
    public static Method f6153b;

    /* renamed from: c */
    public static boolean f6154c;

    /* renamed from: a */
    public static ViewGroupOverlayImpl m36457a(@NonNull ViewGroup viewGroup) {
        if (Build.VERSION.SDK_INT >= 18) {
            return new ViewGroupOverlayApi18(viewGroup);
        }
        return ViewGroupOverlayApi14.m36460a(viewGroup);
    }

    /* renamed from: b */
    public static void m36454b(@NonNull ViewGroup viewGroup, boolean z) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            viewGroup.suppressLayout(z);
        } else if (i >= 18) {
            m36455a(viewGroup, z);
        } else {
            ViewGroupUtilsApi14.m36452a(viewGroup, z);
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public static void m36455a(@NonNull ViewGroup viewGroup, boolean z) {
        if (f6152a) {
            try {
                viewGroup.suppressLayout(z);
            } catch (NoSuchMethodError unused) {
                f6152a = false;
            }
        }
    }

    /* renamed from: a */
    public static int m36456a(@NonNull ViewGroup viewGroup, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            return viewGroup.getChildDrawingOrder(i);
        }
        if (!f6154c) {
            try {
                f6153b = ViewGroup.class.getDeclaredMethod("getChildDrawingOrder", Integer.TYPE, Integer.TYPE);
                f6153b.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            f6154c = true;
        }
        Method method = f6153b;
        if (method != null) {
            try {
                return ((Integer) method.invoke(viewGroup, Integer.valueOf(viewGroup.getChildCount()), Integer.valueOf(i))).intValue();
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
        return i;
    }
}
