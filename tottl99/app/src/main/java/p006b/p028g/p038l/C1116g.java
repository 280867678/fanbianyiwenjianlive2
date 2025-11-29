package p006b.p028g.p038l;

import android.os.Build;
import android.util.Log;
import android.view.LayoutInflater;
import java.lang.reflect.Field;

/* renamed from: b.g.l.g */
/* loaded from: classes.dex */
public final class C1116g {

    /* renamed from: a */
    private static Field f5763a;

    /* renamed from: b */
    private static boolean f5764b;

    /* renamed from: a */
    private static void m6193a(LayoutInflater layoutInflater, LayoutInflater.Factory2 factory2) {
        if (!f5764b) {
            try {
                Field declaredField = LayoutInflater.class.getDeclaredField("mFactory2");
                f5763a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e("LayoutInflaterCompatHC", "forceSetFactory2 Could not find field 'mFactory2' on class " + LayoutInflater.class.getName() + "; inflation may have unexpected results.", e);
            }
            f5764b = true;
        }
        Field field = f5763a;
        if (field != null) {
            try {
                field.set(layoutInflater, factory2);
            } catch (IllegalAccessException e2) {
                Log.e("LayoutInflaterCompatHC", "forceSetFactory2 could not set the Factory2 on LayoutInflater " + layoutInflater + "; inflation may have unexpected results.", e2);
            }
        }
    }

    /* renamed from: b */
    public static void m6194b(LayoutInflater layoutInflater, LayoutInflater.Factory2 factory2) {
        layoutInflater.setFactory2(factory2);
        if (Build.VERSION.SDK_INT < 21) {
            LayoutInflater.Factory factory = layoutInflater.getFactory();
            if (factory instanceof LayoutInflater.Factory2) {
                m6193a(layoutInflater, (LayoutInflater.Factory2) factory);
            } else {
                m6193a(layoutInflater, factory2);
            }
        }
    }
}
