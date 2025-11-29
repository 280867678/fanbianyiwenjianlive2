package butterknife.internal;

import android.content.Context;
import android.content.res.Resources.NotFoundException;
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
import java.util.Arrays;
import java.util.List;

public final class Utils {
    private static final TypedValue VALUE = new TypedValue();

    @UiThread
    public static Drawable getTintedDrawable(Context context, @DrawableRes int i, @AttrRes int i2) {
        if (context.getTheme().resolveAttribute(i2, VALUE, true)) {
            i = DrawableCompat.wrap(ContextCompat.getDrawable(context, i).mutate());
            DrawableCompat.setTint(i, ContextCompat.getColor(context, VALUE.resourceId));
            return i;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Required tint color attribute with name ");
        stringBuilder.append(context.getResources().getResourceEntryName(i2));
        stringBuilder.append(" and attribute ID ");
        stringBuilder.append(i2);
        stringBuilder.append(" was not found.");
        throw new NotFoundException(stringBuilder.toString());
    }

    @UiThread
    public static float getFloat(Context context, @DimenRes int i) {
        TypedValue typedValue = VALUE;
        context.getResources().getValue(i, typedValue, true);
        if (typedValue.type == 4) {
            return typedValue.getFloat();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Resource ID #0x");
        stringBuilder.append(Integer.toHexString(i));
        stringBuilder.append(" type #0x");
        stringBuilder.append(Integer.toHexString(typedValue.type));
        stringBuilder.append(" is not valid");
        throw new NotFoundException(stringBuilder.toString());
    }

    @SafeVarargs
    public static <T> T[] arrayFilteringNull(T... tArr) {
        int i = 0;
        for (T t : tArr) {
            if (t != null) {
                int i2 = i + 1;
                tArr[i] = t;
                i = i2;
            }
        }
        return i == r0 ? tArr : Arrays.copyOf(tArr, i);
    }

    @SafeVarargs
    public static <T> List<T> listFilteringNull(T... tArr) {
        return new ImmutableList(arrayFilteringNull(tArr));
    }

    public static <T> T findOptionalViewAsType(View view, @IdRes int i, String str, Class<T> cls) {
        return castView(view.findViewById(i), i, str, cls);
    }

    public static View findRequiredView(View view, @IdRes int i, String str) {
        View findViewById = view.findViewById(i);
        if (findViewById != null) {
            return findViewById;
        }
        view = getResourceEntryName(view, i);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Required view '");
        stringBuilder.append(view);
        stringBuilder.append("' with ID ");
        stringBuilder.append(i);
        stringBuilder.append(" for ");
        stringBuilder.append(str);
        stringBuilder.append(" was not found. If this view is optional add '@Nullable' (fields) or '@Optional' (methods) annotation.");
        throw new IllegalStateException(stringBuilder.toString());
    }

    public static <T> T findRequiredViewAsType(View view, @IdRes int i, String str, Class<T> cls) {
        return castView(findRequiredView(view, i, str), i, str, cls);
    }

    public static <T> T castView(View view, @IdRes int i, String str, Class<T> cls) {
        try {
            view = cls.cast(view);
            return view;
        } catch (Class<T> cls2) {
            view = getResourceEntryName(view, i);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("View '");
            stringBuilder.append(view);
            stringBuilder.append("' with ID ");
            stringBuilder.append(i);
            stringBuilder.append(" for ");
            stringBuilder.append(str);
            stringBuilder.append(" was of the wrong type. See cause for more info.");
            throw new IllegalStateException(stringBuilder.toString(), cls2);
        }
    }

    public static <T> T castParam(Object obj, String str, int i, String str2, int i2, Class<T> cls) {
        try {
            return cls.cast(obj);
        } catch (Object obj2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Parameter #");
            stringBuilder.append(i + 1);
            i = " of method '";
            stringBuilder.append(i);
            stringBuilder.append(str);
            stringBuilder.append("' was of the wrong type for parameter #");
            stringBuilder.append(i2 + 1);
            stringBuilder.append(i);
            stringBuilder.append(str2);
            stringBuilder.append("'. See cause for more info.");
            throw new IllegalStateException(stringBuilder.toString(), obj2);
        }
    }

    private static String getResourceEntryName(View view, @IdRes int i) {
        if (view.isInEditMode()) {
            return "<unavailable while editing>";
        }
        return view.getContext().getResources().getResourceEntryName(i);
    }

    private Utils() {
        throw new AssertionError("No instances.");
    }
}
