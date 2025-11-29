package p063c.p118i.p119a.p120a.p127h2.p128a;

import com.google.android.exoplayer2.upstream.AbstractC4539l0;
import com.google.android.exoplayer2.upstream.AbstractC4576o;

/* renamed from: c.i.a.a.h2.a.b */
/* loaded from: classes.dex */
public final class C1854b implements AbstractC4576o.AbstractC4577a {

    /* renamed from: a */
    private final AbstractC4539l0 f7947a;

    public C1854b(AbstractC4539l0 abstractC4539l0) {
        this.f7947a = abstractC4539l0;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o.AbstractC4577a
    /* renamed from: a */
    public C1853a mo26626createDataSource() {
        C1853a c1853a = new C1853a();
        AbstractC4539l0 abstractC4539l0 = this.f7947a;
        if (abstractC4539l0 != null) {
            c1853a.mo10947d(abstractC4539l0);
        }
        return c1853a;
    }
}
