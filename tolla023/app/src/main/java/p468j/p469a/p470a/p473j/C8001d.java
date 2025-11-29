package p468j.p469a.p470a.p473j;

import org.greenrobot.greendao.database.AbstractC8188a;
import p468j.p469a.p470a.AbstractC7981a;

/* renamed from: j.a.a.j.d */
/* loaded from: classes2.dex */
public class C8001d<T> extends AbstractC7998a<T> {

    /* renamed from: f */
    private final C8003b<T> f31260f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j.a.a.j.d$b */
    /* loaded from: classes2.dex */
    public static final class C8003b<T2> extends AbstractC7999b<T2, C8001d<T2>> {
        private C8003b(AbstractC7981a<T2, ?> abstractC7981a, String str, String[] strArr) {
            super(abstractC7981a, str, strArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p468j.p469a.p470a.p473j.AbstractC7999b
        /* renamed from: d */
        public C8001d<T2> mo429a() {
            return new C8001d<>(this, this.f31255b, this.f31254a, (String[]) this.f31256c.clone());
        }
    }

    private C8001d(C8003b<T> c8003b, AbstractC7981a<T, ?> abstractC7981a, String str, String[] strArr) {
        super(abstractC7981a, str, strArr);
        this.f31260f = c8003b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static <T2> C8001d<T2> m435c(AbstractC7981a<T2, ?> abstractC7981a, String str, Object[] objArr) {
        return new C8003b(abstractC7981a, str, AbstractC7998a.m438b(objArr)).m437b();
    }

    /* renamed from: d */
    public void m434d() {
        m439a();
        AbstractC8188a m494g = this.f31249a.m494g();
        if (m494g.mo112h()) {
            this.f31249a.m494g().mo113g(this.f31251c, this.f31252d);
            return;
        }
        m494g.mo119a();
        try {
            this.f31249a.m494g().mo113g(this.f31251c, this.f31252d);
            m494g.mo115e();
        } finally {
            m494g.mo111i();
        }
    }
}
