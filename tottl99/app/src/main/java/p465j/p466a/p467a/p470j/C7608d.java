package p465j.p466a.p467a.p470j;

import org.greenrobot.greendao.database.AbstractC7784a;
import p465j.p466a.p467a.AbstractC7588a;

/* renamed from: j.a.a.j.d */
/* loaded from: classes2.dex */
public class C7608d<T> extends AbstractC7605a<T> {

    /* renamed from: f */
    private final C7610b<T> f27539f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j.a.a.j.d$b */
    /* loaded from: classes2.dex */
    public static final class C7610b<T2> extends AbstractC7606b<T2, C7608d<T2>> {
        private C7610b(AbstractC7588a<T2, ?> abstractC7588a, String str, String[] strArr) {
            super(abstractC7588a, str, strArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p465j.p466a.p467a.p470j.AbstractC7606b
        /* renamed from: d */
        public C7608d<T2> mo26223a() {
            return new C7608d<>(this, this.f27534b, this.f27533a, (String[]) this.f27535c.clone());
        }
    }

    private C7608d(C7610b<T> c7610b, AbstractC7588a<T, ?> abstractC7588a, String str, String[] strArr) {
        super(abstractC7588a, str, strArr);
        this.f27539f = c7610b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static <T2> C7608d<T2> m32372c(AbstractC7588a<T2, ?> abstractC7588a, String str, Object[] objArr) {
        return new C7610b(abstractC7588a, str, AbstractC7605a.m32367b(objArr)).mo26224b();
    }

    /* renamed from: d */
    public void mo26226d() {
        mo26222a();
        AbstractC7784a mo26141g = this.f27528a.mo26141g();
        if (mo26141g.mo26472h()) {
            this.f27528a.mo26141g().mo26471g(this.f27530c, this.f27531d);
            return;
        }
        mo26141g.mo26465a();
        try {
            this.f27528a.mo26141g().mo26471g(this.f27530c, this.f27531d);
            mo26141g.mo26469e();
        } finally {
            mo26141g.mo26473i();
        }
    }
}
