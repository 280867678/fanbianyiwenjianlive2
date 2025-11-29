package org.dom4j.util;

import java.lang.ref.WeakReference;

/* renamed from: org.dom4j.util.c */
/* loaded from: classes.dex */
public class C20465c<T> implements AbstractC20468f<T> {

    /* renamed from: a */
    private String f63027a = null;

    /* renamed from: b */
    private ThreadLocal<WeakReference<T>> f63028b = new ThreadLocal<>();

    @Override // org.dom4j.util.AbstractC20468f
    /* renamed from: a */
    public void mo6025a() {
        this.f63028b = new ThreadLocal<>();
    }

    @Override // org.dom4j.util.AbstractC20468f
    /* renamed from: b */
    public T mo6023b() {
        T t;
        WeakReference<T> weakReference = this.f63028b.get();
        if (weakReference != null && weakReference.get() != null) {
            return weakReference.get();
        }
        try {
            try {
                t = (T) Thread.currentThread().getContextClassLoader().loadClass(this.f63027a).newInstance();
            } catch (Exception unused) {
                t = (T) Class.forName(this.f63027a).newInstance();
            }
        } catch (Exception unused2) {
            t = null;
        }
        this.f63028b.set(new WeakReference<>(t));
        return t;
    }

    @Override // org.dom4j.util.AbstractC20468f
    /* renamed from: a */
    public void mo6024a(String str) {
        this.f63027a = str;
    }
}
