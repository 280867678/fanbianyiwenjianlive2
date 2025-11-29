package com.alibaba.fastjson.serializer;

/* renamed from: com.alibaba.fastjson.serializer.d */
/* loaded from: classes.dex */
public abstract class BeforeFilter implements SerializeFilter {

    /* renamed from: a */
    private static final ThreadLocal<JSONSerializer> f9302a = new ThreadLocal<>();

    /* renamed from: b */
    private static final ThreadLocal<Character> f9303b = new ThreadLocal<>();

    /* renamed from: c */
    private static final Character f9304c = ',';

    /* renamed from: a */
    public abstract void m29386a(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final char m29387a(JSONSerializer mVar, Object obj, char c) {
        f9302a.set(mVar);
        f9303b.set(Character.valueOf(c));
        m29386a(obj);
        f9302a.set(null);
        return f9303b.get().charValue();
    }

    /* renamed from: a */
    protected final void m29385a(String str, Object obj) {
        char charValue = f9303b.get().charValue();
        f9302a.get().m29376a(charValue, str, obj);
        if (charValue != ',') {
            f9303b.set(f9304c);
        }
    }
}
