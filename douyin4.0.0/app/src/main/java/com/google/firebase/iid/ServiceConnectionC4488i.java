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
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.stats.C3296a;
import com.google.android.gms.internal.p218c.HandlerC3420e;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.firebase.iid.i */
/* loaded from: classes2.dex */
public final class ServiceConnectionC4488i implements ServiceConnection {
    @GuardedBy("this")

    /* renamed from: a */
    int f25225a;

    /* renamed from: b */
    final Messenger f25226b;

    /* renamed from: c */
    C4491l f25227c;
    @GuardedBy("this")

    /* renamed from: d */
    final Queue<AbstractC4493n<?>> f25228d;
    @GuardedBy("this")

    /* renamed from: e */
    final SparseArray<AbstractC4493n<?>> f25229e;

    /* renamed from: f */
    final /* synthetic */ C4486g f25230f;

    private ServiceConnectionC4488i(C4486g gVar) {
        this.f25230f = gVar;
        this.f25225a = 0;
        this.f25226b = new Messenger(new HandlerC3420e(Looper.getMainLooper(), new Handler.Callback(this) { // from class: com.google.firebase.iid.h

            /* renamed from: a */
            private final ServiceConnectionC4488i f25224a;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25224a = this;
            }

            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f25224a.m16527a(message);
            }
        }));
        this.f25228d = new ArrayDeque();
        this.f25229e = new SparseArray<>();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final synchronized boolean m16526a(AbstractC4493n nVar) {
        Context context;
        ScheduledExecutorService scheduledExecutorService;
        switch (this.f25225a) {
            case 0:
                this.f25228d.add(nVar);
                C3156aa.m21631a(this.f25225a == 0);
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Starting bind to GmsCore");
                }
                this.f25225a = 1;
                Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                intent.setPackage("com.google.android.gms");
                C3296a a = C3296a.m21121a();
                context = this.f25230f.f25220b;
                if (!a.m21120a(context, intent, this, 1)) {
                    m16528a(0, "Unable to bind to service");
                } else {
                    scheduledExecutorService = this.f25230f.f25221c;
                    scheduledExecutorService.schedule(new Runnable(this) { // from class: com.google.firebase.iid.k

                        /* renamed from: a */
                        private final ServiceConnectionC4488i f25232a;

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f25232a = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f25232a.m16525b();
                        }
                    }, 30L, TimeUnit.SECONDS);
                }
                return true;
            case 1:
                this.f25228d.add(nVar);
                return true;
            case 2:
                this.f25228d.add(nVar);
                m16524c();
                return true;
            case 3:
            case 4:
                return false;
            default:
                int i = this.f25225a;
                StringBuilder sb = new StringBuilder(26);
                sb.append("Unknown state: ");
                sb.append(i);
                throw new IllegalStateException(sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final boolean m16527a(Message message) {
        int i = message.arg1;
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            StringBuilder sb = new StringBuilder(41);
            sb.append("Received response to request: ");
            sb.append(i);
            Log.d("MessengerIpcClient", sb.toString());
        }
        synchronized (this) {
            AbstractC4493n<?> nVar = this.f25229e.get(i);
            if (nVar == null) {
                StringBuilder sb2 = new StringBuilder(50);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            this.f25229e.remove(i);
            m16530a();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                nVar.m16522a(new zzam(4, "Not supported by GmsCore"));
            } else {
                nVar.mo16519a(data);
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
            m16528a(0, "Null service connection");
            return;
        }
        try {
            this.f25227c = new C4491l(iBinder);
            this.f25225a = 2;
            m16524c();
        } catch (RemoteException e) {
            m16528a(0, e.getMessage());
        }
    }

    /* renamed from: c */
    private final void m16524c() {
        ScheduledExecutorService scheduledExecutorService;
        scheduledExecutorService = this.f25230f.f25221c;
        scheduledExecutorService.execute(new Runnable(this) { // from class: com.google.firebase.iid.j

            /* renamed from: a */
            private final ServiceConnectionC4488i f25231a;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25231a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                final AbstractC4493n<?> poll;
                ScheduledExecutorService scheduledExecutorService2;
                Context context;
                final ServiceConnectionC4488i iVar = this.f25231a;
                while (true) {
                    synchronized (iVar) {
                        if (iVar.f25225a == 2) {
                            if (iVar.f25228d.isEmpty()) {
                                iVar.m16530a();
                                return;
                            }
                            poll = iVar.f25228d.poll();
                            iVar.f25229e.put(poll.f25237a, poll);
                            scheduledExecutorService2 = iVar.f25230f.f25221c;
                            scheduledExecutorService2.schedule(new Runnable(iVar, poll) { // from class: com.google.firebase.iid.m

                                /* renamed from: a */
                                private final ServiceConnectionC4488i f25235a;

                                /* renamed from: b */
                                private final AbstractC4493n f25236b;

                                /* JADX INFO: Access modifiers changed from: package-private */
                                {
                                    this.f25235a = iVar;
                                    this.f25236b = poll;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f25235a.m16529a(this.f25236b.f25237a);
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
                    context = iVar.f25230f.f25220b;
                    Messenger messenger = iVar.f25226b;
                    Message obtain = Message.obtain();
                    obtain.what = poll.f25239c;
                    obtain.arg1 = poll.f25237a;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", poll.mo16520a());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", poll.f25240d);
                    obtain.setData(bundle);
                    try {
                        iVar.f25227c.m16523a(obtain);
                    } catch (RemoteException e) {
                        iVar.m16528a(2, e.getMessage());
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
        m16528a(2, "Service disconnected");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final synchronized void m16528a(int i, String str) {
        Context context;
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String valueOf = String.valueOf(str);
            Log.d("MessengerIpcClient", valueOf.length() != 0 ? "Disconnected: ".concat(valueOf) : new String("Disconnected: "));
        }
        switch (this.f25225a) {
            case 0:
                throw new IllegalStateException();
            case 1:
            case 2:
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Unbinding service");
                }
                this.f25225a = 4;
                C3296a a = C3296a.m21121a();
                context = this.f25230f.f25220b;
                a.m21119a(context, this);
                zzam zzamVar = new zzam(i, str);
                for (AbstractC4493n<?> nVar : this.f25228d) {
                    nVar.m16522a(zzamVar);
                }
                this.f25228d.clear();
                for (int i2 = 0; i2 < this.f25229e.size(); i2++) {
                    this.f25229e.valueAt(i2).m16522a(zzamVar);
                }
                this.f25229e.clear();
                return;
            case 3:
                this.f25225a = 4;
                return;
            case 4:
                return;
            default:
                int i3 = this.f25225a;
                StringBuilder sb = new StringBuilder(26);
                sb.append("Unknown state: ");
                sb.append(i3);
                throw new IllegalStateException(sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final synchronized void m16530a() {
        Context context;
        if (this.f25225a == 2 && this.f25228d.isEmpty() && this.f25229e.size() == 0) {
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
            }
            this.f25225a = 3;
            C3296a a = C3296a.m21121a();
            context = this.f25230f.f25220b;
            a.m21119a(context, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final synchronized void m16525b() {
        if (this.f25225a == 1) {
            m16528a(1, "Timed out while binding");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final synchronized void m16529a(int i) {
        AbstractC4493n<?> nVar = this.f25229e.get(i);
        if (nVar != null) {
            StringBuilder sb = new StringBuilder(31);
            sb.append("Timing out request: ");
            sb.append(i);
            Log.w("MessengerIpcClient", sb.toString());
            this.f25229e.remove(i);
            nVar.m16522a(new zzam(3, "Timed out waiting for response"));
            m16530a();
        }
    }
}
