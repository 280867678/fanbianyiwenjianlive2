package p063c.p118i.p119a.p120a.p127h2.p128a;

import com.google.android.exoplayer2.upstream.AbstractC4517l0;
import com.google.android.exoplayer2.upstream.AbstractC4554o;

/* renamed from: c.i.a.a.h2.a.b */
/* loaded from: classes.dex */
public final class C1836b implements AbstractC4554o.AbstractC4555a {

    /* renamed from: a */
    private final AbstractC4517l0 f7941a;

    public C1836b(AbstractC4517l0 abstractC4517l0) {
        this.f7941a = abstractC4517l0;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o.AbstractC4555a
    /* renamed from: a */
    public C1835a mo33091createDataSource() {
        C1835a c1835a = new C1835a();
        AbstractC4517l0 abstractC4517l0 = this.f7941a;
        if (abstractC4517l0 != null) {
            c1835a.mo8484d(abstractC4517l0);
        }
        return c1835a;
    }
}
