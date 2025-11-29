package p423f.p437x.p439c;

import p423f.p424a0.AbstractC7058b;
import p423f.p424a0.AbstractC7059c;
import p423f.p424a0.AbstractC7060d;

/* renamed from: f.x.c.s */
/* loaded from: classes2.dex */
public class C7242s {
    /* renamed from: a */
    public AbstractC7060d mo25034a(C7231i c7231i) {
        return c7231i;
    }

    /* renamed from: b */
    public AbstractC7058b mo25035b(Class cls) {
        return new C7226e(cls);
    }

    /* renamed from: c */
    public AbstractC7059c mo25036c(Class cls, String str) {
        return new C7237n(cls, str);
    }

    /* renamed from: d */
    public String mo25037d(AbstractC7230h abstractC7230h) {
        String obj = abstractC7230h.getClass().getGenericInterfaces()[0].toString();
        return obj.startsWith("kotlin.jvm.functions.") ? obj.substring(21) : obj;
    }

    /* renamed from: e */
    public String mo25038e(AbstractC7236m abstractC7236m) {
        return mo25037d(abstractC7236m);
    }
}
