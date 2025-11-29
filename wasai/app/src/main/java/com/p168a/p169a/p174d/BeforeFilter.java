package com.p168a.p169a.p174d;

/* renamed from: com.a.a.d.k */
/* loaded from: classes.dex */
public abstract class BeforeFilter implements SerializeFilter {

    /* renamed from: a */
    private static final ThreadLocal<JSONSerializer> f7755a = new ThreadLocal<>();

    /* renamed from: b */
    private static final ThreadLocal<Character> f7756b = new ThreadLocal<>();

    /* renamed from: c */
    private static final Character f7757c = ',';

    /* renamed from: a */
    public abstract void m16979a(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final char m16980a(JSONSerializer agVar, Object obj, char c) {
        f7755a.set(agVar);
        f7756b.set(Character.valueOf(c));
        m16979a(obj);
        f7755a.set(null);
        return f7756b.get().charValue();
    }
}
