package org.slf4j.impl;

import org.slf4j.AbstractC21528b;
import org.slf4j.helpers.C21541b;
import org.slf4j.p600a.AbstractC21527d;

/* renamed from: org.slf4j.impl.d */
/* loaded from: classes.dex */
public class C21554d implements AbstractC21527d {

    /* renamed from: a */
    public static final C21554d f66756a = new C21554d();

    /* renamed from: b */
    final AbstractC21528b f66757b = new C21541b();

    private C21554d() {
    }

    /* renamed from: a */
    public static C21554d m1004a() {
        return f66756a;
    }

    @Override // org.slf4j.p600a.AbstractC21527d
    /* renamed from: b */
    public AbstractC21528b mo1003b() {
        return this.f66757b;
    }

    @Override // org.slf4j.p600a.AbstractC21527d
    /* renamed from: c */
    public String mo1002c() {
        return C21541b.class.getName();
    }
}
