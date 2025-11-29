package androidx.core.graphics;

import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: androidx.core.graphics.b */
/* loaded from: classes.dex */
public class BlendModeColorFilterCompat {
    @Nullable
    /* renamed from: a */
    public static ColorFilter m39558a(int i, @NonNull BlendModeCompat blendModeCompat) {
        if (Build.VERSION.SDK_INT >= 29) {
            BlendMode a = BlendModeUtils.m39557a(blendModeCompat);
            if (a != null) {
                return new BlendModeColorFilter(i, a);
            }
            return null;
        }
        PorterDuff.Mode b = BlendModeUtils.m39556b(blendModeCompat);
        if (b != null) {
            return new PorterDuffColorFilter(i, b);
        }
        return null;
    }

    private BlendModeColorFilterCompat() {
    }
}
