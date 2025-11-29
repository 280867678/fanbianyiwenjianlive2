package androidx.core.view;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public final class LayoutInflaterCompat {

    /* renamed from: a */
    public static Field f3585a;

    /* renamed from: b */
    public static boolean f3586b;

    /* loaded from: classes.dex */
    static class Factory2Wrapper implements LayoutInflater.Factory2 {

        /* renamed from: a */
        public final LayoutInflaterFactory f3587a;

        @Override // android.view.LayoutInflater.Factory
        public View onCreateView(String str, Context context, AttributeSet attributeSet) {
            return this.f3587a.onCreateView(null, str, context, attributeSet);
        }

        @NonNull
        public String toString() {
            return Factory2Wrapper.class.getName() + "{" + this.f3587a + "}";
        }

        @Override // android.view.LayoutInflater.Factory2
        public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
            return this.f3587a.onCreateView(view, str, context, attributeSet);
        }
    }

    /* renamed from: a */
    public static void m39726a(LayoutInflater layoutInflater, LayoutInflater.Factory2 factory2) {
        if (!f3586b) {
            try {
                f3585a = LayoutInflater.class.getDeclaredField("mFactory2");
                f3585a.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e("LayoutInflaterCompatHC", "forceSetFactory2 Could not find field 'mFactory2' on class " + LayoutInflater.class.getName() + "; inflation may have unexpected results.", e);
            }
            f3586b = true;
        }
        Field field = f3585a;
        if (field != null) {
            try {
                field.set(layoutInflater, factory2);
            } catch (IllegalAccessException e2) {
                Log.e("LayoutInflaterCompatHC", "forceSetFactory2 could not set the Factory2 on LayoutInflater " + layoutInflater + "; inflation may have unexpected results.", e2);
            }
        }
    }

    /* renamed from: b */
    public static void m39725b(@NonNull LayoutInflater layoutInflater, @NonNull LayoutInflater.Factory2 factory2) {
        layoutInflater.setFactory2(factory2);
        if (Build.VERSION.SDK_INT < 21) {
            LayoutInflater.Factory factory = layoutInflater.getFactory();
            if (factory instanceof LayoutInflater.Factory2) {
                m39726a(layoutInflater, (LayoutInflater.Factory2) factory);
            } else {
                m39726a(layoutInflater, factory2);
            }
        }
    }
}
