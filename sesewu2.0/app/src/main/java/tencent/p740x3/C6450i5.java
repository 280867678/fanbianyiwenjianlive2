package tencent.p740x3;

/* renamed from: tencent.x3.i5 */
/* loaded from: classes.dex */
public final class C6450i5 extends AbstractC6613u6 {

    /* renamed from: e */
    public static int f24321e;

    public C6450i5(AbstractC6601t6 t6Var) {
        super(t6Var);
    }

    /* renamed from: h */
    public static void m1592h(int i) {
        if (i != 0 && f24321e != i) {
            f24321e = i;
            C6555q2.m1529a().m1528b(new C6450i5(new C6467j5(i)));
        }
    }

    @Override // tencent.p740x3.AbstractC6642w6
    /* renamed from: a */
    public final EnumC6626v6 mo1464a() {
        return EnumC6626v6.APP_ORIENTATION;
    }
}
