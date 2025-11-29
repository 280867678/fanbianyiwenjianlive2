package com.google.firebase.iid;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import c.c.a.a.d.c.e;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.stats.a;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class j implements ServiceConnection {
    @GuardedBy("this")
    int o0;
    final Messenger p0;
    m q0;
    @GuardedBy("this")
    final Queue<o<?>> r0;
    @GuardedBy("this")
    final SparseArray<o<?>> s0;
    final /* synthetic */ h t0;

    private j(h hVar) {
        this.t0 = hVar;
        this.o0 = 0;
        this.p0 = new Messenger(new e(Looper.getMainLooper(), new Handler.Callback(this) { // from class: com.google.firebase.iid.i
            private final j o0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.o0 = this;
            }

            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.o0.a(message);
            }
        }));
        this.r0 = new ArrayDeque();
        this.s0 = new SparseArray<>();
    }

    private final void c() {
        ScheduledExecutorService scheduledExecutorService;
        scheduledExecutorService = this.t0.f7113b;
        scheduledExecutorService.execute(new Runnable(this) { // from class: com.google.firebase.iid.k
            private final j o0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.o0 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                final o<?> poll;
                ScheduledExecutorService scheduledExecutorService2;
                Context context;
                final j jVar = this.o0;
                while (true) {
                    synchronized (jVar) {
                        if (jVar.o0 == 2) {
                            if (jVar.r0.isEmpty()) {
                                jVar.b();
                                return;
                            }
                            poll = jVar.r0.poll();
                            jVar.s0.put(poll.f7124a, poll);
                            scheduledExecutorService2 = jVar.t0.f7113b;
                            scheduledExecutorService2.schedule(new Runnable(jVar, poll) { // from class: com.google.firebase.iid.n
                                private final j o0;
                                private final o p0;

                                /* JADX INFO: Access modifiers changed from: package-private */
                                {
                                    this.o0 = jVar;
                                    this.p0 = poll;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.o0.a(this.p0.f7124a);
                                }
                            }, 30L, TimeUnit.SECONDS);
                        } else {
                            return;
                        }
                    }
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        String valueOf = String.valueOf(poll);
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 8);
                        sb.append("Sending ");
                        sb.append(valueOf);
                        Log.d("MessengerIpcClient", sb.toString());
                    }
                    context = jVar.t0.f7112a;
                    Messenger messenger = jVar.p0;
                    Message obtain = Message.obtain();
                    obtain.what = poll.f7126c;
                    obtain.arg1 = poll.f7124a;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", poll.a());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", poll.f7127d);
                    obtain.setData(bundle);
                    try {
                        jVar.q0.a(obtain);
                    } catch (RemoteException e) {
                        jVar.a(2, e.getMessage());
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized boolean a(o oVar) {
        Context context;
        ScheduledExecutorService scheduledExecutorService;
        int i = this.o0;
        if (i == 0) {
            this.r0.add(oVar);
            a0.b(this.o0 == 0);
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Starting bind to GmsCore");
            }
            this.o0 = 1;
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            a a2 = a.a();
            context = this.t0.f7112a;
            if (!a2.a(context, intent, this, 1)) {
                a(0, "Unable to bind to service");
            } else {
                scheduledExecutorService = this.t0.f7113b;
                scheduledExecutorService.schedule(new Runnable(this) { // from class: com.google.firebase.iid.l
                    private final j o0;

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.o0 = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.o0.a();
                    }
                }, 30L, TimeUnit.SECONDS);
            }
            return true;
        } else if (i == 1) {
            this.r0.add(oVar);
            return true;
        } else if (i != 2) {
            if (!(i == 3 || i == 4)) {
                int i2 = this.o0;
                StringBuilder sb = new StringBuilder(26);
                sb.append("Unknown state: ");
                sb.append(i2);
                throw new IllegalStateException(sb.toString());
            }
            return false;
        } else {
            this.r0.add(oVar);
            c();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void b() {
        Context context;
        if (this.o0 == 2 && this.r0.isEmpty() && this.s0.size() == 0) {
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
            }
            this.o0 = 3;
            a a2 = a.a();
            context = this.t0.f7112a;
            a2.a(context, this);
        }
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        if (iBinder == null) {
            a(0, "Null service connection");
            return;
        }
        try {
            this.q0 = new m(iBinder);
            this.o0 = 2;
            c();
        } catch (RemoteException e) {
            a(0, e.getMessage());
        }
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        a(2, "Service disconnected");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean a(Message message) {
        int i = message.arg1;
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            StringBuilder sb = new StringBuilder(41);
            sb.append("Received response to request: ");
            sb.append(i);
            Log.d("MessengerIpcClient", sb.toString());
        }
        synchronized (this) {
            o<?> oVar = this.s0.get(i);
            if (oVar == null) {
                StringBuilder sb2 = new StringBuilder(50);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            this.s0.remove(i);
            b();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                oVar.a(new zzam(4, "Not supported by GmsCore"));
            } else {
                oVar.a(data);
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void a(int i, String str) {
        Context context;
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String valueOf = String.valueOf(str);
            Log.d("MessengerIpcClient", valueOf.length() != 0 ? "Disconnected: ".concat(valueOf) : new String("Disconnected: "));
        }
        int i2 = this.o0;
        if (i2 == 0) {
            throw new IllegalStateException();
        } else if (i2 == 1 || i2 == 2) {
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Unbinding service");
            }
            this.o0 = 4;
            a a2 = a.a();
            context = this.t0.f7112a;
            a2.a(context, this);
            zzam zzamVar = new zzam(i, str);
            for (o<?> oVar : this.r0) {
                oVar.a(zzamVar);
            }
            this.r0.clear();
            for (int i3 = 0; i3 < this.s0.size(); i3++) {
                this.s0.valueAt(i3).a(zzamVar);
            }
            this.s0.clear();
        } else if (i2 == 3) {
            this.o0 = 4;
        } else if (i2 != 4) {
            int i4 = this.o0;
            StringBuilder sb = new StringBuilder(26);
            sb.append("Unknown state: ");
            sb.append(i4);
            throw new IllegalStateException(sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void a() {
        if (this.o0 == 1) {
            a(1, "Timed out while binding");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void a(int i) {
        o<?> oVar = this.s0.get(i);
        if (oVar != null) {
            StringBuilder sb = new StringBuilder(31);
            sb.append("Timing out request: ");
            sb.append(i);
            Log.w("MessengerIpcClient", sb.toString());
            this.s0.remove(i);
            oVar.a(new zzam(3, "Timed out waiting for response"));
            b();
        }
    }
}
