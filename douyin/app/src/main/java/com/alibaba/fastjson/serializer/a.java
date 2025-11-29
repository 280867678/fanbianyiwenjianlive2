package com.alibaba.fastjson.serializer;

/* compiled from: AfterFilter.java */
/* loaded from: classes.dex */
public abstract class a implements y {

    /* renamed from: a  reason: collision with root package name */
    private static final ThreadLocal<m> f2983a = new ThreadLocal<>();

    /* renamed from: b  reason: collision with root package name */
    private static final ThreadLocal<Character> f2984b = new ThreadLocal<>();

    /* renamed from: c  reason: collision with root package name */
    private static final Character f2985c = ',';

    /* JADX INFO: Access modifiers changed from: package-private */
    public final char a(m mVar, Object obj, char c2) {
        f2983a.set(mVar);
        f2984b.set(Character.valueOf(c2));
        a(obj);
        f2983a.set(null);
        return f2984b.get().charValue();
    }

    public abstract void a(Object obj);

    protected final void a(String str, Object obj) {
        char charValue = f2984b.get().charValue();
        f2983a.get().a(charValue, str, obj);
        if (charValue != ',') {
            f2984b.set(f2985c);
        }
    }
}
