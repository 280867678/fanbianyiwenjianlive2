package butterknife.internal;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.UiThread;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import java.lang.reflect.Array;
import java.util.List;

/* renamed from: butterknife.internal.d */
/* loaded from: classes.dex */
public final class Utils {

    /* renamed from: a */
    private static final TypedValue f10084a = new TypedValue();

    @UiThread
    /* renamed from: a */
    public static Drawable m34306a(Context context, @DrawableRes int i, @AttrRes int i2) {
        if (context.getTheme().resolveAttribute(i2, f10084a, true)) {
            Drawable g = DrawableCompat.m39476g(ContextCompat.m39737a(context, i).mutate());
            DrawableCompat.m39489a(g, ContextCompat.m39724c(context, f10084a.resourceId));
            return g;
        }
        throw new Resources.NotFoundException("Required tint color attribute with name " + context.getResources().getResourceEntryName(i2) + " and attribute ID " + i2 + " was not found.");
    }

    @UiThread
    /* renamed from: a */
    public static float m34307a(Context context, @DimenRes int i) {
        TypedValue typedValue = f10084a;
        context.getResources().getValue(i, typedValue, true);
        if (typedValue.type == 4) {
            return typedValue.getFloat();
        }
        throw new Resources.NotFoundException("Resource ID #0x" + Integer.toHexString(i) + " type #0x" + Integer.toHexString(typedValue.type) + " is not valid");
    }

    @SafeVarargs
    /* renamed from: a */
    public static <T> T[] m34301a(T... tArr) {
        int length = tArr.length;
        int i = 0;
        for (T t : tArr) {
            if (t != null) {
                i++;
                tArr[i] = t;
            }
        }
        if (i == length) {
            return tArr;
        }
        T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i));
        System.arraycopy(tArr, 0, tArr2, 0, i);
        return tArr2;
    }

    @SafeVarargs
    /* renamed from: b */
    public static <T> List<T> m34299b(T... tArr) {
        return new ImmutableList(m34301a(tArr));
    }

    /* renamed from: a */
    public static <T> T m34303a(View view, @IdRes int i, String str, Class<T> cls) {
        return (T) m34298c(view.findViewById(i), i, str, cls);
    }

    /* renamed from: a */
    public static View m34304a(View view, @IdRes int i, String str) {
        View findViewById = view.findViewById(i);
        if (findViewById != null) {
            return findViewById;
        }
        String a = m34305a(view, i);
        throw new IllegalStateException("Required view '" + a + "' with ID " + i + " for " + str + " was not found. If this view is optional add '@Nullable' (fields) or '@Optional' (methods) annotation.");
    }

    /* renamed from: b */
    public static <T> T m34300b(View view, @IdRes int i, String str, Class<T> cls) {
        return (T) m34298c(m34304a(view, i, str), i, str, cls);
    }

    /* renamed from: c */
    public static <T> T m34298c(View view, @IdRes int i, String str, Class<T> cls) {
        try {
            return cls.cast(view);
        } catch (ClassCastException e) {
            String a = m34305a(view, i);
            throw new IllegalStateException("View '" + a + "' with ID " + i + " for " + str + " was of the wrong type. See cause for more info.", e);
        }
    }

    /* renamed from: a */
    public static <T> T m34302a(Object obj, String str, int i, String str2, int i2, Class<T> cls) {
        try {
            return cls.cast(obj);
        } catch (ClassCastException e) {
            throw new IllegalStateException("Parameter #" + (i + 1) + " of method '" + str + "' was of the wrong type for parameter #" + (i2 + 1) + " of method '" + str2 + "'. See cause for more info.", e);
        }
    }

    /* renamed from: a */
    private static String m34305a(View view, @IdRes int i) {
        return view.isInEditMode() ? "<unavailable while editing>" : view.getContext().getResources().getResourceEntryName(i);
    }

    private Utils() {
        throw new AssertionError("No instances.");
    }
}
