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
import com.google.android.exoplayer2.extractor.p168ts.TsExtractor;
import com.google.android.gms.common.C2772e;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.C2576f;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.AbstractC2875m;
import com.google.android.gms.common.internal.AbstractC2885r;
import com.google.android.gms.common.internal.AbstractC2887s;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.p197b.HandlerC3034e;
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
/* renamed from: com.google.android.gms.common.internal.e */
/* loaded from: classes.dex */
public abstract class AbstractC2852e<T extends IInterface> {
    @KeepForSdk

    /* renamed from: a */
    public static final int f19485a = 1;
    @KeepForSdk

    /* renamed from: b */
    public static final int f19486b = 4;
    @KeepForSdk

    /* renamed from: c */
    public static final int f19487c = 5;
    @KeepForSdk

    /* renamed from: d */
    public static final String f19488d = "pendingIntent";
    @KeepForSdk

    /* renamed from: e */
    public static final String f19489e = "<<default account>>";
    @GuardedBy("mLock")

    /* renamed from: A */
    private int f19492A;

    /* renamed from: B */
    private final AbstractC2853a f19493B;

    /* renamed from: C */
    private final AbstractC2854b f19494C;

    /* renamed from: D */
    private final int f19495D;

    /* renamed from: E */
    private final String f19496E;

    /* renamed from: F */
    private ConnectionResult f19497F;

    /* renamed from: G */
    private boolean f19498G;

    /* renamed from: H */
    private volatile zzb f19499H;

    /* renamed from: f */
    final Handler f19500f;
    @VisibleForTesting

    /* renamed from: g */
    protected AbstractC2855c f19501g;
    @VisibleForTesting

    /* renamed from: h */
    protected AtomicInteger f19502h;

    /* renamed from: k */
    private int f19503k;

    /* renamed from: l */
    private long f19504l;

    /* renamed from: m */
    private long f19505m;

    /* renamed from: n */
    private int f19506n;

    /* renamed from: o */
    private long f19507o;
    @VisibleForTesting

    /* renamed from: p */
    private C2839bc f19508p;

    /* renamed from: q */
    private final Context f19509q;

    /* renamed from: r */
    private final Looper f19510r;

    /* renamed from: s */
    private final AbstractC2875m f19511s;

    /* renamed from: t */
    private final C2772e f19512t;

    /* renamed from: u */
    private final Object f19513u;

    /* renamed from: v */
    private final Object f19514v;
    @GuardedBy("mServiceBrokerLock")

    /* renamed from: w */
    private AbstractC2887s f19515w;
    @GuardedBy("mLock")

    /* renamed from: x */
    private T f19516x;

    /* renamed from: y */
    private final ArrayList<AbstractC2860h<?>> f19517y;
    @GuardedBy("mLock")

    /* renamed from: z */
    private ServiceConnectionC2862j f19518z;

    /* renamed from: j */
    private static final Feature[] f19491j = new Feature[0];
    @KeepForSdk

    /* renamed from: i */
    public static final String[] f19490i = {"service_esmobile", "service_googleme"};

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.internal.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC2853a {
        @KeepForSdk
        /* renamed from: a */
        void mo16074a(int i);

        @KeepForSdk
        /* renamed from: a */
        void mo16072a(@Nullable Bundle bundle);
    }

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.internal.e$b */
    /* loaded from: classes.dex */
    public interface AbstractC2854b {
        /* renamed from: a */
        void mo16071a(@NonNull ConnectionResult connectionResult);
    }

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.internal.e$c */
    /* loaded from: classes.dex */
    public interface AbstractC2855c {
        @KeepForSdk
        /* renamed from: a */
        void mo18944a(@NonNull ConnectionResult connectionResult);
    }

    /* renamed from: com.google.android.gms.common.internal.e$d */
    /* loaded from: classes.dex */
    protected class C2856d implements AbstractC2855c {
        @KeepForSdk
        public C2856d() {
        }

        @Override // com.google.android.gms.common.internal.AbstractC2852e.AbstractC2855c
        /* renamed from: a */
        public void mo18944a(@NonNull ConnectionResult connectionResult) {
            if (connectionResult.m19899b()) {
                AbstractC2852e eVar = AbstractC2852e.this;
                eVar.m18974a((AbstractC2879p) null, eVar.mo18893A());
            } else if (AbstractC2852e.this.f19494C != null) {
                AbstractC2852e.this.f19494C.mo16071a(connectionResult);
            }
        }
    }

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.internal.e$e */
    /* loaded from: classes.dex */
    public interface AbstractC2857e {
        @KeepForSdk
        /* renamed from: a */
        void mo18943a();
    }

