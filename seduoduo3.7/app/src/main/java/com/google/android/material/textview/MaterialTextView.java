package com.google.android.material.textview;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleableRes;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.C3162R;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

/* loaded from: classes.dex */
public class MaterialTextView extends AppCompatTextView {
    public MaterialTextView(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m19531a(@NonNull Resources.Theme theme, int i) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(i, C3162R.styleable.MaterialTextAppearance);
        int a = m19532a(getContext(), obtainStyledAttributes, C3162R.styleable.MaterialTextAppearance_android_lineHeight, C3162R.styleable.MaterialTextAppearance_lineHeight);
        obtainStyledAttributes.recycle();
        if (a >= 0) {
            setLineHeight(a);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextAppearance(@NonNull Context context, int i) {
        super.setTextAppearance(context, i);
        if (m19534a(context)) {
            m19531a(context.getTheme(), i);
        }
    }

    public MaterialTextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 16842884);
    }

    public MaterialTextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public MaterialTextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(MaterialThemeOverlay.m19522b(context, attributeSet, i, i2), attributeSet, i);
        int a;
        Context context2 = getContext();
        if (m19534a(context2)) {
            Resources.Theme theme = context2.getTheme();
            if (!m19533a(context2, theme, attributeSet, i, i2) && (a = m19530a(theme, attributeSet, i, i2)) != -1) {
                m19531a(theme, a);
            }
        }
    }

    /* renamed from: a */
    public static boolean m19534a(Context context) {
        return MaterialAttributes.m20259a(context, C3162R.attr.textAppearanceLineHeightEnabled, true);
    }

    /* renamed from: a */
    public static int m19532a(@NonNull Context context, @NonNull TypedArray typedArray, @NonNull @StyleableRes int... iArr) {
        int i = -1;
        for (int i2 = 0; i2 < iArr.length && i < 0; i2++) {
            i = MaterialResources.m20255a(context, typedArray, iArr[i2], -1);
        }
        return i;
    }

    /* renamed from: a */
    public static boolean m19533a(@NonNull Context context, @NonNull Resources.Theme theme, @Nullable AttributeSet attributeSet, int i, int i2) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, C3162R.styleable.MaterialTextView, i, i2);
        int a = m19532a(context, obtainStyledAttributes, C3162R.styleable.MaterialTextView_android_lineHeight, C3162R.styleable.MaterialTextView_lineHeight);
        obtainStyledAttributes.recycle();
        return a != -1;
    }

    /* renamed from: a */
    public static int m19530a(@NonNull Resources.Theme theme, @Nullable AttributeSet attributeSet, int i, int i2) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, C3162R.styleable.MaterialTextView, i, i2);
        int resourceId = obtainStyledAttributes.getResourceId(C3162R.styleable.MaterialTextView_android_textAppearance, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }
}
