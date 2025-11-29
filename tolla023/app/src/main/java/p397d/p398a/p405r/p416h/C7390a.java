package p397d.p398a.p405r.p416h;

import p397d.p398a.p404q.AbstractC7289g;

/* renamed from: d.a.r.h.a */
/* loaded from: classes2.dex */
public class C7390a<T> {

    /* renamed from: a */
    final int f29761a;

    /* renamed from: b */
    final Object[] f29762b;

    /* renamed from: c */
    Object[] f29763c;

    /* renamed from: d */
    int f29764d;

    /* renamed from: d.a.r.h.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC7391a<T> extends AbstractC7289g<T> {
        @Override // p397d.p398a.p404q.AbstractC7289g
        /* renamed from: a */
        boolean mo2388a(T t);
    }

    public C7390a(int i) {
        this.f29761a = i;
        Object[] objArr = new Object[i + 1];
        this.f29762b = objArr;
        this.f29763c = objArr;
    }

    /* renamed from: a */
    public void m2438a(T t) {
        int i = this.f29761a;
        int i2 = this.f29764d;
        if (i2 == i) {
            Object[] objArr = new Object[i + 1];
            this.f29763c[i] = objArr;
            this.f29763c = objArr;
            i2 = 0;
        }
        this.f29763c[i2] = t;
        this.f29764d = i2 + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0018, code lost:
        continue;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m2437b(AbstractC7391a<? super T> abstractC7391a) {
        int i = this.f29761a;
        for (Object[] objArr = this.f29762b; objArr != null; objArr = objArr[i]) {
            for (int i2 = 0; i2 < i; i2++) {
                Object obj = objArr[i2];
                if (obj == null) {
                    break;
                } else if (abstractC7391a.mo2388a(obj)) {
                    return;
                }
            }
        }
    }
}
