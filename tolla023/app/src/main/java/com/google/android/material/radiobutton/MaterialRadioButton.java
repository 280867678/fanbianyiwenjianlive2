package com.google.android.material.radiobutton;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.widget.C0501c;
import com.google.android.material.internal.C4956n;
import com.google.android.material.theme.p330a.C5108a;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p173p.C2601a;
import p063c.p120j.p121a.p168b.p179v.C2611c;

/* loaded from: classes.dex */
public class MaterialRadioButton extends AppCompatRadioButton {

    /* renamed from: d */
    private static final int f19251d = C2582k.f11206z;

    /* renamed from: e */
    private static final int[][] f19252e = {new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};

    /* renamed from: f */
    private ColorStateList f19253f;

    /* renamed from: g */
    private boolean f19254g;

    public MaterialRadioButton(Context context) {
        this(context, null);
    }

    public MaterialRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2573b.f10906K);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MaterialRadioButton(Context context, AttributeSet attributeSet, int i) {
        super(C5108a.m9536c(context, attributeSet, i, r4), attributeSet, i);
        int i2 = f19251d;
        Context context2 = getContext();
        TypedArray m10214h = C4956n.m10214h(context2, attributeSet, C2583l.f11297I4, i, i2, new int[0]);
        int i3 = C2583l.f11307J4;
        if (m10214h.hasValue(i3)) {
            C0501c.m25488c(this, C2611c.m17653a(context2, m10214h, i3));
        }
        this.f19254g = m10214h.getBoolean(C2583l.f11317K4, false);
        m10214h.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f19253f == null) {
            int m17682d = C2601a.m17682d(this, C2573b.f10935m);
            int m17682d2 = C2601a.m17682d(this, C2573b.f10938p);
            int m17682d3 = C2601a.m17682d(this, C2573b.f10941s);
            int[][] iArr = f19252e;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = C2601a.m17679g(m17682d3, m17682d, 1.0f);
            iArr2[1] = C2601a.m17679g(m17682d3, m17682d2, 0.54f);
            iArr2[2] = C2601a.m17679g(m17682d3, m17682d2, 0.38f);
            iArr2[3] = C2601a.m17679g(m17682d3, m17682d2, 0.38f);
            this.f19253f = new ColorStateList(iArr, iArr2);
        }
        return this.f19253f;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.f19254g || C0501c.m25489b(this) != null) {
            return;
        }
        setUseMaterialThemeColors(true);
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f19254g = z;
        C0501c.m25488c(this, z ? getMaterialThemeColorsTintList() : null);
    }
}
