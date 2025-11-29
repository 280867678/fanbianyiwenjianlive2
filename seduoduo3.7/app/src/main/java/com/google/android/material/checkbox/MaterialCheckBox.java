package com.google.android.material.checkbox;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.widget.CompoundButtonCompat;
import com.google.android.material.C3162R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

/* loaded from: classes.dex */
public class MaterialCheckBox extends AppCompatCheckBox {

    /* renamed from: d */
    public static final int f22525d = C3162R.C3169style.Widget_MaterialComponents_CompoundButton_CheckBox;

    /* renamed from: e */
    public static final int[][] f22526e = {new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};
    @Nullable

    /* renamed from: f */
    public ColorStateList f22527f;

    /* renamed from: g */
    public boolean f22528g;

    public MaterialCheckBox(Context context) {
        this(context, null);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f22527f == null) {
            int[] iArr = new int[f22526e.length];
            int a = MaterialColors.m21056a(this, C3162R.attr.colorControlActivated);
            int a2 = MaterialColors.m21056a(this, C3162R.attr.colorSurface);
            int a3 = MaterialColors.m21056a(this, C3162R.attr.colorOnSurface);
            iArr[0] = MaterialColors.m21059a(a2, a, 1.0f);
            iArr[1] = MaterialColors.m21059a(a2, a3, 0.54f);
            iArr[2] = MaterialColors.m21059a(a2, a3, 0.38f);
            iArr[3] = MaterialColors.m21059a(a2, a3, 0.38f);
            this.f22527f = new ColorStateList(f22526e, iArr);
        }
        return this.f22527f;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f22528g && CompoundButtonCompat.m39262b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f22528g = z;
        if (z) {
            CompoundButtonCompat.m39264a(this, getMaterialThemeColorsTintList());
        } else {
            CompoundButtonCompat.m39264a(this, (ColorStateList) null);
        }
    }

    public MaterialCheckBox(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C3162R.attr.checkboxStyle);
    }

    public MaterialCheckBox(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m19522b(context, attributeSet, i, f22525d), attributeSet, i);
        Context context2 = getContext();
        TypedArray c = ThemeEnforcement.m20497c(context2, attributeSet, C3162R.styleable.MaterialCheckBox, i, f22525d, new int[0]);
        if (c.hasValue(C3162R.styleable.MaterialCheckBox_buttonTint)) {
            CompoundButtonCompat.m39264a(this, MaterialResources.m20256a(context2, c, C3162R.styleable.MaterialCheckBox_buttonTint));
        }
        this.f22528g = c.getBoolean(C3162R.styleable.MaterialCheckBox_useMaterialThemeColors, false);
        c.recycle();
    }
}
