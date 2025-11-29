package tencent.p740x3;

import java.util.Objects;

/* renamed from: tencent.x3.e0 */
/* loaded from: classes.dex */
public final class C6390e0 extends C6423g7<C6378d0> {

    /* renamed from: j */
    public C6499m7 f24200j;

    /* renamed from: k */
    public AbstractC6480k7<C6519n7> f24201k;

    /* renamed from: tencent.x3.e0$a */
    /* loaded from: classes.dex */
    public class C6391a implements AbstractC6480k7<C6519n7> {
        public C6391a() {
        }

        @Override // tencent.p740x3.AbstractC6480k7
        /* renamed from: a */
        public final void mo1472a(C6519n7 n7Var) {
            C6390e0 e0Var = C6390e0.this;
            Objects.requireNonNull(e0Var);
            Objects.requireNonNull(C6390e0.this);
            e0Var.mo1542e(new C6452i7(e0Var, new C6378d0(null, false)));
        }
    }

    /* renamed from: tencent.x3.e0$b */
    /* loaded from: classes.dex */
    public class C6392b extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC6480k7 f24203a;

        /* renamed from: b */
        public final /* synthetic */ C6378d0 f24204b;

        public C6392b(C6390e0 e0Var, AbstractC6480k7 k7Var, C6378d0 d0Var) {
            this.f24203a = k7Var;
            this.f24204b = d0Var;
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            this.f24203a.mo1472a(this.f24204b);
        }
    }

    public C6390e0(C6499m7 m7Var) {
        super("NotificationProvider");
        C6391a aVar = new C6391a();
        this.f24201k = aVar;
        this.f24200j = m7Var;
        m7Var.mo1506j(aVar);
    }

    @Override // tencent.p740x3.C6423g7
    /* renamed from: j */
    public final void mo1506j(AbstractC6480k7<C6378d0> k7Var) {
        super.mo1506j(k7Var);
        mo1542e(new C6392b(this, k7Var, new C6378d0(null, false)));
    }
}
