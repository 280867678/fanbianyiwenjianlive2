package com.google.android.material.textview;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.theme.p326a.C5011a;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p177v.C2568b;
import p063c.p118i.p119a.p166b.p177v.C2569c;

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
        super(C5011a.m22460c(context, attributeSet, i, i2), attributeSet, i);
        int m22450h;
        Context context2 = getContext();
        if (m22449g(context2)) {
            Resources.Theme theme = context2.getTheme();
            if (m22452j(context2, theme, attributeSet, i, i2) || (m22450h = m22450h(theme, attributeSet, i, i2)) == -1) {
                return;
            }
            m22448f(theme, m22450h);
        }
    }

    /* renamed from: f */
    private void m22448f(Resources.Theme theme, int i) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(i, C2541l.f11323O4);
        int m22451i = m22451i(getContext(), obtainStyledAttributes, C2541l.f11343Q4, C2541l.f11353R4);
        obtainStyledAttributes.recycle();
        if (m22451i >= 0) {
            setLineHeight(m22451i);
        }
    }

    /* renamed from: g */
    private static boolean m22449g(Context context) {
        return C2568b.m12770b(context, C2531b.f10884W, true);
    }

    /* renamed from: h */
    private static int m22450h(Resources.Theme theme, AttributeSet attributeSet, int i, int i2) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, C2541l.f11363S4, i, i2);
        int resourceId = obtainStyledAttributes.getResourceId(C2541l.f11373T4, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    /* renamed from: i */
    private static int m22451i(Context context, TypedArray typedArray, int... iArr) {
        int i = -1;
        for (int i2 = 0; i2 < iArr.length && i < 0; i2++) {
            i = C2569c.m12775c(context, typedArray, iArr[i2], -1);
        }
        return i;
    }

    /* renamed from: j */
    private static boolean m22452j(Context context, Resources.Theme theme, AttributeSet attributeSet, int i, int i2) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, C2541l.f11363S4, i, i2);
        int m22451i = m22451i(context, obtainStyledAttributes, C2541l.f11383U4, C2541l.f11393V4);
        obtainStyledAttributes.recycle();
        return m22451i != -1;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        if (m22449g(context)) {
            m22448f(context.getTheme(), i);
        }
    }
}
