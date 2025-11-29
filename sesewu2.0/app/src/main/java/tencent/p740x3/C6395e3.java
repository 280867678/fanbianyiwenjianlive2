package tencent.p740x3;

import tencent.p740x3.AbstractC6381d3;

/* renamed from: tencent.x3.e3 */
/* loaded from: classes.dex */
public final class C6395e3 extends AbstractRunnableC6484l2 {

    /* renamed from: a */
    public final /* synthetic */ AbstractC6381d3.C6383b f24208a;

    /* renamed from: tencent.x3.e3$a */
    /* loaded from: classes.dex */
    public class C6396a extends AbstractRunnableC6484l2 {
        public C6396a() {
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            AbstractC6678z2 z2Var = AbstractC6381d3.this.f24188l;
            if (z2Var != null) {
                AbstractC6381d3.C6383b bVar = (AbstractC6381d3.C6383b) z2Var;
                AbstractC6381d3.this.mo1542e(new C6395e3(bVar));
            }
        }
    }

    public C6395e3(AbstractC6381d3.C6383b bVar) {
        this.f24208a = bVar;
    }

    @Override // tencent.p740x3.AbstractRunnableC6484l2
    /* renamed from: a */
    public final void mo1479a() {
        AbstractC6381d3.this.m1609n();
        AbstractC6381d3.this.f24186j = 4;
        AbstractC6381d3.this.mo1542e(new C6396a());
    }
}
