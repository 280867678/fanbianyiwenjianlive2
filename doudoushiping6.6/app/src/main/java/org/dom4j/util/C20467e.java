package org.dom4j.util;

/* renamed from: org.dom4j.util.e */
/* loaded from: classes.dex */
public class C20467e<T> implements AbstractC20468f<T> {

    /* renamed from: a */
    private String f63030a = null;

    /* renamed from: b */
    private T f63031b = null;

    @Override // org.dom4j.util.AbstractC20468f
    /* renamed from: b */
    public T mo6023b() {
        return this.f63031b;
    }

    @Override // org.dom4j.util.AbstractC20468f
    /* renamed from: a */
    public void mo6025a() {
        if (this.f63030a != null) {
            try {
                try {
                    this.f63031b = (T) Thread.currentThread().getContextClassLoader().loadClass(this.f63030a).newInstance();
                } catch (Exception unused) {
                    this.f63031b = (T) Class.forName(this.f63030a).newInstance();
                }
            } catch (Exception unused2) {
            }
        }
    }

    @Override // org.dom4j.util.AbstractC20468f
    /* renamed from: a */
    public void mo6024a(String str) {
        this.f63030a = str;
        mo6025a();
    }
}
