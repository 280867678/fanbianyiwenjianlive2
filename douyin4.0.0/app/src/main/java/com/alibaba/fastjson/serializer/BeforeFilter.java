package com.alibaba.fastjson.serializer;

/* renamed from: com.alibaba.fastjson.serializer.d */
/* loaded from: classes.dex */
public abstract class BeforeFilter implements SerializeFilter {

    /* renamed from: a */
    private static final ThreadLocal<JSONSerializer> f10832a = new ThreadLocal<>();

    /* renamed from: b */
    private static final ThreadLocal<Character> f10833b = new ThreadLocal<>();

    /* renamed from: c */
    private static final Character f10834c = ',';

    /* renamed from: a */
    public abstract void m33230a(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final char m33231a(JSONSerializer mVar, Object obj, char c) {
        f10832a.set(mVar);
        f10833b.set(Character.valueOf(c));
        m33230a(obj);
        f10832a.set(null);
        return f10833b.get().charValue();
    }

    /* renamed from: a */
    protected final void m33229a(String str, Object obj) {
        char charValue = f10833b.get().charValue();
        f10832a.get().m33220a(charValue, str, obj);
        if (charValue != ',') {
            f10833b.set(f10834c);
        }
    }
}
