package tencent.p740x3;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: tencent.x3.v3 */
/* loaded from: classes.dex */
public final class C6621v3 extends AbstractC6613u6 {

    /* renamed from: e */
    public static final AtomicInteger f24708e = new AtomicInteger(0);

    /* renamed from: tencent.x3.v3$a */
    /* loaded from: classes.dex */
    public enum EnumC6622a {
        RECOVERABLE_ERROR(1),
        CAUGHT_EXCEPTION(2),
        UNRECOVERABLE_CRASH(3);
        

        /* renamed from: d */
        public int f24713d;

        EnumC6622a(int i) {
            this.f24713d = i;
        }
    }

    /* renamed from: tencent.x3.v3$b */
    /* loaded from: classes.dex */
    public enum EnumC6623b {
        NO_LOG(0),
        ANDROID_LOG_ATTACHED(2),
        NATIVE_CRASH_ATTACHED(3);
        

        /* renamed from: d */
        public int f24718d;

        EnumC6623b(int i) {
            this.f24718d = i;
        }
    }

    public C6621v3(AbstractC6601t6 t6Var) {
        super(t6Var);
    }

    @Override // tencent.p740x3.AbstractC6642w6
    /* renamed from: a */
    public final EnumC6626v6 mo1464a() {
        return EnumC6626v6.ANALYTICS_ERROR;
    }
}
