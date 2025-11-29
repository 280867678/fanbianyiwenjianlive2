package androidx.core.graphics;

import android.graphics.BlendModeColorFilter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build.VERSION;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class BlendModeColorFilterCompat {
    @Nullable
    public static ColorFilter createBlendModeColorFilterCompat(int i, @NonNull BlendModeCompat blendModeCompat) {
        ColorFilter colorFilter = null;
        if (VERSION.SDK_INT >= 29) {
            blendModeCompat = BlendModeUtils.obtainBlendModeFromCompat(blendModeCompat);
            if (blendModeCompat != null) {
                colorFilter = new BlendModeColorFilter(i, blendModeCompat);
            }
            return colorFilter;
        }
        blendModeCompat = BlendModeUtils.obtainPorterDuffFromCompat(blendModeCompat);
        if (blendModeCompat != null) {
            colorFilter = new PorterDuffColorFilter(i, blendModeCompat);
        }
        return colorFilter;
    }

    private BlendModeColorFilterCompat() {
    }
}
