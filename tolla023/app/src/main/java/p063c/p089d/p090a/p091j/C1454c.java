package p063c.p089d.p090a.p091j;

import java.io.IOException;
import p451h.AbstractC7656d0;
import p451h.C7924y;
import p466i.AbstractC7932a0;
import p466i.AbstractC7953g;
import p466i.AbstractC7958k;
import p466i.C7949f;
import p466i.C7964q;

/* renamed from: c.d.a.j.c */
/* loaded from: classes.dex */
public class C1454c extends AbstractC7656d0 {

    /* renamed from: b */
    private AbstractC7656d0 f6839b;

    /* renamed from: c */
    private AbstractC1456b f6840c;

    /* renamed from: d */
    private long f6841d;

    /* renamed from: c.d.a.j.c$a */
    /* loaded from: classes.dex */
    private final class C1455a extends AbstractC7958k {

        /* renamed from: b */
        private long f6842b = 0;

        C1455a(AbstractC7932a0 abstractC7932a0) {
            super(abstractC7932a0);
        }

        @Override // p466i.AbstractC7958k, p466i.AbstractC7932a0
        /* renamed from: q */
        public void mo566q(C7949f c7949f, long j) {
            super.mo566q(c7949f, j);
            this.f6842b += j;
            C1454c.this.f6840c.mo5574a(this.f6842b, C1454c.this.mo317a());
        }
    }

    /* renamed from: c.d.a.j.c$b */
    /* loaded from: classes.dex */
    public interface AbstractC1456b {
        /* renamed from: a */
        void mo5574a(long j, long j2);
    }

    public C1454c(AbstractC7656d0 abstractC7656d0, AbstractC1456b abstractC1456b) {
        this.f6839b = abstractC7656d0;
        this.f6840c = abstractC1456b;
    }

    @Override // p451h.AbstractC7656d0
    /* renamed from: a */
    public long mo317a() {
        try {
            if (this.f6841d == 0) {
                this.f6841d = this.f6839b.mo317a();
            }
            return this.f6841d;
        } catch (IOException e) {
            e.printStackTrace();
            return -1L;
        }
    }

    @Override // p451h.AbstractC7656d0
    /* renamed from: b */
    public C7924y mo316b() {
        return this.f6839b.mo316b();
    }

    @Override // p451h.AbstractC7656d0
    /* renamed from: i */
    public void mo315i(AbstractC7953g abstractC7953g) {
        AbstractC7953g m604c = C7964q.m604c(new C1455a(abstractC7953g));
        this.f6839b.mo315i(m604c);
        m604c.flush();
    }
}
