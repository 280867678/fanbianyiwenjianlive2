package com.google.android.material.switchmaterial;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.SwitchCompat;
import com.qq.ssw6.R;
import tencent.p249h8.ElevationOverlayProvider;
import tencent.p342k8.ThemeEnforcement;
import tencent.p651u7.C5582a;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p745x8.MaterialThemeOverlay;

/* loaded from: classes.dex */
public class SwitchMaterial extends SwitchCompat {

    /* renamed from: g0 */
    public static final int[][] f2378g0 = {new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};

    /* renamed from: c0 */
    public final ElevationOverlayProvider f2379c0;

    /* renamed from: d0 */
    public ColorStateList f2380d0;

    /* renamed from: e0 */
    public ColorStateList f2381e0;

    /* renamed from: f0 */
    public boolean f2382f0;

    public SwitchMaterial(Context context) {
        this(context, null);
    }

    private ColorStateList getMaterialThemeColorsThumbTintList() {
        if (this.f2380d0 == null) {
            int L = AnimatorSetCompat.m2369L(this, R.attr.colorSurface);
            int L2 = AnimatorSetCompat.m2369L(this, R.attr.colorControlActivated);
            float dimension = getResources().getDimension(R.dimen.mtrl_switch_thumb_elevation);
            if (this.f2379c0.f10150a) {
                dimension += AnimatorSetCompat.m2360U(this);
            }
            int a = this.f2379c0.m8319a(L, dimension);
            int[][] iArr = f2378g0;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = AnimatorSetCompat.m2343f0(L, L2, 1.0f);
            iArr2[1] = a;
            iArr2[2] = AnimatorSetCompat.m2343f0(L, L2, 0.38f);
            iArr2[3] = a;
            this.f2380d0 = new ColorStateList(iArr, iArr2);
        }
        return this.f2380d0;
    }

    private ColorStateList getMaterialThemeColorsTrackTintList() {
        if (this.f2381e0 == null) {
            int[][] iArr = f2378g0;
            int[] iArr2 = new int[iArr.length];
            int L = AnimatorSetCompat.m2369L(this, R.attr.colorSurface);
            int L2 = AnimatorSetCompat.m2369L(this, R.attr.colorControlActivated);
            int L3 = AnimatorSetCompat.m2369L(this, R.attr.colorOnSurface);
            iArr2[0] = AnimatorSetCompat.m2343f0(L, L2, 0.54f);
            iArr2[1] = AnimatorSetCompat.m2343f0(L, L3, 0.32f);
            iArr2[2] = AnimatorSetCompat.m2343f0(L, L2, 0.12f);
            iArr2[3] = AnimatorSetCompat.m2343f0(L, L3, 0.12f);
            this.f2381e0 = new ColorStateList(iArr, iArr2);
        }
        return this.f2381e0;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f2382f0 && getThumbTintList() == null) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
        }
        if (this.f2382f0 && getTrackTintList() == null) {
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f2382f0 = z;
        if (z) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
            setTrackTintList(getMaterialThemeColorsTrackTintList());
            return;
        }
        setThumbTintList(null);
        setTrackTintList(null);
    }

    public SwitchMaterial(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.switchStyle);
    }

    public SwitchMaterial(Context context, AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m1260a(context, attributeSet, i, 2131755771), attributeSet, i);
        Context context2 = getContext();
        this.f2379c0 = new ElevationOverlayProvider(context2);
        TypedArray d = ThemeEnforcement.m7401d(context2, attributeSet, C5582a.f21231U, i, 2131755771, new int[0]);
        this.f2382f0 = d.getBoolean(0, false);
        d.recycle();
    }
}
