package tencent.p740x3;

import java.util.HashSet;
import java.util.Set;
import tencent.p740x3.C6506n2;

/* renamed from: tencent.x3.g7 */
/* loaded from: classes.dex */
public class C6423g7<T> extends C6543p2 {

    /* renamed from: i */
    public Set<AbstractC6480k7<T>> f24247i;

    /* renamed from: tencent.x3.g7$a */
    /* loaded from: classes.dex */
    public class C6424a extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC6480k7 f24248a;

        public C6424a(AbstractC6480k7 k7Var) {
            this.f24248a = k7Var;
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            C6423g7.this.f24247i.add(this.f24248a);
        }
    }

    public C6423g7(String str) {
        super(str, C6506n2.m1565a(C6506n2.EnumC6508b.PROVIDER));
        this.f24247i = null;
        this.f24247i = new HashSet();
    }

    /* renamed from: j */
    public void mo1506j(AbstractC6480k7<T> k7Var) {
        if (k7Var != null) {
            mo1542e(new C6424a(k7Var));
        }
    }
}
