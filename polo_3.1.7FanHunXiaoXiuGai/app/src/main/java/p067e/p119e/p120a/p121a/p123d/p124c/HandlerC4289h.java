package p067e.p119e.p120a.p121a.p123d.p124c;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import com.coloros.ocs.base.common.CapabilityInfo;
import p067e.p119e.p120a.p121a.AbstractC4260b;
import p067e.p119e.p120a.p121a.p122c.C4263a;
import p067e.p119e.p120a.p121a.p123d.HandlerC4268b;
import p067e.p119e.p120a.p121a.p123d.p124c.AbstractC4277b;

/* renamed from: e.e.a.a.d.c.h */
/* loaded from: classes.dex */
public class HandlerC4289h extends HandlerC4268b {

    /* renamed from: a */
    public final String f13121a = HandlerC4289h.class.getSimpleName();

    /* renamed from: b */
    public AbstractC4277b f13122b;

    public HandlerC4289h(Looper looper, AbstractC4277b bVar) {
        super(looper);
        this.f13122b = bVar;
    }

    /* renamed from: a */
    public static HandlerC4289h m9288a(AbstractC4277b bVar) {
        HandlerThread handlerThread = new HandlerThread("base_client");
        handlerThread.start();
        return new HandlerC4289h(handlerThread.getLooper(), bVar);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        C4263a.m9335b(this.f13121a, "base client handler what ".concat(String.valueOf(i)));
        if (i == 1) {
            AbstractC4277b bVar = this.f13122b;
            C4263a.m9334c(AbstractC4277b.f13091n, "onAuthenticateSucceed");
            bVar.f13092a = 1;
            bVar.f13094c = (CapabilityInfo) message.obj;
            C4263a.m9335b(AbstractC4277b.f13091n, "handleAuthenticateSuccess");
            if (bVar.f13100i == null) {
                bVar.m9322a((Handler) null);
            }
            Message obtain = Message.obtain();
            obtain.what = 100;
            bVar.f13100i.sendMessage(obtain);
            bVar.m9314b();
        } else if (i == 2) {
            AbstractC4277b bVar2 = this.f13122b;
            int i2 = message.arg1;
            C4263a.m9335b(AbstractC4277b.f13091n, "onFailed time");
            if (bVar2.f13096e != null) {
                bVar2.f13093b.getApplicationContext().unbindService(bVar2.f13096e);
                bVar2.f13103l = null;
            }
            bVar2.f13092a = 4;
            bVar2.f13094c = AbstractC4277b.m9313b(i2);
            C4263a.m9335b(AbstractC4277b.f13091n, "connect failed , error code is ".concat(String.valueOf(i2)));
            if (i2 == 1002 || i2 == 1003 || i2 == 1004 || i2 == 1005 || i2 == 1006 || i2 == 1007 || i2 == 1008) {
                bVar2.m9323a(i2);
                AbstractC4295l lVar = bVar2.f13098g;
                if (lVar != null) {
                    lVar.mo9274a();
                }
            }
        } else if (i == 3) {
            AbstractC4277b bVar3 = this.f13122b;
            AbstractC4260b bVar4 = bVar3.f13103l;
            if (bVar4 != null && bVar4.asBinder() != null && bVar3.f13103l.asBinder().isBinderAlive()) {
                try {
                    C4263a.m9335b(AbstractC4277b.f13091n, "thread handle authenticate");
                    bVar3.f13103l.mo9340a(bVar3.mo9264f(), "1.0.1", new AbstractC4277b.BinderC4278a());
                } catch (RemoteException e) {
                    e.printStackTrace();
                    String str = AbstractC4277b.f13091n;
                    C4263a.m9333d(str, "the exception that service broker authenticates is " + e.getMessage());
                }
            }
        } else if (i == 4) {
            this.f13122b.m9308d();
        } else if (i == 5) {
            this.f13122b.m9310c();
        }
    }
}
