package p393d.p394a.p401r.p412h;

import p393d.p394a.p400q.AbstractC6920g;

/* renamed from: d.a.r.h.a */
/* loaded from: classes2.dex */
public class C7021a<T> {

    /* renamed from: a */
    final int f26154a;

    /* renamed from: b */
    final Object[] f26155b;

    /* renamed from: c */
    Object[] f26156c;

    /* renamed from: d */
    int f26157d;

    /* renamed from: d.a.r.h.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC7022a<T> extends AbstractC6920g<T> {
        @Override // p393d.p394a.p400q.AbstractC6920g
        /* renamed from: a */
        boolean mo10719a(T t);
    }

    public C7021a(int i) {
        this.f26154a = i;
        Object[] objArr = new Object[i + 1];
        this.f26155b = objArr;
        this.f26156c = objArr;
    }

    /* renamed from: a */
    public void mo24737a(T t) {
        int i = this.f26154a;
        int i2 = this.f26157d;
        if (i2 == i) {
            Object[] objArr = new Object[i + 1];
            this.f26156c[i] = objArr;
            this.f26156c = objArr;
            i2 = 0;
        }
        this.f26156c[i2] = t;
        this.f26157d = i2 + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0018, code lost:
        continue;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo24738b(AbstractC7022a<? super T> abstractC7022a) {
        int i = this.f26154a;
        for (Object[] objArr = this.f26155b; objArr != null; objArr = objArr[i]) {
            for (int i2 = 0; i2 < i; i2++) {
                Object obj = objArr[i2];
                if (obj == null) {
                    break;
                } else if (abstractC7022a.mo10719a(obj)) {
                    return;
                }
            }
        }
    }
}
