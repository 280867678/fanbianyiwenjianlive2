package tencent.p524q4;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.Objects;
import tencent.p307j4.TransportContext;
import tencent.p555r4.EventStore;
import tencent.p586s4.SynchronizationException;
import tencent.p586s4.SynchronizationGuard;

/* compiled from: lambda */
/* renamed from: tencent.q4.d */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC4459d implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Uploader f17667a;

    /* renamed from: b */
    public final /* synthetic */ TransportContext f17668b;

    /* renamed from: c */
    public final /* synthetic */ int f17669c;

    /* renamed from: d */
    public final /* synthetic */ Runnable f17670d;

    public /* synthetic */ RunnableC4459d(Uploader tVar, TransportContext pVar, int i, Runnable runnable) {
        this.f17667a = tVar;
        this.f17668b = pVar;
        this.f17669c = i;
        this.f17670d = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final Uploader tVar = this.f17667a;
        final TransportContext pVar = this.f17668b;
        final int i = this.f17669c;
        Runnable runnable = this.f17670d;
        Objects.requireNonNull(tVar);
        try {
            try {
                SynchronizationGuard bVar = tVar.f17713f;
                final EventStore a0Var = tVar.f17710c;
                Objects.requireNonNull(a0Var);
                bVar.mo3587b(new SynchronizationGuard.AbstractC5255a() { // from class: tencent.q4.b
                    @Override // tencent.p586s4.SynchronizationGuard.AbstractC5255a
                    /* renamed from: S */
                    public final Object mo3586S() {
                        return Integer.valueOf(EventStore.this.mo4428h());
                    }
                });
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) tVar.f17708a.getSystemService("connectivity")).getActiveNetworkInfo();
                if (!(activeNetworkInfo != null && activeNetworkInfo.isConnected())) {
                    tVar.f17713f.mo3587b(new SynchronizationGuard.AbstractC5255a() { // from class: tencent.q4.k
                        @Override // tencent.p586s4.SynchronizationGuard.AbstractC5255a
                        /* renamed from: S */
                        public final Object mo3586S() {
                            Uploader tVar2 = Uploader.this;
                            tVar2.f17711d.mo4722a(pVar, i + 1);
                            return null;
                        }
                    });
                } else {
                    tVar.m4723a(pVar, i);
                }
            } catch (SynchronizationException unused) {
                tVar.f17711d.mo4722a(pVar, i + 1);
            }
        } finally {
            runnable.run();
        }
    }
}
