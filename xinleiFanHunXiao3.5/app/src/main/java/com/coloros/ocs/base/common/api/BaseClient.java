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
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.coloros.ocs.base.IServiceBroker;
import com.coloros.ocs.base.common.AuthResult;
import com.coloros.ocs.base.common.CapabilityInfo;
import com.coloros.ocs.base.common.ConnectionResult;
import com.coloros.ocs.base.common.api.Api;
import com.coloros.ocs.base.p026a.C1603b;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/* loaded from: classes7.dex */
public abstract class BaseClient<T extends IBinder> implements Api.Client {

    /* renamed from: a */
    static final String f949a = "BaseClient";

    /* renamed from: c */
    Context f951c;

    /* renamed from: d */
    CapabilityInfo f952d;

    /* renamed from: f */
    AbstractC1622e f954f;

    /* renamed from: h */
    IServiceBroker f956h;

    /* renamed from: i */
    private Looper f957i;

    /* renamed from: k */
    private HandlerC1616a f959k;

    /* renamed from: m */
    private boolean f961m;

    /* renamed from: b */
    volatile int f950b = 4;

    /* renamed from: e */
    BaseClient<T>.ServiceConnectionC1614a f953e = null;

    /* renamed from: j */
    private Queue<TaskListenerHolder> f958j = new LinkedList();

    /* renamed from: g */
    HandlerC1617b f955g = null;

    /* renamed from: l */
    private int f960l = 3;

