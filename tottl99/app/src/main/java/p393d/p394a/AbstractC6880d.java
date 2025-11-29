package p393d.p394a;

import p393d.p394a.p401r.p403b.C6927a;
import p393d.p394a.p401r.p403b.C6941b;
import p393d.p394a.p401r.p406e.p408b.C6952c;
import p393d.p394a.p401r.p406e.p408b.C6953d;
import p393d.p394a.p401r.p406e.p408b.C6955f;
import p393d.p394a.p414t.C7034a;

/* renamed from: d.a.d */
/* loaded from: classes2.dex */
public abstract class AbstractC6880d<T> {

    /* renamed from: a */
    static final int f25908a = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    /* renamed from: b */
    public static int m29879b() {
        return f25908a;
    }

    /* renamed from: c */
    public final AbstractC6880d<T> mo24587c() {
        return mo24588d(m29879b(), false, true);
    }

    /* renamed from: d */
    public final AbstractC6880d<T> mo24588d(int i, boolean z, boolean z2) {
        C6941b.m29983e(i, "capacity");
        return C7034a.m30174k(new C6952c(this, i, z2, z, C6927a.f25937c));
    }

    /* renamed from: e */
    public final AbstractC6880d<T> mo24589e() {
        return C7034a.m30174k(new C6953d(this));
    }

    /* renamed from: f */
    public final AbstractC6880d<T> mo24590f() {
        return C7034a.m30174k(new C6955f(this));
    }
}
