package tencent.p712w6;

import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: tencent.w6.e */
/* loaded from: classes.dex */
public interface BandwidthMeter {

    /* compiled from: BandwidthMeter.java */
    /* renamed from: tencent.w6.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC6122a {

        /* compiled from: BandwidthMeter.java */
        /* renamed from: tencent.w6.e$a$a */
        /* loaded from: classes.dex */
        public static final class C6123a {

            /* renamed from: a */
            public final CopyOnWriteArrayList<C6124a> f23446a = new CopyOnWriteArrayList<>();

            /* compiled from: BandwidthMeter.java */
            /* renamed from: tencent.w6.e$a$a$a */
            /* loaded from: classes.dex */
            public static final class C6124a {

                /* renamed from: a */
                public final Handler f23447a;

                /* renamed from: b */
                public final AbstractC6122a f23448b;

                /* renamed from: c */
                public boolean f23449c;

                public C6124a(Handler handler, AbstractC6122a aVar) {
                    this.f23447a = handler;
                    this.f23448b = aVar;
                }
            }

            /* renamed from: a */
            public void m1889a(AbstractC6122a aVar) {
                Iterator<C6124a> it = this.f23446a.iterator();
                while (it.hasNext()) {
                    C6124a next = it.next();
                    if (next.f23448b == aVar) {
                        next.f23449c = true;
                        this.f23446a.remove(next);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    TransferListener mo1875a();

    /* renamed from: b */
    void mo1874b(AbstractC6122a aVar);

    /* renamed from: c */
    default long m1890c() {
        return -9223372036854775807L;
    }

    /* renamed from: d */
    long mo1873d();

    /* renamed from: h */
    void mo1869h(Handler handler, AbstractC6122a aVar);
}
