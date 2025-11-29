package com.google.android.material.textview;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.qq.ssw6.R;
import tencent.p651u7.C5582a;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p745x8.MaterialThemeOverlay;

/* loaded from: classes.dex */
public class MaterialTextView extends AppCompatTextView {
    public MaterialTextView(Context context) {
        this(context, null);
    }

    /* renamed from: f */
    public static int m11661f(Context context, TypedArray typedArray, int... iArr) {
        int i = -1;
        for (int i2 = 0; i2 < iArr.length && i < 0; i2++) {
            i = AnimatorSetCompat.m2364Q(context, typedArray, iArr[i2], -1);
        }
        return i;
    }

    /* renamed from: e */
    public final void m11662e(Resources.Theme theme, int i) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(i, C5582a.f21217G);
        int f = m11661f(getContext(), obtainStyledAttributes, 1, 2);
        obtainStyledAttributes.recycle();
        if (f >= 0) {
            setLineHeight(f);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        if (AnimatorSetCompat.m2327n0(context, R.attr.textAppearanceLineHeightEnabled, true)) {
            m11662e(context.getTheme(), i);
        }
    }

    public MaterialTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842884);
    }

    public MaterialTextView(Context context, AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m1260a(context, attributeSet, i, 0), attributeSet, i);
        Context context2 = getContext();
        boolean z = true;
        if (AnimatorSetCompat.m2327n0(context2, R.attr.textAppearanceLineHeightEnabled, true)) {
            Resources.Theme theme = context2.getTheme();
            int[] iArr = C5582a.f21218H;
            TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, i, 0);
            int f = m11661f(context2, obtainStyledAttributes, 1, 2);
            obtainStyledAttributes.recycle();
            if (!(f == -1 ? false : z)) {
                TypedArray obtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, i, 0);
                int resourceId = obtainStyledAttributes2.getResourceId(0, -1);
                obtainStyledAttributes2.recycle();
                if (resourceId != -1) {
                    m11662e(theme, resourceId);
                }
            }
        }
    }
}
