package tencent.p740x3;

import java.util.Iterator;

/* renamed from: tencent.x3.i7 */
/* loaded from: classes.dex */
public final class C6452i7 extends AbstractRunnableC6484l2 {

    /* renamed from: a */
    public final /* synthetic */ Object f24323a;

    /* renamed from: b */
    public final /* synthetic */ C6423g7 f24324b;

    /* renamed from: tencent.x3.i7$a */
    /* loaded from: classes.dex */
    public class C6453a extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC6480k7 f24325a;

        public C6453a(AbstractC6480k7 k7Var) {
            this.f24325a = k7Var;
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            this.f24325a.mo1472a(C6452i7.this.f24323a);
        }
    }

    public C6452i7(C6423g7 g7Var, Object obj) {
        this.f24324b = g7Var;
        this.f24323a = obj;
    }

    @Override // tencent.p740x3.AbstractRunnableC6484l2
    /* renamed from: a */
    public final void mo1479a() {
        Iterator it = this.f24324b.f24247i.iterator();
        while (it.hasNext()) {
            this.f24324b.mo1542e(new C6453a((AbstractC6480k7) it.next()));
        }
    }
}
