package com.coloros.ocs.base.common.api;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import com.coloros.ocs.base.IAuthenticationListener;
import com.coloros.ocs.base.IServiceBroker;
import com.coloros.ocs.base.common.CapabilityInfo;
import com.coloros.ocs.base.common.HandlerC1611a;
import com.coloros.ocs.base.p026a.C1603b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.coloros.ocs.base.common.api.a */
/* loaded from: classes7.dex */
public class HandlerC1616a extends HandlerC1611a {

    /* renamed from: a */
    private final String f979a = HandlerC1616a.class.getSimpleName();

    /* renamed from: b */
    private BaseClient f980b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static HandlerC1616a m1710a(BaseClient baseClient) {
        HandlerThread handlerThread = new HandlerThread("base_client");
        handlerThread.start();
        return new HandlerC1616a(handlerThread.getLooper(), baseClient);
    }

    private HandlerC1616a(Looper looper, BaseClient baseClient) {
        super(looper);
        this.f980b = baseClient;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        C1603b.m1743b(this.f979a, "base client handler what ".concat(String.valueOf(i)));
        if (i == 1) {
            BaseClient baseClient = this.f980b;
            C1603b.m1742c(BaseClient.f949a, "onAuthenticateSucceed");
            baseClient.f950b = 1;
            baseClient.f952d = (CapabilityInfo) message.obj;
            C1603b.m1743b(BaseClient.f949a, "handleAuthenticateSuccess");
            if (baseClient.f955g == null) {
                baseClient.m1730a((Handler) null);
            }
            Message obtain = Message.obtain();
            obtain.what = 100;
            baseClient.f955g.sendMessage(obtain);
            baseClient.m1732a();
        } else if (i == 2) {
            BaseClient baseClient2 = this.f980b;
            int i2 = message.arg1;
            C1603b.m1743b(BaseClient.f949a, "onFailed time");
            if (baseClient2.f953e != null) {
                baseClient2.f951c.getApplicationContext().unbindService(baseClient2.f953e);
                baseClient2.f956h = null;
            }
            baseClient2.f950b = 4;
            baseClient2.f952d = BaseClient.m1723b(i2);
            C1603b.m1743b(BaseClient.f949a, "connect failed , error code is ".concat(String.valueOf(i2)));
            if (i2 == 1002 || i2 == 1003 || i2 == 1004 || i2 == 1005 || i2 == 1006 || i2 == 1007 || i2 == 1008) {
                baseClient2.m1731a(i2);
                AbstractC1622e eVar = baseClient2.f954f;
                if (eVar != null) {
                    eVar.mo1696a();
                }
            }
        } else if (i == 3) {
            final BaseClient baseClient3 = this.f980b;
            IServiceBroker iServiceBroker = baseClient3.f956h;
            if (iServiceBroker != null && iServiceBroker.asBinder() != null && baseClient3.f956h.asBinder().isBinderAlive()) {
                try {
                    C1603b.m1743b(BaseClient.f949a, "thread handle authenticate");
                    baseClient3.f956h.handleAuthentication(baseClient3.getClientName(), "1.0.1", new IAuthenticationListener.Stub() { // from class: com.coloros.ocs.base.common.api.BaseClient.1
                        @Override // com.coloros.ocs.base.IAuthenticationListener
                        public final void onSuccess(CapabilityInfo capabilityInfo) {
                            C1603b.m1743b(BaseClient.f949a, "thread authenticate success");
                            Message obtain2 = Message.obtain();
                            obtain2.what = 1;
                            obtain2.obj = capabilityInfo;
                            BaseClient.this.f959k.sendMessage(obtain2);
                        }

                        @Override // com.coloros.ocs.base.IAuthenticationListener
                        public final void onFail(int i3) {
                            C1603b.m1742c(BaseClient.f949a, "errorCode ".concat(String.valueOf(i3)));
                            Message obtain2 = Message.obtain();
                            obtain2.what = 2;
                            obtain2.arg1 = i3;
                            BaseClient.this.f959k.sendMessage(obtain2);
                        }
                    });
                } catch (RemoteException e) {
                    e.printStackTrace();
                    String str = BaseClient.f949a;
                    C1603b.m1741d(str, "the exception that service broker authenticates is " + e.getMessage());
                }
            }
        } else if (i == 4) {
            this.f980b.m1721c();
        } else if (i == 5) {
            this.f980b.m1724b();
        }
    }
}
