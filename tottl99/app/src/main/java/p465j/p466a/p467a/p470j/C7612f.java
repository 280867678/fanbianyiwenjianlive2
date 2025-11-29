package p465j.p466a.p467a.p470j;

import java.util.List;
import p465j.p466a.p467a.AbstractC7588a;

/* renamed from: j.a.a.j.f */
/* loaded from: classes2.dex */
public class C7612f<T> extends AbstractC7607c<T> {

    /* renamed from: h */
    private final C7614b<T> f27546h;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j.a.a.j.f$b */
    /* loaded from: classes2.dex */
    public static final class C7614b<T2> extends AbstractC7606b<T2, C7612f<T2>> {

        /* renamed from: e */
        private final int f27547e;

        /* renamed from: f */
        private final int f27548f;

        C7614b(AbstractC7588a<T2, ?> abstractC7588a, String str, String[] strArr, int i, int i2) {
            super(abstractC7588a, str, strArr);
            this.f27547e = i;
            this.f27548f = i2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p465j.p466a.p467a.p470j.AbstractC7606b
        /* renamed from: d */
        public C7612f<T2> mo26223a() {
            return new C7612f<>(this, this.f27534b, this.f27533a, (String[]) this.f27535c.clone(), this.f27547e, this.f27548f);
        }
    }

    private C7612f(C7614b<T> c7614b, AbstractC7588a<T, ?> abstractC7588a, String str, String[] strArr, int i, int i2) {
        super(abstractC7588a, str, strArr, i, i2);
        this.f27546h = c7614b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static <T2> C7612f<T2> m32376c(AbstractC7588a<T2, ?> abstractC7588a, String str, Object[] objArr, int i, int i2) {
        return new C7614b(abstractC7588a, str, AbstractC7605a.m32367b(objArr), i, i2).mo26224b();
    }

    /* renamed from: d */
    public List<T> mo26228d() {
        mo26222a();
        return this.f27529b.mo26155a(this.f27528a.mo26141g().mo26470f(this.f27530c, this.f27531d));
    }

    /* renamed from: e */
    public T mo26229e() {
        mo26222a();
        return this.f27529b.mo26156b(this.f27528a.mo26141g().mo26470f(this.f27530c, this.f27531d));
    }
}
