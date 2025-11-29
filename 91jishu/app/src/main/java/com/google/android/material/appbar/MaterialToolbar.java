package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.drawable.C0485a;
import com.google.android.material.internal.C4883n;
import com.google.android.material.theme.p325a.C5035a;
import p006b.p028g.p038l.C1150w;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p180y.C2606h;
import p063c.p118i.p119a.p166b.p180y.C2610i;

/* loaded from: classes.dex */
public class MaterialToolbar extends Toolbar {

    /* renamed from: R */
    private static final int f18037R = C2558k.f11151K;

    /* renamed from: S */
    private Integer f18038S;

    public MaterialToolbar(Context context) {
        this(context, null);
    }

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2549b.f10893Z);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MaterialToolbar(Context context, AttributeSet attributeSet, int i) {
        super(C5035a.m8626c(context, attributeSet, i, r4), attributeSet, i);
        int i2 = f18037R;
        Context context2 = getContext();
        TypedArray m9304h = C4883n.m9304h(context2, attributeSet, C2559l.f11439Z4, i, i2, new int[0]);
        int i3 = C2559l.f11450a5;
        if (m9304h.hasValue(i3)) {
            setNavigationIconTint(m9304h.getColor(i3, -1));
        }
        m9304h.recycle();
        m10442P(context2);
    }

    /* renamed from: P */
    private void m10442P(Context context) {
        Drawable background = getBackground();
        if (background == null || (background instanceof ColorDrawable)) {
            C2606h c2606h = new C2606h();
            c2606h.m16585a0(ColorStateList.valueOf(background != null ? ((ColorDrawable) background).getColor() : 0));
            c2606h.m16596P(context);
            c2606h.m16586Z(C1150w.m21512w(this));
            C1150w.m21521r0(this, c2606h);
        }
    }

    /* renamed from: Q */
    private Drawable m10441Q(Drawable drawable) {
        if (drawable == null || this.f18038S == null) {
            return drawable;
        }
        Drawable m24537r = C0485a.m24537r(drawable);
        C0485a.m24541n(m24537r, this.f18038S.intValue());
        return m24537r;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2610i.m16540e(this);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        C2610i.m16541d(this, f);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(m10441Q(drawable));
    }

    public void setNavigationIconTint(int i) {
        this.f18038S = Integer.valueOf(i);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }
}
