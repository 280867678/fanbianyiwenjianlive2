package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Field;

/* renamed from: androidx.core.widget.c */
/* loaded from: classes.dex */
public final class CompoundButtonCompat {

    /* renamed from: a */
    private static final String f4306a = "CompoundButtonCompat";

    /* renamed from: b */
    private static Field f4307b;

    /* renamed from: c */
    private static boolean f4308c;

    private CompoundButtonCompat() {
    }

    /* renamed from: a */
    public static void m34488a(@NonNull CompoundButton compoundButton, @Nullable ColorStateList colorStateList) {
        if (Build.VERSION.SDK_INT >= 21) {
            compoundButton.setButtonTintList(colorStateList);
        } else if (compoundButton instanceof TintableCompoundButton) {
            ((TintableCompoundButton) compoundButton).setSupportButtonTintList(colorStateList);
        }
    }

    @Nullable
    /* renamed from: a */
    public static ColorStateList m34489a(@NonNull CompoundButton compoundButton) {
        if (Build.VERSION.SDK_INT >= 21) {
            return compoundButton.getButtonTintList();
        }
        if (compoundButton instanceof TintableCompoundButton) {
            return ((TintableCompoundButton) compoundButton).getSupportButtonTintList();
        }
        return null;
    }

    /* renamed from: a */
    public static void m34487a(@NonNull CompoundButton compoundButton, @Nullable PorterDuff.Mode mode) {
        if (Build.VERSION.SDK_INT >= 21) {
            compoundButton.setButtonTintMode(mode);
        } else if (compoundButton instanceof TintableCompoundButton) {
            ((TintableCompoundButton) compoundButton).setSupportButtonTintMode(mode);
        }
    }

    @Nullable
    /* renamed from: b */
    public static PorterDuff.Mode m34486b(@NonNull CompoundButton compoundButton) {
        if (Build.VERSION.SDK_INT >= 21) {
            return compoundButton.getButtonTintMode();
        }
        if (compoundButton instanceof TintableCompoundButton) {
            return ((TintableCompoundButton) compoundButton).getSupportButtonTintMode();
        }
        return null;
    }

    @Nullable
    /* renamed from: c */
    public static Drawable m34485c(@NonNull CompoundButton compoundButton) {
        if (Build.VERSION.SDK_INT >= 23) {
            return compoundButton.getButtonDrawable();
        }
        if (!f4308c) {
            try {
                f4307b = CompoundButton.class.getDeclaredField("mButtonDrawable");
                f4307b.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.i(f4306a, "Failed to retrieve mButtonDrawable field", e);
            }
            f4308c = true;
        }
        Field field = f4307b;
        if (field != null) {
            try {
                return (Drawable) field.get(compoundButton);
            } catch (IllegalAccessException e2) {
                Log.i(f4306a, "Failed to get button drawable via reflection", e2);
                f4307b = null;
            }
        }
        return null;
    }
}
