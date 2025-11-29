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

/* compiled from: CompoundButtonCompat.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f1222a = "CompoundButtonCompat";

    /* renamed from: b  reason: collision with root package name */
    private static Field f1223b;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f1224c;

    private c() {
    }

    public static void a(@NonNull CompoundButton compoundButton, @Nullable ColorStateList colorStateList) {
        if (Build.VERSION.SDK_INT >= 21) {
            compoundButton.setButtonTintList(colorStateList);
        } else if (compoundButton instanceof l) {
            ((l) compoundButton).setSupportButtonTintList(colorStateList);
        }
    }

    @Nullable
    public static ColorStateList b(@NonNull CompoundButton compoundButton) {
        if (Build.VERSION.SDK_INT >= 21) {
            return compoundButton.getButtonTintList();
        }
        if (compoundButton instanceof l) {
            return ((l) compoundButton).getSupportButtonTintList();
        }
        return null;
    }

    @Nullable
    public static PorterDuff.Mode c(@NonNull CompoundButton compoundButton) {
        if (Build.VERSION.SDK_INT >= 21) {
            return compoundButton.getButtonTintMode();
        }
        if (compoundButton instanceof l) {
            return ((l) compoundButton).getSupportButtonTintMode();
        }
        return null;
    }

    public static void a(@NonNull CompoundButton compoundButton, @Nullable PorterDuff.Mode mode) {
        if (Build.VERSION.SDK_INT >= 21) {
            compoundButton.setButtonTintMode(mode);
        } else if (compoundButton instanceof l) {
            ((l) compoundButton).setSupportButtonTintMode(mode);
        }
    }

    @Nullable
    public static Drawable a(@NonNull CompoundButton compoundButton) {
        if (Build.VERSION.SDK_INT >= 23) {
            return compoundButton.getButtonDrawable();
        }
        if (!f1224c) {
            try {
                f1223b = CompoundButton.class.getDeclaredField("mButtonDrawable");
                f1223b.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.i(f1222a, "Failed to retrieve mButtonDrawable field", e);
            }
            f1224c = true;
        }
        Field field = f1223b;
        if (field != null) {
            try {
                return (Drawable) field.get(compoundButton);
            } catch (IllegalAccessException e2) {
                Log.i(f1222a, "Failed to get button drawable via reflection", e2);
                f1223b = null;
            }
        }
        return null;
    }
}
