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
import androidx.core.p033os.UserManagerCompat;
import androidx.p013b.ArrayMap;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.ComponentCallbacks2C3004c;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.C3262y;
import com.google.android.gms.common.util.C3316c;
import com.google.android.gms.common.util.C3335v;
import com.google.android.gms.common.util.C3337x;
import com.google.firebase.components.C4405b;
import com.google.firebase.components.C4412g;
import com.google.firebase.components.C4418j;
import com.google.firebase.components.C4429r;
import com.google.firebase.p231a.AbstractC4372c;
import com.google.firebase.p234d.C4433a;
import com.google.firebase.p237g.C4440b;
import com.google.firebase.p237g.C4444f;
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
/* loaded from: classes2.dex */
public class C4397c {
    @NonNull

    /* renamed from: a */
    public static final String f25007a = "[DEFAULT]";

    /* renamed from: c */
    private static final String f25009c = "FirebaseApp";

    /* renamed from: f */
    private static final String f25012f = "fire-android";

    /* renamed from: g */
    private static final String f25013g = "fire-core";

    /* renamed from: h */
    private final Context f25014h;

    /* renamed from: i */
    private final String f25015i;

    /* renamed from: j */
    private final C4446h f25016j;

    /* renamed from: k */
    private final C4418j f25017k;

    /* renamed from: n */
    private final C4429r<C4433a> f25020n;

    /* renamed from: d */
    private static final Object f25010d = new Object();

    /* renamed from: e */
    private static final Executor f25011e = new ExecutorC4401c();
    @GuardedBy("LOCK")

    /* renamed from: b */
    static final Map<String, C4397c> f25008b = new ArrayMap();

    /* renamed from: l */
    private final AtomicBoolean f25018l = new AtomicBoolean(false);

    /* renamed from: m */
    private final AtomicBoolean f25019m = new AtomicBoolean();

    /* renamed from: o */
    private final List<AbstractC4399a> f25021o = new CopyOnWriteArrayList();

