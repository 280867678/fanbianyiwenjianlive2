package tencent.p740x3;

import tencent.p740x3.C6533o7;

/* renamed from: tencent.x3.q4 */
/* loaded from: classes.dex */
public final class C6557q4 implements AbstractC6480k7<C6533o7> {

    /* renamed from: tencent.x3.q4$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C6558a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f24558a;

        static {
            int[] iArr = new int[((int[]) C6533o7.EnumC6534a.f24499a.clone()).length];
            f24558a = iArr;
            try {
                iArr[2] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24558a[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24558a[0] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // tencent.p740x3.AbstractC6480k7
    /* renamed from: a */
    public final void mo1472a(C6533o7 o7Var) {
        int i = C6558a.f24558a[o7Var.f24498a - 1];
        if (i == 1) {
            C6555q2.m1529a().m1528b(new C6598t3(new C6610u3()));
        } else if (i == 2) {
            C6555q2.m1529a().m1528b(new C6497m5(new C6517n5(true)));
        } else if (i == 3) {
            C6555q2.m1529a().m1528b(new C6497m5(new C6517n5(false)));
        }
    }
}
