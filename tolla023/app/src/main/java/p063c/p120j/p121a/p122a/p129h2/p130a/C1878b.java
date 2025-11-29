package p063c.p120j.p121a.p122a.p129h2.p130a;

import com.google.android.exoplayer2.upstream.AbstractC4612l0;
import com.google.android.exoplayer2.upstream.AbstractC4649o;

/* renamed from: c.j.a.a.h2.a.b */
/* loaded from: classes.dex */
public final class C1878b implements AbstractC4649o.AbstractC4650a {

    /* renamed from: a */
    private final AbstractC4612l0 f7975a;

    public C1878b(AbstractC4612l0 abstractC4612l0) {
        this.f7975a = abstractC4612l0;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o.AbstractC4650a
    /* renamed from: a */
    public C1877a mo27661createDataSource() {
        C1877a c1877a = new C1877a();
        AbstractC4612l0 abstractC4612l0 = this.f7975a;
        if (abstractC4612l0 != null) {
            c1877a.mo11857d(abstractC4612l0);
        }
        return c1877a;
    }
}
