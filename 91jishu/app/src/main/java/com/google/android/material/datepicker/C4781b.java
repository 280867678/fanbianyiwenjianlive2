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
import p006b.p028g.p037k.C1081h;
import p006b.p028g.p038l.C1150w;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p177v.C2587c;
import p063c.p118i.p119a.p166b.p180y.C2606h;
import p063c.p118i.p119a.p166b.p180y.C2614m;

/* renamed from: com.google.android.material.datepicker.b */
/* loaded from: classes.dex */
final class C4781b {

    /* renamed from: a */
    private final Rect f18568a;

    /* renamed from: b */
    private final ColorStateList f18569b;

    /* renamed from: c */
    private final ColorStateList f18570c;

    /* renamed from: d */
    private final ColorStateList f18571d;

    /* renamed from: e */
    private final int f18572e;

    /* renamed from: f */
    private final C2614m f18573f;

    private C4781b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i, C2614m c2614m, Rect rect) {
        C1081h.m21852b(rect.left);
        C1081h.m21852b(rect.top);
        C1081h.m21852b(rect.right);
        C1081h.m21852b(rect.bottom);
        this.f18568a = rect;
        this.f18569b = colorStateList2;
        this.f18570c = colorStateList;
        this.f18571d = colorStateList3;
        this.f18572e = i;
        this.f18573f = c2614m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C4781b m9744a(Context context, int i) {
        C1081h.m21853a(i != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, C2559l.f11559k4);
        Rect rect = new Rect(obtainStyledAttributes.getDimensionPixelOffset(C2559l.f11570l4, 0), obtainStyledAttributes.getDimensionPixelOffset(C2559l.f11592n4, 0), obtainStyledAttributes.getDimensionPixelOffset(C2559l.f11581m4, 0), obtainStyledAttributes.getDimensionPixelOffset(C2559l.f11603o4, 0));
        ColorStateList m16646a = C2587c.m16646a(context, obtainStyledAttributes, C2559l.f11614p4);
        ColorStateList m16646a2 = C2587c.m16646a(context, obtainStyledAttributes, C2559l.f11669u4);
        ColorStateList m16646a3 = C2587c.m16646a(context, obtainStyledAttributes, C2559l.f11647s4);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C2559l.f11658t4, 0);
        C2614m m16488m = C2614m.m16534b(context, obtainStyledAttributes.getResourceId(C2559l.f11625q4, 0), obtainStyledAttributes.getResourceId(C2559l.f11636r4, 0)).m16488m();
        obtainStyledAttributes.recycle();
        return new C4781b(m16646a, m16646a2, m16646a3, dimensionPixelSize, m16488m, rect);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m9743b() {
        return this.f18568a.bottom;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m9742c() {
        return this.f18568a.top;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m9741d(TextView textView) {
        C2606h c2606h = new C2606h();
        C2606h c2606h2 = new C2606h();
        c2606h.setShapeAppearanceModel(this.f18573f);
        c2606h2.setShapeAppearanceModel(this.f18573f);
        c2606h.m16585a0(this.f18570c);
        c2606h.m16565k0(this.f18572e, this.f18571d);
        textView.setTextColor(this.f18569b);
        Drawable rippleDrawable = Build.VERSION.SDK_INT >= 21 ? new RippleDrawable(this.f18569b.withAlpha(30), c2606h, c2606h2) : c2606h;
        Rect rect = this.f18568a;
        C1150w.m21521r0(textView, new InsetDrawable(rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
