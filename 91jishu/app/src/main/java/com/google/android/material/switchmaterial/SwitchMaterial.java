package com.google.android.material.switchmaterial;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.internal.C4883n;
import com.google.android.material.internal.C4889s;
import com.google.android.material.theme.p325a.C5035a;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2551d;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p171p.C2577a;
import p063c.p118i.p119a.p166b.p174s.C2580a;

/* loaded from: classes.dex */
public class SwitchMaterial extends SwitchCompat {

    /* renamed from: R */
    private static final int f19229R = C2558k.f11141A;

    /* renamed from: S */
    private static final int[][] f19230S = {new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};

    /* renamed from: T */
    private final C2580a f19231T;

    /* renamed from: U */
    private ColorStateList f19232U;

    /* renamed from: V */
    private ColorStateList f19233V;

    /* renamed from: W */
    private boolean f19234W;

    public SwitchMaterial(Context context) {
        this(context, null);
    }

    public SwitchMaterial(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2549b.f10888U);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SwitchMaterial(Context context, AttributeSet attributeSet, int i) {
        super(C5035a.m8626c(context, attributeSet, i, r4), attributeSet, i);
        int i2 = f19229R;
        Context context2 = getContext();
        this.f19231T = new C2580a(context2);
        TypedArray m9304h = C4883n.m9304h(context2, attributeSet, C2559l.f11496e7, i, i2, new int[0]);
        this.f19234W = m9304h.getBoolean(C2559l.f11507f7, false);
        m9304h.recycle();
    }

    /* renamed from: getMaterialThemeColorsThumbTintList */
    private ColorStateList m8951xff38add3() {
        if (this.f19232U == null) {
            int m16675d = C2577a.m16675d(this, C2549b.f10913s);
            int m16675d2 = C2577a.m16675d(this, C2549b.f10907m);
            float dimension = getResources().getDimension(C2551d.f10990n0);
            if (this.f19231T.m16665d()) {
                dimension += C4889s.m9288g(this);
            }
            int m16666c = this.f19231T.m16666c(m16675d, dimension);
            int[][] iArr = f19230S;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = C2577a.m16672g(m16675d, m16675d2, 1.0f);
            iArr2[1] = m16666c;
            iArr2[2] = C2577a.m16672g(m16675d, m16675d2, 0.38f);
            iArr2[3] = m16666c;
            this.f19232U = new ColorStateList(iArr, iArr2);
        }
        return this.f19232U;
    }

    /* renamed from: getMaterialThemeColorsTrackTintList */
    private ColorStateList m8950x55d4a848() {
        if (this.f19233V == null) {
            int[][] iArr = f19230S;
            int[] iArr2 = new int[iArr.length];
            int m16675d = C2577a.m16675d(this, C2549b.f10913s);
            int m16675d2 = C2577a.m16675d(this, C2549b.f10907m);
            int m16675d3 = C2577a.m16675d(this, C2549b.f10910p);
            iArr2[0] = C2577a.m16672g(m16675d, m16675d2, 0.54f);
            iArr2[1] = C2577a.m16672g(m16675d, m16675d3, 0.32f);
            iArr2[2] = C2577a.m16672g(m16675d, m16675d2, 0.12f);
            iArr2[3] = C2577a.m16672g(m16675d, m16675d3, 0.12f);
            this.f19233V = new ColorStateList(iArr, iArr2);
        }
        return this.f19233V;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f19234W && getThumbTintList() == null) {
            setThumbTintList(m8951xff38add3());
        }
        if (!this.f19234W || getTrackTintList() != null) {
            return;
        }
        setTrackTintList(m8950x55d4a848());
    }

    public void setUseMaterialThemeColors(boolean z) {
        ColorStateList colorStateList;
        this.f19234W = z;
        if (z) {
            setThumbTintList(m8951xff38add3());
            colorStateList = m8950x55d4a848();
        } else {
            colorStateList = null;
            setThumbTintList(null);
        }
        setTrackTintList(colorStateList);
    }
}
