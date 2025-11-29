package mtopsdk.xstate.a;

import android.content.Context;
import f.b.c.e;

/* compiled from: NetworkStateReceiver.java */
/* loaded from: classes.dex */
final class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private /* synthetic */ Context f12982a;

    /* renamed from: b  reason: collision with root package name */
    private /* synthetic */ a f12983b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(a aVar, Context context) {
        this.f12983b = aVar;
        this.f12982a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f12983b.a(this.f12982a);
        } catch (Throwable th) {
            e.a("mtopsdk.NetworkStateReceiver", "[onReceive] updateNetworkStatus error", th);
        }
    }
}