    /* renamed from: n */
    private IBinder.DeathRecipient f962n = new IBinder.DeathRecipient() { // from class: com.coloros.ocs.base.common.api.BaseClient.2
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            C1603b.m1741d(BaseClient.f949a, "binderDied()");
            BaseClient.this.f953e = null;
            if (!(BaseClient.this.f956h == null || BaseClient.this.f956h.asBinder() == null || !BaseClient.this.f956h.asBinder().isBinderAlive())) {
                BaseClient.this.f956h.asBinder().unlinkToDeath(BaseClient.this.f962n, 0);
                BaseClient.this.f956h = null;
            }
            if (BaseClient.this.f961m && BaseClient.this.f952d != null) {
                BaseClient.this.f950b = 13;
                BaseClient.this.connect();
            }
        }
    };

    public abstract String getClientName();

    /* JADX INFO: Access modifiers changed from: protected */
    public BaseClient(Context context, Looper looper) {
        if (context != null) {
            this.f951c = context;
            if (looper != null) {
                this.f957i = looper;
                this.f959k = HandlerC1616a.m1710a(this);
                String str = f949a;
                StringBuilder sb = new StringBuilder("build client, ");
                sb.append(getClientName() == null ? "" : getClientName());
                C1603b.m1743b(str, sb.toString());
                return;
            }
            throw new NullPointerException("Looper must not be null");
        }
        throw new NullPointerException("null reference");
    }

    @RequiresApi(api = 4)
    /* renamed from: e */
    private static Intent m1717e() {
        Intent intent = new Intent("com.coloros.opencapabilityservice");
        C1603b.m1744a(f949a, "packageName = ".concat("com.coloros.ocs.opencapabilityservice"));
        intent.setComponent(new ComponentName("com.coloros.ocs.opencapabilityservice", "com.coloros.ocs.opencapabilityservice.service.ColorOcsService"));
        return intent;
    }

    @Override // com.coloros.ocs.base.common.api.Api.Client
    @RequiresApi(api = 4)
    public void connect() {
        m1725a(true);
    }

    /* renamed from: a */
    private void m1725a(boolean z) {
        if (z) {
            this.f960l = 3;
        }
        C1603b.m1743b(f949a, "connect");
        this.f950b = 2;
        this.f953e = new ServiceConnectionC1614a(this, (byte) 0);
        boolean bindService = this.f951c.getApplicationContext().bindService(m1717e(), this.f953e, 1);
        C1603b.m1742c(f949a, "connect state ".concat(String.valueOf(bindService)));
        if (!bindService) {
            m1715f();
        }
    }

    /* renamed from: f */
    private void m1715f() {
        C1603b.m1742c(f949a, "retry");
        int i = this.f960l;
        if (i != 0) {
            this.f960l = i - 1;
            m1725a(false);
            return;
        }
        this.f952d = m1723b(3);
        m1731a(3);
        AbstractC1622e eVar = this.f954f;
        if (eVar != null) {
            eVar.mo1696a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m1732a() {
        BaseClient<T>.ServiceConnectionC1614a aVar;
        if (!this.f961m && (aVar = this.f953e) != null && aVar != null) {
            C1603b.m1743b(f949a, "disconnect service.");
            this.f951c.getApplicationContext().unbindService(this.f953e);
            this.f950b = 5;
            if (!this.f961m) {
                this.f956h = null;
            }
        }
    }

    @Override // com.coloros.ocs.base.common.api.Api.Client
    public void disconnect() {
        if (this.f953e != null) {
            C1603b.m1742c(f949a, "disconnect service.");
            this.f952d = null;
            this.f951c.getApplicationContext().unbindService(this.f953e);
            this.f950b = 4;
        }
    }

    /* renamed from: g */
    private void m1713g() {
        if (!isConnected()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    @Override // com.coloros.ocs.base.common.api.Api.Client
    public T getRemoteService() {
        m1713g();
        return (T) this.f952d.getBinder();
    }

    @Override // com.coloros.ocs.base.common.api.Api.Client
    public int getMinApkVersion() {
        m1713g();
        return this.f952d.getVersion();
    }

    @Override // com.coloros.ocs.base.common.api.Api.Client
    public AuthResult getAuthResult() {
        return this.f952d.getAuthResult();
    }

    @Override // com.coloros.ocs.base.common.api.Api.Client
    public String getTargetPackageName() {
        return this.f951c.getPackageName();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m1730a(@Nullable Handler handler) {
        HandlerC1617b bVar = this.f955g;
        if (bVar == null) {
            if (handler == null) {
                this.f955g = new HandlerC1617b(this.f957i, this.f959k);
            } else {
                this.f955g = new HandlerC1617b(handler.getLooper(), this.f959k);
            }
        } else if (handler != null && bVar.getLooper() != handler.getLooper()) {
            C1603b.m1743b(f949a, "the new handler looper is not the same as the old one.");
        }
    }

    @Override // com.coloros.ocs.base.common.api.Api.Client
    public void setOnConnectionSucceedListener(OnConnectionSucceedListener onConnectionSucceedListener, @Nullable Handler handler) {
        CapabilityInfo capabilityInfo = this.f952d;
        if (capabilityInfo == null || capabilityInfo.getAuthResult() == null || this.f952d.getAuthResult().getErrrorCode() != 1001) {
            m1730a(handler);
            this.f955g.f981a = onConnectionSucceedListener;
        } else if (onConnectionSucceedListener != null) {
            onConnectionSucceedListener.onConnectionSucceed();
        }
    }

    @Override // com.coloros.ocs.base.common.api.Api.Client
    public void setOnConnectionFailedListener(OnConnectionFailedListener onConnectionFailedListener, @Nullable Handler handler) {
        CapabilityInfo capabilityInfo = this.f952d;
        if (capabilityInfo == null || capabilityInfo.getAuthResult() == null || this.f952d.getAuthResult().getErrrorCode() == 1001) {
            m1730a(handler);
            this.f955g.f982b = onConnectionFailedListener;
        } else if (onConnectionFailedListener != null) {
            onConnectionFailedListener.onConnectionFailed(new ConnectionResult(this.f952d.getAuthResult().getErrrorCode()));
        }
    }

    @Override // com.coloros.ocs.base.common.api.Api.Client
    public void setOnClearListener(AbstractC1622e eVar) {
        this.f954f = eVar;
    }

    @Override // com.coloros.ocs.base.common.api.Api.Client
    public Looper getLooper() {
        return this.f957i;
    }

    @Override // com.coloros.ocs.base.common.api.Api.Client
    public boolean isConnected() {
        return this.f950b == 1 || this.f950b == 5;
    }

    @Override // com.coloros.ocs.base.common.api.Api.Client
    public boolean isConnecting() {
        return this.f950b == 2;
    }

    @Override // com.coloros.ocs.base.common.api.Api.Client
    public <T> void addQueue(TaskListenerHolder<T> taskListenerHolder) {
        if (!isConnected()) {
            if (this.f950b == 13) {
                m1726a((TaskListenerHolder) taskListenerHolder, true);
            } else {
                m1726a((TaskListenerHolder) taskListenerHolder, false);
            }
        } else if (this.f961m) {
            IServiceBroker iServiceBroker = this.f956h;
            if (iServiceBroker == null || iServiceBroker.asBinder() == null || !this.f956h.asBinder().isBinderAlive()) {
                m1726a((TaskListenerHolder) taskListenerHolder, true);
            } else {
                m1727a(taskListenerHolder);
            }
        } else {
            m1727a(taskListenerHolder);
        }
    }

    /* renamed from: a */
    private void m1726a(TaskListenerHolder taskListenerHolder, boolean z) {
        C1603b.m1743b(f949a, "add taskListenerHolder to queue,but whether is connect ".concat(String.valueOf(z)));
        this.f958j.add(taskListenerHolder);
        if (z) {
            m1725a(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final void m1724b() {
        while (this.f958j.size() > 0) {
            C1603b.m1743b(f949a, "handleQue");
            m1727a(this.f958j.poll());
        }
        C1603b.m1743b(f949a, "task queue is end");
    }

    /* renamed from: a */
    private void m1727a(TaskListenerHolder taskListenerHolder) {
        CapabilityInfo capabilityInfo = this.f952d;
        if (capabilityInfo != null && capabilityInfo.getAuthResult() != null) {
            if (this.f952d.getAuthResult().getErrrorCode() == 1001) {
                taskListenerHolder.setErrorCode(0);
            } else {
                taskListenerHolder.setErrorCode(this.f952d.getAuthResult().getErrrorCode());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m1731a(int i) {
        C1603b.m1743b(f949a, "handleAuthenticateFailure");
        if (this.f955g == null) {
            m1730a((Handler) null);
        }
        Message obtain = Message.obtain();
        obtain.what = 101;
        obtain.arg1 = i;
        this.f955g.sendMessage(obtain);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final void m1721c() {
        C1603b.m1743b(f949a, "onReconnectSucceed");
        this.f950b = 1;
        try {
            this.f952d.setBinder(this.f956h.getBinder(getClientName(), "1.0.1"));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        m1724b();
        m1732a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static CapabilityInfo m1723b(int i) {
        return new CapabilityInfo(new ArrayList(), 1, new AuthResult("", 0, 0, i, new byte[0]));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.coloros.ocs.base.common.api.BaseClient$a */
    /* loaded from: classes7.dex */
    public class ServiceConnectionC1614a implements ServiceConnection {
        private ServiceConnectionC1614a() {
        }

        /* synthetic */ ServiceConnectionC1614a(BaseClient baseClient, byte b) {
            this();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C1603b.m1743b(BaseClient.f949a, "onServiceConnected");
            BaseClient.this.f956h = IServiceBroker.Stub.asInterface(iBinder);
            try {
                BaseClient.this.f956h.asBinder().linkToDeath(BaseClient.this.f962n, 0);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
            if (BaseClient.this.f952d == null) {
                C1603b.m1743b(BaseClient.f949a, "handle authenticate");
                BaseClient.this.f959k.sendEmptyMessage(3);
                return;
            }
            C1603b.m1743b(BaseClient.f949a, "handle reconnect");
            Message obtain = Message.obtain();
            obtain.what = 4;
            BaseClient.this.f959k.sendMessage(obtain);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            C1603b.m1741d(BaseClient.f949a, "onServiceDisconnected()");
            BaseClient.this.f950b = 13;
            BaseClient.this.f953e = null;
            BaseClient.this.f956h = null;
        }
    }
}
