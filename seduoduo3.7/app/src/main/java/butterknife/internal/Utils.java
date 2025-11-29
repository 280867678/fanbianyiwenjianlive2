package butterknife.internal;

import android.util.TypedValue;
import android.view.View;
import androidx.annotation.IdRes;

/* loaded from: classes.dex */
public final class Utils {

    /* renamed from: a */
    public static final TypedValue f6532a = new TypedValue();

    public Utils() {
        throw new AssertionError("No instances.");
    }

    /* renamed from: a */
    public static View m36108a(View view, @IdRes int i, String str) {
        View findViewById = view.findViewById(i);
        if (findViewById != null) {
            return findViewById;
        }
        String a = m36109a(view, i);
        throw new IllegalStateException("Required view '" + a + "' with ID " + i + " for " + str + " was not found. If this view is optional add '@Nullable' (fields) or '@Optional' (methods) annotation.");
    }

    /* renamed from: b */
    public static <T> T m36106b(View view, @IdRes int i, String str, Class<T> cls) {
        return (T) m36107a(m36108a(view, i, str), i, str, cls);
    }

    /* renamed from: a */
    public static <T> T m36107a(View view, @IdRes int i, String str, Class<T> cls) {
        try {
            return cls.cast(view);
        } catch (ClassCastException e) {
            String a = m36109a(view, i);
            throw new IllegalStateException("View '" + a + "' with ID " + i + " for " + str + " was of the wrong type. See cause for more info.", e);
        }
    }

    /* renamed from: a */
    public static String m36109a(View view, @IdRes int i) {
        return view.isInEditMode() ? "<unavailable while editing>" : view.getContext().getResources().getResourceEntryName(i);
    }
}
