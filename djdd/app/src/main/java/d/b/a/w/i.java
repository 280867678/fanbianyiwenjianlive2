package d.b.a.w;

import a.b.a.g0;
import a.b.a.h0;

/* compiled from: MultiClassKey.java */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    private Class<?> f7280a;

    /* renamed from: b  reason: collision with root package name */
    private Class<?> f7281b;

    /* renamed from: c  reason: collision with root package name */
    private Class<?> f7282c;

    public i() {
    }

    public void a(@g0 Class<?> cls, @g0 Class<?> cls2) {
        a(cls, cls2, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        return this.f7280a.equals(iVar.f7280a) && this.f7281b.equals(iVar.f7281b) && l.b(this.f7282c, iVar.f7282c);
    }

    public int hashCode() {
        int hashCode = ((this.f7280a.hashCode() * 31) + this.f7281b.hashCode()) * 31;
        Class<?> cls = this.f7282c;
        return hashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f7280a + ", second=" + this.f7281b + '}';
    }

    public i(@g0 Class<?> cls, @g0 Class<?> cls2) {
        a(cls, cls2);
    }

    public void a(@g0 Class<?> cls, @g0 Class<?> cls2, @h0 Class<?> cls3) {
        this.f7280a = cls;
        this.f7281b = cls2;
        this.f7282c = cls3;
    }

    public i(@g0 Class<?> cls, @g0 Class<?> cls2, @h0 Class<?> cls3) {
        a(cls, cls2, cls3);
    }
}
