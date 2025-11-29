package android.support.p025v4.view;

import android.os.Build;
import android.util.Log;
import android.view.LayoutInflater;
import java.lang.reflect.Field;

/* renamed from: android.support.v4.view.f */
/* loaded from: classes.dex */
public final class LayoutInflaterCompat {

    /* renamed from: a */
    private static Field f2437a;

    /* renamed from: b */
    private static boolean f2438b;

    /* renamed from: b */
    private static void m23744b(LayoutInflater layoutInflater, LayoutInflater.Factory2 factory2) {
        if (!f2438b) {
            try {
                f2437a = LayoutInflater.class.getDeclaredField("mFactory2");
                f2437a.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e("LayoutInflaterCompatHC", "forceSetFactory2 Could not find field 'mFactory2' on class " + LayoutInflater.class.getName() + "; inflation may have unexpected results.", e);
            }
            f2438b = true;
        }
        Field field = f2437a;
        if (field != null) {
            try {
                field.set(layoutInflater, factory2);
            } catch (IllegalAccessException e2) {
                Log.e("LayoutInflaterCompatHC", "forceSetFactory2 could not set the Factory2 on LayoutInflater " + layoutInflater + "; inflation may have unexpected results.", e2);
            }
        }
    }

    /* renamed from: a */
    public static void m23745a(LayoutInflater layoutInflater, LayoutInflater.Factory2 factory2) {
        layoutInflater.setFactory2(factory2);
        if (Build.VERSION.SDK_INT < 21) {
            LayoutInflater.Factory factory = layoutInflater.getFactory();
            if (factory instanceof LayoutInflater.Factory2) {
                m23744b(layoutInflater, (LayoutInflater.Factory2) factory);
            } else {
                m23744b(layoutInflater, factory2);
            }
        }
    }
}
