package androidx.core.view;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import com.alipay.sdk.util.C1493g;
import java.lang.reflect.Field;

/* renamed from: androidx.core.view.j */
/* loaded from: classes.dex */
public final class LayoutInflaterCompat {

    /* renamed from: a */
    private static final String f4097a = "LayoutInflaterCompatHC";

    /* renamed from: b */
    private static Field f4098b;

    /* renamed from: c */
    private static boolean f4099c;

    /* compiled from: LayoutInflaterCompat.java */
    /* renamed from: androidx.core.view.j$a */
    /* loaded from: classes.dex */
    static class LayoutInflater$Factory2C0507a implements LayoutInflater.Factory2 {

        /* renamed from: a */
        final LayoutInflaterFactory f4100a;

        LayoutInflater$Factory2C0507a(LayoutInflaterFactory kVar) {
            this.f4100a = kVar;
        }

        @Override // android.view.LayoutInflater.Factory
        public View onCreateView(String str, Context context, AttributeSet attributeSet) {
            return this.f4100a.m34688a(null, str, context, attributeSet);
        }

        @Override // android.view.LayoutInflater.Factory2
        public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
            return this.f4100a.m34688a(view, str, context, attributeSet);
        }

        public String toString() {
            return getClass().getName() + "{" + this.f4100a + C1493g.f10008d;
        }
    }

    /* renamed from: b */
    private static void m34689b(LayoutInflater layoutInflater, LayoutInflater.Factory2 factory2) {
        if (!f4099c) {
            try {
                f4098b = LayoutInflater.class.getDeclaredField("mFactory2");
                f4098b.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e(f4097a, "forceSetFactory2 Could not find field 'mFactory2' on class " + LayoutInflater.class.getName() + "; inflation may have unexpected results.", e);
            }
            f4099c = true;
        }
        Field field = f4098b;
        if (field != null) {
            try {
                field.set(layoutInflater, factory2);
            } catch (IllegalAccessException e2) {
                Log.e(f4097a, "forceSetFactory2 could not set the Factory2 on LayoutInflater " + layoutInflater + "; inflation may have unexpected results.", e2);
            }
        }
    }

    private LayoutInflaterCompat() {
    }

    @Deprecated
    /* renamed from: a */
    public static void m34690a(@NonNull LayoutInflater layoutInflater, @NonNull LayoutInflaterFactory kVar) {
        LayoutInflater$Factory2C0507a aVar = null;
        if (Build.VERSION.SDK_INT >= 21) {
            if (kVar != null) {
                aVar = new LayoutInflater$Factory2C0507a(kVar);
            }
            layoutInflater.setFactory2(aVar);
            return;
        }
        if (kVar != null) {
            aVar = new LayoutInflater$Factory2C0507a(kVar);
        }
        layoutInflater.setFactory2(aVar);
        LayoutInflater.Factory factory = layoutInflater.getFactory();
        if (factory instanceof LayoutInflater.Factory2) {
            m34689b(layoutInflater, (LayoutInflater.Factory2) factory);
        } else {
            m34689b(layoutInflater, aVar);
        }
    }

    /* renamed from: a */
    public static void m34691a(@NonNull LayoutInflater layoutInflater, @NonNull LayoutInflater.Factory2 factory2) {
        layoutInflater.setFactory2(factory2);
        if (Build.VERSION.SDK_INT < 21) {
            LayoutInflater.Factory factory = layoutInflater.getFactory();
            if (factory instanceof LayoutInflater.Factory2) {
                m34689b(layoutInflater, (LayoutInflater.Factory2) factory);
            } else {
                m34689b(layoutInflater, factory2);
            }
        }
    }

    @Deprecated
    /* renamed from: a */
    public static LayoutInflaterFactory m34692a(LayoutInflater layoutInflater) {
        LayoutInflater.Factory factory = layoutInflater.getFactory();
        if (factory instanceof LayoutInflater$Factory2C0507a) {
            return ((LayoutInflater$Factory2C0507a) factory).f4100a;
        }
        return null;
    }
}
