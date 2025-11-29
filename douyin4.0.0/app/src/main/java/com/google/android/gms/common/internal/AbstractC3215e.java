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
import com.google.android.exoplayer2.extractor.p188ts.TsExtractor;
import com.google.android.gms.common.C3135e;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.C2939f;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.AbstractC3238m;
import com.google.android.gms.common.internal.AbstractC3248r;
import com.google.android.gms.common.internal.AbstractC3250s;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.p217b.HandlerC3397e;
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
public abstract class AbstractC3215e<T extends IInterface> {
    @KeepForSdk

    /* renamed from: a */
    public static final int f21511a = 1;
    @KeepForSdk

    /* renamed from: b */
    public static final int f21512b = 4;
    @KeepForSdk

    /* renamed from: c */
    public static final int f21513c = 5;
    @KeepForSdk

    /* renamed from: d */
    public static final String f21514d = "pendingIntent";
    @KeepForSdk

    /* renamed from: e */
    public static final String f21515e = "<<default account>>";
    @GuardedBy("mLock")

    /* renamed from: A */
    private int f21518A;

    /* renamed from: B */
    private final AbstractC3216a f21519B;

    /* renamed from: C */
    private final AbstractC3217b f21520C;

    /* renamed from: D */
    private final int f21521D;

    /* renamed from: E */
    private final String f21522E;

    /* renamed from: F */
    private ConnectionResult f21523F;

    /* renamed from: G */
    private boolean f21524G;

    /* renamed from: H */
    private volatile zzb f21525H;

    /* renamed from: f */
    final Handler f21526f;
    @VisibleForTesting

    /* renamed from: g */
    protected AbstractC3218c f21527g;
    @VisibleForTesting

    /* renamed from: h */
    protected AtomicInteger f21528h;

    /* renamed from: k */
    private int f21529k;

    /* renamed from: l */
    private long f21530l;

    /* renamed from: m */
    private long f21531m;

    /* renamed from: n */
    private int f21532n;

    /* renamed from: o */
    private long f21533o;
    @VisibleForTesting

    /* renamed from: p */
    private C3202bc f21534p;

    /* renamed from: q */
    private final Context f21535q;

    /* renamed from: r */
    private final Looper f21536r;

    /* renamed from: s */
    private final AbstractC3238m f21537s;

    /* renamed from: t */
    private final C3135e f21538t;

    /* renamed from: u */
    private final Object f21539u;

    /* renamed from: v */
    private final Object f21540v;
    @GuardedBy("mServiceBrokerLock")

    /* renamed from: w */
    private AbstractC3250s f21541w;
    @GuardedBy("mLock")

    /* renamed from: x */
    private T f21542x;

    /* renamed from: y */
    private final ArrayList<AbstractC3223h<?>> f21543y;
    @GuardedBy("mLock")

    /* renamed from: z */
    private ServiceConnectionC3225j f21544z;

    /* renamed from: j */
    private static final Feature[] f21517j = new Feature[0];
    @KeepForSdk

    /* renamed from: i */
    public static final String[] f21516i = {"service_esmobile", "service_googleme"};

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.internal.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC3216a {
        @KeepForSdk
        /* renamed from: a */
        void mo18659a(int i);

        @KeepForSdk
        /* renamed from: a */
        void mo18657a(@Nullable Bundle bundle);
    }

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.internal.e$b */
    /* loaded from: classes.dex */
    public interface AbstractC3217b {
        /* renamed from: a */
        void mo18656a(@NonNull ConnectionResult connectionResult);
    }

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.internal.e$c */
    /* loaded from: classes.dex */
    public interface AbstractC3218c {
        @KeepForSdk
        /* renamed from: a */
        void mo21529a(@NonNull ConnectionResult connectionResult);
    }

    /* renamed from: com.google.android.gms.common.internal.e$d */
    /* loaded from: classes.dex */
    protected class C3219d implements AbstractC3218c {
        @KeepForSdk
        public C3219d() {
        }

