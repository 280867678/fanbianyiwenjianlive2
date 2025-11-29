package com.google.android.material.radiobutton;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.widget.C0490c;
import com.google.android.material.internal.C4859n;
import com.google.android.material.theme.p326a.C5011a;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p171p.C2559a;
import p063c.p118i.p119a.p166b.p177v.C2569c;

/* loaded from: classes.dex */
public class MaterialRadioButton extends AppCompatRadioButton {

    /* renamed from: d */
    private static final int f19065d = C2540k.f11172z;

    /* renamed from: e */
    private static final int[][] f19066e = {new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};

    /* renamed from: f */
    private ColorStateList f19067f;

    /* renamed from: g */
    private boolean f19068g;

    public MaterialRadioButton(Context context) {
        this(context, null);
    }

    public MaterialRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2531b.f10872K);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MaterialRadioButton(Context context, AttributeSet attributeSet, int i) {
        super(C5011a.m22460c(context, attributeSet, i, r4), attributeSet, i);
        int i2 = f19065d;
        Context context2 = getContext();
        TypedArray m21717h = C4859n.m21717h(context2, attributeSet, C2541l.f11263I4, i, i2, new int[0]);
        int i3 = C2541l.f11273J4;
        if (m21717h.hasValue(i3)) {
            C0490c.m2677c(this, C2569c.m12773a(context2, m21717h, i3));
        }
        this.f19068g = m21717h.getBoolean(C2541l.f11283K4, false);
        m21717h.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f19067f == null) {
            int m12741d = C2559a.m12741d(this, C2531b.f10901m);
            int m12741d2 = C2559a.m12741d(this, C2531b.f10904p);
            int m12741d3 = C2559a.m12741d(this, C2531b.f10907s);
            int[][] iArr = f19066e;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = C2559a.m12744g(m12741d3, m12741d, 1.0f);
            iArr2[1] = C2559a.m12744g(m12741d3, m12741d2, 0.54f);
            iArr2[2] = C2559a.m12744g(m12741d3, m12741d2, 0.38f);
            iArr2[3] = C2559a.m12744g(m12741d3, m12741d2, 0.38f);
            this.f19067f = new ColorStateList(iArr, iArr2);
        }
        return this.f19067f;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.f19068g || C0490c.m2676b(this) != null) {
            return;
        }
        setUseMaterialThemeColors(true);
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f19068g = z;
        C0490c.m2677c(this, z ? getMaterialThemeColorsTintList() : null);
    }
}
