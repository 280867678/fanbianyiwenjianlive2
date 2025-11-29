package p462j.p463a.p464a.p467j;

import java.util.List;
import p462j.p463a.p464a.AbstractC7615a;

/* renamed from: j.a.a.j.f */
/* loaded from: classes2.dex */
public class C7639f<T> extends AbstractC7634c<T> {

    /* renamed from: h */
    private final C7641b<T> f30395h;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j.a.a.j.f$b */
    /* loaded from: classes2.dex */
    public static final class C7641b<T2> extends AbstractC7633b<T2, C7639f<T2>> {

        /* renamed from: e */
        private final int f30396e;

        /* renamed from: f */
        private final int f30397f;

        C7641b(AbstractC7615a<T2, ?> abstractC7615a, String str, String[] strArr, int i, int i2) {
            super(abstractC7615a, str, strArr);
            this.f30396e = i;
            this.f30397f = i2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p462j.p463a.p464a.p467j.AbstractC7633b
        /* renamed from: d */
        public C7639f<T2> mo397a() {
            return new C7639f<>(this, this.f30383b, this.f30382a, (String[]) this.f30384c.clone(), this.f30396e, this.f30397f);
        }
    }

    private C7639f(C7641b<T> c7641b, AbstractC7615a<T, ?> abstractC7615a, String str, String[] strArr, int i, int i2) {
        super(abstractC7615a, str, strArr, i, i2);
        this.f30395h = c7641b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static <T2> C7639f<T2> m400c(AbstractC7615a<T2, ?> abstractC7615a, String str, Object[] objArr, int i, int i2) {
        return new C7641b(abstractC7615a, str, AbstractC7632a.m406b(objArr), i, i2).m405b();
    }

    /* renamed from: d */
    public List<T> m399d() {
        m407a();
        return this.f30378b.m439a(this.f30377a.m462g().mo114f(this.f30379c, this.f30380d));
    }

    /* renamed from: e */
    public T m398e() {
        m407a();
        return this.f30378b.m438b(this.f30377a.m462g().mo114f(this.f30379c, this.f30380d));
    }
}
