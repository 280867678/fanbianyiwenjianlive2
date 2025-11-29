package com.alibaba.fastjson.serializer;

/* compiled from: BeforeFilter.java */
/* loaded from: classes.dex */
public abstract class d implements y {

    /* renamed from: a  reason: collision with root package name */
    private static final ThreadLocal<m> f2994a = new ThreadLocal<>();

    /* renamed from: b  reason: collision with root package name */
    private static final ThreadLocal<Character> f2995b = new ThreadLocal<>();

    /* renamed from: c  reason: collision with root package name */
    private static final Character f2996c = ',';

    /* JADX INFO: Access modifiers changed from: package-private */
    public final char a(m mVar, Object obj, char c2) {
        f2994a.set(mVar);
        f2995b.set(Character.valueOf(c2));
        a(obj);
        f2994a.set(null);
        return f2995b.get().charValue();
    }

    public abstract void a(Object obj);

    protected final void a(String str, Object obj) {
        char charValue = f2995b.get().charValue();
        f2994a.get().a(charValue, str, obj);
        if (charValue != ',') {
            f2995b.set(f2996c);
        }
    }
}
