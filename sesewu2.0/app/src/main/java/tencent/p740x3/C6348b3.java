package tencent.p740x3;

import java.util.ArrayList;
import java.util.List;
import tencent.p740x3.AbstractC6664y2;

/* renamed from: tencent.x3.b3 */
/* loaded from: classes.dex */
public final class C6348b3 extends AbstractC6381d3 {

    /* renamed from: m */
    public List<AbstractC6494m3> f24132m;

    /* renamed from: n */
    public AbstractC6485l3 f24133n = new C6350b();

    /* renamed from: tencent.x3.b3$a */
    /* loaded from: classes.dex */
    public class C6349a extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC6642w6 f24134a;

        public C6349a(AbstractC6642w6 w6Var) {
            this.f24134a = w6Var;
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            C6348b3.m1614p(C6348b3.this, this.f24134a);
            C6348b3.this.m1608o(this.f24134a);
        }
    }

    /* renamed from: tencent.x3.b3$b */
    /* loaded from: classes.dex */
    public class C6350b implements AbstractC6485l3 {
        public C6350b() {
        }
    }

    /* renamed from: tencent.x3.b3$c */
    /* loaded from: classes.dex */
    public class C6351c extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC6642w6 f24137a;

        public C6351c(AbstractC6642w6 w6Var) {
            this.f24137a = w6Var;
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            C6348b3.m1614p(C6348b3.this, this.f24137a);
        }
    }

    public C6348b3(AbstractC6664y2 y2Var) {
        super("PolicyModule", y2Var);
        ArrayList arrayList = new ArrayList();
        this.f24132m = arrayList;
        arrayList.add(new C6511n3(this.f24133n));
    }

    /* renamed from: p */
    public static /* synthetic */ void m1614p(C6348b3 b3Var, AbstractC6642w6 w6Var) {
        for (AbstractC6494m3 m3Var : b3Var.f24132m) {
            m3Var.mo1564a(w6Var);
        }
    }

    @Override // tencent.p740x3.AbstractC6381d3, tencent.p740x3.AbstractC6664y2
    /* renamed from: a */
    public final AbstractC6664y2.EnumC6665a mo1474a(AbstractC6642w6 w6Var) {
        mo1542e(new C6351c(w6Var));
        AbstractC6664y2.EnumC6665a aVar = AbstractC6664y2.EnumC6665a.ERROR;
        AbstractC6664y2 y2Var = this.f24185i;
        return y2Var != null ? y2Var.mo1474a(w6Var) : aVar;
    }

    @Override // tencent.p740x3.AbstractC6381d3
    /* renamed from: k */
    public final void mo1486k(AbstractC6642w6 w6Var) {
        mo1542e(new C6349a(w6Var));
    }
}