    @Nullable
    @KeepForSdk
    /* renamed from: a */
    protected abstract T mo15642a(IBinder iBinder);

    @KeepForSdk
    /* renamed from: a */
    void mo18985a(int i, T t) {
    }

    @KeepForSdk
    /* renamed from: d */
    public boolean mo15638d() {
        return false;
    }

    @KeepForSdk
    /* renamed from: e */
    public boolean m18963e() {
        return false;
    }

    @KeepForSdk
    /* renamed from: f */
    public boolean m18961f() {
        return true;
    }

    @KeepForSdk
    /* renamed from: g */
    public boolean m18959g() {
        return false;
    }

    @KeepForSdk
    /* renamed from: l_ */
    public Bundle m18954l_() {
        return null;
    }

    @NonNull
    @KeepForSdk
    /* renamed from: n */
    protected abstract String mo15636n();

    @KeepForSdk
    /* renamed from: o */
    protected String m18952o() {
        return "com.google.android.gms";
    }

    @NonNull
    @KeepForSdk
    /* renamed from: p */
    protected abstract String mo15635p();

    @Nullable
    @KeepForSdk
    /* renamed from: q */
    protected String m18951q() {
        return null;
    }

    @KeepForSdk
    /* renamed from: u */
    public Account mo18886u() {
        return null;
    }

    @KeepForSdk
    /* renamed from: z */
    protected boolean m18945z() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public AbstractC2852e(Context context, Looper looper, int i, AbstractC2853a aVar, AbstractC2854b bVar, String str) {
        this(context, looper, AbstractC2875m.m18869a(context), C2772e.m19193b(), i, (AbstractC2853a) C2793aa.m19050a(aVar), (AbstractC2854b) C2793aa.m19050a(bVar), str);
    }

    /* renamed from: com.google.android.gms.common.internal.e$g */
    /* loaded from: classes.dex */
    final class HandlerC2859g extends HandlerC3034e {
        public HandlerC2859g(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ConnectionResult connectionResult;
            ConnectionResult connectionResult2;
            if (AbstractC2852e.this.f19502h.get() != message.arg1) {
                if (m18941b(message)) {
                    m18942a(message);
                }
            } else if ((message.what == 1 || message.what == 7 || ((message.what == 4 && !AbstractC2852e.this.m18945z()) || message.what == 5)) && !AbstractC2852e.this.m18967c()) {
                m18942a(message);
            } else {
                PendingIntent pendingIntent = null;
                if (message.what == 4) {
                    AbstractC2852e.this.f19497F = new ConnectionResult(message.arg2);
                    if (!AbstractC2852e.this.m18989D() || AbstractC2852e.this.f19498G) {
                        if (AbstractC2852e.this.f19497F != null) {
                            connectionResult2 = AbstractC2852e.this.f19497F;
                        } else {
                            connectionResult2 = new ConnectionResult(8);
                        }
                        AbstractC2852e.this.f19501g.mo18944a(connectionResult2);
                        AbstractC2852e.this.mo18687a(connectionResult2);
                        return;
                    }
                    AbstractC2852e.this.m18969b(3, null);
                } else if (message.what == 5) {
                    if (AbstractC2852e.this.f19497F != null) {
                        connectionResult = AbstractC2852e.this.f19497F;
                    } else {
                        connectionResult = new ConnectionResult(8);
                    }
                    AbstractC2852e.this.f19501g.mo18944a(connectionResult);
                    AbstractC2852e.this.mo18687a(connectionResult);
                } else if (message.what == 3) {
                    if (message.obj instanceof PendingIntent) {
                        pendingIntent = (PendingIntent) message.obj;
                    }
                    ConnectionResult connectionResult3 = new ConnectionResult(message.arg2, pendingIntent);
                    AbstractC2852e.this.f19501g.mo18944a(connectionResult3);
                    AbstractC2852e.this.mo18687a(connectionResult3);
                } else if (message.what == 6) {
                    AbstractC2852e.this.m18969b(5, null);
                    if (AbstractC2852e.this.f19493B != null) {
                        AbstractC2852e.this.f19493B.mo16074a(message.arg2);
                    }
                    AbstractC2852e.this.mo18689a(message.arg2);
                    AbstractC2852e.this.m18988a(5, 1, (int) null);
                } else if (message.what == 2 && !AbstractC2852e.this.m18971b()) {
                    m18942a(message);
                } else if (m18941b(message)) {
                    ((AbstractC2860h) message.obj).m18938c();
                } else {
                    int i = message.what;
                    StringBuilder sb = new StringBuilder(45);
                    sb.append("Don't know how to handle message: ");
                    sb.append(i);
                    Log.wtf("GmsClient", sb.toString(), new Exception());
                }
            }
        }