        @Override // com.google.android.gms.common.internal.AbstractC3215e.AbstractC3218c
        /* renamed from: a */
        public void mo21529a(@NonNull ConnectionResult connectionResult) {
            if (connectionResult.m22484b()) {
                AbstractC3215e eVar = AbstractC3215e.this;
                eVar.m21559a((AbstractC3242p) null, eVar.mo21478A());
            } else if (AbstractC3215e.this.f21520C != null) {
                AbstractC3215e.this.f21520C.mo18656a(connectionResult);
            }
        }
    }

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.internal.e$e */
    /* loaded from: classes.dex */
    public interface AbstractC3220e {
        @KeepForSdk
        /* renamed from: a */
        void mo21528a();
    }

    @Nullable
    @KeepForSdk
    /* renamed from: a */
    protected abstract T mo18227a(IBinder iBinder);

    @KeepForSdk
    /* renamed from: a */
    void mo21570a(int i, T t) {
    }

    @KeepForSdk
    /* renamed from: d */
    public boolean mo18223d() {
        return false;
    }

    @KeepForSdk
    /* renamed from: e */
    public boolean m21548e() {
        return false;
    }

    @KeepForSdk
    /* renamed from: f */
    public boolean m21546f() {
        return true;
    }

    @KeepForSdk
    /* renamed from: g */
    public boolean m21544g() {
        return false;
    }

    @KeepForSdk
    /* renamed from: k_ */
    public Bundle m21539k_() {
        return null;
    }

    @NonNull
    @KeepForSdk
    /* renamed from: n */
    protected abstract String mo18221n();

    @KeepForSdk
    /* renamed from: o */
    protected String m21537o() {
        return "com.google.android.gms";
    }

    @NonNull
    @KeepForSdk
    /* renamed from: p */
    protected abstract String mo18220p();

    @Nullable
    @KeepForSdk
    /* renamed from: q */
    protected String m21536q() {
        return null;
    }

    @KeepForSdk
    /* renamed from: u */
    public Account mo21471u() {
        return null;
    }

    @KeepForSdk
    /* renamed from: z */
    protected boolean m21530z() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public AbstractC3215e(Context context, Looper looper, int i, AbstractC3216a aVar, AbstractC3217b bVar, String str) {
        this(context, looper, AbstractC3238m.m21454a(context), C3135e.m21778b(), i, (AbstractC3216a) C3156aa.m21635a(aVar), (AbstractC3217b) C3156aa.m21635a(bVar), str);
    }

