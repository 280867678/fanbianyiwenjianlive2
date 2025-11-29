package androidx.core.view;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import com.alipay.sdk.util.g;
import java.lang.reflect.Field;

/* compiled from: LayoutInflaterCompat.java */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    private static final String f1124a = "LayoutInflaterCompatHC";

    /* renamed from: b  reason: collision with root package name */
    private static Field f1125b;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f1126c;

    /* compiled from: LayoutInflaterCompat.java */
    /* loaded from: classes.dex */
    static class a implements LayoutInflater.Factory2 {
        final l o0;

        a(l lVar) {
            this.o0 = lVar;
        }

        @Override // android.view.LayoutInflater.Factory
        public View onCreateView(String str, Context context, AttributeSet attributeSet) {
            return this.o0.onCreateView(null, str, context, attributeSet);
        }

        @NonNull
        public String toString() {
            return a.class.getName() + "{" + this.o0 + g.f3195d;
        }

        @Override // android.view.LayoutInflater.Factory2
        public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
            return this.o0.onCreateView(view, str, context, attributeSet);
        }
    }

    private k() {
    }

    private static void a(LayoutInflater layoutInflater, LayoutInflater.Factory2 factory2) {
        if (!f1126c) {
            try {
                f1125b = LayoutInflater.class.getDeclaredField("mFactory2");
                f1125b.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e(f1124a, "forceSetFactory2 Could not find field 'mFactory2' on class " + LayoutInflater.class.getName() + "; inflation may have unexpected results.", e);
            }
            f1126c = true;
        }
        Field field = f1125b;
        if (field != null) {
            try {
                field.set(layoutInflater, factory2);
            } catch (IllegalAccessException e2) {
                Log.e(f1124a, "forceSetFactory2 could not set the Factory2 on LayoutInflater " + layoutInflater + "; inflation may have unexpected results.", e2);
            }
        }
    }

    public static void b(@NonNull LayoutInflater layoutInflater, @NonNull LayoutInflater.Factory2 factory2) {
        layoutInflater.setFactory2(factory2);
        if (Build.VERSION.SDK_INT < 21) {
            LayoutInflater.Factory factory = layoutInflater.getFactory();
            if (factory instanceof LayoutInflater.Factory2) {
                a(layoutInflater, (LayoutInflater.Factory2) factory);
            } else {
                a(layoutInflater, factory2);
            }
        }
    }

    @Deprecated
    public static void a(@NonNull LayoutInflater layoutInflater, @NonNull l lVar) {
        a aVar = null;
        if (Build.VERSION.SDK_INT >= 21) {
            if (lVar != null) {
                aVar = new a(lVar);
            }
            layoutInflater.setFactory2(aVar);
            return;
        }
        if (lVar != null) {
            aVar = new a(lVar);
        }
        layoutInflater.setFactory2(aVar);
        LayoutInflater.Factory factory = layoutInflater.getFactory();
        if (factory instanceof LayoutInflater.Factory2) {
            a(layoutInflater, (LayoutInflater.Factory2) factory);
        } else {
            a(layoutInflater, aVar);
        }
    }

    @Deprecated
    public static l a(LayoutInflater layoutInflater) {
        LayoutInflater.Factory factory = layoutInflater.getFactory();
        if (factory instanceof a) {
            return ((a) factory).o0;
        }
        return null;
    }
}
