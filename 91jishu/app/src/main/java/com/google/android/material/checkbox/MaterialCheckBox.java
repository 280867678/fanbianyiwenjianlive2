package com.google.android.material.checkbox;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.widget.C0501c;
import com.google.android.material.internal.C4883n;
import com.google.android.material.theme.p325a.C5035a;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p171p.C2577a;
import p063c.p118i.p119a.p166b.p177v.C2587c;

/* loaded from: classes.dex */
public class MaterialCheckBox extends AppCompatCheckBox {

    /* renamed from: d */
    private static final int f18365d = C2558k.f11177y;

    /* renamed from: e */
    private static final int[][] f18366e = {new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};

    /* renamed from: f */
    private ColorStateList f18367f;

    /* renamed from: g */
    private boolean f18368g;

    public MaterialCheckBox(Context context) {
        this(context, null);
    }

    public MaterialCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2549b.f10902h);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MaterialCheckBox(Context context, AttributeSet attributeSet, int i) {
        super(C5035a.m8626c(context, attributeSet, i, r4), attributeSet, i);
        int i2 = f18365d;
        Context context2 = getContext();
        TypedArray m9304h = C4883n.m9304h(context2, attributeSet, C2559l.f11239F4, i, i2, new int[0]);
        int i3 = C2559l.f11249G4;
        if (m9304h.hasValue(i3)) {
            C0501c.m24453c(this, C2587c.m16646a(context2, m9304h, i3));
        }
        this.f18368g = m9304h.getBoolean(C2559l.f11259H4, false);
        m9304h.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f18367f == null) {
            int[][] iArr = f18366e;
            int[] iArr2 = new int[iArr.length];
            int m16675d = C2577a.m16675d(this, C2549b.f10907m);
            int m16675d2 = C2577a.m16675d(this, C2549b.f10913s);
            int m16675d3 = C2577a.m16675d(this, C2549b.f10910p);
            iArr2[0] = C2577a.m16672g(m16675d2, m16675d, 1.0f);
            iArr2[1] = C2577a.m16672g(m16675d2, m16675d3, 0.54f);
            iArr2[2] = C2577a.m16672g(m16675d2, m16675d3, 0.38f);
            iArr2[3] = C2577a.m16672g(m16675d2, m16675d3, 0.38f);
            this.f18367f = new ColorStateList(iArr, iArr2);
        }
        return this.f18367f;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.f18368g || C0501c.m24454b(this) != null) {
            return;
        }
        setUseMaterialThemeColors(true);
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f18368g = z;
        C0501c.m24453c(this, z ? getMaterialThemeColorsTintList() : null);
    }
}
