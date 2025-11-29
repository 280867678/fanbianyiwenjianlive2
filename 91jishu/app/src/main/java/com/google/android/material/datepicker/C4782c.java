package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p177v.C2586b;
import p063c.p118i.p119a.p166b.p177v.C2587c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.datepicker.c */
/* loaded from: classes.dex */
public final class C4782c {

    /* renamed from: a */
    final C4781b f18574a;

    /* renamed from: b */
    final C4781b f18575b;

    /* renamed from: c */
    final C4781b f18576c;

    /* renamed from: d */
    final C4781b f18577d;

    /* renamed from: e */
    final C4781b f18578e;

    /* renamed from: f */
    final C4781b f18579f;

    /* renamed from: g */
    final C4781b f18580g;

    /* renamed from: h */
    final Paint f18581h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4782c(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(C2586b.m16648c(context, C2549b.f10870C, MaterialCalendar.class.getCanonicalName()), C2559l.f11460b4);
        this.f18574a = C4781b.m9744a(context, obtainStyledAttributes.getResourceId(C2559l.f11493e4, 0));
        this.f18580g = C4781b.m9744a(context, obtainStyledAttributes.getResourceId(C2559l.f11471c4, 0));
        this.f18575b = C4781b.m9744a(context, obtainStyledAttributes.getResourceId(C2559l.f11482d4, 0));
        this.f18576c = C4781b.m9744a(context, obtainStyledAttributes.getResourceId(C2559l.f11504f4, 0));
        ColorStateList m16646a = C2587c.m16646a(context, obtainStyledAttributes, C2559l.f11515g4);
        this.f18577d = C4781b.m9744a(context, obtainStyledAttributes.getResourceId(C2559l.f11537i4, 0));
        this.f18578e = C4781b.m9744a(context, obtainStyledAttributes.getResourceId(C2559l.f11526h4, 0));
        this.f18579f = C4781b.m9744a(context, obtainStyledAttributes.getResourceId(C2559l.f11548j4, 0));
        Paint paint = new Paint();
        this.f18581h = paint;
        paint.setColor(m16646a.getDefaultColor());
        obtainStyledAttributes.recycle();
    }
}
