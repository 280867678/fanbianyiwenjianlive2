package com.alibaba.fastjson.serializer;

/* renamed from: com.alibaba.fastjson.serializer.a */
/* loaded from: classes.dex */
public abstract class AfterFilter implements SerializeFilter {

    /* renamed from: a */
    private static final ThreadLocal<JSONSerializer> f9291a = new ThreadLocal<>();

    /* renamed from: b */
    private static final ThreadLocal<Character> f9292b = new ThreadLocal<>();

    /* renamed from: c */
    private static final Character f9293c = ',';

    /* renamed from: a */
    public abstract void m29396a(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final char m29397a(JSONSerializer mVar, Object obj, char c) {
        f9291a.set(mVar);
        f9292b.set(Character.valueOf(c));
        m29396a(obj);
        f9291a.set(null);
        return f9292b.get().charValue();
    }

    /* renamed from: a */
    protected final void m29395a(String str, Object obj) {
        char charValue = f9292b.get().charValue();
        f9291a.get().m29376a(charValue, str, obj);
        if (charValue != ',') {
            f9292b.set(f9293c);
        }
    }
}
