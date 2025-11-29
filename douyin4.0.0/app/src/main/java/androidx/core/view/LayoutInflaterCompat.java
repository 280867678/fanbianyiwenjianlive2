package androidx.core.view;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import com.alipay.sdk.util.C1705g;
import java.lang.reflect.Field;

/* renamed from: androidx.core.view.k */
/* loaded from: classes.dex */
public final class LayoutInflaterCompat {

    /* renamed from: a */
    private static final String f5525a = "LayoutInflaterCompatHC";

    /* renamed from: b */
    private static Field f5526b;

    /* renamed from: c */
    private static boolean f5527c;

    /* compiled from: LayoutInflaterCompat.java */
    /* renamed from: androidx.core.view.k$a */
    /* loaded from: classes.dex */
    static class LayoutInflater$Factory2C0641a implements LayoutInflater.Factory2 {

        /* renamed from: a */
        final LayoutInflaterFactory f5528a;

        LayoutInflater$Factory2C0641a(LayoutInflaterFactory lVar) {
            this.f5528a = lVar;
        }

        @Override // android.view.LayoutInflater.Factory
        public View onCreateView(String str, Context context, AttributeSet attributeSet) {
            return this.f5528a.m38392a(null, str, context, attributeSet);
        }

        @Override // android.view.LayoutInflater.Factory2
        public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
            return this.f5528a.m38392a(view, str, context, attributeSet);
        }

        @NonNull
        public String toString() {
            return getClass().getName() + "{" + this.f5528a + C1705g.f11538d;
        }
    }

    /* renamed from: b */
    private static void m38393b(LayoutInflater layoutInflater, LayoutInflater.Factory2 factory2) {
        if (!f5527c) {
            try {
                f5526b = LayoutInflater.class.getDeclaredField("mFactory2");
                f5526b.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e(f5525a, "forceSetFactory2 Could not find field 'mFactory2' on class " + LayoutInflater.class.getName() + "; inflation may have unexpected results.", e);
            }
            f5527c = true;
        }
        Field field = f5526b;
        if (field != null) {
            try {
                field.set(layoutInflater, factory2);
            } catch (IllegalAccessException e2) {
                Log.e(f5525a, "forceSetFactory2 could not set the Factory2 on LayoutInflater " + layoutInflater + "; inflation may have unexpected results.", e2);
            }
        }
    }

    private LayoutInflaterCompat() {
    }

    @Deprecated
    /* renamed from: a */
    public static void m38394a(@NonNull LayoutInflater layoutInflater, @NonNull LayoutInflaterFactory lVar) {
        LayoutInflater$Factory2C0641a aVar = null;
        if (Build.VERSION.SDK_INT >= 21) {
            if (lVar != null) {
                aVar = new LayoutInflater$Factory2C0641a(lVar);
            }
            layoutInflater.setFactory2(aVar);
            return;
        }
        if (lVar != null) {
            aVar = new LayoutInflater$Factory2C0641a(lVar);
        }
        layoutInflater.setFactory2(aVar);
        LayoutInflater.Factory factory = layoutInflater.getFactory();
        if (factory instanceof LayoutInflater.Factory2) {
            m38393b(layoutInflater, (LayoutInflater.Factory2) factory);
        } else {
            m38393b(layoutInflater, aVar);
        }
    }

    /* renamed from: a */
    public static void m38395a(@NonNull LayoutInflater layoutInflater, @NonNull LayoutInflater.Factory2 factory2) {
        layoutInflater.setFactory2(factory2);
        if (Build.VERSION.SDK_INT < 21) {
            LayoutInflater.Factory factory = layoutInflater.getFactory();
            if (factory instanceof LayoutInflater.Factory2) {
                m38393b(layoutInflater, (LayoutInflater.Factory2) factory);
            } else {
                m38393b(layoutInflater, factory2);
            }
        }
    }

    @Deprecated
    /* renamed from: a */
    public static LayoutInflaterFactory m38396a(LayoutInflater layoutInflater) {
        LayoutInflater.Factory factory = layoutInflater.getFactory();
        if (factory instanceof LayoutInflater$Factory2C0641a) {
            return ((LayoutInflater$Factory2C0641a) factory).f5528a;
        }
        return null;
    }
}
