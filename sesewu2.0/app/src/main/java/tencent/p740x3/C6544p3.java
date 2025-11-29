package tencent.p740x3;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Locale;
import java.util.concurrent.locks.ReentrantLock;
import tencent.p676v1.C5708a;
import tencent.p740x3.AbstractC6587s3;
import tencent.p740x3.C6506n2;
import tencent.p740x3.C6537p0;
import tencent.p740x3.C6646x2;

/* renamed from: tencent.x3.p3 */
/* loaded from: classes.dex */
public final class C6544p3 extends C6543p2 implements AbstractC6587s3 {

    /* renamed from: k */
    public static BufferedOutputStream f24536k;

    /* renamed from: l */
    public static int f24537l;

    /* renamed from: i */
    public C6574r3 f24538i;

    /* renamed from: j */
    public ReentrantLock f24539j = new ReentrantLock(true);

    /* renamed from: tencent.x3.p3$a */
    /* loaded from: classes.dex */
    public class C6545a extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC6642w6 f24540a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC6587s3.AbstractC6588a f24541b;

        public C6545a(AbstractC6642w6 w6Var, AbstractC6587s3.AbstractC6588a aVar) {
            this.f24540a = w6Var;
            this.f24541b = aVar;
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            C6544p3.this.f24539j.lock();
            try {
                C6544p3.m1538j(C6544p3.this, this.f24540a);
                AbstractC6587s3.AbstractC6588a aVar = this.f24541b;
                if (aVar != null) {
                    C6646x2.C6647a.C6648a aVar2 = (C6646x2.C6647a.C6648a) aVar;
                    C6646x2.this.f24186j = 3;
                    ((C6544p3) C6646x2.this.f24813m).m1534n();
                    C6646x2.this.f24186j = 4;
                    C6646x2.this.m1609n();
                }
            } finally {
                C6544p3.this.f24539j.unlock();
            }
        }
    }

    /* renamed from: tencent.x3.p3$b */
    /* loaded from: classes.dex */
    public class C6546b extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC6642w6 f24543a;

        public C6546b(AbstractC6642w6 w6Var) {
            this.f24543a = w6Var;
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            C6544p3.this.f24539j.lock();
            try {
                C6544p3.m1538j(C6544p3.this, this.f24543a);
            } finally {
                C6544p3.this.f24539j.unlock();
            }
        }
    }

    public C6544p3() {
        super("BufferedFrameAppender", C6506n2.m1565a(C6506n2.EnumC6508b.CORE));
        this.f24538i = null;
        this.f24538i = new C6574r3();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m1538j(tencent.p740x3.C6544p3 r10, tencent.p740x3.AbstractC6642w6 r11) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p740x3.C6544p3.m1538j(tencent.x3.p3, tencent.x3.w6):void");
    }

    /* renamed from: a */
    public final void m1539a() {
        this.f24539j.lock();
        try {
            f24537l = 0;
            C5708a.m2891i(f24536k);
            f24536k = null;
        } finally {
            this.f24539j.unlock();
        }
    }

    /* renamed from: k */
    public final void m1537k(AbstractC6642w6 w6Var) {
        String str = "Appending Frame:" + w6Var.mo1464a();
        mo1541f(new C6546b(w6Var));
    }

    /* renamed from: l */
    public final void m1536l(AbstractC6642w6 w6Var, AbstractC6587s3.AbstractC6588a aVar) {
        String str = "Appending Frame:" + w6Var.mo1464a();
        mo1542e(new C6545a(w6Var, aVar));
    }

    /* renamed from: m */
    public final boolean m1535m(String str, String str2) {
        IOException e;
        this.f24539j.lock();
        boolean z = true;
        try {
            try {
                File file = new File(str, str2);
                if (!file.exists() && !C6462j2.m1585a(file)) {
                    throw new IOException("Frame file: Error creating directory for :" + file.getAbsolutePath());
                }
                f24536k = new BufferedOutputStream(new FileOutputStream(file, true));
            } finally {
                this.f24539j.unlock();
            }
        } catch (IOException e2) {
            e = e2;
            z = false;
        }
        try {
            f24537l = 0;
        } catch (IOException e3) {
            e = e3;
            e.getMessage();
            return z;
        }
        return z;
    }

    /* renamed from: n */
    public final void m1534n() {
        this.f24539j.lock();
        try {
            if (m1533o()) {
                m1539a();
            }
            C6670y6 y6Var = new C6670y6(C5708a.m2930E(), "currentFile");
            File file = new File(y6Var.f24873a, y6Var.f24874b);
            if (C6556q3.m1527a(file) != C6537p0.EnumC6539b.SUCCEED) {
                synchronized (C6537p0.m1545a()) {
                }
                file.delete();
            } else {
                C6670y6 y6Var2 = new C6670y6(C5708a.m2865v(), String.format(Locale.US, "completed-%d", Long.valueOf(System.currentTimeMillis())));
                if (C5708a.m2877p(y6Var, y6Var2) && C5708a.m2875q(y6Var.f24873a, y6Var.f24874b, y6Var2.f24873a, y6Var2.f24874b) && C6682z6.m1461b(y6Var, y6Var2)) {
                    C6682z6.m1462a(y6Var);
                }
            }
        } finally {
            this.f24539j.unlock();
        }
    }

    /* renamed from: o */
    public final boolean m1533o() {
        return f24536k != null;
    }
}
