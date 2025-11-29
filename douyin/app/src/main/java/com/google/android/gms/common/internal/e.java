package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.BinderThread;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.m;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.common.internal.s;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.concurrent.GuardedBy;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class e<T extends IInterface> {
    @KeepForSdk
    public static final int B = 1;
    @KeepForSdk
    public static final int C = 4;
    @KeepForSdk
    public static final int D = 5;
    @KeepForSdk
    public static final String F = "pendingIntent";
    @KeepForSdk
    public static final String G = "<<default account>>";
    @VisibleForTesting
    protected AtomicInteger A;

    /* renamed from: a  reason: collision with root package name */
    private int f5979a;

    /* renamed from: b  reason: collision with root package name */
    private long f5980b;

    /* renamed from: c  reason: collision with root package name */
    private long f5981c;

    /* renamed from: d  reason: collision with root package name */
    private int f5982d;
    private long e;
    @VisibleForTesting
    private e1 f;
    private final Context g;
    private final Looper h;
    private final m i;
    private final com.google.android.gms.common.e j;
    final Handler k;
    private final Object l;
    private final Object m;
    @GuardedBy("mServiceBrokerLock")
    private s n;
    @VisibleForTesting
    protected c o;
    @GuardedBy("mLock")
    private T p;
    private final ArrayList<h<?>> q;
    @GuardedBy("mLock")
    private j r;
    @GuardedBy("mLock")
    private int s;
    private final a t;
    private final b u;
    private final int v;
    private final String w;
    private ConnectionResult x;
    private boolean y;
    private volatile zzb z;
    private static final Feature[] E = new Feature[0];
    @KeepForSdk
    public static final String[] H = {"service_esmobile", "service_googleme"};

    @KeepForSdk
    /* loaded from: classes.dex */
    public interface a {
        @KeepForSdk
        void a(@Nullable Bundle bundle);

        @KeepForSdk
        void g(int i);
    }

    @KeepForSdk
    /* loaded from: classes.dex */
    public interface b {
        void a(@NonNull ConnectionResult connectionResult);
    }

    @KeepForSdk
    /* loaded from: classes.dex */
    public interface c {
        @KeepForSdk
        void a(@NonNull ConnectionResult connectionResult);
    }

    /* loaded from: classes.dex */
    protected class d implements c {
        @KeepForSdk
        public d() {
        }

        @Override // com.google.android.gms.common.internal.e.c
        public void a(@NonNull ConnectionResult connectionResult) {
            if (connectionResult.b0()) {
                e eVar = e.this;
                eVar.a((p) null, eVar.w());
            } else if (e.this.u != null) {
                e.this.u.a(connectionResult);
            }
        }
    }

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.internal.e$e  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0218e {
        @KeepForSdk
        void a();
    }

    /* loaded from: classes.dex */
    private abstract class f extends h<Boolean> {

        /* renamed from: d  reason: collision with root package name */
        private final int f5984d;
        private final Bundle e;

        @BinderThread
        protected f(int i, Bundle bundle) {
            super(true);
            this.f5984d = i;
            this.e = bundle;
        }

        protected abstract void a(ConnectionResult connectionResult);

        @Override // com.google.android.gms.common.internal.e.h
        protected final /* synthetic */ void a(Boolean bool) {
            PendingIntent pendingIntent = null;
            if (bool == null) {
                e.this.b(1, null);
                return;
            }
            int i = this.f5984d;
            if (i != 0) {
                if (i != 10) {
                    e.this.b(1, null);
                    Bundle bundle = this.e;
                    if (bundle != null) {
                        pendingIntent = (PendingIntent) bundle.getParcelable(e.F);
                    }
                    a(new ConnectionResult(this.f5984d, pendingIntent));
                    return;
                }
                e.this.b(1, null);
                throw new IllegalStateException(String.format("A fatal developer error has occurred. Class name: %s. Start service action: %s. Service Descriptor: %s. ", getClass().getSimpleName(), e.this.z(), e.this.y()));
            } else if (!e()) {
                e.this.b(1, null);
                a(new ConnectionResult(8, null));
            }
        }

        @Override // com.google.android.gms.common.internal.e.h
        protected final void c() {
        }

        protected abstract boolean e();
    }

    /* loaded from: classes.dex */
    final class g extends c.c.a.a.d.b.e {
        public g(Looper looper) {
            super(looper);
        }

        private static void a(Message message) {
            h hVar = (h) message.obj;
            hVar.c();
            hVar.b();
        }

        private static boolean b(Message message) {
            int i = message.what;
            return i == 2 || i == 1 || i == 7;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ConnectionResult connectionResult;
            ConnectionResult connectionResult2;
            if (e.this.A.get() == message.arg1) {
                int i = message.what;
                if ((i == 1 || i == 7 || ((i == 4 && !e.this.p()) || message.what == 5)) && !e.this.a()) {
                    a(message);
                    return;
                }
                int i2 = message.what;
                PendingIntent pendingIntent = null;
                if (i2 == 4) {
                    e.this.x = new ConnectionResult(message.arg2);
                    if (!e.this.D() || e.this.y) {
                        if (e.this.x != null) {
                            connectionResult2 = e.this.x;
                        } else {
                            connectionResult2 = new ConnectionResult(8);
                        }
                        e.this.o.a(connectionResult2);
                        e.this.a(connectionResult2);
                        return;
                    }
                    e.this.b(3, null);
                } else if (i2 == 5) {
                    if (e.this.x != null) {
                        connectionResult = e.this.x;
                    } else {
                        connectionResult = new ConnectionResult(8);
                    }
                    e.this.o.a(connectionResult);
                    e.this.a(connectionResult);
                } else if (i2 == 3) {
                    Object obj = message.obj;
                    if (obj instanceof PendingIntent) {
                        pendingIntent = (PendingIntent) obj;
                    }
                    ConnectionResult connectionResult3 = new ConnectionResult(message.arg2, pendingIntent);
                    e.this.o.a(connectionResult3);
                    e.this.a(connectionResult3);
                } else if (i2 == 6) {
                    e.this.b(5, null);
                    if (e.this.t != null) {
                        e.this.t.g(message.arg2);
                    }
                    e.this.a(message.arg2);
                    e.this.a(5, 1, (int) null);
                } else if (i2 == 2 && !e.this.isConnected()) {
                    a(message);
                } else if (b(message)) {
                    ((h) message.obj).d();
                } else {
                    int i3 = message.what;
                    StringBuilder sb = new StringBuilder(45);
                    sb.append("Don't know how to handle message: ");
                    sb.append(i3);
                    Log.wtf("GmsClient", sb.toString(), new Exception());
                }
            } else if (b(message)) {
                a(message);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public abstract class h<TListener> {

        /* renamed from: a  reason: collision with root package name */
        private TListener f5986a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f5987b = false;

        public h(TListener tlistener) {
            this.f5986a = tlistener;
        }

        public final void a() {
            synchronized (this) {
                this.f5986a = null;
            }
        }

        protected abstract void a(TListener tlistener);

        public final void b() {
            a();
            synchronized (e.this.q) {
                e.this.q.remove(this);
            }
        }

        protected abstract void c();

        public final void d() {
            TListener tlistener;
            synchronized (this) {
                tlistener = this.f5986a;
                if (this.f5987b) {
                    String valueOf = String.valueOf(this);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 47);
                    sb.append("Callback proxy ");
                    sb.append(valueOf);
                    sb.append(" being reused. This is not safe.");
                    Log.w("GmsClient", sb.toString());
                }
            }
            if (tlistener != null) {
                try {
                    a(tlistener);
                } catch (RuntimeException e) {
                    c();
                    throw e;
                }
            } else {
                c();
            }
            synchronized (this) {
                this.f5987b = true;
            }
            b();
        }
    }

    @VisibleForTesting
    /* loaded from: classes.dex */
    public static final class i extends r.a {

        /* renamed from: d  reason: collision with root package name */
        private e f5989d;
        private final int e;

        public i(@NonNull e eVar, int i) {
            this.f5989d = eVar;
            this.e = i;
        }

        @Override // com.google.android.gms.common.internal.r
        @BinderThread
        public final void a(int i, @Nullable Bundle bundle) {
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        }

        @Override // com.google.android.gms.common.internal.r
        @BinderThread
        public final void a(int i, @NonNull IBinder iBinder, @Nullable Bundle bundle) {
            a0.a(this.f5989d, "onPostInitComplete can be called only once per call to getRemoteService");
            this.f5989d.a(i, iBinder, bundle, this.e);
            this.f5989d = null;
        }

        @Override // com.google.android.gms.common.internal.r
        @BinderThread
        public final void a(int i, @NonNull IBinder iBinder, @NonNull zzb zzbVar) {
            a0.a(this.f5989d, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            a0.a(zzbVar);
            this.f5989d.a(zzbVar);
            a(i, iBinder, zzbVar.o0);
        }
    }

    @VisibleForTesting
    /* loaded from: classes.dex */
    public final class j implements ServiceConnection {
        private final int o0;

        public j(int i) {
            this.o0 = i;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            s sVar;
            if (iBinder == null) {
                e.this.c(16);
                return;
            }
            synchronized (e.this.m) {
                e eVar = e.this;
                if (iBinder == null) {
                    sVar = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof s)) {
                        sVar = new s.a.C0221a(iBinder);
                    } else {
                        sVar = (s) queryLocalInterface;
                    }
                }
                eVar.n = sVar;
            }
            e.this.a(0, (Bundle) null, this.o0);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            synchronized (e.this.m) {
                e.this.n = null;
            }
            Handler handler = e.this.k;
            handler.sendMessage(handler.obtainMessage(6, this.o0, 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public final class k extends f {
        private final IBinder g;

        @BinderThread
        public k(int i, IBinder iBinder, Bundle bundle) {
            super(i, bundle);
            this.g = iBinder;
        }

        @Override // com.google.android.gms.common.internal.e.f
        protected final void a(ConnectionResult connectionResult) {
            if (e.this.u != null) {
                e.this.u.a(connectionResult);
            }
            e.this.a(connectionResult);
        }

        @Override // com.google.android.gms.common.internal.e.f
        protected final boolean e() {
            try {
                String interfaceDescriptor = this.g.getInterfaceDescriptor();
                if (!e.this.y().equals(interfaceDescriptor)) {
                    String y = e.this.y();
                    StringBuilder sb = new StringBuilder(String.valueOf(y).length() + 34 + String.valueOf(interfaceDescriptor).length());
                    sb.append("service descriptor mismatch: ");
                    sb.append(y);
                    sb.append(" vs. ");
                    sb.append(interfaceDescriptor);
                    Log.e("GmsClient", sb.toString());
                    return false;
                }
                IInterface a2 = e.this.a(this.g);
                if (a2 == null || (!e.this.a(2, 4, (int) a2) && !e.this.a(3, 4, (int) a2))) {
                    return false;
                }
                e.this.x = null;
                Bundle m = e.this.m();
                if (e.this.t == null) {
                    return true;
                }
                e.this.t.a(m);
                return true;
            } catch (RemoteException unused) {
                Log.w("GmsClient", "service probably died");
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public final class l extends f {
        @BinderThread
        public l(int i, @Nullable Bundle bundle) {
            super(i, null);
        }

        @Override // com.google.android.gms.common.internal.e.f
        protected final void a(ConnectionResult connectionResult) {
            if (!e.this.p() || !e.this.D()) {
                e.this.o.a(connectionResult);
                e.this.a(connectionResult);
                return;
            }
            e.this.c(16);
        }

        @Override // com.google.android.gms.common.internal.e.f
        protected final boolean e() {
            e.this.o.a(ConnectionResult.O0);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public e(Context context, Looper looper, int i2, a aVar, b bVar, String str) {
        this(context, looper, m.a(context), com.google.android.gms.common.e.a(), i2, (a) a0.a(aVar), (b) a0.a(bVar), str);
    }

    @Nullable
    private final String B() {
        String str = this.w;
        return str == null ? this.g.getClass().getName() : str;
    }

    private final boolean C() {
        boolean z;
        synchronized (this.l) {
            z = this.s == 3;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean D() {
        if (this.y || TextUtils.isEmpty(y()) || TextUtils.isEmpty(u())) {
            return false;
        }
        try {
            Class.forName(y());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(zzb zzbVar) {
        this.z = zzbVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(int i2, T t) {
        e1 e1Var;
        a0.a((i2 == 4) == (t != null));
        synchronized (this.l) {
            this.s = i2;
            this.p = t;
            a(i2, (int) t);
            if (i2 != 1) {
                if (i2 == 2 || i2 == 3) {
                    if (!(this.r == null || this.f == null)) {
                        String c2 = this.f.c();
                        String a2 = this.f.a();
                        StringBuilder sb = new StringBuilder(String.valueOf(c2).length() + 70 + String.valueOf(a2).length());
                        sb.append("Calling connect() while still connected, missing disconnect() for ");
                        sb.append(c2);
                        sb.append(" on ");
                        sb.append(a2);
                        Log.e("GmsClient", sb.toString());
                        this.i.a(this.f.c(), this.f.a(), this.f.b(), this.r, B());
                        this.A.incrementAndGet();
                    }
                    this.r = new j(this.A.get());
                    if (this.s != 3 || u() == null) {
                        e1Var = new e1(A(), z(), false, TsExtractor.x);
                    } else {
                        e1Var = new e1(s().getPackageName(), u(), true, TsExtractor.x);
                    }
                    this.f = e1Var;
                    if (!this.i.a(new m.a(this.f.c(), this.f.a(), this.f.b()), this.r, B())) {
                        String c3 = this.f.c();
                        String a3 = this.f.a();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(c3).length() + 34 + String.valueOf(a3).length());
                        sb2.append("unable to connect to service: ");
                        sb2.append(c3);
                        sb2.append(" on ");
                        sb2.append(a3);
                        Log.e("GmsClient", sb2.toString());
                        a(16, (Bundle) null, this.A.get());
                    }
                } else if (i2 == 4) {
                    a((e<T>) t);
                }
            } else if (this.r != null) {
                this.i.a(this.f.c(), this.f.a(), this.f.b(), this.r, B());
                this.r = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(int i2) {
        int i3;
        if (C()) {
            i3 = 5;
            this.y = true;
        } else {
            i3 = 4;
        }
        Handler handler = this.k;
        handler.sendMessage(handler.obtainMessage(i3, this.A.get(), 16));
    }

    @KeepForSdk
    protected String A() {
        return "com.google.android.gms";
    }

    @Nullable
    @KeepForSdk
    protected abstract T a(IBinder iBinder);

    @KeepForSdk
    void a(int i2, T t) {
    }

    @KeepForSdk
    public boolean b() {
        return false;
    }

    @KeepForSdk
    public boolean c() {
        return false;
    }

    @KeepForSdk
    public String d() {
        e1 e1Var;
        if (isConnected() && (e1Var = this.f) != null) {
            return e1Var.a();
        }
        throw new RuntimeException("Failed to connect when checking package");
    }

    @KeepForSdk
    public void disconnect() {
        this.A.incrementAndGet();
        synchronized (this.q) {
            int size = this.q.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.q.get(i2).a();
            }
            this.q.clear();
        }
        synchronized (this.m) {
            this.n = null;
        }
        b(1, null);
    }

    @KeepForSdk
    public boolean g() {
        return true;
    }

    @KeepForSdk
    public int h() {
        return com.google.android.gms.common.e.f5944a;
    }

    @Nullable
    @KeepForSdk
    public final Feature[] i() {
        zzb zzbVar = this.z;
        if (zzbVar == null) {
            return null;
        }
        return zzbVar.p0;
    }

    @KeepForSdk
    public boolean isConnected() {
        boolean z;
        synchronized (this.l) {
            z = this.s == 4;
        }
        return z;
    }

    @KeepForSdk
    public Intent j() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    @KeepForSdk
    public boolean k() {
        return false;
    }

    @Nullable
    @KeepForSdk
    public IBinder l() {
        synchronized (this.m) {
            if (this.n == null) {
                return null;
            }
            return this.n.asBinder();
        }
    }

    @KeepForSdk
    public Bundle m() {
        return null;
    }

    @KeepForSdk
    public void n() {
        int a2 = this.j.a(this.g, h());
        if (a2 != 0) {
            b(1, null);
            a(new d(), a2, (PendingIntent) null);
            return;
        }
        a(new d());
    }

    @KeepForSdk
    protected final void o() {
        if (!isConnected()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    @KeepForSdk
    protected boolean p() {
        return false;
    }

    @KeepForSdk
    public Account q() {
        return null;
    }

    @KeepForSdk
    public Feature[] r() {
        return E;
    }

    @KeepForSdk
    public final Context s() {
        return this.g;
    }

    @KeepForSdk
    protected Bundle t() {
        return new Bundle();
    }

    @Nullable
    @KeepForSdk
    protected String u() {
        return null;
    }

    @KeepForSdk
    public final Looper v() {
        return this.h;
    }

    @KeepForSdk
    protected Set<Scope> w() {
        return Collections.EMPTY_SET;
    }

    @KeepForSdk
    public final T x() throws DeadObjectException {
        T t;
        synchronized (this.l) {
            if (this.s != 5) {
                o();
                a0.b(this.p != null, "Client is connected but service is null");
                t = this.p;
            } else {
                throw new DeadObjectException();
            }
        }
        return t;
    }

    @NonNull
    @KeepForSdk
    protected abstract String y();

    @NonNull
    @KeepForSdk
    protected abstract String z();

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    @CallSuper
    public void a(@NonNull T t) {
        this.f5981c = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    @CallSuper
    public void a(int i2) {
        this.f5979a = i2;
        this.f5980b = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    @CallSuper
    public void a(ConnectionResult connectionResult) {
        this.f5982d = connectionResult.X();
        this.e = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @VisibleForTesting
    @KeepForSdk
    public e(Context context, Looper looper, m mVar, com.google.android.gms.common.e eVar, int i2, a aVar, b bVar, String str) {
        this.l = new Object();
        this.m = new Object();
        this.q = new ArrayList<>();
        this.s = 1;
        this.x = null;
        this.y = false;
        this.z = null;
        this.A = new AtomicInteger(0);
        this.g = (Context) a0.a(context, "Context must not be null");
        this.h = (Looper) a0.a(looper, "Looper must not be null");
        this.i = (m) a0.a(mVar, "Supervisor must not be null");
        this.j = (com.google.android.gms.common.e) a0.a(eVar, "API availability must not be null");
        this.k = new g(looper);
        this.v = i2;
        this.t = aVar;
        this.u = bVar;
        this.w = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(int i2, int i3, T t) {
        synchronized (this.l) {
            if (this.s != i2) {
                return false;
            }
            b(i3, t);
            return true;
        }
    }

    @KeepForSdk
    public void a(@NonNull c cVar) {
        this.o = (c) a0.a(cVar, "Connection progress callbacks cannot be null.");
        b(2, null);
    }

    @KeepForSdk
    public boolean a() {
        boolean z;
        synchronized (this.l) {
            if (!(this.s == 2 || this.s == 3)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @VisibleForTesting
    @KeepForSdk
    protected void a(@NonNull c cVar, int i2, @Nullable PendingIntent pendingIntent) {
        this.o = (c) a0.a(cVar, "Connection progress callbacks cannot be null.");
        Handler handler = this.k;
        handler.sendMessage(handler.obtainMessage(3, this.A.get(), i2, pendingIntent));
    }

    @KeepForSdk
    protected void a(int i2, IBinder iBinder, Bundle bundle, int i3) {
        Handler handler = this.k;
        handler.sendMessage(handler.obtainMessage(1, i3, -1, new k(i2, iBinder, bundle)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @VisibleForTesting
    @KeepForSdk
    public e(Context context, Handler handler, m mVar, com.google.android.gms.common.e eVar, int i2, a aVar, b bVar) {
        this.l = new Object();
        this.m = new Object();
        this.q = new ArrayList<>();
        this.s = 1;
        this.x = null;
        this.y = false;
        this.z = null;
        this.A = new AtomicInteger(0);
        this.g = (Context) a0.a(context, "Context must not be null");
        this.k = (Handler) a0.a(handler, (Object) "Handler must not be null");
        this.h = handler.getLooper();
        this.i = (m) a0.a(mVar, "Supervisor must not be null");
        this.j = (com.google.android.gms.common.e) a0.a(eVar, "API availability must not be null");
        this.v = i2;
        this.t = aVar;
        this.u = bVar;
        this.w = null;
    }

    protected final void a(int i2, @Nullable Bundle bundle, int i3) {
        Handler handler = this.k;
        handler.sendMessage(handler.obtainMessage(7, i3, -1, new l(i2, null)));
    }

    @KeepForSdk
    @WorkerThread
    public void a(p pVar, Set<Scope> set) {
        Throwable e;
        Bundle t = t();
        GetServiceRequest getServiceRequest = new GetServiceRequest(this.v);
        getServiceRequest.r0 = this.g.getPackageName();
        getServiceRequest.u0 = t;
        if (set != null) {
            getServiceRequest.t0 = (Scope[]) set.toArray(new Scope[set.size()]);
        }
        if (k()) {
            getServiceRequest.v0 = q() != null ? q() : new Account("<<default account>>", com.google.android.gms.common.internal.b.f5967a);
            if (pVar != null) {
                getServiceRequest.s0 = pVar.asBinder();
            }
        } else if (b()) {
            getServiceRequest.v0 = q();
        }
        getServiceRequest.w0 = E;
        getServiceRequest.x0 = r();
        try {
            synchronized (this.m) {
                if (this.n != null) {
                    this.n.a(new i(this, this.A.get()), getServiceRequest);
                } else {
                    Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                }
            }
        } catch (DeadObjectException e2) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
            b(1);
        } catch (RemoteException e3) {
            e = e3;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            a(8, (IBinder) null, (Bundle) null, this.A.get());
        } catch (SecurityException e4) {
            throw e4;
        } catch (RuntimeException e5) {
            e = e5;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            a(8, (IBinder) null, (Bundle) null, this.A.get());
        }
    }

    @KeepForSdk
    public void b(int i2) {
        Handler handler = this.k;
        handler.sendMessage(handler.obtainMessage(6, this.A.get(), i2));
    }

    @KeepForSdk
    public void a(@NonNull AbstractC0218e eVar) {
        eVar.a();
    }

    @KeepForSdk
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int i2;
        T t;
        s sVar;
        synchronized (this.l) {
            i2 = this.s;
            t = this.p;
        }
        synchronized (this.m) {
            sVar = this.n;
        }
        printWriter.append((CharSequence) str).append("mConnectState=");
        if (i2 == 1) {
            printWriter.print("DISCONNECTED");
        } else if (i2 == 2) {
            printWriter.print("REMOTE_CONNECTING");
        } else if (i2 == 3) {
            printWriter.print("LOCAL_CONNECTING");
        } else if (i2 == 4) {
            printWriter.print("CONNECTED");
        } else if (i2 != 5) {
            printWriter.print("UNKNOWN");
        } else {
            printWriter.print("DISCONNECTING");
        }
        printWriter.append(" mService=");
        if (t == null) {
            printWriter.append("null");
        } else {
            printWriter.append((CharSequence) y()).append("@").append((CharSequence) Integer.toHexString(System.identityHashCode(t.asBinder())));
        }
        printWriter.append(" mServiceBroker=");
        if (sVar == null) {
            printWriter.println("null");
        } else {
            printWriter.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(sVar.asBinder())));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.f5981c > 0) {
            PrintWriter append = printWriter.append((CharSequence) str).append("lastConnectedTime=");
            long j2 = this.f5981c;
            String format = simpleDateFormat.format(new Date(j2));
            StringBuilder sb = new StringBuilder(String.valueOf(format).length() + 21);
            sb.append(j2);
            sb.append(" ");
            sb.append(format);
            append.println(sb.toString());
        }
        if (this.f5980b > 0) {
            printWriter.append((CharSequence) str).append("lastSuspendedCause=");
            int i3 = this.f5979a;
            if (i3 == 1) {
                printWriter.append("CAUSE_SERVICE_DISCONNECTED");
            } else if (i3 != 2) {
                printWriter.append((CharSequence) String.valueOf(i3));
            } else {
                printWriter.append("CAUSE_NETWORK_LOST");
            }
            PrintWriter append2 = printWriter.append(" lastSuspendedTime=");
            long j3 = this.f5980b;
            String format2 = simpleDateFormat.format(new Date(j3));
            StringBuilder sb2 = new StringBuilder(String.valueOf(format2).length() + 21);
            sb2.append(j3);
            sb2.append(" ");
            sb2.append(format2);
            append2.println(sb2.toString());
        }
        if (this.e > 0) {
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) com.google.android.gms.common.api.f.a(this.f5982d));
            PrintWriter append3 = printWriter.append(" lastFailedTime=");
            long j4 = this.e;
            String format3 = simpleDateFormat.format(new Date(j4));
            StringBuilder sb3 = new StringBuilder(String.valueOf(format3).length() + 21);
            sb3.append(j4);
            sb3.append(" ");
            sb3.append(format3);
            append3.println(sb3.toString());
        }
    }
}
