package p063c.p120j.p121a.p168b.p179v;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;

/* renamed from: c.j.a.b.v.b */
/* loaded from: classes.dex */
public class C2610b {
    /* renamed from: a */
    public static TypedValue m17657a(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    /* renamed from: b */
    public static boolean m17656b(Context context, int i, boolean z) {
        TypedValue m17657a = m17657a(context, i);
        return (m17657a == null || m17657a.type != 18) ? z : m17657a.data != 0;
    }

    /* renamed from: c */
    public static int m17655c(Context context, int i, String str) {
        TypedValue m17657a = m17657a(context, i);
        if (m17657a != null) {
            return m17657a.data;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i)));
    }

    /* renamed from: d */
    public static int m17654d(View view, int i) {
        return m17655c(view.getContext(), i, view.getClass().getCanonicalName());
    }
}
