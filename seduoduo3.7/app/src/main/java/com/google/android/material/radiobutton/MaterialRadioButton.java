package com.google.android.material.radiobutton;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.widget.CompoundButtonCompat;
import com.google.android.material.C3162R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

/* loaded from: classes.dex */
public class MaterialRadioButton extends AppCompatRadioButton {

    /* renamed from: d */
    public static final int f23289d = C3162R.C3169style.Widget_MaterialComponents_CompoundButton_RadioButton;

    /* renamed from: e */
    public static final int[][] f23290e = {new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};
    @Nullable

    /* renamed from: f */
    public ColorStateList f23291f;

    /* renamed from: g */
    public boolean f23292g;

    public MaterialRadioButton(@NonNull Context context) {
        this(context, null);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f23291f == null) {
            int a = MaterialColors.m21056a(this, C3162R.attr.colorControlActivated);
            int a2 = MaterialColors.m21056a(this, C3162R.attr.colorOnSurface);
            int a3 = MaterialColors.m21056a(this, C3162R.attr.colorSurface);
            int[] iArr = new int[f23290e.length];
            iArr[0] = MaterialColors.m21059a(a3, a, 1.0f);
            iArr[1] = MaterialColors.m21059a(a3, a2, 0.54f);
            iArr[2] = MaterialColors.m21059a(a3, a2, 0.38f);
            iArr[3] = MaterialColors.m21059a(a3, a2, 0.38f);
            this.f23291f = new ColorStateList(f23290e, iArr);
        }
        return this.f23291f;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f23292g && CompoundButtonCompat.m39262b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f23292g = z;
        if (z) {
            CompoundButtonCompat.m39264a(this, getMaterialThemeColorsTintList());
        } else {
            CompoundButtonCompat.m39264a(this, (ColorStateList) null);
        }
    }

    public MaterialRadioButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C3162R.attr.radioButtonStyle);
    }

    public MaterialRadioButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m19522b(context, attributeSet, i, f23289d), attributeSet, i);
        Context context2 = getContext();
        TypedArray c = ThemeEnforcement.m20497c(context2, attributeSet, C3162R.styleable.MaterialRadioButton, i, f23289d, new int[0]);
        if (c.hasValue(C3162R.styleable.MaterialRadioButton_buttonTint)) {
            CompoundButtonCompat.m39264a(this, MaterialResources.m20256a(context2, c, C3162R.styleable.MaterialRadioButton_buttonTint));
        }
        this.f23292g = c.getBoolean(C3162R.styleable.MaterialRadioButton_useMaterialThemeColors, false);
        c.recycle();
    }
}
