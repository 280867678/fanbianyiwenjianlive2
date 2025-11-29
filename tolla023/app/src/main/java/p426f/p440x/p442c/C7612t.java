package p426f.p440x.p442c;

import p426f.p427a0.AbstractC7427b;
import p426f.p427a0.AbstractC7428c;
import p426f.p427a0.AbstractC7429d;

/* renamed from: f.x.c.t */
/* loaded from: classes2.dex */
public class C7612t {
    /* renamed from: a */
    public AbstractC7429d m1962a(C7600i c7600i) {
        return c7600i;
    }

    /* renamed from: b */
    public AbstractC7427b m1961b(Class cls) {
        return new C7595e(cls);
    }

    /* renamed from: c */
    public AbstractC7428c m1960c(Class cls, String str) {
        return new C7606n(cls, str);
    }

    /* renamed from: d */
    public String m1959d(AbstractC7599h abstractC7599h) {
        String obj = abstractC7599h.getClass().getGenericInterfaces()[0].toString();
        return obj.startsWith("kotlin.jvm.functions.") ? obj.substring(21) : obj;
    }

    /* renamed from: e */
    public String m1958e(AbstractC7605m abstractC7605m) {
        return m1959d(abstractC7605m);
    }
}
