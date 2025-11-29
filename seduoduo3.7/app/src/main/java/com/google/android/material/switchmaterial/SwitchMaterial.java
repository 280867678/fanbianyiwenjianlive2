package com.google.android.material.switchmaterial;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.C3162R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.elevation.ElevationOverlayProvider;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

/* loaded from: classes.dex */
public class SwitchMaterial extends SwitchCompat {

    /* renamed from: P */
    public static final int f23625P = C3162R.C3169style.Widget_MaterialComponents_CompoundButton_Switch;

    /* renamed from: Q */
    public static final int[][] f23626Q = {new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};
    @NonNull

    /* renamed from: R */
    public final ElevationOverlayProvider f23627R;
    @Nullable

    /* renamed from: S */
    public ColorStateList f23628S;
    @Nullable

    /* renamed from: T */
    public ColorStateList f23629T;

    /* renamed from: U */
    public boolean f23630U;

    public SwitchMaterial(@NonNull Context context) {
        this(context, null);
    }

    private ColorStateList getMaterialThemeColorsThumbTintList() {
        if (this.f23628S == null) {
            int a = MaterialColors.m21056a(this, C3162R.attr.colorSurface);
            int a2 = MaterialColors.m21056a(this, C3162R.attr.colorControlActivated);
            float dimension = getResources().getDimension(C3162R.dimen.mtrl_switch_thumb_elevation);
            if (this.f23627R.m20865a()) {
                dimension += ViewUtils.m20475d(this);
            }
            int b = this.f23627R.m20860b(a, dimension);
            int[] iArr = new int[f23626Q.length];
            iArr[0] = MaterialColors.m21059a(a, a2, 1.0f);
            iArr[1] = b;
            iArr[2] = MaterialColors.m21059a(a, a2, 0.38f);
            iArr[3] = b;
            this.f23628S = new ColorStateList(f23626Q, iArr);
        }
        return this.f23628S;
    }

    private ColorStateList getMaterialThemeColorsTrackTintList() {
        if (this.f23629T == null) {
            int[] iArr = new int[f23626Q.length];
            int a = MaterialColors.m21056a(this, C3162R.attr.colorSurface);
            int a2 = MaterialColors.m21056a(this, C3162R.attr.colorControlActivated);
            int a3 = MaterialColors.m21056a(this, C3162R.attr.colorOnSurface);
            iArr[0] = MaterialColors.m21059a(a, a2, 0.54f);
            iArr[1] = MaterialColors.m21059a(a, a3, 0.32f);
            iArr[2] = MaterialColors.m21059a(a, a2, 0.12f);
            iArr[3] = MaterialColors.m21059a(a, a3, 0.12f);
            this.f23629T = new ColorStateList(f23626Q, iArr);
        }
        return this.f23629T;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f23630U && getThumbTintList() == null) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
        }
        if (this.f23630U && getTrackTintList() == null) {
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f23630U = z;
        if (z) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
            setTrackTintList(getMaterialThemeColorsTrackTintList());
            return;
        }
        setThumbTintList(null);
        setTrackTintList(null);
    }

    public SwitchMaterial(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C3162R.attr.switchStyle);
    }

    public SwitchMaterial(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m19522b(context, attributeSet, i, f23625P), attributeSet, i);
        Context context2 = getContext();
        this.f23627R = new ElevationOverlayProvider(context2);
        TypedArray c = ThemeEnforcement.m20497c(context2, attributeSet, C3162R.styleable.SwitchMaterial, i, f23625P, new int[0]);
        this.f23630U = c.getBoolean(C3162R.styleable.SwitchMaterial_useMaterialThemeColors, false);
        c.recycle();
    }
}
