package p421f.p435x.p437c;

import p421f.p422a0.AbstractC7085b;
import p421f.p422a0.AbstractC7086c;
import p421f.p422a0.AbstractC7087d;

/* renamed from: f.x.c.s */
/* loaded from: classes2.dex */
public class C7269s {
    /* renamed from: a */
    public AbstractC7087d m1845a(C7258i c7258i) {
        return c7258i;
    }

    /* renamed from: b */
    public AbstractC7085b m1844b(Class cls) {
        return new C7253e(cls);
    }

    /* renamed from: c */
    public AbstractC7086c m1843c(Class cls, String str) {
        return new C7264n(cls, str);
    }

    /* renamed from: d */
    public String m1842d(AbstractC7257h abstractC7257h) {
        String obj = abstractC7257h.getClass().getGenericInterfaces()[0].toString();
        return obj.startsWith("kotlin.jvm.functions.") ? obj.substring(21) : obj;
    }

    /* renamed from: e */
    public String m1841e(AbstractC7263m abstractC7263m) {
        return m1842d(abstractC7263m);
    }
}
