package com.google.android.material.radiobutton;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.widget.C0501c;
import com.google.android.material.internal.C4883n;
import com.google.android.material.theme.p325a.C5035a;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p171p.C2577a;
import p063c.p118i.p119a.p166b.p177v.C2587c;

/* loaded from: classes.dex */
public class MaterialRadioButton extends AppCompatRadioButton {

    /* renamed from: d */
    private static final int f19078d = C2558k.f11178z;

    /* renamed from: e */
    private static final int[][] f19079e = {new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};

    /* renamed from: f */
    private ColorStateList f19080f;

    /* renamed from: g */
    private boolean f19081g;

    public MaterialRadioButton(Context context) {
        this(context, null);
    }

    public MaterialRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2549b.f10878K);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MaterialRadioButton(Context context, AttributeSet attributeSet, int i) {
        super(C5035a.m8626c(context, attributeSet, i, r4), attributeSet, i);
        int i2 = f19078d;
        Context context2 = getContext();
        TypedArray m9304h = C4883n.m9304h(context2, attributeSet, C2559l.f11269I4, i, i2, new int[0]);
        int i3 = C2559l.f11279J4;
        if (m9304h.hasValue(i3)) {
            C0501c.m24453c(this, C2587c.m16646a(context2, m9304h, i3));
        }
        this.f19081g = m9304h.getBoolean(C2559l.f11289K4, false);
        m9304h.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f19080f == null) {
            int m16675d = C2577a.m16675d(this, C2549b.f10907m);
            int m16675d2 = C2577a.m16675d(this, C2549b.f10910p);
            int m16675d3 = C2577a.m16675d(this, C2549b.f10913s);
            int[][] iArr = f19079e;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = C2577a.m16672g(m16675d3, m16675d, 1.0f);
            iArr2[1] = C2577a.m16672g(m16675d3, m16675d2, 0.54f);
            iArr2[2] = C2577a.m16672g(m16675d3, m16675d2, 0.38f);
            iArr2[3] = C2577a.m16672g(m16675d3, m16675d2, 0.38f);
            this.f19080f = new ColorStateList(iArr, iArr2);
        }
        return this.f19080f;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.f19081g || C0501c.m24454b(this) != null) {
            return;
        }
        setUseMaterialThemeColors(true);
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f19081g = z;
        C0501c.m24453c(this, z ? getMaterialThemeColorsTintList() : null);
    }
}
