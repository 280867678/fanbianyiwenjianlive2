package com.google.firebase;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.p030os.UserManagerCompat;
import androidx.p013b.ArrayMap;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.ComponentCallbacks2C2641c;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.C2899y;
import com.google.android.gms.common.util.C2953c;
import com.google.android.gms.common.util.C2972v;
import com.google.android.gms.common.util.C2974x;
import com.google.firebase.components.C4042b;
import com.google.firebase.components.C4049g;
import com.google.firebase.components.C4055j;
import com.google.firebase.components.C4066r;
import com.google.firebase.p211a.AbstractC4009c;
import com.google.firebase.p214d.C4070a;
import com.google.firebase.p217g.C4077b;
import com.google.firebase.p217g.C4081f;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.concurrent.GuardedBy;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* renamed from: com.google.firebase.c */
/* loaded from: classes.dex */
public class C4034c {
    @NonNull

    /* renamed from: a */
    public static final String f22981a = "[DEFAULT]";

    /* renamed from: c */
    private static final String f22983c = "FirebaseApp";

    /* renamed from: f */
    private static final String f22986f = "fire-android";

    /* renamed from: g */
    private static final String f22987g = "fire-core";

    /* renamed from: h */
    private final Context f22988h;

    /* renamed from: i */
    private final String f22989i;

    /* renamed from: j */
    private final C4083h f22990j;

    /* renamed from: k */
    private final C4055j f22991k;

    /* renamed from: n */
    private final C4066r<C4070a> f22994n;

    /* renamed from: d */
    private static final Object f22984d = new Object();

    /* renamed from: e */
    private static final Executor f22985e = new ExecutorC4038c();
    @GuardedBy("LOCK")

    /* renamed from: b */
    static final Map<String, C4034c> f22982b = new ArrayMap();

    /* renamed from: l */
    private final AtomicBoolean f22992l = new AtomicBoolean(false);

    /* renamed from: m */
    private final AtomicBoolean f22993m = new AtomicBoolean();

    /* renamed from: o */
    private final List<AbstractC4036a> f22995o = new CopyOnWriteArrayList();

