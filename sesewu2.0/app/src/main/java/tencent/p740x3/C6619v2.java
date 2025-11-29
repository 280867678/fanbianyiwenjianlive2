package tencent.p740x3;

/* renamed from: tencent.x3.v2 */
/* loaded from: classes.dex */
public final class C6619v2 extends AbstractC6381d3 implements AbstractC6664y2 {

    /* renamed from: tencent.x3.v2$a */
    /* loaded from: classes.dex */
    public class C6620a extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC6642w6 f24706a;

        public C6620a(AbstractC6642w6 w6Var) {
            this.f24706a = w6Var;
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            C6619v2.this.m1608o(this.f24706a);
        }
    }

    public C6619v2(AbstractC6664y2 y2Var) {
        super("BufferModule", y2Var);
    }

    @Override // tencent.p740x3.AbstractC6381d3
    /* renamed from: k */
    public final void mo1486k(AbstractC6642w6 w6Var) {
        mo1542e(new C6620a(w6Var));
    }
}
