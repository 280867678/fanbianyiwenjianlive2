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
import com.coloros.ocs.base.a.b;
import com.coloros.ocs.base.common.AuthResult;
import com.coloros.ocs.base.common.CapabilityInfo;
import com.coloros.ocs.base.common.api.Api;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/* loaded from: classes2.dex */
public abstract class BaseClient<T extends IBinder> implements Api.Client {

    /* renamed from: a  reason: collision with root package name */
    static final String f451a = "BaseClient";
    Context c;
    CapabilityInfo d;
    e f;
    IServiceBroker h;
    private Looper i;
    private com.coloros.ocs.base.common.api.a k;
    private boolean m;

    /* renamed from: b  reason: collision with root package name */
    volatile int f452b = 4;
    BaseClient<T>.a e = null;
    private Queue<TaskListenerHolder> j = new LinkedList();
    b g = null;
    private int l = 3;
    private IBinder.DeathRecipient n = new IBinder.DeathRecipient() { // from class: com.coloros.ocs.base.common.api.BaseClient.2
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            b.d(BaseClient.f451a, "binderDied()");
            BaseClient.this.e = null;
            if (!(BaseClient.this.h == null || BaseClient.this.h.asBinder() == null || !BaseClient.this.h.asBinder().isBinderAlive())) {
                BaseClient.this.h.asBinder().unlinkToDeath(BaseClient.this.n, 0);
                BaseClient.this.h = null;
            }
            if (BaseClient.this.m && BaseClient.this.d != null) {
                BaseClient.this.f452b = 13;
                BaseClient.this.connect();
            }
        }
    };

    public abstract String getClientName();

    /* JADX INFO: Access modifiers changed from: protected */
    public BaseClient(Context context, Looper looper) {
        if (context != null) {
            this.c = context;
            if (looper != null) {
                this.i = looper;
                this.k = com.coloros.ocs.base.common.api.a.a(this);
                String str = f451a;
                StringBuilder sb = new StringBuilder("build client, ");
                sb.append(getClientName() == null ? "" : getClientName());
                b.b(str, sb.toString());
                return;
            }
            throw new NullPointerException("Looper must not be null");
        }
        throw new NullPointerException("null reference");
    }

    private static Intent e() {
        Intent intent = new Intent("com.coloros.opencapabilityservice");
        b.a(f451a, "packageName = ".concat("com.coloros.ocs.opencapabilityservice"));
        intent.setComponent(new ComponentName("com.coloros.ocs.opencapabilityservice", "com.coloros.ocs.opencapabilityservice.service.ColorOcsService"));
        return intent;
    }

    @Override // com.coloros.ocs.base.common.api.Api.Client
    public void connect() {
        a(true);
    }

    private void a(boolean z) {
        if (z) {
            this.l = 3;
        }
        b.b(f451a, "connect");
        this.f452b = 2;
        this.e = new a(this, (byte) 0);
        boolean bindService = this.c.getApplicationContext().bindService(e(), this.e, 1);
        b.c(f451a, "connect state ".concat(String.valueOf(bindService)));
        if (!bindService) {
            f();
        }
    }

    private void f() {
        b.c(f451a, "retry");
        int i = this.l;
        if (i != 0) {
            this.l = i - 1;
            a(false);
            return;
        }
        this.d = b(3);
        a(3);
        e eVar = this.f;
        if (eVar != null) {
            eVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        BaseClient<T>.a aVar;
        if (!this.m && (aVar = this.e) != null && aVar != null) {
            b.b(f451a, "disconnect service.");
            this.c.getApplicationContext().unbindService(this.e);
            this.f452b = 5;
            if (!this.m) {
                this.h = null;
            }
        }
    }

    @Override // com.coloros.ocs.base.common.api.Api.Client
    public void disconnect() {
        if (this.e != null) {
            b.c(f451a, "disconnect service.");
            this.d = null;
            this.c.getApplicationContext().unbindService(this.e);
            this.f452b = 4;
        }
    }

    @Override // com.coloros.ocs.base.common.api.Api.Client
    public AuthResult getAuthResult() {
        return this.d.getAuthResult();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(Handler handler) {
        b bVar = this.g;
        if (bVar == null) {
            if (handler == null) {
                this.g = new b(this.i, this.k);
            } else {
                this.g = new b(handler.getLooper(), this.k);
            }
        } else if (handler != null && bVar.getLooper() != handler.getLooper()) {
            b.b(f451a, "the new handler looper is not the same as the old one.");
        }
    }

    @Override // com.coloros.ocs.base.common.api.Api.Client
    public void setOnConnectionSucceedListener(OnConnectionSucceedListener onConnectionSucceedListener, Handler handler) {
        CapabilityInfo capabilityInfo = this.d;
        if (capabilityInfo == null || capabilityInfo.getAuthResult() == null || this.d.getAuthResult().getErrrorCode() != 1001) {
            a(handler);
            this.g.f462a = onConnectionSucceedListener;
        } else if (onConnectionSucceedListener != null) {
            onConnectionSucceedListener.onConnectionSucceed();
        }
    }

    @Override // com.coloros.ocs.base.common.api.Api.Client
    public void setOnClearListener(e eVar) {
        this.f = eVar;
    }

    @Override // com.coloros.ocs.base.common.api.Api.Client
    public boolean isConnected() {
        return this.f452b == 1 || this.f452b == 5;
    }

    @Override // com.coloros.ocs.base.common.api.Api.Client
    public <T> void addQueue(TaskListenerHolder<T> taskListenerHolder) {
        if (!isConnected()) {
            if (this.f452b == 13) {
                a((TaskListenerHolder) taskListenerHolder, true);
            } else {
                a((TaskListenerHolder) taskListenerHolder, false);
            }
        } else if (this.m) {
            IServiceBroker iServiceBroker = this.h;
            if (iServiceBroker == null || iServiceBroker.asBinder() == null || !this.h.asBinder().isBinderAlive()) {
                a((TaskListenerHolder) taskListenerHolder, true);
            } else {
                a(taskListenerHolder);
            }
        } else {
            a(taskListenerHolder);
        }
    }

    private void a(TaskListenerHolder taskListenerHolder, boolean z) {
        b.b(f451a, "add taskListenerHolder to queue,but whether is connect ".concat(String.valueOf(z)));
        this.j.add(taskListenerHolder);
        if (z) {
            a(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b() {
        while (this.j.size() > 0) {
            b.b(f451a, "handleQue");
            a(this.j.poll());
        }
        b.b(f451a, "task queue is end");
    }

    private void a(TaskListenerHolder taskListenerHolder) {
        CapabilityInfo capabilityInfo = this.d;
        if (capabilityInfo != null && capabilityInfo.getAuthResult() != null) {
            if (this.d.getAuthResult().getErrrorCode() == 1001) {
                taskListenerHolder.setErrorCode(0);
            } else {
                taskListenerHolder.setErrorCode(this.d.getAuthResult().getErrrorCode());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(int i) {
        b.b(f451a, "handleAuthenticateFailure");
        if (this.g == null) {
            a((Handler) null);
        }
        Message obtain = Message.obtain();
        obtain.what = 101;
        obtain.arg1 = i;
        this.g.sendMessage(obtain);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c() {
        b.b(f451a, "onReconnectSucceed");
        this.f452b = 1;
        try {
            this.d.setBinder(this.h.getBinder(getClientName(), "1.0.1"));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        b();
        a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static CapabilityInfo b(int i) {
        return new CapabilityInfo(new ArrayList(), 1, new AuthResult("", 0, 0, i, new byte[0]));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements ServiceConnection {
        private a() {
        }

        /* synthetic */ a(BaseClient baseClient, byte b2) {
            this();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            b.b(BaseClient.f451a, "onServiceConnected");
            BaseClient.this.h = IServiceBroker.Stub.asInterface(iBinder);
            try {
                BaseClient.this.h.asBinder().linkToDeath(BaseClient.this.n, 0);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
            if (BaseClient.this.d == null) {
                b.b(BaseClient.f451a, "handle authenticate");
                BaseClient.this.k.sendEmptyMessage(3);
                return;
            }
            b.b(BaseClient.f451a, "handle reconnect");
            Message obtain = Message.obtain();
            obtain.what = 4;
            BaseClient.this.k.sendMessage(obtain);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            b.d(BaseClient.f451a, "onServiceDisconnected()");
            BaseClient.this.f452b = 13;
            BaseClient.this.e = null;
            BaseClient.this.h = null;
        }
    }
}
