package com.google.android.material.textview;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.theme.p330a.C5108a;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p179v.C2610b;
import p063c.p120j.p121a.p168b.p179v.C2611c;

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
        super(C5108a.m9536c(context, attributeSet, i, i2), attributeSet, i);
        int m9546h;
        Context context2 = getContext();
        if (m9547g(context2)) {
            Resources.Theme theme = context2.getTheme();
            if (m9544j(context2, theme, attributeSet, i, i2) || (m9546h = m9546h(theme, attributeSet, i, i2)) == -1) {
                return;
            }
            m9548f(theme, m9546h);
        }
    }

    /* renamed from: f */
    private void m9548f(Resources.Theme theme, int i) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(i, C2583l.f11357O4);
        int m9545i = m9545i(getContext(), obtainStyledAttributes, C2583l.f11377Q4, C2583l.f11387R4);
        obtainStyledAttributes.recycle();
        if (m9545i >= 0) {
            setLineHeight(m9545i);
        }
    }

    /* renamed from: g */
    private static boolean m9547g(Context context) {
        return C2610b.m17656b(context, C2573b.f10918W, true);
    }

    /* renamed from: h */
    private static int m9546h(Resources.Theme theme, AttributeSet attributeSet, int i, int i2) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, C2583l.f11397S4, i, i2);
        int resourceId = obtainStyledAttributes.getResourceId(C2583l.f11407T4, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    /* renamed from: i */
    private static int m9545i(Context context, TypedArray typedArray, int... iArr) {
        int i = -1;
        for (int i2 = 0; i2 < iArr.length && i < 0; i2++) {
            i = C2611c.m17651c(context, typedArray, iArr[i2], -1);
        }
        return i;
    }

    /* renamed from: j */
    private static boolean m9544j(Context context, Resources.Theme theme, AttributeSet attributeSet, int i, int i2) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, C2583l.f11397S4, i, i2);
        int m9545i = m9545i(context, obtainStyledAttributes, C2583l.f11417U4, C2583l.f11427V4);
        obtainStyledAttributes.recycle();
        return m9545i != -1;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        if (m9547g(context)) {
            m9548f(context.getTheme(), i);
        }
    }
}
