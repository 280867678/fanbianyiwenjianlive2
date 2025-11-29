package com.google.android.material.radiobutton;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import com.qq.ssw6.R;
import tencent.p342k8.ThemeEnforcement;
import tencent.p651u7.C5582a;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p745x8.MaterialThemeOverlay;

/* loaded from: classes.dex */
public class MaterialRadioButton extends AppCompatRadioButton {

    /* renamed from: f */
    public static final int[][] f2358f = {new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};

    /* renamed from: d */
    public ColorStateList f2359d;

    /* renamed from: e */
    public boolean f2360e;

    public MaterialRadioButton(Context context) {
        this(context, null);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f2359d == null) {
            int L = AnimatorSetCompat.m2369L(this, R.attr.colorControlActivated);
            int L2 = AnimatorSetCompat.m2369L(this, R.attr.colorOnSurface);
            int L3 = AnimatorSetCompat.m2369L(this, R.attr.colorSurface);
            int[][] iArr = f2358f;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = AnimatorSetCompat.m2343f0(L3, L, 1.0f);
            iArr2[1] = AnimatorSetCompat.m2343f0(L3, L2, 0.54f);
            iArr2[2] = AnimatorSetCompat.m2343f0(L3, L2, 0.38f);
            iArr2[3] = AnimatorSetCompat.m2343f0(L3, L2, 0.38f);
            this.f2359d = new ColorStateList(iArr, iArr2);
        }
        return this.f2359d;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f2360e && getButtonTintList() == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f2360e = z;
        if (z) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }

    public MaterialRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.radioButtonStyle);
    }

    public MaterialRadioButton(Context context, AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m1260a(context, attributeSet, i, 2131755770), attributeSet, i);
        Context context2 = getContext();
        TypedArray d = ThemeEnforcement.m7401d(context2, attributeSet, C5582a.f21215E, i, 2131755770, new int[0]);
        if (d.hasValue(0)) {
            setButtonTintList(AnimatorSetCompat.m2368M(context2, d, 0));
        }
        this.f2360e = d.getBoolean(1, false);
        d.recycle();
    }
}
