package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p177v.C2568b;
import p063c.p118i.p119a.p166b.p177v.C2569c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.datepicker.c */
/* loaded from: classes.dex */
public final class C4759c {

    /* renamed from: a */
    final C4758b f18561a;

    /* renamed from: b */
    final C4758b f18562b;

    /* renamed from: c */
    final C4758b f18563c;

    /* renamed from: d */
    final C4758b f18564d;

    /* renamed from: e */
    final C4758b f18565e;

    /* renamed from: f */
    final C4758b f18566f;

    /* renamed from: g */
    final C4758b f18567g;

    /* renamed from: h */
    final Paint f18568h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4759c(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(C2568b.m12771c(context, C2531b.f10864C, MaterialCalendar.class.getCanonicalName()), C2541l.f11454b4);
        this.f18561a = C4758b.m21216a(context, obtainStyledAttributes.getResourceId(C2541l.f11487e4, 0));
        this.f18567g = C4758b.m21216a(context, obtainStyledAttributes.getResourceId(C2541l.f11465c4, 0));
        this.f18562b = C4758b.m21216a(context, obtainStyledAttributes.getResourceId(C2541l.f11476d4, 0));
        this.f18563c = C4758b.m21216a(context, obtainStyledAttributes.getResourceId(C2541l.f11498f4, 0));
        ColorStateList m12773a = C2569c.m12773a(context, obtainStyledAttributes, C2541l.f11509g4);
        this.f18564d = C4758b.m21216a(context, obtainStyledAttributes.getResourceId(C2541l.f11531i4, 0));
        this.f18565e = C4758b.m21216a(context, obtainStyledAttributes.getResourceId(C2541l.f11520h4, 0));
        this.f18566f = C4758b.m21216a(context, obtainStyledAttributes.getResourceId(C2541l.f11542j4, 0));
        Paint paint = new Paint();
        this.f18568h = paint;
        paint.setColor(m12773a.getDefaultColor());
        obtainStyledAttributes.recycle();
    }
}
