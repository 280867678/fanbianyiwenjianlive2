package tencent.p740x3;

/* renamed from: tencent.x3.r0 */
/* loaded from: classes.dex */
public final class C6563r0 extends C6423g7<C6552q0> {

    /* renamed from: o */
    public static final /* synthetic */ int f24565o = 0;

    /* renamed from: j */
    public C6503n f24566j;

    /* renamed from: k */
    public C6456j0 f24567k;

    /* renamed from: l */
    public C6520o f24568l;

    /* renamed from: m */
    public AbstractC6480k7<C6445i0> f24569m;

    /* renamed from: n */
    public AbstractC6480k7<C6503n> f24570n = new C6566b();

    /* renamed from: tencent.x3.r0$a */
    /* loaded from: classes.dex */
    public class C6564a implements AbstractC6480k7<C6445i0> {

        /* renamed from: tencent.x3.r0$a$a */
        /* loaded from: classes.dex */
        public class C6565a extends AbstractRunnableC6484l2 {

            /* renamed from: a */
            public final /* synthetic */ C6445i0 f24572a;

            public C6565a(C6445i0 i0Var) {
                this.f24572a = i0Var;
            }

            @Override // tencent.p740x3.AbstractRunnableC6484l2
            /* renamed from: a */
            public final void mo1479a() {
                C6552q0 q0Var;
                if (this.f24572a.f24311e.equals(EnumC6504n0.SESSION_START)) {
                    q0Var = new C6552q0(true, C6563r0.this.f24566j);
                } else {
                    q0Var = new C6552q0(false, C6563r0.this.f24566j);
                }
                C6563r0 r0Var = C6563r0.this;
                int i = C6563r0.f24565o;
                r0Var.mo1542e(new C6452i7(r0Var, q0Var));
            }
        }

        public C6564a() {
        }

        @Override // tencent.p740x3.AbstractC6480k7
        /* renamed from: a */
        public final /* synthetic */ void mo1472a(C6445i0 i0Var) {
            C6563r0.this.mo1542e(new C6565a(i0Var));
        }
    }

    /* renamed from: tencent.x3.r0$b */
    /* loaded from: classes.dex */
    public class C6566b implements AbstractC6480k7<C6503n> {

        /* renamed from: tencent.x3.r0$b$a */
        /* loaded from: classes.dex */
        public class C6567a extends AbstractRunnableC6484l2 {

            /* renamed from: a */
            public final /* synthetic */ C6503n f24575a;

            public C6567a(C6503n nVar) {
                this.f24575a = nVar;
            }

            @Override // tencent.p740x3.AbstractRunnableC6484l2
            /* renamed from: a */
            public final void mo1479a() {
                C6563r0.this.f24566j = this.f24575a;
            }
        }

        public C6566b() {
        }

        @Override // tencent.p740x3.AbstractC6480k7
        /* renamed from: a */
        public final /* synthetic */ void mo1472a(C6503n nVar) {
            C6563r0.this.mo1542e(new C6567a(nVar));
        }
    }

    public C6563r0(C6456j0 j0Var, C6520o oVar) {
        super("SessionPropertyProvider");
        C6564a aVar = new C6564a();
        this.f24569m = aVar;
        this.f24567k = j0Var;
        j0Var.mo1506j(aVar);
        this.f24568l = oVar;
        oVar.mo1506j(this.f24570n);
    }
}