    /* renamed from: p */
    private final List<AbstractC4434e> f25022p = new CopyOnWriteArrayList();

    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    @KeepForSdk
    /* renamed from: com.google.firebase.c$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4399a {
        @KeepForSdk
        /* renamed from: a */
        void m16784a(boolean z);
    }

    @NonNull
    /* renamed from: a */
    public Context m16817a() {
        m16788k();
        return this.f25014h;
    }

    @NonNull
    /* renamed from: b */
    public String m16804b() {
        m16788k();
        return this.f25015i;
    }

    @NonNull
    /* renamed from: c */
    public C4446h m16797c() {
        m16788k();
        return this.f25016j;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C4397c)) {
            return false;
        }
        return this.f25015i.equals(((C4397c) obj).m16804b());
    }

    public int hashCode() {
        return this.f25015i.hashCode();
    }

    public String toString() {
        return C3262y.m21262a(this).m21259a("name", this.f25015i).m21259a("options", this.f25016j).toString();
    }

    @NonNull
    /* renamed from: a */
    public static List<C4397c> m16816a(@NonNull Context context) {
        ArrayList arrayList;
        synchronized (f25010d) {
            arrayList = new ArrayList(f25008b.values());
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: d */
    public static C4397c m16795d() {
        C4397c cVar;
        synchronized (f25010d) {
            cVar = f25008b.get(f25007a);
            if (cVar == null) {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + C3337x.m20977a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return cVar;
    }

    @NonNull
    /* renamed from: a */
    public static C4397c m16807a(@NonNull String str) {
        C4397c cVar;
        List<String> m;
        String str2;
        synchronized (f25010d) {
            cVar = f25008b.get(m16799b(str));
            if (cVar == null) {
                if (m16786m().isEmpty()) {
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
    public static C4397c m16803b(@NonNull Context context) {
        synchronized (f25010d) {
            if (f25008b.containsKey(f25007a)) {
                return m16795d();
            }
            C4446h a = C4446h.m16676a(context);
            if (a == null) {
                Log.w(f25009c, "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return m16815a(context, a);
        }
    }

    @NonNull
    /* renamed from: a */
    public static C4397c m16815a(@NonNull Context context, @NonNull C4446h hVar) {
        return m16814a(context, hVar, f25007a);
    }

    @NonNull
    /* renamed from: a */
    public static C4397c m16814a(@NonNull Context context, @NonNull C4446h hVar, @NonNull String str) {
        C4397c cVar;
        C4400b.m16781b(context);
        String b = m16799b(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f25010d) {
            boolean z = !f25008b.containsKey(b);
            C3156aa.m21630a(z, "FirebaseApp name " + b + " already exists!");
            C3156aa.m21634a(context, "Application context cannot be null.");
            cVar = new C4397c(context, b, hVar);
            f25008b.put(b, cVar);
        }
        cVar.m16785n();
        return cVar;
    }

    /* renamed from: e */
    public void m16794e() {
        if (this.f25019m.compareAndSet(false, true)) {
            synchronized (f25010d) {
                f25008b.remove(this.f25015i);
            }
            m16787l();
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public <T> T m16808a(Class<T> cls) {
        m16788k();
        return (T) this.f25017k.mo16703a(cls);
    }

    /* renamed from: a */
    public void m16805a(boolean z) {
        m16788k();
        if (this.f25018l.compareAndSet(!z, z)) {
            boolean b = ComponentCallbacks2C3004c.m22225a().m22221b();
            if (z && b) {
                m16796c(true);
            } else if (!z && b) {
                m16796c(false);
            }
        }
    }

    @KeepForSdk
    /* renamed from: f */
    public boolean m16793f() {
        m16788k();
        return this.f25020n.mo16698a().m16696a();
    }

    @KeepForSdk
    /* renamed from: b */
    public void m16798b(boolean z) {
        m16788k();
        this.f25020n.mo16698a().m16694a(z);
    }

    protected C4397c(Context context, String str, C4446h hVar) {
        this.f25014h = (Context) C3156aa.m21635a(context);
        this.f25015i = C3156aa.m21633a(str);
        this.f25016j = (C4446h) C3156aa.m21635a(hVar);
        this.f25017k = new C4418j(f25011e, C4412g.m16746a(context).m16747a(), C4405b.m16771a(context, Context.class, new Class[0]), C4405b.m16771a(this, C4397c.class, new Class[0]), C4405b.m16771a(hVar, C4446h.class, new Class[0]), C4444f.m16679a(f25012f, ""), C4444f.m16679a(f25013g, C4369a.f24871f), C4440b.m16687b());
        this.f25020n = new C4429r<>(C4432d.m16697a(this, context));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static /* synthetic */ C4433a m16811a(C4397c cVar, Context context) {
        return new C4433a(context, cVar.m16791h(), (AbstractC4372c) cVar.f25017k.mo16703a(AbstractC4372c.class));
    }

    /* renamed from: k */
    private void m16788k() {
        C3156aa.m21630a(!this.f25019m.get(), "FirebaseApp was deleted");
    }

    @KeepForSdk
    @VisibleForTesting
    /* renamed from: g */
    public boolean m16792g() {
        return f25007a.equals(m16804b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m16796c(boolean z) {
        Log.d(f25009c, "Notifying background state change listeners.");
        for (AbstractC4399a aVar : this.f25021o) {
            aVar.m16784a(z);
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public void m16813a(AbstractC4399a aVar) {
        m16788k();
        if (this.f25018l.get() && ComponentCallbacks2C3004c.m22225a().m22221b()) {
            aVar.m16784a(true);
        }
        this.f25021o.add(aVar);
    }

    @KeepForSdk
    /* renamed from: b */
    public void m16802b(AbstractC4399a aVar) {
        m16788k();
        this.f25021o.remove(aVar);
    }

    @KeepForSdk
    /* renamed from: h */
    public String m16791h() {
        return C3316c.m21054c(m16804b().getBytes(Charset.defaultCharset())) + "+" + C3316c.m21054c(m16797c().m16674b().getBytes(Charset.defaultCharset()));
    }

    @KeepForSdk
    /* renamed from: a */
    public void m16809a(@NonNull AbstractC4434e eVar) {
        m16788k();
        C3156aa.m21635a(eVar);
        this.f25022p.add(eVar);
    }

    @KeepForSdk
    /* renamed from: b */
    public void m16800b(@NonNull AbstractC4434e eVar) {
        m16788k();
        C3156aa.m21635a(eVar);
        this.f25022p.remove(eVar);
    }

    /* renamed from: l */
    private void m16787l() {
        for (AbstractC4434e eVar : this.f25022p) {
            eVar.m16692a(this.f25015i, this.f25016j);
        }
    }

    @VisibleForTesting
    /* renamed from: i */
    public static void m16790i() {
        synchronized (f25010d) {
            f25008b.clear();
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static String m16806a(String str, C4446h hVar) {
        return C3316c.m21054c(str.getBytes(Charset.defaultCharset())) + "+" + C3316c.m21054c(hVar.m16674b().getBytes(Charset.defaultCharset()));
    }

    /* renamed from: m */
    private static List<String> m16786m() {
        ArrayList arrayList = new ArrayList();
        synchronized (f25010d) {
            for (C4397c cVar : f25008b.values()) {
                arrayList.add(cVar.m16804b());
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m16785n() {
        if (!UserManagerCompat.m39252a(this.f25014h)) {
            C4402d.m16778b(this.f25014h);
        } else {
            this.f25017k.m16738a(m16792g());
        }
    }

    /* renamed from: b */
    private static String m16799b(@NonNull String str) {
        return str.trim();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    @TargetApi(24)
    /* renamed from: com.google.firebase.c$d */
    /* loaded from: classes2.dex */
    public static class C4402d extends BroadcastReceiver {

        /* renamed from: a */
        private static AtomicReference<C4402d> f25025a = new AtomicReference<>();

        /* renamed from: b */
        private final Context f25026b;

        public C4402d(Context context) {
            this.f25026b = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static void m16778b(Context context) {
            if (f25025a.get() == null) {
                C4402d dVar = new C4402d(context);
                if (f25025a.compareAndSet(null, dVar)) {
                    context.registerReceiver(dVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (C4397c.f25010d) {
                for (C4397c cVar : C4397c.f25008b.values()) {
                    cVar.m16785n();
                }
            }
            m16780a();
        }

        /* renamed from: a */
        public void m16780a() {
            this.f25026b.unregisterReceiver(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    @TargetApi(14)
    /* renamed from: com.google.firebase.c$b */
    /* loaded from: classes2.dex */
    public static class C4400b implements ComponentCallbacks2C3004c.AbstractC3005a {

        /* renamed from: a */
        private static AtomicReference<C4400b> f25023a = new AtomicReference<>();

        private C4400b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static void m16781b(Context context) {
            if (C3335v.m20992c() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (f25023a.get() == null) {
                    C4400b bVar = new C4400b();
                    if (f25023a.compareAndSet(null, bVar)) {
                        ComponentCallbacks2C3004c.m22224a(application);
                        ComponentCallbacks2C3004c.m22225a().m22223a(bVar);
                    }
                }
            }
        }

        @Override // com.google.android.gms.common.api.internal.ComponentCallbacks2C3004c.AbstractC3005a
        /* renamed from: a */
        public void mo16782a(boolean z) {
            synchronized (C4397c.f25010d) {
                Iterator it = new ArrayList(C4397c.f25008b.values()).iterator();
                while (it.hasNext()) {
                    C4397c cVar = (C4397c) it.next();
                    if (cVar.f25018l.get()) {
                        cVar.m16796c(z);
                    }
                }
            }
        }
    }

    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    /* renamed from: com.google.firebase.c$c */
    /* loaded from: classes2.dex */
    private static class ExecutorC4401c implements Executor {

        /* renamed from: a */
        private static final Handler f25024a = new Handler(Looper.getMainLooper());

        private ExecutorC4401c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            f25024a.post(runnable);
        }
    }
}
