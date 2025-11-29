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
import p006b.p028g.p037k.C1063h;
import p006b.p028g.p038l.C1132w;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p177v.C2569c;
import p063c.p118i.p119a.p166b.p180y.C2588h;
import p063c.p118i.p119a.p166b.p180y.C2596m;

/* renamed from: com.google.android.material.datepicker.b */
/* loaded from: classes.dex */
final class C4758b {

    /* renamed from: a */
    private final Rect f18555a;

    /* renamed from: b */
    private final ColorStateList f18556b;

    /* renamed from: c */
    private final ColorStateList f18557c;

    /* renamed from: d */
    private final ColorStateList f18558d;

    /* renamed from: e */
    private final int f18559e;

    /* renamed from: f */
    private final C2596m f18560f;

    private C4758b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i, C2596m c2596m, Rect rect) {
        C1063h.m5964b(rect.left);
        C1063h.m5964b(rect.top);
        C1063h.m5964b(rect.right);
        C1063h.m5964b(rect.bottom);
        this.f18555a = rect;
        this.f18556b = colorStateList2;
        this.f18557c = colorStateList;
        this.f18558d = colorStateList3;
        this.f18559e = i;
        this.f18560f = c2596m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C4758b m21216a(Context context, int i) {
        C1063h.m5963a(i != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, C2541l.f11553k4);
        Rect rect = new Rect(obtainStyledAttributes.getDimensionPixelOffset(C2541l.f11564l4, 0), obtainStyledAttributes.getDimensionPixelOffset(C2541l.f11586n4, 0), obtainStyledAttributes.getDimensionPixelOffset(C2541l.f11575m4, 0), obtainStyledAttributes.getDimensionPixelOffset(C2541l.f11597o4, 0));
        ColorStateList m12773a = C2569c.m12773a(context, obtainStyledAttributes, C2541l.f11608p4);
        ColorStateList m12773a2 = C2569c.m12773a(context, obtainStyledAttributes, C2541l.f11663u4);
        ColorStateList m12773a3 = C2569c.m12773a(context, obtainStyledAttributes, C2541l.f11641s4);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C2541l.f11652t4, 0);
        C2596m mo9370m = C2596m.m12905b(context, obtainStyledAttributes.getResourceId(C2541l.f11619q4, 0), obtainStyledAttributes.getResourceId(C2541l.f11630r4, 0)).mo9370m();
        obtainStyledAttributes.recycle();
        return new C4758b(m12773a, m12773a2, m12773a3, dimensionPixelSize, mo9370m, rect);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int mo17092b() {
        return this.f18555a.bottom;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int mo17093c() {
        return this.f18555a.top;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void mo17094d(TextView textView) {
        C2588h c2588h = new C2588h();
        C2588h c2588h2 = new C2588h();
        c2588h.setShapeAppearanceModel(this.f18560f);
        c2588h2.setShapeAppearanceModel(this.f18560f);
        c2588h.mo9303a0(this.f18557c);
        c2588h.mo9321k0(this.f18559e, this.f18558d);
        textView.setTextColor(this.f18556b);
        Drawable rippleDrawable = Build.VERSION.SDK_INT >= 21 ? new RippleDrawable(this.f18556b.withAlpha(30), c2588h, c2588h2) : c2588h;
        Rect rect = this.f18555a;
        C1132w.m6327r0(textView, new InsetDrawable(rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
