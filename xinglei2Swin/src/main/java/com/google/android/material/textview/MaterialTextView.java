package com.google.android.material.textview;

import android.content.Context;
import android.content.res.Resources.Theme;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleableRes;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.R;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

public class MaterialTextView extends AppCompatTextView {
    public MaterialTextView(@NonNull Context context) {
        this(context, null);
    }

    public MaterialTextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 16842884);
    }

    public MaterialTextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public MaterialTextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(MaterialThemeOverlay.wrap(context, attributeSet, i, i2), attributeSet, i);
        context = getContext();
        if (canApplyTextAppearanceLineHeight(context)) {
            Theme theme = context.getTheme();
            if (viewAttrsHasLineHeight(context, theme, attributeSet, i, i2) == null) {
                context = findViewAppearanceResourceId(theme, attributeSet, i, i2);
                if (context != -1) {
                    applyLineHeightFromViewAppearance(theme, context);
                }
            }
        }
    }

    public void setTextAppearance(@NonNull Context context, int i) {
        super.setTextAppearance(context, i);
        if (canApplyTextAppearanceLineHeight(context)) {
            applyLineHeightFromViewAppearance(context.getTheme(), i);
        }
    }

    private void applyLineHeightFromViewAppearance(@NonNull Theme theme, int i) {
        theme = theme.obtainStyledAttributes(i, R.styleable.MaterialTextAppearance);
        i = readFirstAvailableDimension(getContext(), theme, R.styleable.MaterialTextAppearance_android_lineHeight, R.styleable.MaterialTextAppearance_lineHeight);
        theme.recycle();
        if (i >= 0) {
            setLineHeight(i);
        }
    }

    private static boolean canApplyTextAppearanceLineHeight(Context context) {
        return MaterialAttributes.resolveBoolean(context, R.attr.textAppearanceLineHeightEnabled, true);
    }

    private static int readFirstAvailableDimension(@NonNull Context context, @NonNull TypedArray typedArray, @StyleableRes @NonNull int... iArr) {
        int i = -1;
        for (int i2 = 0; i2 < iArr.length && i < 0; i2++) {
            i = MaterialResources.getDimensionPixelSize(context, typedArray, iArr[i2], -1);
        }
        return i;
    }

    private static boolean viewAttrsHasLineHeight(@NonNull Context context, @NonNull Theme theme, @Nullable AttributeSet attributeSet, int i, int i2) {
        theme = theme.obtainStyledAttributes(attributeSet, R.styleable.MaterialTextView, i, i2);
        context = readFirstAvailableDimension(context, theme, new int[]{R.styleable.MaterialTextView_android_lineHeight, R.styleable.MaterialTextView_lineHeight});
        theme.recycle();
        if (context != -1) {
            return true;
        }
        return false;
    }

    private static int findViewAppearanceResourceId(@NonNull Theme theme, @Nullable AttributeSet attributeSet, int i, int i2) {
        theme = theme.obtainStyledAttributes(attributeSet, R.styleable.MaterialTextView, i, i2);
        attributeSet = theme.getResourceId(R.styleable.MaterialTextView_android_textAppearance, -1);
        theme.recycle();
        return attributeSet;
    }
}
