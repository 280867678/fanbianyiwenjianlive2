package com.coloros.ocs.base.common.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.IBinder.DeathRecipient;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.coloros.ocs.base.IServiceBroker;
import com.coloros.ocs.base.a.b;
import com.coloros.ocs.base.common.AuthResult;
import com.coloros.ocs.base.common.CapabilityInfo;
import com.coloros.ocs.base.common.ConnectionResult;
import com.coloros.ocs.base.common.api.Api.Client;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public abstract class BaseClient<T extends IBinder> implements Client {
    static final String a = "BaseClient";
    volatile int b = 4;
    Context c;
    CapabilityInfo d;
    BaseClient$a e = null;
    e f;
    b g = null;
    IServiceBroker h;
    private Looper i;
    private Queue<TaskListenerHolder> j = new LinkedList();
    private a k;
    private int l = 3;
    private boolean m;
    private DeathRecipient n = new BaseClient$2(this);

    public abstract String getClientName();

    protected BaseClient(Context context, Looper looper) {
        if (context != null) {
            this.c = context;
            if (looper != null) {
                this.i = looper;
                this.k = a.a(this);
                context = a;
                looper = new StringBuilder("build client, ");
                looper.append(getClientName() == null ? "" : getClientName());
                b.b(context, looper.toString());
                return;
            }
            throw new NullPointerException("Looper must not be null");
        }
        throw new NullPointerException("null reference");
    }

    @RequiresApi(api = 4)
    private static Intent e() {
        Intent intent = new Intent("com.coloros.opencapabilityservice");
        String str = "com.coloros.ocs.opencapabilityservice";
        b.a(a, "packageName = ".concat(str));
        intent.setComponent(new ComponentName(str, "com.coloros.ocs.opencapabilityservice.service.ColorOcsService"));
        return intent;
    }

    @RequiresApi(api = 4)
    public void connect() {
        a(true);
    }

    private void a(boolean z) {
        if (z) {
            this.l = true;
        }
        b.b(a, "connect");
        this.b = true;
        this.e = new BaseClient$a(this, (byte) 0);
        z = this.c.getApplicationContext().bindService(e(), this.e, 1);
        b.c(a, "connect state ".concat(String.valueOf(z)));
        if (!z) {
            f();
        }
    }

    private void f() {
        b.c(a, "retry");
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

    final void a() {
        if (!this.m) {
            BaseClient$a baseClient$a = this.e;
            if (baseClient$a != null && baseClient$a != null) {
                b.b(a, "disconnect service.");
                this.c.getApplicationContext().unbindService(this.e);
                this.b = 5;
                if (!this.m) {
                    this.h = null;
                }
            }
        }
    }

    public void disconnect() {
        if (this.e != null) {
            b.c(a, "disconnect service.");
            this.d = null;
            this.c.getApplicationContext().unbindService(this.e);
            this.b = 4;
        }
    }

    private void g() {
        if (!isConnected()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    public T getRemoteService() {
        g();
        return this.d.getBinder();
    }

    public int getMinApkVersion() {
        g();
        return this.d.getVersion();
    }

    public AuthResult getAuthResult() {
        return this.d.getAuthResult();
    }

    public String getTargetPackageName() {
        return this.c.getPackageName();
    }

    final void a(@Nullable Handler handler) {
        Handler handler2 = this.g;
        if (handler2 != null) {
            if (!(handler == null || handler2.getLooper() == handler.getLooper())) {
                b.b(a, "the new handler looper is not the same as the old one.");
            }
        } else if (handler == null) {
            this.g = new b(this.i, this.k);
        } else {
            this.g = new b(handler.getLooper(), this.k);
        }
    }

    public void setOnConnectionSucceedListener(OnConnectionSucceedListener onConnectionSucceedListener, @Nullable Handler handler) {
        CapabilityInfo capabilityInfo = this.d;
        if (capabilityInfo == null || capabilityInfo.getAuthResult() == null || this.d.getAuthResult().getErrrorCode() != 1001) {
            a(handler);
            this.g.a = onConnectionSucceedListener;
        } else if (onConnectionSucceedListener != null) {
            onConnectionSucceedListener.onConnectionSucceed();
        }
    }

    public void setOnConnectionFailedListener(OnConnectionFailedListener onConnectionFailedListener, @Nullable Handler handler) {
        CapabilityInfo capabilityInfo = this.d;
        if (capabilityInfo == null || capabilityInfo.getAuthResult() == null || this.d.getAuthResult().getErrrorCode() == 1001) {
            a(handler);
            this.g.b = onConnectionFailedListener;
        } else if (onConnectionFailedListener != null) {
            onConnectionFailedListener.onConnectionFailed(new ConnectionResult(this.d.getAuthResult().getErrrorCode()));
        }
    }

    public void setOnClearListener(e eVar) {
        this.f = eVar;
    }

    public Looper getLooper() {
        return this.i;
    }

    public boolean isConnected() {
        if (this.b != 1) {
            if (this.b != 5) {
                return false;
            }
        }
        return true;
    }

    public boolean isConnecting() {
        return this.b == 2;
    }

    public <T> void addQueue(TaskListenerHolder<T> taskListenerHolder) {
        if (!isConnected()) {
            if ((this.b == 13 ? 1 : null) != null) {
                a((TaskListenerHolder) taskListenerHolder, true);
            } else {
                a((TaskListenerHolder) taskListenerHolder, false);
            }
        } else if (this.m) {
            IInterface iInterface = this.h;
            if (iInterface == null || iInterface.asBinder() == null || !this.h.asBinder().isBinderAlive()) {
                a((TaskListenerHolder) taskListenerHolder, true);
            } else {
                a((TaskListenerHolder) taskListenerHolder);
            }
        } else {
            a((TaskListenerHolder) taskListenerHolder);
        }
    }

    private void a(TaskListenerHolder taskListenerHolder, boolean z) {
        b.b(a, "add taskListenerHolder to queue,but whether is connect ".concat(String.valueOf(z)));
        this.j.add(taskListenerHolder);
        if (z) {
            a(true);
        }
    }

    final void b() {
        while (this.j.size() > 0) {
            b.b(a, "handleQue");
            a((TaskListenerHolder) this.j.poll());
        }
        b.b(a, "task queue is end");
    }

    private void a(TaskListenerHolder taskListenerHolder) {
        CapabilityInfo capabilityInfo = this.d;
        if (!(capabilityInfo == null || capabilityInfo.getAuthResult() == null)) {
            if (this.d.getAuthResult().getErrrorCode() == 1001) {
                taskListenerHolder.setErrorCode(0);
                return;
            }
            taskListenerHolder.setErrorCode(this.d.getAuthResult().getErrrorCode());
        }
    }

    final void a(int i) {
        b.b(a, "handleAuthenticateFailure");
        if (this.g == null) {
            a(null);
        }
        Message obtain = Message.obtain();
        obtain.what = 101;
        obtain.arg1 = i;
        this.g.sendMessage(obtain);
    }

    final void c() {
        b.b(a, "onReconnectSucceed");
        this.b = 1;
        try {
            this.d.setBinder(this.h.getBinder(getClientName(), "1.0.1"));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        b();
        a();
    }

    static CapabilityInfo b(int i) {
        return new CapabilityInfo(new ArrayList(), 1, new AuthResult("", 0, 0, i, new byte[0]));
    }
}
