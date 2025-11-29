package com.coloros.ocs.base.common.p130a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import com.coloros.ocs.base.AbstractC4009a;
import com.coloros.ocs.base.common.CapabilityInfo;
import com.coloros.ocs.base.common.HandlerC4094b;
import com.coloros.ocs.base.p128a.C4014b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.coloros.ocs.base.common.a.i */
/* loaded from: classes2.dex */
public class HandlerC4087i extends HandlerC4094b {

    /* renamed from: a */
    private final String f11854a = HandlerC4087i.class.getSimpleName();

    /* renamed from: b */
    private AbstractC4073b f11855b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static HandlerC4087i m56947a(AbstractC4073b bVar) {
        HandlerThread handlerThread = new HandlerThread("base_client");
        handlerThread.start();
        return new HandlerC4087i(handlerThread.getLooper(), bVar);
    }

    private HandlerC4087i(Looper looper, AbstractC4073b bVar) {
        super(looper);
        this.f11855b = bVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        C4014b.m57132b(this.f11854a, "base client handler what ".concat(String.valueOf(i)));
        if (i == 1) {
            AbstractC4073b bVar = this.f11855b;
            C4014b.m57131c(AbstractC4073b.f11815a, "onAuthenticateSucceed");
            bVar.f11816b = 1;
            bVar.f11818d = (CapabilityInfo) message.obj;
            C4014b.m57132b(AbstractC4073b.f11815a, "handleAuthenticateSuccess");
            if (bVar.f11821g == null) {
                bVar.m57015a((Handler) null);
            }
            Message obtain = Message.obtain();
            obtain.what = 100;
            bVar.f11821g.sendMessage(obtain);
            bVar.m56990k();
        } else if (i == 2) {
            AbstractC4073b bVar2 = this.f11855b;
            int i2 = message.arg1;
            C4014b.m57132b(AbstractC4073b.f11815a, "onFailed time");
            if (bVar2.f11819e != null) {
                bVar2.f11817c.getApplicationContext().unbindService(bVar2.f11819e);
                bVar2.f11822h = null;
            }
            bVar2.f11816b = 4;
            bVar2.f11818d = AbstractC4073b.m57005b(i2);
            C4014b.m57132b(AbstractC4073b.f11815a, "connect failed , error code is ".concat(String.valueOf(i2)));
            if (i2 == 1002 || i2 == 1003 || i2 == 1004 || i2 == 1005 || i2 == 1006 || i2 == 1007 || i2 == 1008) {
                bVar2.m57016a(i2);
                if (bVar2.f11820f != null) {
                    bVar2.f11820f.mo56920a();
                }
            }
        } else if (i == 3) {
            final AbstractC4073b bVar3 = this.f11855b;
            if (bVar3.f11822h != null && bVar3.f11822h.asBinder() != null && bVar3.f11822h.asBinder().isBinderAlive()) {
                try {
                    C4014b.m57132b(AbstractC4073b.f11815a, "thread handle authenticate");
                    bVar3.f11822h.mo57113a(bVar3.mo56989l(), "1.0.1", new AbstractC4009a.AbstractBinderC4011b() { // from class: com.coloros.ocs.base.common.a.b.1
                        @Override // com.coloros.ocs.base.AbstractC4009a
                        /* renamed from: a */
                        public final void mo56981a(CapabilityInfo capabilityInfo) {
                            C4014b.m57132b(AbstractC4073b.f11815a, "thread authenticate success");
                            Message obtain2 = Message.obtain();
                            obtain2.what = 1;
                            obtain2.obj = capabilityInfo;
                            AbstractC4073b.this.f11825k.sendMessage(obtain2);
                        }

                        @Override // com.coloros.ocs.base.AbstractC4009a
                        /* renamed from: a */
                        public final void mo56982a(int i3) {
                            C4014b.m57131c(AbstractC4073b.f11815a, "errorCode ".concat(String.valueOf(i3)));
                            Message obtain2 = Message.obtain();
                            obtain2.what = 2;
                            obtain2.arg1 = i3;
                            AbstractC4073b.this.f11825k.sendMessage(obtain2);
                        }
                    });
                } catch (RemoteException e) {
                    e.printStackTrace();
                    String str = AbstractC4073b.f11815a;
                    C4014b.m57130d(str, "the exception that service broker authenticates is " + e.getMessage());
                }
            }
        } else if (i == 4) {
            this.f11855b.m56987n();
        } else if (i == 5) {
            this.f11855b.m56988m();
        }
    }
}
