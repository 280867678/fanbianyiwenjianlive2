package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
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
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.GmsClientSupervisor;
import com.google.android.gms.common.internal.IGmsCallbacks;
import com.google.android.gms.common.internal.IGmsServiceBroker;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class BaseGmsClient<T extends IInterface> {

    /* renamed from: a */
    public static final Feature[] f19936a = new Feature[0];
    @KeepForSdk

    /* renamed from: b */
    public static final String[] f19937b = {"service_esmobile", "service_googleme"};

    /* renamed from: A */
    public boolean f19938A;

    /* renamed from: B */
    public volatile com.google.android.gms.common.internal.zzb f19939B;
    @VisibleForTesting

    /* renamed from: C */
    public AtomicInteger f19940C;

    /* renamed from: c */
    public int f19941c;

    /* renamed from: d */
    public long f19942d;

    /* renamed from: e */
    public long f19943e;

    /* renamed from: f */
    public int f19944f;

    /* renamed from: g */
    public long f19945g;
    @VisibleForTesting

    /* renamed from: h */
    public zzh f19946h;

    /* renamed from: i */
    public final Context f19947i;

    /* renamed from: j */
    public final Looper f19948j;

    /* renamed from: k */
    public final GmsClientSupervisor f19949k;

    /* renamed from: l */
    public final GoogleApiAvailabilityLight f19950l;

    /* renamed from: m */
    public final Handler f19951m;

    /* renamed from: n */
    public final Object f19952n;

    /* renamed from: o */
    public final Object f19953o;

    /* renamed from: p */
    public IGmsServiceBroker f19954p;
    @VisibleForTesting

    /* renamed from: q */
    public ConnectionProgressReportCallbacks f19955q;

    /* renamed from: r */
    public T f19956r;

    /* renamed from: s */
    public final ArrayList<zzc<?>> f19957s;

    /* renamed from: t */
    public zze f19958t;

    /* renamed from: u */
    public int f19959u;

    /* renamed from: v */
    public final BaseConnectionCallbacks f19960v;

    /* renamed from: w */
    public final BaseOnConnectionFailedListener f19961w;

    /* renamed from: x */
    public final int f19962x;

    /* renamed from: y */
    public final String f19963y;

    /* renamed from: z */
    public ConnectionResult f19964z;

    @KeepForSdk
    /* loaded from: classes.dex */
    public interface BaseConnectionCallbacks {
        @KeepForSdk
        /* renamed from: a */
        void mo22199a(int i);

        @KeepForSdk
        /* renamed from: a */
        void mo22197a(@Nullable Bundle bundle);
    }

    @KeepForSdk
    /* loaded from: classes.dex */
    public interface BaseOnConnectionFailedListener {
        /* renamed from: a */
        void mo22196a(@NonNull ConnectionResult connectionResult);
    }

    @KeepForSdk
    /* loaded from: classes.dex */
    public interface ConnectionProgressReportCallbacks {
        @KeepForSdk
        /* renamed from: a */
        void mo24886a(@NonNull ConnectionResult connectionResult);
    }

    /* loaded from: classes.dex */
    protected class LegacyClientCallbackAdapter implements ConnectionProgressReportCallbacks {
        @KeepForSdk
        public LegacyClientCallbackAdapter() {
        }

        @Override // com.google.android.gms.common.internal.BaseGmsClient.ConnectionProgressReportCallbacks
        /* renamed from: a */
        public void mo24886a(@NonNull ConnectionResult connectionResult) {
            if (connectionResult.m24988i()) {
                BaseGmsClient baseGmsClient = BaseGmsClient.this;
                baseGmsClient.m24916a((IAccountAccessor) null, baseGmsClient.m24896l());
            } else if (BaseGmsClient.this.f19961w != null) {
                BaseGmsClient.this.f19961w.mo22196a(connectionResult);
            }
        }
    }

    @KeepForSdk
    /* loaded from: classes.dex */
    public interface SignOutCallbacks {
    }

    /* loaded from: classes.dex */
    private abstract class zza extends zzc<Boolean> {

        /* renamed from: d */
        public final int f19966d;

        /* renamed from: e */
        public final Bundle f19967e;

        @BinderThread
        public zza(int i, Bundle bundle) {
            super(true);
            this.f19966d = i;
            this.f19967e = bundle;
        }

        /* renamed from: a */
        public abstract void mo24878a(ConnectionResult connectionResult);

        @Override // com.google.android.gms.common.internal.BaseGmsClient.zzc
        /* renamed from: a */
        public final /* synthetic */ void mo24882a(Boolean bool) {
            PendingIntent pendingIntent = null;
            if (bool == null) {
                BaseGmsClient.this.m24912b(1, null);
                return;
            }
            int i = this.f19966d;
            if (i != 0) {
                if (i != 10) {
                    BaseGmsClient.this.m24912b(1, null);
                    Bundle bundle = this.f19967e;
                    if (bundle != null) {
                        pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
                    }
                    mo24878a(new ConnectionResult(this.f19966d, pendingIntent));
                    return;
                }
                BaseGmsClient.this.m24912b(1, null);
                throw new IllegalStateException(String.format("A fatal developer error has occurred. Class name: %s. Start service action: %s. Service Descriptor: %s. ", getClass().getSimpleName(), BaseGmsClient.this.mo22599o(), BaseGmsClient.this.mo22600n()));
            } else if (!mo24877e()) {
                BaseGmsClient.this.m24912b(1, null);
                mo24878a(new ConnectionResult(8, null));
            }
        }

        @Override // com.google.android.gms.common.internal.BaseGmsClient.zzc
        /* renamed from: c */
        public final void mo24880c() {
        }

        /* renamed from: e */
        public abstract boolean mo24877e();
    }

    /* loaded from: classes.dex */
    final class zzb extends com.google.android.gms.internal.common.zze {
        public zzb(Looper looper) {
            super(looper);
        }

        /* renamed from: a */
        public static void m24885a(Message message) {
            zzc zzcVar = (zzc) message.obj;
            zzcVar.mo24880c();
            zzcVar.m24881b();
        }

        /* renamed from: b */
        public static boolean m24884b(Message message) {
            int i = message.what;
            return i == 2 || i == 1 || i == 7;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ConnectionResult connectionResult;
            ConnectionResult connectionResult2;
            if (BaseGmsClient.this.f19940C.get() == message.arg1) {
                int i = message.what;
                if ((i == 1 || i == 7 || ((i == 4 && !BaseGmsClient.this.m24907d()) || message.what == 5)) && !BaseGmsClient.this.m24892r()) {
                    m24885a(message);
                    return;
                }
                int i2 = message.what;
                PendingIntent pendingIntent = null;
                if (i2 == 4) {
                    BaseGmsClient.this.f19964z = new ConnectionResult(message.arg2);
                    if (!BaseGmsClient.this.m24887w() || BaseGmsClient.this.f19938A) {
                        if (BaseGmsClient.this.f19964z != null) {
                            connectionResult2 = BaseGmsClient.this.f19964z;
                        } else {
                            connectionResult2 = new ConnectionResult(8);
                        }
                        BaseGmsClient.this.f19955q.mo24886a(connectionResult2);
                        BaseGmsClient.this.m24926a(connectionResult2);
                        return;
                    }
                    BaseGmsClient.this.m24912b(3, null);
                } else if (i2 == 5) {
                    if (BaseGmsClient.this.f19964z != null) {
                        connectionResult = BaseGmsClient.this.f19964z;
                    } else {
                        connectionResult = new ConnectionResult(8);
                    }
                    BaseGmsClient.this.f19955q.mo24886a(connectionResult);
                    BaseGmsClient.this.m24926a(connectionResult);
                } else if (i2 == 3) {
                    Object obj = message.obj;
                    if (obj instanceof PendingIntent) {
                        pendingIntent = (PendingIntent) obj;
                    }
                    ConnectionResult connectionResult3 = new ConnectionResult(message.arg2, pendingIntent);
                    BaseGmsClient.this.f19955q.mo24886a(connectionResult3);
                    BaseGmsClient.this.m24926a(connectionResult3);
                } else if (i2 == 6) {
                    BaseGmsClient.this.m24912b(5, null);
                    if (BaseGmsClient.this.f19960v != null) {
                        BaseGmsClient.this.f19960v.mo22199a(message.arg2);
                    }
                    BaseGmsClient.this.m24932a(message.arg2);
                    BaseGmsClient.this.m24931a(5, 1, (int) null);
                } else if (i2 == 2 && !BaseGmsClient.this.m24893q()) {
                    m24885a(message);
                } else if (m24884b(message)) {
                    ((zzc) message.obj).m24879d();
                } else {
                    int i3 = message.what;
                    StringBuilder sb = new StringBuilder(45);
                    sb.append("Don't know how to handle message: ");
                    sb.append(i3);
                    Log.wtf("GmsClient", sb.toString(), new Exception());
                }
            } else if (m24884b(message)) {
                m24885a(message);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public abstract class zzc<TListener> {

        /* renamed from: a */
        public TListener f19970a;

        /* renamed from: b */
        public boolean f19971b = false;

        public zzc(TListener tlistener) {
            this.f19970a = tlistener;
        }

        /* renamed from: a */
        public final void m24883a() {
            synchronized (this) {
                this.f19970a = null;
            }
        }

        /* renamed from: a */
        public abstract void mo24882a(TListener tlistener);

        /* renamed from: b */
        public final void m24881b() {
            m24883a();
            synchronized (BaseGmsClient.this.f19957s) {
                BaseGmsClient.this.f19957s.remove(this);
            }
        }

        /* renamed from: c */
        public abstract void mo24880c();

        /* renamed from: d */
        public final void m24879d() {
            TListener tlistener;
            synchronized (this) {
                tlistener = this.f19970a;
                if (this.f19971b) {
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
                    mo24882a(tlistener);
                } catch (RuntimeException e) {
                    mo24880c();
                    throw e;
                }
            } else {
                mo24880c();
            }
            synchronized (this) {
                this.f19971b = true;
            }
            m24881b();
        }
    }

    @VisibleForTesting
    /* loaded from: classes.dex */
    public static final class zzd extends IGmsCallbacks.zza {

        /* renamed from: a */
        public BaseGmsClient f19973a;

        /* renamed from: b */
        public final int f19974b;

        public zzd(@NonNull BaseGmsClient baseGmsClient, int i) {
            this.f19973a = baseGmsClient;
            this.f19974b = i;
        }

        @Override // com.google.android.gms.common.internal.IGmsCallbacks
        @BinderThread
        /* renamed from: a */
        public final void mo24868a(int i, @Nullable Bundle bundle) {
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        }

        @Override // com.google.android.gms.common.internal.IGmsCallbacks
        @BinderThread
        /* renamed from: a */
        public final void mo24867a(int i, @NonNull IBinder iBinder, @Nullable Bundle bundle) {
            Preconditions.m24857a(this.f19973a, "onPostInitComplete can be called only once per call to getRemoteService");
            this.f19973a.m24929a(i, iBinder, bundle, this.f19974b);
            this.f19973a = null;
        }

        @Override // com.google.android.gms.common.internal.IGmsCallbacks
        @BinderThread
        /* renamed from: a */
        public final void mo24866a(int i, @NonNull IBinder iBinder, @NonNull com.google.android.gms.common.internal.zzb zzbVar) {
            Preconditions.m24857a(this.f19973a, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            Preconditions.m24858a(zzbVar);
            this.f19973a.m24915a(zzbVar);
            mo24867a(i, iBinder, zzbVar.f20013a);
        }
    }

    @VisibleForTesting
    /* loaded from: classes.dex */
    public final class zze implements ServiceConnection {

        /* renamed from: a */
        public final int f19975a;

        public zze(int i) {
            this.f19975a = i;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            IGmsServiceBroker iGmsServiceBroker;
            if (iBinder == null) {
                BaseGmsClient.this.m24909c(16);
                return;
            }
            synchronized (BaseGmsClient.this.f19953o) {
                BaseGmsClient baseGmsClient = BaseGmsClient.this;
                if (iBinder == null) {
                    iGmsServiceBroker = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof IGmsServiceBroker)) {
                        iGmsServiceBroker = new IGmsServiceBroker.Stub.zza(iBinder);
                    } else {
                        iGmsServiceBroker = (IGmsServiceBroker) queryLocalInterface;
                    }
                }
                baseGmsClient.f19954p = iGmsServiceBroker;
            }
            BaseGmsClient.this.m24930a(0, (Bundle) null, this.f19975a);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            synchronized (BaseGmsClient.this.f19953o) {
                BaseGmsClient.this.f19954p = null;
            }
            Handler handler = BaseGmsClient.this.f19951m;
            handler.sendMessage(handler.obtainMessage(6, this.f19975a, 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public final class zzf extends zza {

        /* renamed from: g */
        public final IBinder f19977g;

        @BinderThread
        public zzf(int i, IBinder iBinder, Bundle bundle) {
            super(i, bundle);
            this.f19977g = iBinder;
        }

        @Override // com.google.android.gms.common.internal.BaseGmsClient.zza
        /* renamed from: a */
        public final void mo24878a(ConnectionResult connectionResult) {
            if (BaseGmsClient.this.f19961w != null) {
                BaseGmsClient.this.f19961w.mo22196a(connectionResult);
            }
            BaseGmsClient.this.m24926a(connectionResult);
        }

        @Override // com.google.android.gms.common.internal.BaseGmsClient.zza
        /* renamed from: e */
        public final boolean mo24877e() {
            try {
                String interfaceDescriptor = this.f19977g.getInterfaceDescriptor();
                if (!BaseGmsClient.this.mo22600n().equals(interfaceDescriptor)) {
                    String n = BaseGmsClient.this.mo22600n();
                    StringBuilder sb = new StringBuilder(String.valueOf(n).length() + 34 + String.valueOf(interfaceDescriptor).length());
                    sb.append("service descriptor mismatch: ");
                    sb.append(n);
                    sb.append(" vs. ");
                    sb.append(interfaceDescriptor);
                    Log.e("GmsClient", sb.toString());
                    return false;
                }
                IInterface a = BaseGmsClient.this.mo22602a(this.f19977g);
                if (a == null || (!BaseGmsClient.this.m24931a(2, 4, (int) a) && !BaseGmsClient.this.m24931a(3, 4, (int) a))) {
                    return false;
                }
                BaseGmsClient.this.f19964z = null;
                Bundle g = BaseGmsClient.this.m24901g();
                if (BaseGmsClient.this.f19960v == null) {
                    return true;
                }
                BaseGmsClient.this.f19960v.mo22197a(g);
                return true;
            } catch (RemoteException unused) {
                Log.w("GmsClient", "service probably died");
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public final class zzg extends zza {
        @BinderThread
        public zzg(int i, @Nullable Bundle bundle) {
            super(i, null);
        }

        @Override // com.google.android.gms.common.internal.BaseGmsClient.zza
        /* renamed from: a */
        public final void mo24878a(ConnectionResult connectionResult) {
            if (!BaseGmsClient.this.m24907d() || !BaseGmsClient.this.m24887w()) {
                BaseGmsClient.this.f19955q.mo24886a(connectionResult);
                BaseGmsClient.this.m24926a(connectionResult);
                return;
            }
            BaseGmsClient.this.m24909c(16);
        }

        @Override // com.google.android.gms.common.internal.BaseGmsClient.zza
        /* renamed from: e */
        public final boolean mo24877e() {
            BaseGmsClient.this.f19955q.mo24886a(ConnectionResult.f19873a);
            return true;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @com.google.android.gms.common.annotation.KeepForSdk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public BaseGmsClient(android.content.Context r10, android.os.Looper r11, int r12, com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks r13, com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener r14, java.lang.String r15) {
        /*
            r9 = this;
            com.google.android.gms.common.internal.GmsClientSupervisor r3 = com.google.android.gms.common.internal.GmsClientSupervisor.m24876a(r10)
            com.google.android.gms.common.GoogleApiAvailabilityLight r4 = com.google.android.gms.common.GoogleApiAvailabilityLight.m24985a()
            com.google.android.gms.common.internal.Preconditions.m24858a(r13)
            r6 = r13
            com.google.android.gms.common.internal.BaseGmsClient$BaseConnectionCallbacks r6 = (com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks) r6
            com.google.android.gms.common.internal.Preconditions.m24858a(r14)
            r7 = r14
            com.google.android.gms.common.internal.BaseGmsClient$BaseOnConnectionFailedListener r7 = (com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener) r7
            r0 = r9
            r1 = r10
            r2 = r11
            r5 = r12
            r8 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.BaseGmsClient.<init>(android.content.Context, android.os.Looper, int, com.google.android.gms.common.internal.BaseGmsClient$BaseConnectionCallbacks, com.google.android.gms.common.internal.BaseGmsClient$BaseOnConnectionFailedListener, java.lang.String):void");
    }

    @Nullable
    @KeepForSdk
    /* renamed from: a */
    public abstract T mo22602a(IBinder iBinder);

    @KeepForSdk
    /* renamed from: a */
    public void m24928a(int i, T t) {
    }

    /* renamed from: a */
    public final void m24915a(com.google.android.gms.common.internal.zzb zzbVar) {
        this.f19939B = zzbVar;
    }

    /* renamed from: b */
    public final void m24912b(int i, T t) {
        zzh zzhVar;
        Preconditions.m24854a((i == 4) == (t != null));
        synchronized (this.f19952n) {
            this.f19959u = i;
            this.f19956r = t;
            m24928a(i, (int) t);
            if (i != 1) {
                if (i == 2 || i == 3) {
                    if (!(this.f19958t == null || this.f19946h == null)) {
                        String c = this.f19946h.m24782c();
                        String a = this.f19946h.m24784a();
                        StringBuilder sb = new StringBuilder(String.valueOf(c).length() + 70 + String.valueOf(a).length());
                        sb.append("Calling connect() while still connected, missing disconnect() for ");
                        sb.append(c);
                        sb.append(" on ");
                        sb.append(a);
                        Log.e("GmsClient", sb.toString());
                        this.f19949k.m24875a(this.f19946h.m24782c(), this.f19946h.m24784a(), this.f19946h.m24783b(), this.f19958t, m24889u());
                        this.f19940C.incrementAndGet();
                    }
                    this.f19958t = new zze(this.f19940C.get());
                    if (this.f19959u != 3 || m24897j() == null) {
                        zzhVar = new zzh(m24894p(), mo22599o(), false, 129);
                    } else {
                        zzhVar = new zzh(m24899h().getPackageName(), m24897j(), true, 129);
                    }
                    this.f19946h = zzhVar;
                    if (!this.f19949k.mo24804a(new GmsClientSupervisor.zza(this.f19946h.m24782c(), this.f19946h.m24784a(), this.f19946h.m24783b()), this.f19958t, m24889u())) {
                        String c2 = this.f19946h.m24782c();
                        String a2 = this.f19946h.m24784a();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(c2).length() + 34 + String.valueOf(a2).length());
                        sb2.append("unable to connect to service: ");
                        sb2.append(c2);
                        sb2.append(" on ");
                        sb2.append(a2);
                        Log.e("GmsClient", sb2.toString());
                        m24930a(16, (Bundle) null, this.f19940C.get());
                    }
                } else if (i == 4) {
                    m24927a((BaseGmsClient<T>) t);
                }
            } else if (this.f19958t != null) {
                this.f19949k.m24875a(this.f19946h.m24782c(), this.f19946h.m24784a(), this.f19946h.m24783b(), this.f19958t, m24889u());
                this.f19958t = null;
            }
        }
    }

    @KeepForSdk
    /* renamed from: c */
    public void m24910c() {
        this.f19940C.incrementAndGet();
        synchronized (this.f19957s) {
            int size = this.f19957s.size();
            for (int i = 0; i < size; i++) {
                this.f19957s.get(i).m24883a();
            }
            this.f19957s.clear();
        }
        synchronized (this.f19953o) {
            this.f19954p = null;
        }
        m24912b(1, null);
    }

    @KeepForSdk
    /* renamed from: d */
    public boolean m24907d() {
        return false;
    }

    @KeepForSdk
    /* renamed from: e */
    public Account m24905e() {
        return null;
    }

    @KeepForSdk
    /* renamed from: f */
    public Feature[] m24903f() {
        return f19936a;
    }

    @KeepForSdk
    /* renamed from: g */
    public Bundle m24901g() {
        return null;
    }

    @KeepForSdk
    /* renamed from: h */
    public final Context m24899h() {
        return this.f19947i;
    }

    @KeepForSdk
    /* renamed from: i */
    public Bundle m24898i() {
        return new Bundle();
    }

    @Nullable
    @KeepForSdk
    /* renamed from: j */
    public String m24897j() {
        return null;
    }

    @KeepForSdk
    /* renamed from: k */
    public int mo22601k() {
        return GoogleApiAvailabilityLight.f19881a;
    }

    @KeepForSdk
    /* renamed from: l */
    public Set<Scope> m24896l() {
        return Collections.EMPTY_SET;
    }

    @KeepForSdk
    /* renamed from: m */
    public final T m24895m() throws DeadObjectException {
        T t;
        synchronized (this.f19952n) {
            if (this.f19959u != 5) {
                m24914b();
                Preconditions.m24849b(this.f19956r != null, "Client is connected but service is null");
                t = this.f19956r;
            } else {
                throw new DeadObjectException();
            }
        }
        return t;
    }

    @NonNull
    @KeepForSdk
    /* renamed from: n */
    public abstract String mo22600n();

    @NonNull
    @KeepForSdk
    /* renamed from: o */
    public abstract String mo22599o();

    @KeepForSdk
    /* renamed from: p */
    public String m24894p() {
        return "com.google.android.gms";
    }

    @KeepForSdk
    /* renamed from: q */
    public boolean m24893q() {
        boolean z;
        synchronized (this.f19952n) {
            z = this.f19959u == 4;
        }
        return z;
    }

    @KeepForSdk
    /* renamed from: r */
    public boolean m24892r() {
        boolean z;
        synchronized (this.f19952n) {
            if (!(this.f19959u == 2 || this.f19959u == 3)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @KeepForSdk
    /* renamed from: s */
    public boolean m24891s() {
        return false;
    }

    @KeepForSdk
    /* renamed from: t */
    public boolean m24890t() {
        return false;
    }

    @Nullable
    /* renamed from: u */
    public final String m24889u() {
        String str = this.f19963y;
        return str == null ? this.f19947i.getClass().getName() : str;
    }

    /* renamed from: v */
    public final boolean m24888v() {
        boolean z;
        synchronized (this.f19952n) {
            z = this.f19959u == 3;
        }
        return z;
    }

    /* renamed from: w */
    public final boolean m24887w() {
        if (this.f19938A || TextUtils.isEmpty(mo22600n()) || TextUtils.isEmpty(m24897j())) {
            return false;
        }
        try {
            Class.forName(mo22600n());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @KeepForSdk
    @CallSuper
    /* renamed from: a */
    public void m24927a(@NonNull T t) {
        this.f19943e = System.currentTimeMillis();
    }

    @KeepForSdk
    @CallSuper
    /* renamed from: a */
    public void m24932a(int i) {
        this.f19941c = i;
        this.f19942d = System.currentTimeMillis();
    }

    @KeepForSdk
    @CallSuper
    /* renamed from: a */
    public void m24926a(ConnectionResult connectionResult) {
        this.f19944f = connectionResult.m24992a();
        this.f19945g = System.currentTimeMillis();
    }

    @VisibleForTesting
    @KeepForSdk
    public BaseGmsClient(Context context, Looper looper, GmsClientSupervisor gmsClientSupervisor, GoogleApiAvailabilityLight googleApiAvailabilityLight, int i, BaseConnectionCallbacks baseConnectionCallbacks, BaseOnConnectionFailedListener baseOnConnectionFailedListener, String str) {
        this.f19952n = new Object();
        this.f19953o = new Object();
        this.f19957s = new ArrayList<>();
        this.f19959u = 1;
        this.f19964z = null;
        this.f19938A = false;
        this.f19939B = null;
        this.f19940C = new AtomicInteger(0);
        Preconditions.m24857a(context, "Context must not be null");
        this.f19947i = context;
        Preconditions.m24857a(looper, "Looper must not be null");
        this.f19948j = looper;
        Preconditions.m24857a(gmsClientSupervisor, "Supervisor must not be null");
        this.f19949k = gmsClientSupervisor;
        Preconditions.m24857a(googleApiAvailabilityLight, "API availability must not be null");
        this.f19950l = googleApiAvailabilityLight;
        this.f19951m = new zzb(looper);
        this.f19962x = i;
        this.f19960v = baseConnectionCallbacks;
        this.f19961w = baseOnConnectionFailedListener;
        this.f19963y = str;
    }

    /* renamed from: a */
    public final boolean m24931a(int i, int i2, T t) {
        synchronized (this.f19952n) {
            if (this.f19959u != i) {
                return false;
            }
            m24912b(i2, t);
            return true;
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public void m24933a() {
        int a = this.f19950l.m24983a(this.f19947i, mo22601k());
        if (a != 0) {
            m24912b(1, null);
            m24924a(new LegacyClientCallbackAdapter(), a, (PendingIntent) null);
            return;
        }
        m24925a(new LegacyClientCallbackAdapter());
    }

    /* renamed from: c */
    public final void m24909c(int i) {
        int i2;
        if (m24888v()) {
            i2 = 5;
            this.f19938A = true;
        } else {
            i2 = 4;
        }
        Handler handler = this.f19951m;
        handler.sendMessage(handler.obtainMessage(i2, this.f19940C.get(), 16));
    }

    @KeepForSdk
    /* renamed from: a */
    public void m24925a(@NonNull ConnectionProgressReportCallbacks connectionProgressReportCallbacks) {
        Preconditions.m24857a(connectionProgressReportCallbacks, "Connection progress callbacks cannot be null.");
        this.f19955q = connectionProgressReportCallbacks;
        m24912b(2, null);
    }

    @VisibleForTesting
    @KeepForSdk
    /* renamed from: a */
    public void m24924a(@NonNull ConnectionProgressReportCallbacks connectionProgressReportCallbacks, int i, @Nullable PendingIntent pendingIntent) {
        Preconditions.m24857a(connectionProgressReportCallbacks, "Connection progress callbacks cannot be null.");
        this.f19955q = connectionProgressReportCallbacks;
        Handler handler = this.f19951m;
        handler.sendMessage(handler.obtainMessage(3, this.f19940C.get(), i, pendingIntent));
    }

    @KeepForSdk
    /* renamed from: a */
    public void m24929a(int i, IBinder iBinder, Bundle bundle, int i2) {
        Handler handler = this.f19951m;
        handler.sendMessage(handler.obtainMessage(1, i2, -1, new zzf(i, iBinder, bundle)));
    }

    /* renamed from: a */
    public final void m24930a(int i, @Nullable Bundle bundle, int i2) {
        Handler handler = this.f19951m;
        handler.sendMessage(handler.obtainMessage(7, i2, -1, new zzg(i, null)));
    }

    @KeepForSdk
    @WorkerThread
    /* renamed from: a */
    public void m24916a(IAccountAccessor iAccountAccessor, Set<Scope> set) {
        Throwable e;
        Bundle i = m24898i();
        GetServiceRequest getServiceRequest = new GetServiceRequest(this.f19962x);
        getServiceRequest.f19988d = this.f19947i.getPackageName();
        getServiceRequest.f19991g = i;
        if (set != null) {
            getServiceRequest.f19990f = (Scope[]) set.toArray(new Scope[set.size()]);
        }
        if (m24890t()) {
            getServiceRequest.f19992h = m24905e() != null ? m24905e() : new Account("<<default account>>", "com.google");
            if (iAccountAccessor != null) {
                getServiceRequest.f19989e = iAccountAccessor.asBinder();
            }
        } else if (m24891s()) {
            getServiceRequest.f19992h = m24905e();
        }
        getServiceRequest.f19993i = f19936a;
        getServiceRequest.f19994j = m24903f();
        try {
            synchronized (this.f19953o) {
                if (this.f19954p != null) {
                    this.f19954p.mo24865a(new zzd(this, this.f19940C.get()), getServiceRequest);
                } else {
                    Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                }
            }
        } catch (DeadObjectException e2) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
            m24913b(1);
        } catch (RemoteException e3) {
            e = e3;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            m24929a(8, (IBinder) null, (Bundle) null, this.f19940C.get());
        } catch (SecurityException e4) {
            throw e4;
        } catch (RuntimeException e5) {
            e = e5;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            m24929a(8, (IBinder) null, (Bundle) null, this.f19940C.get());
        }
    }

    @KeepForSdk
    /* renamed from: b */
    public void m24913b(int i) {
        Handler handler = this.f19951m;
        handler.sendMessage(handler.obtainMessage(6, this.f19940C.get(), i));
    }

    @KeepForSdk
    /* renamed from: b */
    public final void m24914b() {
        if (!m24893q()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }
}
