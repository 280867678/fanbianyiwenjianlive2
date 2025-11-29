package p063c.p118i.p119a.p166b.p177v;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;

/* renamed from: c.i.a.b.v.b */
/* loaded from: classes.dex */
public class C2586b {
    /* renamed from: a */
    public static TypedValue m16650a(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    /* renamed from: b */
    public static boolean m16649b(Context context, int i, boolean z) {
        TypedValue m16650a = m16650a(context, i);
        return (m16650a == null || m16650a.type != 18) ? z : m16650a.data != 0;
    }

    /* renamed from: c */
    public static int m16648c(Context context, int i, String str) {
        TypedValue m16650a = m16650a(context, i);
        if (m16650a != null) {
            return m16650a.data;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i)));
    }

    /* renamed from: d */
    public static int m16647d(View view, int i) {
        return m16648c(view.getContext(), i, view.getClass().getCanonicalName());
    }
}
