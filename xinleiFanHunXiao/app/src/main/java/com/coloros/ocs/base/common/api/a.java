package com.coloros.ocs.base.common.api;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import com.coloros.ocs.base.IAuthenticationListener;
import com.coloros.ocs.base.IServiceBroker;
import com.coloros.ocs.base.a.b;
import com.coloros.ocs.base.common.CapabilityInfo;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public class a extends com.coloros.ocs.base.common.a {
    private final String a = a.class.getSimpleName();
    private BaseClient b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a a(BaseClient baseClient) {
        HandlerThread handlerThread = new HandlerThread("base_client");
        handlerThread.start();
        return new a(handlerThread.getLooper(), baseClient);
    }

    private a(Looper looper, BaseClient baseClient) {
        super(looper);
        this.b = baseClient;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        b.b(this.a, "base client handler what ".concat(String.valueOf(i)));
        if (i == 1) {
            BaseClient baseClient = this.b;
            b.c(BaseClient.a, "onAuthenticateSucceed");
            baseClient.b = 1;
            baseClient.d = (CapabilityInfo) message.obj;
            b.b(BaseClient.a, "handleAuthenticateSuccess");
            if (baseClient.g == null) {
                baseClient.a((Handler) null);
            }
            Message obtain = Message.obtain();
            obtain.what = 100;
            baseClient.g.sendMessage(obtain);
            baseClient.a();
        } else if (i == 2) {
            BaseClient baseClient2 = this.b;
            int i2 = message.arg1;
            b.b(BaseClient.a, "onFailed time");
            if (baseClient2.e != null) {
                baseClient2.c.getApplicationContext().unbindService(baseClient2.e);
                baseClient2.h = null;
            }
            baseClient2.b = 4;
            baseClient2.d = BaseClient.b(i2);
            b.b(BaseClient.a, "connect failed , error code is ".concat(String.valueOf(i2)));
            if (i2 == 1002 || i2 == 1003 || i2 == 1004 || i2 == 1005 || i2 == 1006 || i2 == 1007 || i2 == 1008) {
                baseClient2.a(i2);
                e eVar = baseClient2.f;
                if (eVar != null) {
                    eVar.a();
                }
            }
        } else if (i == 3) {
            final BaseClient baseClient3 = this.b;
            IServiceBroker iServiceBroker = baseClient3.h;
            if (iServiceBroker != null && iServiceBroker.asBinder() != null && baseClient3.h.asBinder().isBinderAlive()) {
                try {
                    b.b(BaseClient.a, "thread handle authenticate");
                    baseClient3.h.handleAuthentication(baseClient3.getClientName(), "1.0.1", new IAuthenticationListener.Stub() { // from class: com.coloros.ocs.base.common.api.BaseClient.1
                        @Override // com.coloros.ocs.base.IAuthenticationListener
                        public final void onSuccess(CapabilityInfo capabilityInfo) {
                            b.b(BaseClient.a, "thread authenticate success");
                            Message obtain2 = Message.obtain();
                            obtain2.what = 1;
                            obtain2.obj = capabilityInfo;
                            BaseClient.this.k.sendMessage(obtain2);
                        }

                        @Override // com.coloros.ocs.base.IAuthenticationListener
                        public final void onFail(int i3) {
                            b.c(BaseClient.a, "errorCode ".concat(String.valueOf(i3)));
                            Message obtain2 = Message.obtain();
                            obtain2.what = 2;
                            obtain2.arg1 = i3;
                            BaseClient.this.k.sendMessage(obtain2);
                        }
                    });
                } catch (RemoteException e) {
                    e.printStackTrace();
                    String str = BaseClient.a;
                    b.d(str, "the exception that service broker authenticates is " + e.getMessage());
                }
            }
        } else if (i == 4) {
            this.b.c();
        } else if (i == 5) {
            this.b.b();
        }
    }
}
