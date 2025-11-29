package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.drawable.C0474a;
import com.google.android.material.internal.C4859n;
import com.google.android.material.theme.p326a.C5011a;
import p006b.p028g.p038l.C1132w;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p180y.C2588h;
import p063c.p118i.p119a.p166b.p180y.C2592i;

/* loaded from: classes.dex */
public class MaterialToolbar extends Toolbar {

    /* renamed from: R */
    private static final int f18024R = C2540k.f11145K;

    /* renamed from: S */
    private Integer f18025S;

    public MaterialToolbar(Context context) {
        this(context, null);
    }

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2531b.f10887Z);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MaterialToolbar(Context context, AttributeSet attributeSet, int i) {
        super(C5011a.m22460c(context, attributeSet, i, r4), attributeSet, i);
        int i2 = f18024R;
        Context context2 = getContext();
        TypedArray m21717h = C4859n.m21717h(context2, attributeSet, C2541l.f11433Z4, i, i2, new int[0]);
        int i3 = C2541l.f11444a5;
        if (m21717h.hasValue(i3)) {
            setNavigationIconTint(m21717h.getColor(i3, -1));
        }
        m21717h.recycle();
        m20437P(context2);
    }

    /* renamed from: P */
    private void m20437P(Context context) {
        Drawable background = getBackground();
        if (background == null || (background instanceof ColorDrawable)) {
            C2588h c2588h = new C2588h();
            c2588h.mo9303a0(ColorStateList.valueOf(background != null ? ((ColorDrawable) background).getColor() : 0));
            c2588h.mo9296P(context);
            c2588h.mo9302Z(C1132w.m6336w(this));
            C1132w.m6327r0(this, c2588h);
        }
    }

    /* renamed from: Q */
    private Drawable m20438Q(Drawable drawable) {
        if (drawable == null || this.f18025S == null) {
            return drawable;
        }
        Drawable m2578r = C0474a.m2578r(drawable);
        C0474a.m2574n(m2578r, this.f18025S.intValue());
        return m2578r;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2592i.m12898e(this);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        C2592i.m12897d(this, f);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(m20438Q(drawable));
    }

    public void setNavigationIconTint(int i) {
        this.f18025S = Integer.valueOf(i);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }
}
