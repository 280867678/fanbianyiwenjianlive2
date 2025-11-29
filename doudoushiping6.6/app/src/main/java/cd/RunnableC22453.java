package cd;

import com.cloudinject.feature.ann.Dex2C;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import rxc.internal.operators.CryptoBox;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̖̗̖̗̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class RunnableC22453 implements Runnable {

    /* renamed from: ̖̖̙̖̖̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ExecutorService f68113;

    /* renamed from: ̖̙̙̖̗̖̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AbstractC22380 f68114;

    /* renamed from: ̙̖̖̖̗̖̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ List f68115;

    /* renamed from: ̙̖̖̖̗̗̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22450 f68116;

    /* renamed from: ̙̙̙̖̗̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22397 f68117;

    /* renamed from: ̙̙̙̖̙̗̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AtomicInteger f68118;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC22453(C22450 r1, C22397 r2, AbstractC22380 r3, ExecutorService executorService, AtomicInteger atomicInteger, List list) {
        this.f68116 = r1;
        this.f68117 = r2;
        this.f68114 = r3;
        this.f68113 = executorService;
        this.f68118 = atomicInteger;
        this.f68115 = list;
    }

    @Override // java.lang.Runnable
    @Dex2C
    public void run() {
        C22397 r0;
        AbstractC22380 r02;
        String str;
        C22397 r2;
        C22397 r03;
        AbstractC22380 r04;
        String str2;
        try {
            str = this.f68116.m72760(String.format(CryptoBox.decrypt("7924B992103E564E"), this.f68117.getHost()));
            r2 = this.f68116.f68104;
            if (r2 == null) {
                if (str != null && str.startsWith(CryptoBox.decrypt("67EC82C6EA4A9B42"))) {
                    this.f68116.f68104 = this.f68117;
                    if (!this.f68117.getHost().equals(C22400.HOST)) {
                        C22359.m72641().m69631(this.f68117.m72721() == 0 ? this.f68116.f68108 : this.f68116.f68106, this.f68117.getHost(), this.f68117.m72721());
                        if (this.f68117.m72721() == 0) {
                            C22359 r1 = C22359.m72641();
                            str2 = this.f68116.f68106;
                            r1.remove(str2);
                        }
                        C22400.reload();
                    }
                    if (this.f68114 != null) {
                        this.f68114.onNext("");
                    }
                    this.f68113.shutdownNow();
                }
                if (this.f68118.addAndGet(1) == this.f68115.size()) {
                    r03 = this.f68116.f68104;
                    if (r03 == null && (r04 = this.f68114) != null) {
                        r04.onError(new Exception());
                    }
                }
            }
        } finally {
            if (this.f68118.addAndGet(1) == this.f68115.size()) {
                r0 = this.f68116.f68104;
                if (r0 == null && (r02 = this.f68114) != null) {
                    r02.onError(new Exception());
                }
            }
        }
    }
}
