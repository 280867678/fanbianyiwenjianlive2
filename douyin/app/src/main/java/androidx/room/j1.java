package androidx.room;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.f1;
import androidx.room.g1;
import androidx.room.i1;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MultiInstanceInvalidationClient.java */
/* loaded from: classes.dex */
public class j1 {

    /* renamed from: a  reason: collision with root package name */
    final Context f1876a;

    /* renamed from: b  reason: collision with root package name */
    final String f1877b;

    /* renamed from: c  reason: collision with root package name */
    int f1878c;

    /* renamed from: d  reason: collision with root package name */
    final i1 f1879d;
    final i1.c e;
    @Nullable
    g1 f;
    final Executor g;
    final f1 h = new a();
    final AtomicBoolean i = new AtomicBoolean(false);
    final ServiceConnection j = new b();
    final Runnable k = new c();
    final Runnable l = new d();

    /* compiled from: MultiInstanceInvalidationClient.java */
    /* loaded from: classes.dex */
    class a extends f1.b {

        /* compiled from: MultiInstanceInvalidationClient.java */
        /* renamed from: androidx.room.j1$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0056a implements Runnable {
            final /* synthetic */ String[] o0;

            RunnableC0056a(String[] strArr) {
                this.o0 = strArr;
            }

            @Override // java.lang.Runnable
            public void run() {
                j1.this.f1879d.a(this.o0);
            }
        }

        a() {
        }

        @Override // androidx.room.f1
        public void a(String[] strArr) {
            j1.this.g.execute(new RunnableC0056a(strArr));
        }
    }

    /* compiled from: MultiInstanceInvalidationClient.java */
    /* loaded from: classes.dex */
    class b implements ServiceConnection {
        b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            j1.this.f = g1.b.a(iBinder);
            j1 j1Var = j1.this;
            j1Var.g.execute(j1Var.k);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            j1 j1Var = j1.this;
            j1Var.g.execute(j1Var.l);
            j1.this.f = null;
        }
    }

    /* compiled from: MultiInstanceInvalidationClient.java */
    /* loaded from: classes.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                g1 g1Var = j1.this.f;
                if (g1Var != null) {
                    j1.this.f1878c = g1Var.a(j1.this.h, j1.this.f1877b);
                    j1.this.f1879d.a(j1.this.e);
                }
            } catch (RemoteException e) {
                Log.w("ROOM", "Cannot register multi-instance invalidation callback", e);
            }
        }
    }

    /* compiled from: MultiInstanceInvalidationClient.java */
    /* loaded from: classes.dex */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j1 j1Var = j1.this;
            j1Var.f1879d.c(j1Var.e);
        }
    }

    /* compiled from: MultiInstanceInvalidationClient.java */
    /* loaded from: classes.dex */
    class e extends i1.c {
        e(String[] strArr) {
            super(strArr);
        }

        @Override // androidx.room.i1.c
        public void a(@NonNull Set<String> set) {
            if (!j1.this.i.get()) {
                try {
                    g1 g1Var = j1.this.f;
                    if (g1Var != null) {
                        g1Var.a(j1.this.f1878c, (String[]) set.toArray(new String[0]));
                    }
                } catch (RemoteException e) {
                    Log.w("ROOM", "Cannot broadcast invalidation", e);
                }
            }
        }

        @Override // androidx.room.i1.c
        boolean a() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public j1(Context context, String str, i1 i1Var, Executor executor) {
        this.f1876a = context.getApplicationContext();
        this.f1877b = str;
        this.f1879d = i1Var;
        this.g = executor;
        this.e = new e((String[]) i1Var.f1860a.keySet().toArray(new String[0]));
        this.f1876a.bindService(new Intent(this.f1876a, MultiInstanceInvalidationService.class), this.j, 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        if (this.i.compareAndSet(false, true)) {
            this.f1879d.c(this.e);
            try {
                g1 g1Var = this.f;
                if (g1Var != null) {
                    g1Var.a(this.h, this.f1878c);
                }
            } catch (RemoteException e2) {
                Log.w("ROOM", "Cannot unregister multi-instance invalidation callback", e2);
            }
            this.f1876a.unbindService(this.j);
        }
    }
}