    /* renamed from: p */
    private final List<AbstractC4071e> f22996p = new CopyOnWriteArrayList();

    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    @KeepForSdk
    /* renamed from: com.google.firebase.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC4036a {
        @KeepForSdk
        /* renamed from: a */
        void m14199a(boolean z);
    }

    @NonNull
    /* renamed from: a */
    public Context m14232a() {
        m14203k();
        return this.f22988h;
    }

    @NonNull
    /* renamed from: b */
    public String m14219b() {
        m14203k();
        return this.f22989i;
    }

    @NonNull
    /* renamed from: c */
    public C4083h m14212c() {
        m14203k();
        return this.f22990j;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C4034c)) {
            return false;
        }
        return this.f22989i.equals(((C4034c) obj).m14219b());
    }

    public int hashCode() {
        return this.f22989i.hashCode();
    }

    public String toString() {
        return C2899y.m18677a(this).m18674a("name", this.f22989i).m18674a("options", this.f22990j).toString();
    }

    @NonNull
    /* renamed from: a */
    public static List<C4034c> m14231a(@NonNull Context context) {
        ArrayList arrayList;
        synchronized (f22984d) {
            arrayList = new ArrayList(f22982b.values());
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: d */
    public static C4034c m14210d() {
        C4034c cVar;
        synchronized (f22984d) {
            cVar = f22982b.get(f22981a);
            if (cVar == null) {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + C2974x.m18392a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return cVar;
    }

    @NonNull
    /* renamed from: a */
    public static C4034c m14222a(@NonNull String str) {
        C4034c cVar;
        List<String> m;
        String str2;
        synchronized (f22984d) {
            cVar = f22982b.get(m14214b(str));
            if (cVar == null) {
                if (m14201m().isEmpty()) {
                    str2 = "";
                } else {
                    str2 = "Available app names: " + TextUtils.join(", ", m);
                }
                throw new IllegalStateException(String.format("FirebaseApp with name %s doesn't exist. %s", str, str2));
            }
        }
        return cVar;
    }

    @Nullable
    /* renamed from: b */
    public static C4034c m14218b(@NonNull Context context) {
        synchronized (f22984d) {
            if (f22982b.containsKey(f22981a)) {
                return m14210d();
            }
            C4083h a = C4083h.m14091a(context);
            if (a == null) {
                Log.w(f22983c, "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return m14230a(context, a);
        }
    }

    @NonNull
    /* renamed from: a */
    public static C4034c m14230a(@NonNull Context context, @NonNull C4083h hVar) {
        return m14229a(context, hVar, f22981a);
    }

    @NonNull
    /* renamed from: a */
    public static C4034c m14229a(@NonNull Context context, @NonNull C4083h hVar, @NonNull String str) {
        C4034c cVar;
        C4037b.m14196b(context);
        String b = m14214b(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f22984d) {
            boolean z = !f22982b.containsKey(b);
            C2793aa.m19045a(z, "FirebaseApp name " + b + " already exists!");
            C2793aa.m19049a(context, "Application context cannot be null.");
            cVar = new C4034c(context, b, hVar);
            f22982b.put(b, cVar);
        }
        cVar.m14200n();
        return cVar;
    }

    /* renamed from: e */
    public void m14209e() {
        if (this.f22993m.compareAndSet(false, true)) {
            synchronized (f22984d) {
                f22982b.remove(this.f22989i);
            }
            m14202l();
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public <T> T m14223a(Class<T> cls) {
        m14203k();
        return (T) this.f22991k.mo14118a(cls);
    }

    /* renamed from: a */
    public void m14220a(boolean z) {
        m14203k();
        if (this.f22992l.compareAndSet(!z, z)) {
            boolean b = ComponentCallbacks2C2641c.m19640a().m19636b();
            if (z && b) {
                m14211c(true);
            } else if (!z && b) {
                m14211c(false);
            }
        }
    }

    @KeepForSdk
    /* renamed from: f */
    public boolean m14208f() {
        m14203k();
        return this.f22994n.mo14113a().m14111a();
    }

    @KeepForSdk
    /* renamed from: b */
    public void m14213b(boolean z) {
        m14203k();
        this.f22994n.mo14113a().m14109a(z);
    }

    protected C4034c(Context context, String str, C4083h hVar) {
        this.f22988h = (Context) C2793aa.m19050a(context);
        this.f22989i = C2793aa.m19048a(str);
        this.f22990j = (C4083h) C2793aa.m19050a(hVar);
        this.f22991k = new C4055j(f22985e, C4049g.m14161a(context).m14162a(), C4042b.m14186a(context, Context.class, new Class[0]), C4042b.m14186a(this, C4034c.class, new Class[0]), C4042b.m14186a(hVar, C4083h.class, new Class[0]), C4081f.m14094a(f22986f, ""), C4081f.m14094a(f22987g, C4006a.f22845f), C4077b.m14102b());
        this.f22994n = new C4066r<>(C4069d.m14112a(this, context));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static /* synthetic */ C4070a m14226a(C4034c cVar, Context context) {
        return new C4070a(context, cVar.m14206h(), (AbstractC4009c) cVar.f22991k.mo14118a(AbstractC4009c.class));
    }

    /* renamed from: k */
    private void m14203k() {
        C2793aa.m19045a(!this.f22993m.get(), "FirebaseApp was deleted");
    }

    @KeepForSdk
    @VisibleForTesting
    /* renamed from: g */
    public boolean m14207g() {
        return f22981a.equals(m14219b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m14211c(boolean z) {
        Log.d(f22983c, "Notifying background state change listeners.");
        for (AbstractC4036a aVar : this.f22995o) {
            aVar.m14199a(z);
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public void m14228a(AbstractC4036a aVar) {
        m14203k();
        if (this.f22992l.get() && ComponentCallbacks2C2641c.m19640a().m19636b()) {
            aVar.m14199a(true);
        }
        this.f22995o.add(aVar);
    }

    @KeepForSdk
    /* renamed from: b */
    public void m14217b(AbstractC4036a aVar) {
        m14203k();
        this.f22995o.remove(aVar);
    }

    @KeepForSdk
    /* renamed from: h */
    public String m14206h() {
        return C2953c.m18469c(m14219b().getBytes(Charset.defaultCharset())) + "+" + C2953c.m18469c(m14212c().m14089b().getBytes(Charset.defaultCharset()));
    }

    @KeepForSdk
    /* renamed from: a */
    public void m14224a(@NonNull AbstractC4071e eVar) {
        m14203k();
        C2793aa.m19050a(eVar);
        this.f22996p.add(eVar);
    }

    @KeepForSdk
    /* renamed from: b */
    public void m14215b(@NonNull AbstractC4071e eVar) {
        m14203k();
        C2793aa.m19050a(eVar);
        this.f22996p.remove(eVar);
    }

    /* renamed from: l */
    private void m14202l() {
        for (AbstractC4071e eVar : this.f22996p) {
            eVar.m14107a(this.f22989i, this.f22990j);
        }
    }

    @VisibleForTesting
    /* renamed from: i */
    public static void m14205i() {
        synchronized (f22984d) {
            f22982b.clear();
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static String m14221a(String str, C4083h hVar) {
        return C2953c.m18469c(str.getBytes(Charset.defaultCharset())) + "+" + C2953c.m18469c(hVar.m14089b().getBytes(Charset.defaultCharset()));
    }

    /* renamed from: m */
    private static List<String> m14201m() {
        ArrayList arrayList = new ArrayList();
        synchronized (f22984d) {
            for (C4034c cVar : f22982b.values()) {
                arrayList.add(cVar.m14219b());
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m14200n() {
        if (!UserManagerCompat.m35484a(this.f22988h)) {
            C4039d.m14193b(this.f22988h);
        } else {
            this.f22991k.m14153a(m14207g());
        }
    }

    /* renamed from: b */
    private static String m14214b(@NonNull String str) {
        return str.trim();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    @TargetApi(24)
    /* renamed from: com.google.firebase.c$d */
    /* loaded from: classes.dex */
    public static class C4039d extends BroadcastReceiver {

        /* renamed from: a */
        private static AtomicReference<C4039d> f22999a = new AtomicReference<>();

        /* renamed from: b */
        private final Context f23000b;

        public C4039d(Context context) {
            this.f23000b = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static void m14193b(Context context) {
            if (f22999a.get() == null) {
                C4039d dVar = new C4039d(context);
                if (f22999a.compareAndSet(null, dVar)) {
                    context.registerReceiver(dVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (C4034c.f22984d) {
                for (C4034c cVar : C4034c.f22982b.values()) {
                    cVar.m14200n();
                }
            }
            m14195a();
        }

        /* renamed from: a */
        public void m14195a() {
            this.f23000b.unregisterReceiver(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    @TargetApi(14)
    /* renamed from: com.google.firebase.c$b */
    /* loaded from: classes.dex */
    public static class C4037b implements ComponentCallbacks2C2641c.AbstractC2642a {

        /* renamed from: a */
        private static AtomicReference<C4037b> f22997a = new AtomicReference<>();

        private C4037b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static void m14196b(Context context) {
            if (C2972v.m18407c() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (f22997a.get() == null) {
                    C4037b bVar = new C4037b();
                    if (f22997a.compareAndSet(null, bVar)) {
                        ComponentCallbacks2C2641c.m19639a(application);
                        ComponentCallbacks2C2641c.m19640a().m19638a(bVar);
                    }
                }
            }
        }

        @Override // com.google.android.gms.common.api.internal.ComponentCallbacks2C2641c.AbstractC2642a
        /* renamed from: a */
        public void mo14197a(boolean z) {
            synchronized (C4034c.f22984d) {
                Iterator it = new ArrayList(C4034c.f22982b.values()).iterator();
                while (it.hasNext()) {
                    C4034c cVar = (C4034c) it.next();
                    if (cVar.f22992l.get()) {
                        cVar.m14211c(z);
                    }
                }
            }
        }
    }

    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    /* renamed from: com.google.firebase.c$c */
    /* loaded from: classes.dex */
    private static class ExecutorC4038c implements Executor {

        /* renamed from: a */
        private static final Handler f22998a = new Handler(Looper.getMainLooper());

        private ExecutorC4038c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            f22998a.post(runnable);
        }
    }
}
