package butterknife.p053a;

import android.util.TypedValue;
import android.view.View;

/* renamed from: butterknife.a.b */
/* loaded from: classes.dex */
public final class Utils {

    /* renamed from: a */
    private static final boolean f4412a = m21580a();

    /* renamed from: b */
    private static final TypedValue f4413b = new TypedValue();

    /* renamed from: a */
    private static boolean m21580a() {
        try {
            Class.forName("android.support.v4.graphics.drawable.a");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        } catch (VerifyError unused2) {
            return false;
        }
    }

    /* renamed from: a */
    public static View m21578a(View view, int i, String str) {
        View findViewById = view.findViewById(i);
        if (findViewById != null) {
            return findViewById;
        }
        String a = m21579a(view, i);
        throw new IllegalStateException("Required view '" + a + "' with ID " + i + " for " + str + " was not found. If this view is optional add '@Nullable' (fields) or '@Optional' (methods) annotation.");
    }

    /* renamed from: a */
    public static <T> T m21577a(View view, int i, String str, Class<T> cls) {
        return (T) m21576b(m21578a(view, i, str), i, str, cls);
    }

    /* renamed from: b */
    public static <T> T m21576b(View view, int i, String str, Class<T> cls) {
        try {
            return cls.cast(view);
        } catch (ClassCastException e) {
            String a = m21579a(view, i);
            throw new IllegalStateException("View '" + a + "' with ID " + i + " for " + str + " was of the wrong type. See cause for more info.", e);
        }
    }

    /* renamed from: a */
    private static String m21579a(View view, int i) {
        return view.isInEditMode() ? "<unavailable while editing>" : view.getContext().getResources().getResourceEntryName(i);
    }
}
