package tencent.p740x3;

import tencent.p676v1.C5708a;
import tencent.p740x3.C6506n2;

/* renamed from: tencent.x3.b7 */
/* loaded from: classes.dex */
public final class C6355b7 extends C6543p2 implements AbstractC6343a7 {

    /* renamed from: i */
    public FileObserverC6388d7 f24142i = null;

    /* renamed from: j */
    public AbstractC6652x6 f24143j;

    /* renamed from: tencent.x3.b7$a */
    /* loaded from: classes.dex */
    public class C6356a extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC6343a7 f24144a;

        public C6356a(AbstractC6343a7 a7Var) {
            this.f24144a = a7Var;
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            C6355b7.this.f24142i = new FileObserverC6388d7(C5708a.m2865v(), this.f24144a);
            C6355b7.this.f24142i.startWatching();
        }
    }

    public C6355b7(AbstractC6652x6 x6Var) {
        super("VNodeFileProcessor", C6506n2.m1565a(C6506n2.EnumC6508b.DATA_PROCESSOR));
        this.f24143j = x6Var;
    }
}
