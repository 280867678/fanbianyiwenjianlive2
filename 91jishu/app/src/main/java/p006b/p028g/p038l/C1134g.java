package p006b.p028g.p038l;

import android.os.Build;
import android.util.Log;
import android.view.LayoutInflater;
import java.lang.reflect.Field;

/* renamed from: b.g.l.g */
/* loaded from: classes.dex */
public final class C1134g {

    /* renamed from: a */
    private static Field f5769a;

    /* renamed from: b */
    private static boolean f5770b;

    /* renamed from: a */
    private static void m21654a(LayoutInflater layoutInflater, LayoutInflater.Factory2 factory2) {
        if (!f5770b) {
            try {
                Field declaredField = LayoutInflater.class.getDeclaredField("mFactory2");
                f5769a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e("LayoutInflaterCompatHC", "forceSetFactory2 Could not find field 'mFactory2' on class " + LayoutInflater.class.getName() + "; inflation may have unexpected results.", e);
            }
            f5770b = true;
        }
        Field field = f5769a;
        if (field != null) {
            try {
                field.set(layoutInflater, factory2);
            } catch (IllegalAccessException e2) {
                Log.e("LayoutInflaterCompatHC", "forceSetFactory2 could not set the Factory2 on LayoutInflater " + layoutInflater + "; inflation may have unexpected results.", e2);
            }
        }
    }

    /* renamed from: b */
    public static void m21653b(LayoutInflater layoutInflater, LayoutInflater.Factory2 factory2) {
        layoutInflater.setFactory2(factory2);
        if (Build.VERSION.SDK_INT < 21) {
            LayoutInflater.Factory factory = layoutInflater.getFactory();
            if (factory instanceof LayoutInflater.Factory2) {
                m21654a(layoutInflater, (LayoutInflater.Factory2) factory);
            } else {
                m21654a(layoutInflater, factory2);
            }
        }
    }
}