        /* renamed from: a */
        private static void m18942a(Message message) {
            AbstractC2860h hVar = (AbstractC2860h) message.obj;
            hVar.mo18939b();
            hVar.m18937d();
        }

        /* renamed from: b */
        private static boolean m18941b(Message message) {
            return message.what == 2 || message.what == 1 || message.what == 7;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.google.android.gms.common.internal.e$l */
    /* loaded from: classes.dex */
    public final class C2864l extends AbstractC2858f {
        @BinderThread
        public C2864l(int i, Bundle bundle) {
            super(i, null);
        }

        @Override // com.google.android.gms.common.internal.AbstractC2852e.AbstractC2858f
        /* renamed from: a */
        protected final void mo18934a(ConnectionResult connectionResult) {
            if (!AbstractC2852e.this.m18945z() || !AbstractC2852e.this.m18989D()) {
                AbstractC2852e.this.f19501g.mo18944a(connectionResult);
                AbstractC2852e.this.mo18687a(connectionResult);
                return;
            }
            AbstractC2852e.this.m18966c(16);
        }

        @Override // com.google.android.gms.common.internal.AbstractC2852e.AbstractC2858f
        /* renamed from: a */
        protected final boolean mo18935a() {
            AbstractC2852e.this.f19501g.mo18944a(ConnectionResult.f18781w);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.google.android.gms.common.internal.e$h */
    /* loaded from: classes.dex */
    public abstract class AbstractC2860h<TListener> {

        /* renamed from: a */
        private TListener f19524a;

        /* renamed from: b */
        private boolean f19525b = false;

        public AbstractC2860h(TListener tlistener) {
            this.f19524a = tlistener;
        }

        /* renamed from: a */
        protected abstract void mo18940a(TListener tlistener);

        /* renamed from: b */
        protected abstract void mo18939b();

        /* renamed from: c */
        public final void m18938c() {
            TListener tlistener;
            synchronized (this) {
                tlistener = this.f19524a;
                if (this.f19525b) {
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
                    mo18940a(tlistener);
                } catch (RuntimeException e) {
                    mo18939b();
                    throw e;
                }
            } else {
                mo18939b();
            }
            synchronized (this) {
                this.f19525b = true;
            }
            m18937d();
        }

        /* renamed from: d */
        public final void m18937d() {
            m18936e();
            synchronized (AbstractC2852e.this.f19517y) {
                AbstractC2852e.this.f19517y.remove(this);
            }
        }

        /* renamed from: e */
        public final void m18936e() {
            synchronized (this) {
                this.f19524a = null;
            }
        }
    }

    @VisibleForTesting
    /* renamed from: com.google.android.gms.common.internal.e$i */
    /* loaded from: classes.dex */
    public static final class BinderC2861i extends AbstractC2885r.AbstractBinderC2886a {

        /* renamed from: a */
        private AbstractC2852e f19527a;

        /* renamed from: b */
        private final int f19528b;

        public BinderC2861i(@NonNull AbstractC2852e eVar, int i) {
            this.f19527a = eVar;
            this.f19528b = i;
        }

        @Override // com.google.android.gms.common.internal.AbstractC2885r
        @BinderThread
        /* renamed from: a */
        public final void mo18833a(int i, @Nullable Bundle bundle) {
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        }

        @Override // com.google.android.gms.common.internal.AbstractC2885r
        @BinderThread
        /* renamed from: a */
        public final void mo18832a(int i, @NonNull IBinder iBinder, @Nullable Bundle bundle) {
            C2793aa.m19049a(this.f19527a, "onPostInitComplete can be called only once per call to getRemoteService");
            this.f19527a.m18986a(i, iBinder, bundle, this.f19528b);
            this.f19527a = null;
        }

        @Override // com.google.android.gms.common.internal.AbstractC2885r
        @BinderThread
        /* renamed from: a */
        public final void mo18831a(int i, @NonNull IBinder iBinder, @NonNull zzb zzbVar) {
            C2793aa.m19049a(this.f19527a, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            C2793aa.m19050a(zzbVar);
            this.f19527a.m18973a(zzbVar);
            mo18832a(i, iBinder, zzbVar.f19597a);
        }
    }

    @VisibleForTesting
    /* renamed from: com.google.android.gms.common.internal.e$j */
    /* loaded from: classes.dex */
    public final class ServiceConnectionC2862j implements ServiceConnection {

        /* renamed from: a */
        private final int f19529a;

        public ServiceConnectionC2862j(int i) {
            this.f19529a = i;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            AbstractC2887s sVar;
            if (iBinder == null) {
                AbstractC2852e.this.m18966c(16);
                return;
            }
            synchronized (AbstractC2852e.this.f19514v) {
                AbstractC2852e eVar = AbstractC2852e.this;
                if (iBinder == null) {
                    sVar = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC2887s)) {
                        sVar = new AbstractC2887s.AbstractBinderC2888a.C2889a(iBinder);
                    } else {
                        sVar = (AbstractC2887s) queryLocalInterface;
                    }
                }
                eVar.f19515w = sVar;
            }
            AbstractC2852e.this.m18987a(0, (Bundle) null, this.f19529a);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            synchronized (AbstractC2852e.this.f19514v) {
                AbstractC2852e.this.f19515w = null;
            }
            AbstractC2852e.this.f19500f.sendMessage(AbstractC2852e.this.f19500f.obtainMessage(6, this.f19529a, 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.google.android.gms.common.internal.e$k */
    /* loaded from: classes.dex */
    public final class C2863k extends AbstractC2858f {

        /* renamed from: a */
        private final IBinder f19531a;

        @BinderThread
        public C2863k(int i, IBinder iBinder, Bundle bundle) {
            super(i, bundle);
            this.f19531a = iBinder;
        }

        @Override // com.google.android.gms.common.internal.AbstractC2852e.AbstractC2858f
        /* renamed from: a */
        protected final void mo18934a(ConnectionResult connectionResult) {
            if (AbstractC2852e.this.f19494C != null) {
                AbstractC2852e.this.f19494C.mo16071a(connectionResult);
            }
            AbstractC2852e.this.mo18687a(connectionResult);
        }

        @Override // com.google.android.gms.common.internal.AbstractC2852e.AbstractC2858f
        /* renamed from: a */
        protected final boolean mo18935a() {
            try {
                String interfaceDescriptor = this.f19531a.getInterfaceDescriptor();
                if (!AbstractC2852e.this.mo15635p().equals(interfaceDescriptor)) {
                    String p = AbstractC2852e.this.mo15635p();
                    StringBuilder sb = new StringBuilder(String.valueOf(p).length() + 34 + String.valueOf(interfaceDescriptor).length());
                    sb.append("service descriptor mismatch: ");
                    sb.append(p);
                    sb.append(" vs. ");
                    sb.append(interfaceDescriptor);
                    Log.e("GmsClient", sb.toString());
                    return false;
                }
                IInterface a = AbstractC2852e.this.mo15642a(this.f19531a);
                if (a == null || (!AbstractC2852e.this.m18988a(2, 4, (int) a) && !AbstractC2852e.this.m18988a(3, 4, (int) a))) {
                    return false;
                }
                AbstractC2852e.this.f19497F = null;
                Bundle l_ = AbstractC2852e.this.m18954l_();
                if (AbstractC2852e.this.f19493B == null) {
                    return true;
                }
                AbstractC2852e.this.f19493B.mo16072a(l_);
                return true;
            } catch (RemoteException unused) {
                Log.w("GmsClient", "service probably died");
                return false;
            }
        }
    }

    /* renamed from: com.google.android.gms.common.internal.e$f */
    /* loaded from: classes.dex */
    private abstract class AbstractC2858f extends AbstractC2860h<Boolean> {

        /* renamed from: a */
        private final int f19520a;

        /* renamed from: b */
        private final Bundle f19521b;

        @BinderThread
        protected AbstractC2858f(int i, Bundle bundle) {
            super(true);
            this.f19520a = i;
            this.f19521b = bundle;
        }

        /* renamed from: a */
        protected abstract void mo18934a(ConnectionResult connectionResult);

        /* renamed from: a */
        protected abstract boolean mo18935a();

        @Override // com.google.android.gms.common.internal.AbstractC2852e.AbstractC2860h
        /* renamed from: b */
        protected final void mo18939b() {
        }

        @Override // com.google.android.gms.common.internal.AbstractC2852e.AbstractC2860h
        /* renamed from: a */
        protected final /* synthetic */ void mo18940a(Boolean bool) {
            PendingIntent pendingIntent = null;
            if (bool == null) {
                AbstractC2852e.this.m18969b(1, null);
                return;
            }
            int i = this.f19520a;
            if (i != 0) {
                if (i != 10) {
                    AbstractC2852e.this.m18969b(1, null);
                    Bundle bundle = this.f19521b;
                    if (bundle != null) {
                        pendingIntent = (PendingIntent) bundle.getParcelable(AbstractC2852e.f19488d);
                    }
                    mo18934a(new ConnectionResult(this.f19520a, pendingIntent));
                    return;
                }
                AbstractC2852e.this.m18969b(1, null);
                throw new IllegalStateException(String.format("A fatal developer error has occurred. Class name: %s. Start service action: %s. Service Descriptor: %s. ", getClass().getSimpleName(), AbstractC2852e.this.mo15636n(), AbstractC2852e.this.mo15635p()));
            } else if (!mo18935a()) {
                AbstractC2852e.this.m18969b(1, null);
                mo18934a(new ConnectionResult(8, null));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @VisibleForTesting
    @KeepForSdk
    public AbstractC2852e(Context context, Looper looper, AbstractC2875m mVar, C2772e eVar, int i, AbstractC2853a aVar, AbstractC2854b bVar, String str) {
        this.f19513u = new Object();
        this.f19514v = new Object();
        this.f19517y = new ArrayList<>();
        this.f19492A = 1;
        this.f19497F = null;
        this.f19498G = false;
        this.f19499H = null;
        this.f19502h = new AtomicInteger(0);
        this.f19509q = (Context) C2793aa.m19049a(context, "Context must not be null");
        this.f19510r = (Looper) C2793aa.m19049a(looper, "Looper must not be null");
        this.f19511s = (AbstractC2875m) C2793aa.m19049a(mVar, "Supervisor must not be null");
        this.f19512t = (C2772e) C2793aa.m19049a(eVar, "API availability must not be null");
        this.f19500f = new HandlerC2859g(looper);
        this.f19495D = i;
        this.f19493B = aVar;
        this.f19494C = bVar;
        this.f19496E = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @VisibleForTesting
    @KeepForSdk
    public AbstractC2852e(Context context, Handler handler, AbstractC2875m mVar, C2772e eVar, int i, AbstractC2853a aVar, AbstractC2854b bVar) {
        this.f19513u = new Object();
        this.f19514v = new Object();
        this.f19517y = new ArrayList<>();
        this.f19492A = 1;
        this.f19497F = null;
        this.f19498G = false;
        this.f19499H = null;
        this.f19502h = new AtomicInteger(0);
        this.f19509q = (Context) C2793aa.m19049a(context, "Context must not be null");
        this.f19500f = (Handler) C2793aa.m19049a(handler, (Object) "Handler must not be null");
        this.f19510r = handler.getLooper();
        this.f19511s = (AbstractC2875m) C2793aa.m19049a(mVar, "Supervisor must not be null");
        this.f19512t = (C2772e) C2793aa.m19049a(eVar, "API availability must not be null");
        this.f19495D = i;
        this.f19493B = aVar;
        this.f19494C = bVar;
        this.f19496E = null;
    }

    @Nullable
    /* renamed from: B */
    private final String m18991B() {
        String str = this.f19496E;
        return str == null ? this.f19509q.getClass().getName() : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m18973a(zzb zzbVar) {
        this.f19499H = zzbVar;
    }

    @Nullable
    @KeepForSdk
    /* renamed from: m */
    public final Feature[] m18953m() {
        zzb zzbVar = this.f19499H;
        if (zzbVar == null) {
            return null;
        }
        return zzbVar.f19598b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    @CallSuper
    /* renamed from: a */
    public void mo18688a(@NonNull T t) {
        this.f19505m = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    @CallSuper
    /* renamed from: a */
    public void mo18689a(int i) {
        this.f19503k = i;
        this.f19504l = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    @CallSuper
    /* renamed from: a */
    public void mo18687a(ConnectionResult connectionResult) {
        this.f19506n = connectionResult.m19898c();
        this.f19507o = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m18969b(int i, T t) {
        C2839bc bcVar;
        C2793aa.m19042b((i == 4) == (t != null));
        synchronized (this.f19513u) {
            this.f19492A = i;
            this.f19516x = t;
            mo18985a(i, (int) t);
            switch (i) {
                case 1:
                    if (this.f19518z != null) {
                        this.f19511s.m18866a(this.f19508p.m19008a(), this.f19508p.m19007b(), this.f19508p.m19006c(), this.f19518z, m18991B());
                        this.f19518z = null;
                        break;
                    }
                    break;
                case 2:
                case 3:
                    if (!(this.f19518z == null || this.f19508p == null)) {
                        String a = this.f19508p.m19008a();
                        String b = this.f19508p.m19007b();
                        StringBuilder sb = new StringBuilder(String.valueOf(a).length() + 70 + String.valueOf(b).length());
                        sb.append("Calling connect() while still connected, missing disconnect() for ");
                        sb.append(a);
                        sb.append(" on ");
                        sb.append(b);
                        Log.e("GmsClient", sb.toString());
                        this.f19511s.m18866a(this.f19508p.m19008a(), this.f19508p.m19007b(), this.f19508p.m19006c(), this.f19518z, m18991B());
                        this.f19502h.incrementAndGet();
                    }
                    this.f19518z = new ServiceConnectionC2862j(this.f19502h.get());
                    if (this.f19492A != 3 || m18951q() == null) {
                        bcVar = new C2839bc(m18952o(), mo15636n(), false, TsExtractor.f14778l);
                    } else {
                        bcVar = new C2839bc(m18950s().getPackageName(), m18951q(), true, TsExtractor.f14778l);
                    }
                    this.f19508p = bcVar;
                    if (!this.f19511s.mo18868a(new AbstractC2875m.C2876a(this.f19508p.m19008a(), this.f19508p.m19007b(), this.f19508p.m19006c()), this.f19518z, m18991B())) {
                        String a2 = this.f19508p.m19008a();
                        String b2 = this.f19508p.m19007b();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(a2).length() + 34 + String.valueOf(b2).length());
                        sb2.append("unable to connect to service: ");
                        sb2.append(a2);
                        sb2.append(" on ");
                        sb2.append(b2);
                        Log.e("GmsClient", sb2.toString());
                        m18987a(16, (Bundle) null, this.f19502h.get());
                        break;
                    }
                    break;
                case 4:
                    mo18688a((AbstractC2852e<T>) t);
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final boolean m18988a(int i, int i2, T t) {
        synchronized (this.f19513u) {
            if (this.f19492A != i) {
                return false;
            }
            m18969b(i2, t);
            return true;
        }
    }

    @KeepForSdk
    /* renamed from: r */
    public void mo18680r() {
        int b = this.f19512t.mo19190b(this.f19509q, mo15637l());
        if (b != 0) {
            m18969b(1, null);
            m18983a(new C2856d(), b, (PendingIntent) null);
            return;
        }
        m18984a(new C2856d());
    }

    @KeepForSdk
    /* renamed from: a */
    public void m18984a(@NonNull AbstractC2855c cVar) {
        this.f19501g = (AbstractC2855c) C2793aa.m19049a(cVar, "Connection progress callbacks cannot be null.");
        m18969b(2, null);
    }

    @KeepForSdk
    /* renamed from: b */
    public boolean m18971b() {
        boolean z;
        synchronized (this.f19513u) {
            z = this.f19492A == 4;
        }
        return z;
    }

    @KeepForSdk
    /* renamed from: c */
    public boolean m18967c() {
        boolean z;
        synchronized (this.f19513u) {
            if (!(this.f19492A == 2 || this.f19492A == 3)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    /* renamed from: C */
    private final boolean m18990C() {
        boolean z;
        synchronized (this.f19513u) {
            z = this.f19492A == 3;
        }
        return z;
    }

    @KeepForSdk
    /* renamed from: a */
    public void mo18690a() {
        this.f19502h.incrementAndGet();
        synchronized (this.f19517y) {
            int size = this.f19517y.size();
            for (int i = 0; i < size; i++) {
                this.f19517y.get(i).m18936e();
            }
            this.f19517y.clear();
        }
        synchronized (this.f19514v) {
            this.f19515w = null;
        }
        m18969b(1, null);
    }

    @KeepForSdk
    /* renamed from: b */
    public void m18970b(int i) {
        Handler handler = this.f19500f;
        handler.sendMessage(handler.obtainMessage(6, this.f19502h.get(), i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final void m18966c(int i) {
        int i2;
        if (m18990C()) {
            i2 = 5;
            this.f19498G = true;
        } else {
            i2 = 4;
        }
        Handler handler = this.f19500f;
        handler.sendMessage(handler.obtainMessage(i2, this.f19502h.get(), 16));
    }

    @VisibleForTesting
    @KeepForSdk
    /* renamed from: a */
    protected void m18983a(@NonNull AbstractC2855c cVar, int i, @Nullable PendingIntent pendingIntent) {
        this.f19501g = (AbstractC2855c) C2793aa.m19049a(cVar, "Connection progress callbacks cannot be null.");
        Handler handler = this.f19500f;
        handler.sendMessage(handler.obtainMessage(3, this.f19502h.get(), i, pendingIntent));
    }

    @KeepForSdk
    /* renamed from: s */
    public final Context m18950s() {
        return this.f19509q;
    }

    @KeepForSdk
    /* renamed from: t */
    public final Looper m18949t() {
        return this.f19510r;
    }

    @KeepForSdk
    /* renamed from: v */
    public Feature[] m18948v() {
        return f19491j;
    }

    @KeepForSdk
    /* renamed from: w */
    protected Bundle mo15634w() {
        return new Bundle();
    }

    @KeepForSdk
    /* renamed from: a */
    protected void m18986a(int i, IBinder iBinder, Bundle bundle, int i2) {
        Handler handler = this.f19500f;
        handler.sendMessage(handler.obtainMessage(1, i2, -1, new C2863k(i, iBinder, bundle)));
    }

    /* renamed from: a */
    protected final void m18987a(int i, @Nullable Bundle bundle, int i2) {
        Handler handler = this.f19500f;
        handler.sendMessage(handler.obtainMessage(7, i2, -1, new C2864l(i, null)));
    }

    @KeepForSdk
    /* renamed from: x */
    protected final void m18947x() {
        if (!m18971b()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    @KeepForSdk
    /* renamed from: y */
    public final T m18946y() throws DeadObjectException {
        T t;
        synchronized (this.f19513u) {
            if (this.f19492A != 5) {
                m18947x();
                C2793aa.m19045a(this.f19516x != null, "Client is connected but service is null");
                t = this.f19516x;
            } else {
                throw new DeadObjectException();
            }
        }
        return t;
    }

    @KeepForSdk
    @WorkerThread
    /* renamed from: a */
    public void m18974a(AbstractC2879p pVar, Set<Scope> set) {
        Throwable e;
        Bundle w = mo15634w();
        GetServiceRequest getServiceRequest = new GetServiceRequest(this.f19495D);
        getServiceRequest.f19401a = this.f19509q.getPackageName();
        getServiceRequest.f19404d = w;
        if (set != null) {
            getServiceRequest.f19403c = (Scope[]) set.toArray(new Scope[set.size()]);
        }
        if (mo15638d()) {
            getServiceRequest.f19405e = mo18886u() != null ? mo18886u() : new Account("<<default account>>", C2822b.f19461a);
            if (pVar != null) {
                getServiceRequest.f19402b = pVar.asBinder();
            }
        } else if (m18963e()) {
            getServiceRequest.f19405e = mo18886u();
        }
        getServiceRequest.f19406f = f19491j;
        getServiceRequest.f19407g = m18948v();
        try {
            synchronized (this.f19514v) {
                if (this.f19515w != null) {
                    this.f19515w.mo18830a(new BinderC2861i(this, this.f19502h.get()), getServiceRequest);
                } else {
                    Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                }
            }
        } catch (DeadObjectException e2) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
            m18970b(1);
        } catch (RemoteException e3) {
            e = e3;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            m18986a(8, (IBinder) null, (Bundle) null, this.f19502h.get());
        } catch (SecurityException e4) {
            throw e4;
        } catch (RuntimeException e5) {
            e = e5;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            m18986a(8, (IBinder) null, (Bundle) null, this.f19502h.get());
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public void m18982a(@NonNull AbstractC2857e eVar) {
        eVar.mo18943a();
    }

    @KeepForSdk
    /* renamed from: h */
    public Intent m18957h() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    @KeepForSdk
    /* renamed from: A */
    protected Set<Scope> mo18893A() {
        return Collections.EMPTY_SET;
    }

    @KeepForSdk
    /* renamed from: a */
    public void m18972a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int i;
        T t;
        AbstractC2887s sVar;
        synchronized (this.f19513u) {
            i = this.f19492A;
            t = this.f19516x;
        }
        synchronized (this.f19514v) {
            sVar = this.f19515w;
        }
        printWriter.append((CharSequence) str).append("mConnectState=");
        switch (i) {
            case 1:
                printWriter.print("DISCONNECTED");
                break;
            case 2:
                printWriter.print("REMOTE_CONNECTING");
                break;
            case 3:
                printWriter.print("LOCAL_CONNECTING");
                break;
            case 4:
                printWriter.print("CONNECTED");
                break;
            case 5:
                printWriter.print("DISCONNECTING");
                break;
            default:
                printWriter.print("UNKNOWN");
                break;
        }
        printWriter.append(" mService=");
        if (t == null) {
            printWriter.append("null");
        } else {
            printWriter.append((CharSequence) mo15635p()).append("@").append((CharSequence) Integer.toHexString(System.identityHashCode(t.asBinder())));
        }
        printWriter.append(" mServiceBroker=");
        if (sVar == null) {
            printWriter.println("null");
        } else {
            printWriter.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(sVar.asBinder())));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.f19505m > 0) {
            PrintWriter append = printWriter.append((CharSequence) str).append("lastConnectedTime=");
            long j = this.f19505m;
            String format = simpleDateFormat.format(new Date(j));
            StringBuilder sb = new StringBuilder(String.valueOf(format).length() + 21);
            sb.append(j);
            sb.append(" ");
            sb.append(format);
            append.println(sb.toString());
        }
        if (this.f19504l > 0) {
            printWriter.append((CharSequence) str).append("lastSuspendedCause=");
            int i2 = this.f19503k;
            switch (i2) {
                case 1:
                    printWriter.append("CAUSE_SERVICE_DISCONNECTED");
                    break;
                case 2:
                    printWriter.append("CAUSE_NETWORK_LOST");
                    break;
                default:
                    printWriter.append((CharSequence) String.valueOf(i2));
                    break;
            }
            PrintWriter append2 = printWriter.append(" lastSuspendedTime=");
            long j2 = this.f19504l;
            String format2 = simpleDateFormat.format(new Date(j2));
            StringBuilder sb2 = new StringBuilder(String.valueOf(format2).length() + 21);
            sb2.append(j2);
            sb2.append(" ");
            sb2.append(format2);
            append2.println(sb2.toString());
        }
        if (this.f19507o > 0) {
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) C2576f.m19819a(this.f19506n));
            PrintWriter append3 = printWriter.append(" lastFailedTime=");
            long j3 = this.f19507o;
            String format3 = simpleDateFormat.format(new Date(j3));
            StringBuilder sb3 = new StringBuilder(String.valueOf(format3).length() + 21);
            sb3.append(j3);
            sb3.append(" ");
            sb3.append(format3);
            append3.println(sb3.toString());
        }
    }

    @Nullable
    @KeepForSdk
    /* renamed from: i */
    public IBinder m18956i() {
        synchronized (this.f19514v) {
            if (this.f19515w == null) {
                return null;
            }
            return this.f19515w.asBinder();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D */
    public final boolean m18989D() {
        if (this.f19498G || TextUtils.isEmpty(mo15635p()) || TextUtils.isEmpty(m18951q())) {
            return false;
        }
        try {
            Class.forName(mo15635p());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @KeepForSdk
    /* renamed from: k */
    public String m18955k() {
        C2839bc bcVar;
        if (m18971b() && (bcVar = this.f19508p) != null) {
            return bcVar.m19007b();
        }
        throw new RuntimeException("Failed to connect when checking package");
    }

    @KeepForSdk
    /* renamed from: l */
    public int mo15637l() {
        return C2772e.f19318c;
    }
}
