package p392d.p393a.p400r.p411h;

import p392d.p393a.p399q.AbstractC6947g;

/* renamed from: d.a.r.h.a */
/* loaded from: classes2.dex */
public class C7048a<T> {

    /* renamed from: a */
    final int f29003a;

    /* renamed from: b */
    final Object[] f29004b;

    /* renamed from: c */
    Object[] f29005c;

    /* renamed from: d */
    int f29006d;

    /* renamed from: d.a.r.h.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC7049a<T> extends AbstractC6947g<T> {
        @Override // p392d.p393a.p399q.AbstractC6947g
        /* renamed from: a */
        boolean mo2259a(T t);
    }

    public C7048a(int i) {
        this.f29003a = i;
        Object[] objArr = new Object[i + 1];
        this.f29004b = objArr;
        this.f29005c = objArr;
    }

    /* renamed from: a */
    public void m2309a(T t) {
        int i = this.f29003a;
        int i2 = this.f29006d;
        if (i2 == i) {
            Object[] objArr = new Object[i + 1];
            this.f29005c[i] = objArr;
            this.f29005c = objArr;
            i2 = 0;
        }
        this.f29005c[i2] = t;
        this.f29006d = i2 + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0018, code lost:
        continue;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m2308b(AbstractC7049a<? super T> abstractC7049a) {
        int i = this.f29003a;
        for (Object[] objArr = this.f29004b; objArr != null; objArr = objArr[i]) {
            for (int i2 = 0; i2 < i; i2++) {
                Object obj = objArr[i2];
                if (obj == null) {
                    break;
                } else if (abstractC7049a.mo2259a(obj)) {
                    return;
                }
            }
        }
    }
}
