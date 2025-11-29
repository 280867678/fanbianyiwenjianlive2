package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.drawable.C0485a;
import com.google.android.material.internal.C4956n;
import com.google.android.material.theme.p330a.C5108a;
import p006b.p028g.p038l.C1158w;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p182y.C2630h;
import p063c.p120j.p121a.p168b.p182y.C2634i;

/* loaded from: classes.dex */
public class MaterialToolbar extends Toolbar {

    /* renamed from: R */
    private static final int f18210R = C2582k.f11179K;

    /* renamed from: S */
    private Integer f18211S;

    public MaterialToolbar(Context context) {
        this(context, null);
    }

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2573b.f10921Z);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MaterialToolbar(Context context, AttributeSet attributeSet, int i) {
        super(C5108a.m9536c(context, attributeSet, i, r4), attributeSet, i);
        int i2 = f18210R;
        Context context2 = getContext();
        TypedArray m10214h = C4956n.m10214h(context2, attributeSet, C2583l.f11467Z4, i, i2, new int[0]);
        int i3 = C2583l.f11478a5;
        if (m10214h.hasValue(i3)) {
            setNavigationIconTint(m10214h.getColor(i3, -1));
        }
        m10214h.recycle();
        m11352P(context2);
    }

    /* renamed from: P */
    private void m11352P(Context context) {
        Drawable background = getBackground();
        if (background == null || (background instanceof ColorDrawable)) {
            C2630h c2630h = new C2630h();
            c2630h.m17592a0(ColorStateList.valueOf(background != null ? ((ColorDrawable) background).getColor() : 0));
            c2630h.m17603P(context);
            c2630h.m17593Z(C1158w.m22557w(this));
            C1158w.m22566r0(this, c2630h);
        }
    }

    /* renamed from: Q */
    private Drawable m11351Q(Drawable drawable) {
        if (drawable == null || this.f18211S == null) {
            return drawable;
        }
        Drawable m25572r = C0485a.m25572r(drawable);
        C0485a.m25576n(m25572r, this.f18211S.intValue());
        return m25572r;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2634i.m17547e(this);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        C2634i.m17548d(this, f);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(m11351Q(drawable));
    }

    public void setNavigationIconTint(int i) {
        this.f18211S = Integer.valueOf(i);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }
}
