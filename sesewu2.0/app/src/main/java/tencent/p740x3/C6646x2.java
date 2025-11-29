package tencent.p740x3;

import tencent.p676v1.C5708a;
import tencent.p740x3.AbstractC6587s3;
import tencent.p740x3.AbstractC6664y2;

/* renamed from: tencent.x3.x2 */
/* loaded from: classes.dex */
public final class C6646x2 extends AbstractC6381d3 {

    /* renamed from: m */
    public AbstractC6587s3 f24813m;

    /* renamed from: tencent.x3.x2$a */
    /* loaded from: classes.dex */
    public class C6647a extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC6642w6 f24814a;

        /* renamed from: tencent.x3.x2$a$a */
        /* loaded from: classes.dex */
        public class C6648a implements AbstractC6587s3.AbstractC6588a {
            public C6648a() {
            }
        }

        public C6647a(AbstractC6642w6 w6Var) {
            this.f24814a = w6Var;
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            if (!((C6544p3) C6646x2.this.f24813m).m1533o() && C6646x2.this.m1484p("currentFile")) {
                ((C6544p3) C6646x2.this.f24813m).m1536l(C6641w5.m1494h(), null);
            }
            if (this.f24814a.mo1464a().equals(EnumC6626v6.FLUSH_FRAME)) {
                C6646x2.this.f24186j = 3;
                this.f24814a.mo1493b();
                ((C6544p3) C6646x2.this.f24813m).m1536l(this.f24814a, new C6648a());
                return;
            }
            String str = "Adding frame " + this.f24814a.mo1464a() + ": " + this.f24814a.mo1493b();
            ((C6544p3) C6646x2.this.f24813m).m1536l(this.f24814a, null);
        }
    }

    public C6646x2() {
        super("FileWriterModule", null);
        this.f24813m = null;
        this.f24813m = new C6544p3();
    }

    @Override // tencent.p740x3.AbstractC6381d3, tencent.p740x3.AbstractC6664y2
    /* renamed from: a */
    public final AbstractC6664y2.EnumC6665a mo1474a(AbstractC6642w6 w6Var) {
        C6544p3 p3Var = new C6544p3();
        if (p3Var.m1535m(C5708a.m2930E(), "crashFile")) {
            p3Var.m1537k(w6Var);
            p3Var.m1539a();
        }
        return AbstractC6664y2.EnumC6665a.QUEUED;
    }

    @Override // tencent.p740x3.AbstractC6381d3
    /* renamed from: k */
    public final void mo1486k(AbstractC6642w6 w6Var) {
        if (this.f24186j == 3) {
            this.f24187k.add(w6Var);
            String str = "In paused state, cannot process message now. " + w6Var.mo1464a();
            return;
        }
        mo1542e(new C6647a(w6Var));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:19|(1:21)(2:22|(1:24))|25|(1:27)(1:28)|29|(2:31|(15:34|35|(2:37|(12:40|41|(1:43)|44|110|45|46|48|(1:50)(1:51)|52|(1:120)(1:(2:55|121)(7:56|108|57|(2:58|(1:1)(1:64))|65|67|119))|68))|39|41|(0)|44|110|45|46|48|(0)(0)|52|(0)(0)|68))|33|35|(0)|39|41|(0)|44|110|45|46|48|(0)(0)|52|(0)(0)|68) */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x011d, code lost:
        "Issue parsing session id into start time: ".concat(java.lang.String.valueOf(r5));
        r20 = r17;
        r14 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01e7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02c4  */
    @Override // tencent.p740x3.AbstractC6381d3
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo1485l() {
        /*
            Method dump skipped, instructions count: 749
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p740x3.C6646x2.mo1485l():void");
    }

    /* renamed from: p */
    public final boolean m1484p(String str) {
        if (((C6544p3) this.f24813m).m1533o()) {
            ((C6544p3) this.f24813m).m1539a();
        }
        return ((C6544p3) this.f24813m).m1535m(C5708a.m2930E(), str);
    }
}
