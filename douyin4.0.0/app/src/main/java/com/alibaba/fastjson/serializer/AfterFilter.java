package com.alibaba.fastjson.serializer;

/* renamed from: com.alibaba.fastjson.serializer.a */
/* loaded from: classes.dex */
public abstract class AfterFilter implements SerializeFilter {

    /* renamed from: a */
    private static final ThreadLocal<JSONSerializer> f10821a = new ThreadLocal<>();

    /* renamed from: b */
    private static final ThreadLocal<Character> f10822b = new ThreadLocal<>();

    /* renamed from: c */
    private static final Character f10823c = ',';

    /* renamed from: a */
    public abstract void m33240a(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final char m33241a(JSONSerializer mVar, Object obj, char c) {
        f10821a.set(mVar);
        f10822b.set(Character.valueOf(c));
        m33240a(obj);
        f10821a.set(null);
        return f10822b.get().charValue();
    }

    /* renamed from: a */
    protected final void m33239a(String str, Object obj) {
        char charValue = f10822b.get().charValue();
        f10821a.get().m33220a(charValue, str, obj);
        if (charValue != ',') {
            f10822b.set(f10823c);
        }
    }
}