    /* renamed from: com.google.android.gms.common.internal.e$g */
    /* loaded from: classes.dex */
    final class HandlerC3222g extends HandlerC3397e {
        public HandlerC3222g(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ConnectionResult connectionResult;
            ConnectionResult connectionResult2;
            if (AbstractC3215e.this.f21528h.get() != message.arg1) {
                if (m21526b(message)) {
                    m21527a(message);
                }
            } else if ((message.what == 1 || message.what == 7 || ((message.what == 4 && !AbstractC3215e.this.m21530z()) || message.what == 5)) && !AbstractC3215e.this.m21552c()) {
                m21527a(message);
            } else {
                PendingIntent pendingIntent = null;
                if (message.what == 4) {
                    AbstractC3215e.this.f21523F = new ConnectionResult(message.arg2);
                    if (!AbstractC3215e.this.m21574D() || AbstractC3215e.this.f21524G) {
                        if (AbstractC3215e.this.f21523F != null) {
                            connectionResult2 = AbstractC3215e.this.f21523F;
                        } else {
                            connectionResult2 = new ConnectionResult(8);
                        }
                        AbstractC3215e.this.f21527g.mo21529a(connectionResult2);
                        AbstractC3215e.this.mo21272a(connectionResult2);
                        return;
                    }
                    AbstractC3215e.this.m21554b(3, null);
                } else if (message.what == 5) {
                    if (AbstractC3215e.this.f21523F != null) {
                        connectionResult = AbstractC3215e.this.f21523F;
                    } else {
                        connectionResult = new ConnectionResult(8);
                    }
                    AbstractC3215e.this.f21527g.mo21529a(connectionResult);
                    AbstractC3215e.this.mo21272a(connectionResult);
                } else if (message.what == 3) {
                    if (message.obj instanceof PendingIntent) {
                        pendingIntent = (PendingIntent) message.obj;
                    }
                    ConnectionResult connectionResult3 = new ConnectionResult(message.arg2, pendingIntent);
                    AbstractC3215e.this.f21527g.mo21529a(connectionResult3);
                    AbstractC3215e.this.mo21272a(connectionResult3);
                } else if (message.what == 6) {
                    AbstractC3215e.this.m21554b(5, null);
                    if (AbstractC3215e.this.f21519B != null) {
                        AbstractC3215e.this.f21519B.mo18659a(message.arg2);
                    }
                    AbstractC3215e.this.mo21274a(message.arg2);
                    AbstractC3215e.this.m21573a(5, 1, (int) null);
                } else if (message.what == 2 && !AbstractC3215e.this.m21556b()) {
                    m21527a(message);
                } else if (m21526b(message)) {
                    ((AbstractC3223h) message.obj).m21523c();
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
        private static void m21527a(Message message) {
            AbstractC3223h hVar = (AbstractC3223h) message.obj;
            hVar.mo21524b();
            hVar.m21522d();
        }

        /* renamed from: b */
        private static boolean m21526b(Message message) {
            return message.what == 2 || message.what == 1 || message.what == 7;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.google.android.gms.common.internal.e$l */
    /* loaded from: classes.dex */
    public final class C3227l extends AbstractC3221f {
        @BinderThread
        public C3227l(int i, Bundle bundle) {
            super(i, null);
        }

        @Override // com.google.android.gms.common.internal.AbstractC3215e.AbstractC3221f
        /* renamed from: a */
        protected final void mo21519a(ConnectionResult connectionResult) {
            if (!AbstractC3215e.this.m21530z() || !AbstractC3215e.this.m21574D()) {
                AbstractC3215e.this.f21527g.mo21529a(connectionResult);
                AbstractC3215e.this.mo21272a(connectionResult);
                return;
            }
            AbstractC3215e.this.m21551c(16);
        }

        @Override // com.google.android.gms.common.internal.AbstractC3215e.AbstractC3221f
        /* renamed from: a */
        protected final boolean mo21520a() {
            AbstractC3215e.this.f21527g.mo21529a(ConnectionResult.f20807w);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.google.android.gms.common.internal.e$h */
    /* loaded from: classes.dex */
    public abstract class AbstractC3223h<TListener> {

        /* renamed from: a */
        private TListener f21550a;

        /* renamed from: b */
        private boolean f21551b = false;

        public AbstractC3223h(TListener tlistener) {
            this.f21550a = tlistener;
        }

        /* renamed from: a */
        protected abstract void mo21525a(TListener tlistener);

        /* renamed from: b */
        protected abstract void mo21524b();

        /* renamed from: c */
        public final void m21523c() {
            TListener tlistener;
            synchronized (this) {
                tlistener = this.f21550a;
                if (this.f21551b) {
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
                    mo21525a(tlistener);
                } catch (RuntimeException e) {
                    mo21524b();
                    throw e;
                }
            } else {
                mo21524b();
            }
            synchronized (this) {
                this.f21551b = true;
            }
            m21522d();
        }

        /* renamed from: d */
        public final void m21522d() {
            m21521e();
            synchronized (AbstractC3215e.this.f21543y) {
                AbstractC3215e.this.f21543y.remove(this);
            }
        }

        /* renamed from: e */
        public final void m21521e() {
            synchronized (this) {
                this.f21550a = null;
            }
        }
    }

    @VisibleForTesting
    /* renamed from: com.google.android.gms.common.internal.e$i */
    /* loaded from: classes.dex */
    public static final class BinderC3224i extends AbstractC3248r.AbstractBinderC3249a {

        /* renamed from: a */
        private AbstractC3215e f21553a;

        /* renamed from: b */
        private final int f21554b;

        public BinderC3224i(@NonNull AbstractC3215e eVar, int i) {
            this.f21553a = eVar;
            this.f21554b = i;
        }

        @Override // com.google.android.gms.common.internal.AbstractC3248r
        @BinderThread
        /* renamed from: a */
        public final void mo21418a(int i, @Nullable Bundle bundle) {
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        }

        @Override // com.google.android.gms.common.internal.AbstractC3248r
        @BinderThread
        /* renamed from: a */
        public final void mo21417a(int i, @NonNull IBinder iBinder, @Nullable Bundle bundle) {
            C3156aa.m21634a(this.f21553a, "onPostInitComplete can be called only once per call to getRemoteService");
            this.f21553a.m21571a(i, iBinder, bundle, this.f21554b);
            this.f21553a = null;
        }

        @Override // com.google.android.gms.common.internal.AbstractC3248r
        @BinderThread
        /* renamed from: a */
        public final void mo21416a(int i, @NonNull IBinder iBinder, @NonNull zzb zzbVar) {
            C3156aa.m21634a(this.f21553a, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            C3156aa.m21635a(zzbVar);
            this.f21553a.m21558a(zzbVar);
            mo21417a(i, iBinder, zzbVar.f21623a);
        }
    }

    @VisibleForTesting
    /* renamed from: com.google.android.gms.common.internal.e$j */
    /* loaded from: classes.dex */
    public final class ServiceConnectionC3225j implements ServiceConnection {

        /* renamed from: a */
        private final int f21555a;

        public ServiceConnectionC3225j(int i) {
            this.f21555a = i;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            AbstractC3250s sVar;
            if (iBinder == null) {
                AbstractC3215e.this.m21551c(16);
                return;
            }
            synchronized (AbstractC3215e.this.f21540v) {
                AbstractC3215e eVar = AbstractC3215e.this;
                if (iBinder == null) {
                    sVar = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC3250s)) {
                        sVar = new AbstractC3250s.AbstractBinderC3251a.C3252a(iBinder);
                    } else {
                        sVar = (AbstractC3250s) queryLocalInterface;
                    }
                }
                eVar.f21541w = sVar;
            }
            AbstractC3215e.this.m21572a(0, (Bundle) null, this.f21555a);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            synchronized (AbstractC3215e.this.f21540v) {
                AbstractC3215e.this.f21541w = null;
            }
            AbstractC3215e.this.f21526f.sendMessage(AbstractC3215e.this.f21526f.obtainMessage(6, this.f21555a, 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.google.android.gms.common.internal.e$k */
    /* loaded from: classes.dex */
    public final class C3226k extends AbstractC3221f {

        /* renamed from: a */
        private final IBinder f21557a;

        @BinderThread
        public C3226k(int i, IBinder iBinder, Bundle bundle) {
            super(i, bundle);
            this.f21557a = iBinder;
        }

        @Override // com.google.android.gms.common.internal.AbstractC3215e.AbstractC3221f
        /* renamed from: a */
        protected final void mo21519a(ConnectionResult connectionResult) {
            if (AbstractC3215e.this.f21520C != null) {
                AbstractC3215e.this.f21520C.mo18656a(connectionResult);
            }
            AbstractC3215e.this.mo21272a(connectionResult);
        }

        @Override // com.google.android.gms.common.internal.AbstractC3215e.AbstractC3221f
        /* renamed from: a */
        protected final boolean mo21520a() {
            try {
                String interfaceDescriptor = this.f21557a.getInterfaceDescriptor();
                if (!AbstractC3215e.this.mo18220p().equals(interfaceDescriptor)) {
                    String p = AbstractC3215e.this.mo18220p();
                    StringBuilder sb = new StringBuilder(String.valueOf(p).length() + 34 + String.valueOf(interfaceDescriptor).length());
                    sb.append("service descriptor mismatch: ");
                    sb.append(p);
                    sb.append(" vs. ");
                    sb.append(interfaceDescriptor);
                    Log.e("GmsClient", sb.toString());
                    return false;
                }
                IInterface a = AbstractC3215e.this.mo18227a(this.f21557a);
                if (a == null || (!AbstractC3215e.this.m21573a(2, 4, (int) a) && !AbstractC3215e.this.m21573a(3, 4, (int) a))) {
                    return false;
                }
                AbstractC3215e.this.f21523F = null;
                Bundle k_ = AbstractC3215e.this.m21539k_();
                if (AbstractC3215e.this.f21519B == null) {
                    return true;
                }
                AbstractC3215e.this.f21519B.mo18657a(k_);
                return true;
            } catch (RemoteException unused) {
                Log.w("GmsClient", "service probably died");
                return false;
            }
        }
    }

    /* renamed from: com.google.android.gms.common.internal.e$f */
    /* loaded from: classes.dex */
    private abstract class AbstractC3221f extends AbstractC3223h<Boolean> {

        /* renamed from: a */
        private final int f21546a;

        /* renamed from: b */
        private final Bundle f21547b;

        @BinderThread
        protected AbstractC3221f(int i, Bundle bundle) {
            super(true);
            this.f21546a = i;
            this.f21547b = bundle;
        }

        /* renamed from: a */
        protected abstract void mo21519a(ConnectionResult connectionResult);

        /* renamed from: a */
        protected abstract boolean mo21520a();

        @Override // com.google.android.gms.common.internal.AbstractC3215e.AbstractC3223h
        /* renamed from: b */
        protected final void mo21524b() {
        }

        @Override // com.google.android.gms.common.internal.AbstractC3215e.AbstractC3223h
        /* renamed from: a */
        protected final /* synthetic */ void mo21525a(Boolean bool) {
            PendingIntent pendingIntent = null;
            if (bool == null) {
                AbstractC3215e.this.m21554b(1, null);
                return;
            }
            int i = this.f21546a;
            if (i != 0) {
                if (i != 10) {
                    AbstractC3215e.this.m21554b(1, null);
                    Bundle bundle = this.f21547b;
                    if (bundle != null) {
                        pendingIntent = (PendingIntent) bundle.getParcelable(AbstractC3215e.f21514d);
                    }
                    mo21519a(new ConnectionResult(this.f21546a, pendingIntent));
                    return;
                }
                AbstractC3215e.this.m21554b(1, null);
                throw new IllegalStateException(String.format("A fatal developer error has occurred. Class name: %s. Start service action: %s. Service Descriptor: %s. ", getClass().getSimpleName(), AbstractC3215e.this.mo18221n(), AbstractC3215e.this.mo18220p()));
            } else if (!mo21520a()) {
                AbstractC3215e.this.m21554b(1, null);
                mo21519a(new ConnectionResult(8, null));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @VisibleForTesting
    @KeepForSdk
    public AbstractC3215e(Context context, Looper looper, AbstractC3238m mVar, C3135e eVar, int i, AbstractC3216a aVar, AbstractC3217b bVar, String str) {
        this.f21539u = new Object();
        this.f21540v = new Object();
        this.f21543y = new ArrayList<>();
        this.f21518A = 1;
        this.f21523F = null;
        this.f21524G = false;
        this.f21525H = null;
        this.f21528h = new AtomicInteger(0);
        this.f21535q = (Context) C3156aa.m21634a(context, "Context must not be null");
        this.f21536r = (Looper) C3156aa.m21634a(looper, "Looper must not be null");
        this.f21537s = (AbstractC3238m) C3156aa.m21634a(mVar, "Supervisor must not be null");
        this.f21538t = (C3135e) C3156aa.m21634a(eVar, "API availability must not be null");
        this.f21526f = new HandlerC3222g(looper);
        this.f21521D = i;
        this.f21519B = aVar;
        this.f21520C = bVar;
        this.f21522E = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @VisibleForTesting
    @KeepForSdk
    public AbstractC3215e(Context context, Handler handler, AbstractC3238m mVar, C3135e eVar, int i, AbstractC3216a aVar, AbstractC3217b bVar) {
        this.f21539u = new Object();
        this.f21540v = new Object();
        this.f21543y = new ArrayList<>();
        this.f21518A = 1;
        this.f21523F = null;
        this.f21524G = false;
        this.f21525H = null;
        this.f21528h = new AtomicInteger(0);
        this.f21535q = (Context) C3156aa.m21634a(context, "Context must not be null");
        this.f21526f = (Handler) C3156aa.m21634a(handler, (Object) "Handler must not be null");
        this.f21536r = handler.getLooper();
        this.f21537s = (AbstractC3238m) C3156aa.m21634a(mVar, "Supervisor must not be null");
        this.f21538t = (C3135e) C3156aa.m21634a(eVar, "API availability must not be null");
        this.f21521D = i;
        this.f21519B = aVar;
        this.f21520C = bVar;
        this.f21522E = null;
    }

    @Nullable
    /* renamed from: B */
    private final String m21576B() {
        String str = this.f21522E;
        return str == null ? this.f21535q.getClass().getName() : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m21558a(zzb zzbVar) {
        this.f21525H = zzbVar;
    }

    @Nullable
    @KeepForSdk
    /* renamed from: m */
    public final Feature[] m21538m() {
        zzb zzbVar = this.f21525H;
        if (zzbVar == null) {
            return null;
        }
        return zzbVar.f21624b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    @CallSuper
    /* renamed from: a */
    public void mo21273a(@NonNull T t) {
        this.f21531m = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    @CallSuper
    /* renamed from: a */
    public void mo21274a(int i) {
        this.f21529k = i;
        this.f21530l = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    @CallSuper
    /* renamed from: a */
    public void mo21272a(ConnectionResult connectionResult) {
        this.f21532n = connectionResult.m22483c();
        this.f21533o = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m21554b(int i, T t) {
        C3202bc bcVar;
        C3156aa.m21627b((i == 4) == (t != null));
        synchronized (this.f21539u) {
            this.f21518A = i;
            this.f21542x = t;
            mo21570a(i, (int) t);
            switch (i) {
                case 1:
                    if (this.f21544z != null) {
                        this.f21537s.m21451a(this.f21534p.m21593a(), this.f21534p.m21592b(), this.f21534p.m21591c(), this.f21544z, m21576B());
                        this.f21544z = null;
                        break;
                    }
                    break;
                case 2:
                case 3:
                    if (!(this.f21544z == null || this.f21534p == null)) {
                        String a = this.f21534p.m21593a();
                        String b = this.f21534p.m21592b();
                        StringBuilder sb = new StringBuilder(String.valueOf(a).length() + 70 + String.valueOf(b).length());
                        sb.append("Calling connect() while still connected, missing disconnect() for ");
                        sb.append(a);
                        sb.append(" on ");
                        sb.append(b);
                        Log.e("GmsClient", sb.toString());
                        this.f21537s.m21451a(this.f21534p.m21593a(), this.f21534p.m21592b(), this.f21534p.m21591c(), this.f21544z, m21576B());
                        this.f21528h.incrementAndGet();
                    }
                    this.f21544z = new ServiceConnectionC3225j(this.f21528h.get());
                    if (this.f21518A != 3 || m21536q() == null) {
                        bcVar = new C3202bc(m21537o(), mo18221n(), false, TsExtractor.f16804l);
                    } else {
                        bcVar = new C3202bc(m21535s().getPackageName(), m21536q(), true, TsExtractor.f16804l);
                    }
                    this.f21534p = bcVar;
                    if (!this.f21537s.mo21453a(new AbstractC3238m.C3239a(this.f21534p.m21593a(), this.f21534p.m21592b(), this.f21534p.m21591c()), this.f21544z, m21576B())) {
                        String a2 = this.f21534p.m21593a();
                        String b2 = this.f21534p.m21592b();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(a2).length() + 34 + String.valueOf(b2).length());
                        sb2.append("unable to connect to service: ");
                        sb2.append(a2);
                        sb2.append(" on ");
                        sb2.append(b2);
                        Log.e("GmsClient", sb2.toString());
                        m21572a(16, (Bundle) null, this.f21528h.get());
                        break;
                    }
                    break;
                case 4:
                    mo21273a((AbstractC3215e<T>) t);
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final boolean m21573a(int i, int i2, T t) {
        synchronized (this.f21539u) {
            if (this.f21518A != i) {
                return false;
            }
            m21554b(i2, t);
            return true;
        }
    }

    @KeepForSdk
    /* renamed from: r */
    public void mo21265r() {
        int b = this.f21538t.mo21775b(this.f21535q, mo18222l());
        if (b != 0) {
            m21554b(1, null);
            m21568a(new C3219d(), b, (PendingIntent) null);
            return;
        }
        m21569a(new C3219d());
    }

    @KeepForSdk
    /* renamed from: a */
    public void m21569a(@NonNull AbstractC3218c cVar) {
        this.f21527g = (AbstractC3218c) C3156aa.m21634a(cVar, "Connection progress callbacks cannot be null.");
        m21554b(2, null);
    }

    @KeepForSdk
    /* renamed from: b */
    public boolean m21556b() {
        boolean z;
        synchronized (this.f21539u) {
            z = this.f21518A == 4;
        }
        return z;
    }

    @KeepForSdk
    /* renamed from: c */
    public boolean m21552c() {
        boolean z;
        synchronized (this.f21539u) {
            if (!(this.f21518A == 2 || this.f21518A == 3)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    /* renamed from: C */
    private final boolean m21575C() {
        boolean z;
        synchronized (this.f21539u) {
            z = this.f21518A == 3;
        }
        return z;
    }

    @KeepForSdk
    /* renamed from: a */
    public void mo21275a() {
        this.f21528h.incrementAndGet();
        synchronized (this.f21543y) {
            int size = this.f21543y.size();
            for (int i = 0; i < size; i++) {
                this.f21543y.get(i).m21521e();
            }
            this.f21543y.clear();
        }
        synchronized (this.f21540v) {
            this.f21541w = null;
        }
        m21554b(1, null);
    }

    @KeepForSdk
    /* renamed from: b */
    public void m21555b(int i) {
        Handler handler = this.f21526f;
        handler.sendMessage(handler.obtainMessage(6, this.f21528h.get(), i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final void m21551c(int i) {
        int i2;
        if (m21575C()) {
            i2 = 5;
            this.f21524G = true;
        } else {
            i2 = 4;
        }
        Handler handler = this.f21526f;
        handler.sendMessage(handler.obtainMessage(i2, this.f21528h.get(), 16));
    }

    @VisibleForTesting
    @KeepForSdk
    /* renamed from: a */
    protected void m21568a(@NonNull AbstractC3218c cVar, int i, @Nullable PendingIntent pendingIntent) {
        this.f21527g = (AbstractC3218c) C3156aa.m21634a(cVar, "Connection progress callbacks cannot be null.");
        Handler handler = this.f21526f;
        handler.sendMessage(handler.obtainMessage(3, this.f21528h.get(), i, pendingIntent));
    }

    @KeepForSdk
    /* renamed from: s */
    public final Context m21535s() {
        return this.f21535q;
    }

    @KeepForSdk
    /* renamed from: t */
    public final Looper m21534t() {
        return this.f21536r;
    }

    @KeepForSdk
    /* renamed from: v */
    public Feature[] m21533v() {
        return f21517j;
    }

    @KeepForSdk
    /* renamed from: w */
    protected Bundle mo18219w() {
        return new Bundle();
    }

    @KeepForSdk
    /* renamed from: a */
    protected void m21571a(int i, IBinder iBinder, Bundle bundle, int i2) {
        Handler handler = this.f21526f;
        handler.sendMessage(handler.obtainMessage(1, i2, -1, new C3226k(i, iBinder, bundle)));
    }

    /* renamed from: a */
    protected final void m21572a(int i, @Nullable Bundle bundle, int i2) {
        Handler handler = this.f21526f;
        handler.sendMessage(handler.obtainMessage(7, i2, -1, new C3227l(i, null)));
    }

    @KeepForSdk
    /* renamed from: x */
    protected final void m21532x() {
        if (!m21556b()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    @KeepForSdk
    /* renamed from: y */
    public final T m21531y() throws DeadObjectException {
        T t;
        synchronized (this.f21539u) {
            if (this.f21518A != 5) {
                m21532x();
                C3156aa.m21630a(this.f21542x != null, "Client is connected but service is null");
                t = this.f21542x;
            } else {
                throw new DeadObjectException();
            }
        }
        return t;
    }

    @KeepForSdk
    @WorkerThread
    /* renamed from: a */
    public void m21559a(AbstractC3242p pVar, Set<Scope> set) {
        Throwable e;
        Bundle w = mo18219w();
        GetServiceRequest getServiceRequest = new GetServiceRequest(this.f21521D);
        getServiceRequest.f21427a = this.f21535q.getPackageName();
        getServiceRequest.f21430d = w;
        if (set != null) {
            getServiceRequest.f21429c = (Scope[]) set.toArray(new Scope[set.size()]);
        }
        if (mo18223d()) {
            getServiceRequest.f21431e = mo21471u() != null ? mo21471u() : new Account("<<default account>>", C3185b.f21487a);
            if (pVar != null) {
                getServiceRequest.f21428b = pVar.asBinder();
            }
        } else if (m21548e()) {
            getServiceRequest.f21431e = mo21471u();
        }
        getServiceRequest.f21432f = f21517j;
        getServiceRequest.f21433g = m21533v();
        try {
            synchronized (this.f21540v) {
                if (this.f21541w != null) {
                    this.f21541w.mo21415a(new BinderC3224i(this, this.f21528h.get()), getServiceRequest);
                } else {
                    Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                }
            }
        } catch (DeadObjectException e2) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
            m21555b(1);
        } catch (RemoteException e3) {
            e = e3;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            m21571a(8, (IBinder) null, (Bundle) null, this.f21528h.get());
        } catch (SecurityException e4) {
            throw e4;
        } catch (RuntimeException e5) {
            e = e5;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            m21571a(8, (IBinder) null, (Bundle) null, this.f21528h.get());
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public void m21567a(@NonNull AbstractC3220e eVar) {
        eVar.mo21528a();
    }

    @KeepForSdk
    /* renamed from: h */
    public Intent m21542h() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    @KeepForSdk
    /* renamed from: A */
    protected Set<Scope> mo21478A() {
        return Collections.EMPTY_SET;
    }

    @KeepForSdk
    /* renamed from: a */
    public void m21557a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int i;
        T t;
        AbstractC3250s sVar;
        synchronized (this.f21539u) {
            i = this.f21518A;
            t = this.f21542x;
        }
        synchronized (this.f21540v) {
            sVar = this.f21541w;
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
            printWriter.append((CharSequence) mo18220p()).append("@").append((CharSequence) Integer.toHexString(System.identityHashCode(t.asBinder())));
        }
        printWriter.append(" mServiceBroker=");
        if (sVar == null) {
            printWriter.println("null");
        } else {
            printWriter.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(sVar.asBinder())));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.f21531m > 0) {
            PrintWriter append = printWriter.append((CharSequence) str).append("lastConnectedTime=");
            long j = this.f21531m;
            String format = simpleDateFormat.format(new Date(j));
            StringBuilder sb = new StringBuilder(String.valueOf(format).length() + 21);
            sb.append(j);
            sb.append(" ");
            sb.append(format);
            append.println(sb.toString());
        }
        if (this.f21530l > 0) {
            printWriter.append((CharSequence) str).append("lastSuspendedCause=");
            int i2 = this.f21529k;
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
            long j2 = this.f21530l;
            String format2 = simpleDateFormat.format(new Date(j2));
            StringBuilder sb2 = new StringBuilder(String.valueOf(format2).length() + 21);
            sb2.append(j2);
            sb2.append(" ");
            sb2.append(format2);
            append2.println(sb2.toString());
        }
        if (this.f21533o > 0) {
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) C2939f.m22404a(this.f21532n));
            PrintWriter append3 = printWriter.append(" lastFailedTime=");
            long j3 = this.f21533o;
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
    public IBinder m21541i() {
        synchronized (this.f21540v) {
            if (this.f21541w == null) {
                return null;
            }
            return this.f21541w.asBinder();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D */
    public final boolean m21574D() {
        if (this.f21524G || TextUtils.isEmpty(mo18220p()) || TextUtils.isEmpty(m21536q())) {
            return false;
        }
        try {
            Class.forName(mo18220p());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @KeepForSdk
    /* renamed from: k */
    public String m21540k() {
        C3202bc bcVar;
        if (m21556b() && (bcVar = this.f21534p) != null) {
            return bcVar.m21592b();
        }
        throw new RuntimeException("Failed to connect when checking package");
    }

    @KeepForSdk
    /* renamed from: l */
    public int mo18222l() {
        return C3135e.f21344c;
    }
}
