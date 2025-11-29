package com.google.android.material.timepicker;

import android.content.Context;
import android.view.View;
import p006b.p028g.p038l.C1065a;
import p006b.p028g.p038l.p039f0.C1098c;

/* renamed from: com.google.android.material.timepicker.a */
/* loaded from: classes.dex */
class C5031a extends C1065a {

    /* renamed from: d */
    private final C1098c.C1099a f19573d;

    public C5031a(Context context, int i) {
        this.f19573d = new C1098c.C1099a(16, context.getString(i));
    }

    @Override // p006b.p028g.p038l.C1065a
    /* renamed from: g */
    public void mo2823g(View view, C1098c c1098c) {
        super.mo2823g(view, c1098c);
        c1098c.mo6015b(this.f19573d);
    }
}
