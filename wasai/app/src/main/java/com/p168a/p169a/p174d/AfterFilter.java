package com.p168a.p169a.p174d;

/* renamed from: com.a.a.d.c */
/* loaded from: classes.dex */
public abstract class AfterFilter implements SerializeFilter {

    /* renamed from: a */
    private static final ThreadLocal<JSONSerializer> f7743a = new ThreadLocal<>();

    /* renamed from: b */
    private static final ThreadLocal<Character> f7744b = new ThreadLocal<>();

    /* renamed from: c */
    private static final Character f7745c = ',';

    /* renamed from: a */
    public abstract void m16992a(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final char m16993a(JSONSerializer agVar, Object obj, char c) {
        f7743a.set(agVar);
        f7744b.set(Character.valueOf(c));
        m16992a(obj);
        f7743a.set(null);
        return f7744b.get().charValue();
    }
}
