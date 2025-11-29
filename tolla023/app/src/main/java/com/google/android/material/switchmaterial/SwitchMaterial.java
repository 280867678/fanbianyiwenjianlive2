package com.google.android.material.switchmaterial;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.internal.C4956n;
import com.google.android.material.internal.C4962s;
import com.google.android.material.theme.p330a.C5108a;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2575d;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p173p.C2601a;
import p063c.p120j.p121a.p168b.p176s.C2604a;

/* loaded from: classes.dex */
public class SwitchMaterial extends SwitchCompat {

    /* renamed from: R */
    private static final int f19402R = C2582k.f11169A;

    /* renamed from: S */
    private static final int[][] f19403S = {new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};

    /* renamed from: T */
    private final C2604a f19404T;

    /* renamed from: U */
    private ColorStateList f19405U;

    /* renamed from: V */
    private ColorStateList f19406V;

    /* renamed from: W */
    private boolean f19407W;

    public SwitchMaterial(Context context) {
        this(context, null);
    }

    public SwitchMaterial(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2573b.f10916U);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SwitchMaterial(Context context, AttributeSet attributeSet, int i) {
        super(C5108a.m9536c(context, attributeSet, i, r4), attributeSet, i);
        int i2 = f19402R;
        Context context2 = getContext();
        this.f19404T = new C2604a(context2);
        TypedArray m10214h = C4956n.m10214h(context2, attributeSet, C2583l.f11524e7, i, i2, new int[0]);
        this.f19407W = m10214h.getBoolean(C2583l.f11535f7, false);
        m10214h.recycle();
    }

    /* renamed from: getMaterialThemeColorsThumbTintList */
    private ColorStateList m9861xff38add3() {
        if (this.f19405U == null) {
            int m17682d = C2601a.m17682d(this, C2573b.f10941s);
            int m17682d2 = C2601a.m17682d(this, C2573b.f10935m);
            float dimension = getResources().getDimension(C2575d.f11018n0);
            if (this.f19404T.m17672d()) {
                dimension += C4962s.m10198g(this);
            }
            int m17673c = this.f19404T.m17673c(m17682d, dimension);
            int[][] iArr = f19403S;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = C2601a.m17679g(m17682d, m17682d2, 1.0f);
            iArr2[1] = m17673c;
            iArr2[2] = C2601a.m17679g(m17682d, m17682d2, 0.38f);
            iArr2[3] = m17673c;
            this.f19405U = new ColorStateList(iArr, iArr2);
        }
        return this.f19405U;
    }

    /* renamed from: getMaterialThemeColorsTrackTintList */
    private ColorStateList m9860x55d4a848() {
        if (this.f19406V == null) {
            int[][] iArr = f19403S;
            int[] iArr2 = new int[iArr.length];
            int m17682d = C2601a.m17682d(this, C2573b.f10941s);
            int m17682d2 = C2601a.m17682d(this, C2573b.f10935m);
            int m17682d3 = C2601a.m17682d(this, C2573b.f10938p);
            iArr2[0] = C2601a.m17679g(m17682d, m17682d2, 0.54f);
            iArr2[1] = C2601a.m17679g(m17682d, m17682d3, 0.32f);
            iArr2[2] = C2601a.m17679g(m17682d, m17682d2, 0.12f);
            iArr2[3] = C2601a.m17679g(m17682d, m17682d3, 0.12f);
            this.f19406V = new ColorStateList(iArr, iArr2);
        }
        return this.f19406V;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f19407W && getThumbTintList() == null) {
            setThumbTintList(m9861xff38add3());
        }
        if (!this.f19407W || getTrackTintList() != null) {
            return;
        }
        setTrackTintList(m9860x55d4a848());
    }

    public void setUseMaterialThemeColors(boolean z) {
        ColorStateList colorStateList;
        this.f19407W = z;
        if (z) {
            setThumbTintList(m9861xff38add3());
            colorStateList = m9860x55d4a848();
        } else {
            colorStateList = null;
            setThumbTintList(null);
        }
        setTrackTintList(colorStateList);
    }
}
