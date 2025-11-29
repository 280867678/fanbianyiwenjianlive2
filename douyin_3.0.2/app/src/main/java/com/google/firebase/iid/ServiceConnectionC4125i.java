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
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.stats.C2933a;
import com.google.android.gms.internal.p198c.HandlerC3057e;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.firebase.iid.i */
/* loaded from: classes.dex */
public final class ServiceConnectionC4125i implements ServiceConnection {
    @GuardedBy("this")

    /* renamed from: a */
    int f23199a;

    /* renamed from: b */
    final Messenger f23200b;

    /* renamed from: c */
    C4128l f23201c;
    @GuardedBy("this")

    /* renamed from: d */
    final Queue<AbstractC4130n<?>> f23202d;
    @GuardedBy("this")

    /* renamed from: e */
    final SparseArray<AbstractC4130n<?>> f23203e;

    /* renamed from: f */
    final /* synthetic */ C4123g f23204f;

    private ServiceConnectionC4125i(C4123g gVar) {
        this.f23204f = gVar;
        this.f23199a = 0;
        this.f23200b = new Messenger(new HandlerC3057e(Looper.getMainLooper(), new Handler.Callback(this) { // from class: com.google.firebase.iid.h

            /* renamed from: a */
            private final ServiceConnectionC4125i f23198a;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23198a = this;
            }

            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f23198a.m13942a(message);
            }
        }));
        this.f23202d = new ArrayDeque();
        this.f23203e = new SparseArray<>();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final synchronized boolean m13941a(AbstractC4130n nVar) {
        Context context;
        ScheduledExecutorService scheduledExecutorService;
        switch (this.f23199a) {
            case 0:
                this.f23202d.add(nVar);
                C2793aa.m19046a(this.f23199a == 0);
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Starting bind to GmsCore");
                }
                this.f23199a = 1;
                Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                intent.setPackage("com.google.android.gms");
                C2933a a = C2933a.m18536a();
                context = this.f23204f.f23194b;
                if (!a.m18535a(context, intent, this, 1)) {
                    m13943a(0, "Unable to bind to service");
                } else {
                    scheduledExecutorService = this.f23204f.f23195c;
                    scheduledExecutorService.schedule(new Runnable(this) { // from class: com.google.firebase.iid.k

                        /* renamed from: a */
                        private final ServiceConnectionC4125i f23206a;

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f23206a = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f23206a.m13940b();
                        }
                    }, 30L, TimeUnit.SECONDS);
                }
                return true;
            case 1:
                this.f23202d.add(nVar);
                return true;
            case 2:
                this.f23202d.add(nVar);
                m13939c();
                return true;
            case 3:
            case 4:
                return false;
            default:
                int i = this.f23199a;
                StringBuilder sb = new StringBuilder(26);
                sb.append("Unknown state: ");
                sb.append(i);
                throw new IllegalStateException(sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final boolean m13942a(Message message) {
        int i = message.arg1;
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            StringBuilder sb = new StringBuilder(41);
            sb.append("Received response to request: ");
            sb.append(i);
            Log.d("MessengerIpcClient", sb.toString());
        }
        synchronized (this) {
            AbstractC4130n<?> nVar = this.f23203e.get(i);
            if (nVar == null) {
                StringBuilder sb2 = new StringBuilder(50);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            this.f23203e.remove(i);
            m13945a();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                nVar.m13937a(new zzam(4, "Not supported by GmsCore"));
            } else {
                nVar.mo13934a(data);
            }
            return true;
        }
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        if (iBinder == null) {
            m13943a(0, "Null service connection");
            return;
        }
        try {
            this.f23201c = new C4128l(iBinder);
            this.f23199a = 2;
            m13939c();
        } catch (RemoteException e) {
            m13943a(0, e.getMessage());
        }
    }

    /* renamed from: c */
    private final void m13939c() {
        ScheduledExecutorService scheduledExecutorService;
        scheduledExecutorService = this.f23204f.f23195c;
        scheduledExecutorService.execute(new Runnable(this) { // from class: com.google.firebase.iid.j

            /* renamed from: a */
            private final ServiceConnectionC4125i f23205a;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23205a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                final AbstractC4130n<?> poll;
                ScheduledExecutorService scheduledExecutorService2;
                Context context;
                final ServiceConnectionC4125i iVar = this.f23205a;
                while (true) {
                    synchronized (iVar) {
                        if (iVar.f23199a == 2) {
                            if (iVar.f23202d.isEmpty()) {
                                iVar.m13945a();
                                return;
                            }
                            poll = iVar.f23202d.poll();
                            iVar.f23203e.put(poll.f23211a, poll);
                            scheduledExecutorService2 = iVar.f23204f.f23195c;
                            scheduledExecutorService2.schedule(new Runnable(iVar, poll) { // from class: com.google.firebase.iid.m

                                /* renamed from: a */
                                private final ServiceConnectionC4125i f23209a;

                                /* renamed from: b */
                                private final AbstractC4130n f23210b;

                                /* JADX INFO: Access modifiers changed from: package-private */
                                {
                                    this.f23209a = iVar;
                                    this.f23210b = poll;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f23209a.m13944a(this.f23210b.f23211a);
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
                    context = iVar.f23204f.f23194b;
                    Messenger messenger = iVar.f23200b;
                    Message obtain = Message.obtain();
                    obtain.what = poll.f23213c;
                    obtain.arg1 = poll.f23211a;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", poll.mo13935a());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", poll.f23214d);
                    obtain.setData(bundle);
                    try {
                        iVar.f23201c.m13938a(obtain);
                    } catch (RemoteException e) {
                        iVar.m13943a(2, e.getMessage());
                    }
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        m13943a(2, "Service disconnected");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final synchronized void m13943a(int i, String str) {
        Context context;
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String valueOf = String.valueOf(str);
            Log.d("MessengerIpcClient", valueOf.length() != 0 ? "Disconnected: ".concat(valueOf) : new String("Disconnected: "));
        }
        switch (this.f23199a) {
            case 0:
                throw new IllegalStateException();
            case 1:
            case 2:
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Unbinding service");
                }
                this.f23199a = 4;
                C2933a a = C2933a.m18536a();
                context = this.f23204f.f23194b;
                a.m18534a(context, this);
                zzam zzamVar = new zzam(i, str);
                for (AbstractC4130n<?> nVar : this.f23202d) {
                    nVar.m13937a(zzamVar);
                }
                this.f23202d.clear();
                for (int i2 = 0; i2 < this.f23203e.size(); i2++) {
                    this.f23203e.valueAt(i2).m13937a(zzamVar);
                }
                this.f23203e.clear();
                return;
            case 3:
                this.f23199a = 4;
                return;
            case 4:
                return;
            default:
                int i3 = this.f23199a;
                StringBuilder sb = new StringBuilder(26);
                sb.append("Unknown state: ");
                sb.append(i3);
                throw new IllegalStateException(sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final synchronized void m13945a() {
        Context context;
        if (this.f23199a == 2 && this.f23202d.isEmpty() && this.f23203e.size() == 0) {
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
            }
            this.f23199a = 3;
            C2933a a = C2933a.m18536a();
            context = this.f23204f.f23194b;
            a.m18534a(context, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final synchronized void m13940b() {
        if (this.f23199a == 1) {
            m13943a(1, "Timed out while binding");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final synchronized void m13944a(int i) {
        AbstractC4130n<?> nVar = this.f23203e.get(i);
        if (nVar != null) {
            StringBuilder sb = new StringBuilder(31);
            sb.append("Timing out request: ");
            sb.append(i);
            Log.w("MessengerIpcClient", sb.toString());
            this.f23203e.remove(i);
            nVar.m13937a(new zzam(3, "Timed out waiting for response"));
            m13945a();
        }
    }
}
