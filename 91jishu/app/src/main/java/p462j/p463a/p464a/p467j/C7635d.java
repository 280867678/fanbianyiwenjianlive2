package p462j.p463a.p464a.p467j;

import org.greenrobot.greendao.database.AbstractC7812a;
import p462j.p463a.p464a.AbstractC7615a;

/* renamed from: j.a.a.j.d */
/* loaded from: classes2.dex */
public class C7635d<T> extends AbstractC7632a<T> {

    /* renamed from: f */
    private final C7637b<T> f30388f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j.a.a.j.d$b */
    /* loaded from: classes2.dex */
    public static final class C7637b<T2> extends AbstractC7633b<T2, C7635d<T2>> {
        private C7637b(AbstractC7615a<T2, ?> abstractC7615a, String str, String[] strArr) {
            super(abstractC7615a, str, strArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p462j.p463a.p464a.p467j.AbstractC7633b
        /* renamed from: d */
        public C7635d<T2> mo397a() {
            return new C7635d<>(this, this.f30383b, this.f30382a, (String[]) this.f30384c.clone());
        }
    }

    private C7635d(C7637b<T> c7637b, AbstractC7615a<T, ?> abstractC7615a, String str, String[] strArr) {
        super(abstractC7615a, str, strArr);
        this.f30388f = c7637b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static <T2> C7635d<T2> m403c(AbstractC7615a<T2, ?> abstractC7615a, String str, Object[] objArr) {
        return new C7637b(abstractC7615a, str, AbstractC7632a.m406b(objArr)).m405b();
    }

    /* renamed from: d */
    public void m402d() {
        m407a();
        AbstractC7812a m462g = this.f30377a.m462g();
        if (m462g.mo112h()) {
            this.f30377a.m462g().mo113g(this.f30379c, this.f30380d);
            return;
        }
        m462g.mo119a();
        try {
            this.f30377a.m462g().mo113g(this.f30379c, this.f30380d);
            m462g.mo115e();
        } finally {
            m462g.mo111i();
        }
    }
}
