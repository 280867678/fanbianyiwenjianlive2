package com.coloros.ocs.base.common.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import com.coloros.ocs.base.IServiceBroker;
import com.coloros.ocs.base.common.AuthResult;
import com.coloros.ocs.base.common.CapabilityInfo;
import com.coloros.ocs.base.common.api.Api;
import com.coloros.ocs.base.p055a.C1203b;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public abstract class BaseClient<T extends IBinder> implements Api.Client {

    /* renamed from: a */
    static final String f1264a = "BaseClient";

    /* renamed from: b */
    volatile int f1265b = 4;

    /* renamed from: c */
    Context f1266c;

    /* renamed from: d */
    CapabilityInfo f1267d;

    /* renamed from: e */
    BaseClient<T>.ServiceConnectionC1213a f1268e = null;

    /* renamed from: f */
    AbstractC1220e f1269f;

    /* renamed from: g */
    HandlerC1215b f1270g = null;

    /* renamed from: h */
    IServiceBroker f1271h;

    /* renamed from: i */
    private Looper f1272i;

    /* renamed from: j */
    private Queue<TaskListenerHolder> f1273j = new LinkedList();

    /* renamed from: k */
    private HandlerC1214a f1274k;

    /* renamed from: l */
    private int f1275l = 3;

    /* renamed from: m */
    private boolean f1276m;

    /* renamed from: n */
    private IBinder.DeathRecipient f1277n = new IBinder.DeathRecipient() {
        /* class com.coloros.ocs.base.common.api.BaseClient.C12122 */

        public final void binderDied() {
            C1203b.m1596d(BaseClient.f1264a, "binderDied()");
            BaseClient.this.f1268e = null;
            if (!(BaseClient.this.f1271h == null || BaseClient.this.f1271h.asBinder() == null || !BaseClient.this.f1271h.asBinder().isBinderAlive())) {
                BaseClient.this.f1271h.asBinder().unlinkToDeath(BaseClient.this.f1277n, 0);
                BaseClient.this.f1271h = null;
            }
            if (BaseClient.this.f1276m && BaseClient.this.f1267d != null) {
                BaseClient.this.f1265b = 13;
                BaseClient.this.connect();
            }
        }
    };

    public abstract String getClientName();

    protected BaseClient(Context context, Looper looper) {
        if (context != null) {
            this.f1266c = context;
            if (looper != null) {
                this.f1272i = looper;
                this.f1274k = HandlerC1214a.m1624a(this);
                String str = f1264a;
                StringBuilder sb = new StringBuilder("build client, ");
                sb.append(getClientName() == null ? "" : getClientName());
                C1203b.m1594b(str, sb.toString());
                return;
            }
            throw new NullPointerException("Looper must not be null");
        }
        throw new NullPointerException("null reference");
    }

    /* renamed from: e */
    private static Intent m1614e() {
        Intent intent = new Intent("com.coloros.opencapabilityservice");
        C1203b.m1593a(f1264a, "packageName = ".concat("com.coloros.ocs.opencapabilityservice"));
        intent.setComponent(new ComponentName("com.coloros.ocs.opencapabilityservice", "com.coloros.ocs.opencapabilityservice.service.ColorOcsService"));
        return intent;
    }

    @Override // com.coloros.ocs.base.common.api.Api.Client
    public void connect() {
        m1607a(true);
    }

    /* renamed from: a */
    private void m1607a(boolean z) {
        if (z) {
            this.f1275l = 3;
        }
        C1203b.m1594b(f1264a, "connect");
        this.f1265b = 2;
        this.f1268e = new ServiceConnectionC1213a(this, (byte) 0);
        boolean bindService = this.f1266c.getApplicationContext().bindService(m1614e(), this.f1268e, 1);
        C1203b.m1595c(f1264a, "connect state ".concat(String.valueOf(bindService)));
        if (!bindService) {
            m1616f();
        }
    }

    /* renamed from: f */
    private void m1616f() {
        C1203b.m1595c(f1264a, "retry");
        int i = this.f1275l;
        if (i != 0) {
            this.f1275l = i - 1;
            m1607a(false);
            return;
        }
        this.f1267d = m1609b(3);
        mo21840a(3);
        AbstractC1220e eVar = this.f1269f;
        if (eVar != null) {
            eVar.mo21873a();
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public final void mo21839a() {
        BaseClient<T>.ServiceConnectionC1213a aVar;
        if (!this.f1276m && (aVar = this.f1268e) != null && aVar != null) {
            C1203b.m1594b(f1264a, "disconnect service.");
            this.f1266c.getApplicationContext().unbindService(this.f1268e);
            this.f1265b = 5;
            if (!this.f1276m) {
                this.f1271h = null;
            }
        }
    }

    @Override // com.coloros.ocs.base.common.api.Api.Client
    public void disconnect() {
        if (this.f1268e != null) {
            C1203b.m1595c(f1264a, "disconnect service.");
            this.f1267d = null;
            this.f1266c.getApplicationContext().unbindService(this.f1268e);
            this.f1265b = 4;
        }
    }

    @Override // com.coloros.ocs.base.common.api.Api.Client
    public AuthResult getAuthResult() {
        return this.f1267d.getAuthResult();
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public final void mo21841a(Handler handler) {
        HandlerC1215b bVar = this.f1270g;
        if (bVar == null) {
            if (handler == null) {
                this.f1270g = new HandlerC1215b(this.f1272i, this.f1274k);
            } else {
                this.f1270g = new HandlerC1215b(handler.getLooper(), this.f1274k);
            }
        } else if (handler != null && bVar.getLooper() != handler.getLooper()) {
            C1203b.m1594b(f1264a, "the new handler looper is not the same as the old one.");
        }
    }

    @Override // com.coloros.ocs.base.common.api.Api.Client
    public void setOnConnectionSucceedListener(OnConnectionSucceedListener onConnectionSucceedListener, Handler handler) {
        CapabilityInfo capabilityInfo = this.f1267d;
        if (capabilityInfo == null || capabilityInfo.getAuthResult() == null || this.f1267d.getAuthResult().getErrrorCode() != 1001) {
            mo21841a(handler);
            this.f1270g.f1295a = onConnectionSucceedListener;
        } else if (onConnectionSucceedListener != null) {
            onConnectionSucceedListener.onConnectionSucceed();
        }
    }

    @Override // com.coloros.ocs.base.common.api.Api.Client
    public void setOnClearListener(AbstractC1220e eVar) {
        this.f1269f = eVar;
    }

    @Override // com.coloros.ocs.base.common.api.Api.Client
    public boolean isConnected() {
        return this.f1265b == 1 || this.f1265b == 5;
    }

    @Override // com.coloros.ocs.base.common.api.Api.Client
    public <T> void addQueue(TaskListenerHolder<T> taskListenerHolder) {
        if (!isConnected()) {
            if (this.f1265b == 13) {
                m1606a((TaskListenerHolder) taskListenerHolder, true);
            } else {
                m1606a((TaskListenerHolder) taskListenerHolder, false);
            }
        } else if (this.f1276m) {
            IServiceBroker iServiceBroker = this.f1271h;
            if (iServiceBroker == null || iServiceBroker.asBinder() == null || !this.f1271h.asBinder().isBinderAlive()) {
                m1606a((TaskListenerHolder) taskListenerHolder, true);
            } else {
                m1605a(taskListenerHolder);
            }
        } else {
            m1605a(taskListenerHolder);
        }
    }

    /* renamed from: a */
    private void m1606a(TaskListenerHolder taskListenerHolder, boolean z) {
        C1203b.m1594b(f1264a, "add taskListenerHolder to queue,but whether is connect ".concat(String.valueOf(z)));
        this.f1273j.add(taskListenerHolder);
        if (z) {
            m1607a(true);
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: b */
    public final void mo21842b() {
        while (this.f1273j.size() > 0) {
            C1203b.m1594b(f1264a, "handleQue");
            m1605a(this.f1273j.poll());
        }
        C1203b.m1594b(f1264a, "task queue is end");
    }

    /* renamed from: a */
    private void m1605a(TaskListenerHolder taskListenerHolder) {
        CapabilityInfo capabilityInfo = this.f1267d;
        if (capabilityInfo != null && capabilityInfo.getAuthResult() != null) {
            if (this.f1267d.getAuthResult().getErrrorCode() == 1001) {
                taskListenerHolder.setErrorCode(0);
            } else {
                taskListenerHolder.setErrorCode(this.f1267d.getAuthResult().getErrrorCode());
            }
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public final void mo21840a(int i) {
        C1203b.m1594b(f1264a, "handleAuthenticateFailure");
        if (this.f1270g == null) {
            mo21841a((Handler) null);
        }
        Message obtain = Message.obtain();
        obtain.what = 101;
        obtain.arg1 = i;
        this.f1270g.sendMessage(obtain);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: c */
    public final void mo21843c() {
        C1203b.m1594b(f1264a, "onReconnectSucceed");
        this.f1265b = 1;
        try {
            this.f1267d.setBinder(this.f1271h.getBinder(getClientName(), "1.0.1"));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        mo21842b();
        mo21839a();
    }

    /* renamed from: b */
    static CapabilityInfo m1609b(int i) {
        return new CapabilityInfo(new ArrayList(), 1, new AuthResult("", 0, 0, i, new byte[0]));
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.coloros.ocs.base.common.api.BaseClient$a */
    public class ServiceConnectionC1213a implements ServiceConnection {
        private ServiceConnectionC1213a() {
        }

        /* synthetic */ ServiceConnectionC1213a(BaseClient baseClient, byte b) {
            this();
        }

        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C1203b.m1594b(BaseClient.f1264a, "onServiceConnected");
            BaseClient.this.f1271h = IServiceBroker.Stub.asInterface(iBinder);
            try {
                BaseClient.this.f1271h.asBinder().linkToDeath(BaseClient.this.f1277n, 0);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
            if (BaseClient.this.f1267d == null) {
                C1203b.m1594b(BaseClient.f1264a, "handle authenticate");
                BaseClient.this.f1274k.sendEmptyMessage(3);
                return;
            }
            C1203b.m1594b(BaseClient.f1264a, "handle reconnect");
            Message obtain = Message.obtain();
            obtain.what = 4;
            BaseClient.this.f1274k.sendMessage(obtain);
        }

        public final void onServiceDisconnected(ComponentName componentName) {
            C1203b.m1596d(BaseClient.f1264a, "onServiceDisconnected()");
            BaseClient.this.f1265b = 13;
            BaseClient.this.f1268e = null;
            BaseClient.this.f1271h = null;
        }
    }
}
