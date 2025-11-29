package com.google.android.material.textview;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.theme.p325a.C5035a;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p177v.C2586b;
import p063c.p118i.p119a.p166b.p177v.C2587c;

/* loaded from: classes.dex */
public class MaterialTextView extends AppCompatTextView {
    public MaterialTextView(Context context) {
        this(context, null);
    }

    public MaterialTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842884);
    }

    public MaterialTextView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public MaterialTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(C5035a.m8626c(context, attributeSet, i, i2), attributeSet, i);
        int m8636h;
        Context context2 = getContext();
        if (m8637g(context2)) {
            Resources.Theme theme = context2.getTheme();
            if (m8634j(context2, theme, attributeSet, i, i2) || (m8636h = m8636h(theme, attributeSet, i, i2)) == -1) {
                return;
            }
            m8638f(theme, m8636h);
        }
    }

    /* renamed from: f */
    private void m8638f(Resources.Theme theme, int i) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(i, C2559l.f11329O4);
        int m8635i = m8635i(getContext(), obtainStyledAttributes, C2559l.f11349Q4, C2559l.f11359R4);
        obtainStyledAttributes.recycle();
        if (m8635i >= 0) {
            setLineHeight(m8635i);
        }
    }

    /* renamed from: g */
    private static boolean m8637g(Context context) {
        return C2586b.m16649b(context, C2549b.f10890W, true);
    }

    /* renamed from: h */
    private static int m8636h(Resources.Theme theme, AttributeSet attributeSet, int i, int i2) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, C2559l.f11369S4, i, i2);
        int resourceId = obtainStyledAttributes.getResourceId(C2559l.f11379T4, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    /* renamed from: i */
    private static int m8635i(Context context, TypedArray typedArray, int... iArr) {
        int i = -1;
        for (int i2 = 0; i2 < iArr.length && i < 0; i2++) {
            i = C2587c.m16644c(context, typedArray, iArr[i2], -1);
        }
        return i;
    }

    /* renamed from: j */
    private static boolean m8634j(Context context, Resources.Theme theme, AttributeSet attributeSet, int i, int i2) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, C2559l.f11369S4, i, i2);
        int m8635i = m8635i(context, obtainStyledAttributes, C2559l.f11389U4, C2559l.f11399V4);
        obtainStyledAttributes.recycle();
        return m8635i != -1;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        if (m8637g(context)) {
            m8638f(context.getTheme(), i);
        }
    }
}
