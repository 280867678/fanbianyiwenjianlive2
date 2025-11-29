package e.e.a.a.d.c;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import com.coloros.ocs.base.common.CapabilityInfo;
import e.e.a.a.c.a;
import e.e.a.a.d.b;
import e.e.a.a.d.c.b;

/* loaded from: classes.dex */
public class h extends b {

    /* renamed from: a  reason: collision with root package name */
    public final String f8652a = h.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    public b f8653b;

    public h(Looper looper, b bVar) {
        super(looper);
        this.f8653b = bVar;
    }

    public static h a(b bVar) {
        HandlerThread handlerThread = new HandlerThread("base_client");
        handlerThread.start();
        return new h(handlerThread.getLooper(), bVar);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i2 = message.what;
        a.b(this.f8652a, "base client handler what ".concat(String.valueOf(i2)));
        if (i2 == 1) {
            b bVar = this.f8653b;
            a.c(b.n, "onAuthenticateSucceed");
            bVar.f8627a = 1;
            bVar.f8629c = (CapabilityInfo) message.obj;
            a.b(b.n, "handleAuthenticateSuccess");
            if (bVar.f8635i == null) {
                bVar.a((Handler) null);
            }
            Message obtain = Message.obtain();
            obtain.what = 100;
            bVar.f8635i.sendMessage(obtain);
            bVar.b();
        } else if (i2 == 2) {
            b bVar2 = this.f8653b;
            int i3 = message.arg1;
            a.b(b.n, "onFailed time");
            if (bVar2.f8631e != null) {
                bVar2.f8628b.getApplicationContext().unbindService(bVar2.f8631e);
                bVar2.l = null;
            }
            bVar2.f8627a = 4;
            bVar2.f8629c = b.b(i3);
            a.b(b.n, "connect failed , error code is ".concat(String.valueOf(i3)));
            if (i3 == 1002 || i3 == 1003 || i3 == 1004 || i3 == 1005 || i3 == 1006 || i3 == 1007 || i3 == 1008) {
                bVar2.a(i3);
                l lVar = bVar2.f8633g;
                if (lVar != null) {
                    lVar.a();
                }
            }
        } else if (i2 == 3) {
            b bVar3 = this.f8653b;
            e.e.a.a.b bVar4 = bVar3.l;
            if (bVar4 != null && bVar4.asBinder() != null && bVar3.l.asBinder().isBinderAlive()) {
                try {
                    a.b(b.n, "thread handle authenticate");
                    bVar3.l.a(bVar3.f(), "1.0.1", new b.a());
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    String str = b.n;
                    a.d(str, "the exception that service broker authenticates is " + e2.getMessage());
                }
            }
        } else if (i2 == 4) {
            this.f8653b.d();
        } else if (i2 == 5) {
            this.f8653b.c();
        }
    }
}
