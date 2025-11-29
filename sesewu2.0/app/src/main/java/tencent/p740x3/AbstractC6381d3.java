package tencent.p740x3;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import tencent.p740x3.AbstractC6664y2;
import tencent.p740x3.C6506n2;

/* renamed from: tencent.x3.d3 */
/* loaded from: classes.dex */
public abstract class AbstractC6381d3 extends C6543p2 implements AbstractC6664y2 {

    /* renamed from: i */
    public AbstractC6664y2 f24185i;

    /* renamed from: j */
    public volatile int f24186j;

    /* renamed from: k */
    public Queue<AbstractC6642w6> f24187k = new ConcurrentLinkedQueue();

    /* renamed from: l */
    public AbstractC6678z2 f24188l;

    /* renamed from: tencent.x3.d3$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C6382a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f24189a;

        static {
            int[] iArr = new int[((int[]) EnumC6384c.f24191a.clone()).length];
            f24189a = iArr;
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24189a[4] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24189a[1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24189a[2] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24189a[3] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: tencent.x3.d3$b */
    /* loaded from: classes.dex */
    public class C6383b implements AbstractC6678z2 {
        public C6383b(byte b) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
    /* renamed from: tencent.x3.d3$c */
    /* loaded from: classes.dex */
    public static final class EnumC6384c extends Enum<EnumC6384c> {

        /* renamed from: a */
        public static final /* synthetic */ int[] f24191a = {1, 2, 3, 4, 5};
    }

    public AbstractC6381d3(String str, AbstractC6664y2 y2Var) {
        super(str, C6506n2.m1565a(C6506n2.EnumC6508b.CORE));
        this.f24186j = 1;
        this.f24185i = y2Var;
        this.f24186j = 2;
    }

    /* renamed from: a */
    public AbstractC6664y2.EnumC6665a mo1474a(AbstractC6642w6 w6Var) {
        AbstractC6664y2.EnumC6665a aVar = AbstractC6664y2.EnumC6665a.ERROR;
        AbstractC6664y2 y2Var = this.f24185i;
        return y2Var != null ? y2Var.mo1474a(w6Var) : aVar;
    }

    /* renamed from: j */
    public final void m1611j(AbstractC6678z2 z2Var) {
        this.f24186j = 3;
        this.f24188l = z2Var;
        mo1485l();
        AbstractC6664y2 y2Var = this.f24185i;
        if (y2Var != null) {
            ((AbstractC6381d3) y2Var).m1611j(new C6383b((byte) 0));
            return;
        }
        if (z2Var != null) {
            C6383b bVar = (C6383b) z2Var;
            AbstractC6381d3.this.mo1542e(new C6395e3(bVar));
        }
        this.f24186j = 4;
    }

    /* renamed from: k */
    public abstract void mo1486k(AbstractC6642w6 w6Var);

    /* renamed from: l */
    public void mo1485l() {
    }

    /* renamed from: m */
    public final AbstractC6664y2.EnumC6665a m1610m(AbstractC6642w6 w6Var) {
        AbstractC6664y2.EnumC6665a aVar = AbstractC6664y2.EnumC6665a.ERROR;
        int i = C6382a.f24189a[this.f24186j - 1];
        if (i == 3 || i == 4) {
            AbstractC6664y2.EnumC6665a aVar2 = AbstractC6664y2.EnumC6665a.DEFERRED;
            this.f24187k.add(w6Var);
            w6Var.mo1493b();
            return aVar2;
        } else if (i != 5) {
            return aVar;
        } else {
            AbstractC6664y2.EnumC6665a aVar3 = AbstractC6664y2.EnumC6665a.QUEUED;
            mo1486k(w6Var);
            return aVar3;
        }
    }

    /* renamed from: n */
    public final void m1609n() {
        while (this.f24187k.peek() != null) {
            AbstractC6642w6 poll = this.f24187k.poll();
            poll.mo1493b();
            mo1486k(poll);
        }
    }

    /* renamed from: o */
    public final void m1608o(AbstractC6642w6 w6Var) {
        AbstractC6664y2 y2Var = this.f24185i;
        if (y2Var != null) {
            String str = "Enqueue message status for module: " + this.f24185i + " is: " + ((AbstractC6381d3) y2Var).m1610m(w6Var);
        }
    }
}
