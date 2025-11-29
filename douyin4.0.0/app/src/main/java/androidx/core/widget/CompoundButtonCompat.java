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
    private static final String f5711a = "CompoundButtonCompat";

    /* renamed from: b */
    private static Field f5712b;

    /* renamed from: c */
    private static boolean f5713c;

    private CompoundButtonCompat() {
    }

    /* renamed from: a */
    public static void m38192a(@NonNull CompoundButton compoundButton, @Nullable ColorStateList colorStateList) {
        if (Build.VERSION.SDK_INT >= 21) {
            compoundButton.setButtonTintList(colorStateList);
        } else if (compoundButton instanceof TintableCompoundButton) {
            ((TintableCompoundButton) compoundButton).setSupportButtonTintList(colorStateList);
        }
    }

    @Nullable
    /* renamed from: a */
    public static ColorStateList m38193a(@NonNull CompoundButton compoundButton) {
        if (Build.VERSION.SDK_INT >= 21) {
            return compoundButton.getButtonTintList();
        }
        if (compoundButton instanceof TintableCompoundButton) {
            return ((TintableCompoundButton) compoundButton).getSupportButtonTintList();
        }
        return null;
    }

    /* renamed from: a */
    public static void m38191a(@NonNull CompoundButton compoundButton, @Nullable PorterDuff.Mode mode) {
        if (Build.VERSION.SDK_INT >= 21) {
            compoundButton.setButtonTintMode(mode);
        } else if (compoundButton instanceof TintableCompoundButton) {
            ((TintableCompoundButton) compoundButton).setSupportButtonTintMode(mode);
        }
    }

    @Nullable
    /* renamed from: b */
    public static PorterDuff.Mode m38190b(@NonNull CompoundButton compoundButton) {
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
    public static Drawable m38189c(@NonNull CompoundButton compoundButton) {
        if (Build.VERSION.SDK_INT >= 23) {
            return compoundButton.getButtonDrawable();
        }
        if (!f5713c) {
            try {
                f5712b = CompoundButton.class.getDeclaredField("mButtonDrawable");
                f5712b.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.i(f5711a, "Failed to retrieve mButtonDrawable field", e);
            }
            f5713c = true;
        }
        Field field = f5712b;
        if (field != null) {
            try {
                return (Drawable) field.get(compoundButton);
            } catch (IllegalAccessException e2) {
                Log.i(f5711a, "Failed to get button drawable via reflection", e2);
                f5712b = null;
            }
        }
        return null;
    }
}
