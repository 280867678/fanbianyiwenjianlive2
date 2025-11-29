package com.google.android.material.switchmaterial;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.internal.C4859n;
import com.google.android.material.internal.C4865s;
import com.google.android.material.theme.p326a.C5011a;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2533d;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p171p.C2559a;
import p063c.p118i.p119a.p166b.p174s.C2562a;

/* loaded from: classes.dex */
public class SwitchMaterial extends SwitchCompat {

    /* renamed from: R */
    private static final int f19216R = C2540k.f11135A;

    /* renamed from: S */
    private static final int[][] f19217S = {new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};

    /* renamed from: T */
    private final C2562a f19218T;

    /* renamed from: U */
    private ColorStateList f19219U;

    /* renamed from: V */
    private ColorStateList f19220V;

    /* renamed from: W */
    private boolean f19221W;

    public SwitchMaterial(Context context) {
        this(context, null);
    }

    public SwitchMaterial(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2531b.f10882U);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SwitchMaterial(Context context, AttributeSet attributeSet, int i) {
        super(C5011a.m22460c(context, attributeSet, i, r4), attributeSet, i);
        int i2 = f19216R;
        Context context2 = getContext();
        this.f19218T = new C2562a(context2);
        TypedArray m21717h = C4859n.m21717h(context2, attributeSet, C2541l.f11490e7, i, i2, new int[0]);
        this.f19221W = m21717h.getBoolean(C2541l.f11501f7, false);
        m21717h.recycle();
    }

    /* renamed from: getMaterialThemeColorsThumbTintList */
    private ColorStateList m32948xff38add3() {
        if (this.f19219U == null) {
            int m12741d = C2559a.m12741d(this, C2531b.f10907s);
            int m12741d2 = C2559a.m12741d(this, C2531b.f10901m);
            float dimension = getResources().getDimension(C2533d.f10984n0);
            if (this.f19218T.mo9237d()) {
                dimension += C4865s.m21737g(this);
            }
            int mo9236c = this.f19218T.mo9236c(m12741d, dimension);
            int[][] iArr = f19217S;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = C2559a.m12744g(m12741d, m12741d2, 1.0f);
            iArr2[1] = mo9236c;
            iArr2[2] = C2559a.m12744g(m12741d, m12741d2, 0.38f);
            iArr2[3] = mo9236c;
            this.f19219U = new ColorStateList(iArr, iArr2);
        }
        return this.f19219U;
    }

    /* renamed from: getMaterialThemeColorsTrackTintList */
    private ColorStateList m32947x55d4a848() {
        if (this.f19220V == null) {
            int[][] iArr = f19217S;
            int[] iArr2 = new int[iArr.length];
            int m12741d = C2559a.m12741d(this, C2531b.f10907s);
            int m12741d2 = C2559a.m12741d(this, C2531b.f10901m);
            int m12741d3 = C2559a.m12741d(this, C2531b.f10904p);
            iArr2[0] = C2559a.m12744g(m12741d, m12741d2, 0.54f);
            iArr2[1] = C2559a.m12744g(m12741d, m12741d3, 0.32f);
            iArr2[2] = C2559a.m12744g(m12741d, m12741d2, 0.12f);
            iArr2[3] = C2559a.m12744g(m12741d, m12741d3, 0.12f);
            this.f19220V = new ColorStateList(iArr, iArr2);
        }
        return this.f19220V;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f19221W && getThumbTintList() == null) {
            setThumbTintList(m32948xff38add3());
        }
        if (!this.f19221W || getTrackTintList() != null) {
            return;
        }
        setTrackTintList(m32947x55d4a848());
    }

    public void setUseMaterialThemeColors(boolean z) {
        ColorStateList colorStateList;
        this.f19221W = z;
        if (z) {
            setThumbTintList(m32948xff38add3());
            colorStateList = m32947x55d4a848();
        } else {
            colorStateList = null;
            setThumbTintList(null);
        }
        setTrackTintList(colorStateList);
    }
}
