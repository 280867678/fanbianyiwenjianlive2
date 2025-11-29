package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.widget.TextView;
import p006b.p028g.p037k.C1089h;
import p006b.p028g.p038l.C1158w;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p179v.C2611c;
import p063c.p120j.p121a.p168b.p182y.C2630h;
import p063c.p120j.p121a.p168b.p182y.C2638m;

/* renamed from: com.google.android.material.datepicker.b */
/* loaded from: classes.dex */
final class C4854b {

    /* renamed from: a */
    private final Rect f18741a;

    /* renamed from: b */
    private final ColorStateList f18742b;

    /* renamed from: c */
    private final ColorStateList f18743c;

    /* renamed from: d */
    private final ColorStateList f18744d;

    /* renamed from: e */
    private final int f18745e;

    /* renamed from: f */
    private final C2638m f18746f;

    private C4854b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i, C2638m c2638m, Rect rect) {
        C1089h.m22897b(rect.left);
        C1089h.m22897b(rect.top);
        C1089h.m22897b(rect.right);
        C1089h.m22897b(rect.bottom);
        this.f18741a = rect;
        this.f18742b = colorStateList2;
        this.f18743c = colorStateList;
        this.f18744d = colorStateList3;
        this.f18745e = i;
        this.f18746f = c2638m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C4854b m10654a(Context context, int i) {
        C1089h.m22898a(i != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, C2583l.f11587k4);
        Rect rect = new Rect(obtainStyledAttributes.getDimensionPixelOffset(C2583l.f11598l4, 0), obtainStyledAttributes.getDimensionPixelOffset(C2583l.f11620n4, 0), obtainStyledAttributes.getDimensionPixelOffset(C2583l.f11609m4, 0), obtainStyledAttributes.getDimensionPixelOffset(C2583l.f11631o4, 0));
        ColorStateList m17653a = C2611c.m17653a(context, obtainStyledAttributes, C2583l.f11642p4);
        ColorStateList m17653a2 = C2611c.m17653a(context, obtainStyledAttributes, C2583l.f11697u4);
        ColorStateList m17653a3 = C2611c.m17653a(context, obtainStyledAttributes, C2583l.f11675s4);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C2583l.f11686t4, 0);
        C2638m m17495m = C2638m.m17541b(context, obtainStyledAttributes.getResourceId(C2583l.f11653q4, 0), obtainStyledAttributes.getResourceId(C2583l.f11664r4, 0)).m17495m();
        obtainStyledAttributes.recycle();
        return new C4854b(m17653a, m17653a2, m17653a3, dimensionPixelSize, m17495m, rect);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m10653b() {
        return this.f18741a.bottom;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m10652c() {
        return this.f18741a.top;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m10651d(TextView textView) {
        C2630h c2630h = new C2630h();
        C2630h c2630h2 = new C2630h();
        c2630h.setShapeAppearanceModel(this.f18746f);
        c2630h2.setShapeAppearanceModel(this.f18746f);
        c2630h.m17592a0(this.f18743c);
        c2630h.m17572k0(this.f18745e, this.f18744d);
        textView.setTextColor(this.f18742b);
        Drawable rippleDrawable = Build.VERSION.SDK_INT >= 21 ? new RippleDrawable(this.f18742b.withAlpha(30), c2630h, c2630h2) : c2630h;
        Rect rect = this.f18741a;
        C1158w.m22566r0(textView, new InsetDrawable(rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
