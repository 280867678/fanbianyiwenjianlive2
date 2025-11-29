package tencent.p740x3;

import tencent.p676v1.C5708a;

/* renamed from: tencent.x3.w5 */
/* loaded from: classes.dex */
public final class C6641w5 extends AbstractC6613u6 {
    public C6641w5(AbstractC6601t6 t6Var) {
        super(t6Var);
    }

    /* renamed from: h */
    public static C6641w5 m1494h() {
        long u = C5708a.m2867u("frame.counter", 0L) + 1;
        C5708a.m2885l("frame.counter", u);
        return new C6641w5(new C6651x5(u));
    }

    @Override // tencent.p740x3.AbstractC6642w6
    /* renamed from: a */
    public final EnumC6626v6 mo1464a() {
        return EnumC6626v6.FRAME_COUNTER;
    }
}
