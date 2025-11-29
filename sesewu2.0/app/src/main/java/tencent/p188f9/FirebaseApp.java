package tencent.p188f9;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.concurrent.GuardedBy;
import tencent.p122d7.ComponentCallbacks2C1504a;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p186f7.C1883i;
import tencent.p189fa.DefaultHeartBeatController;
import tencent.p220ga.Provider;
import tencent.p279i7.C2386e;
import tencent.p312j9.ComponentRuntime;
import tencent.p312j9.Lazy;
import tencent.p406ma.DataCollectionConfigStorage;
import tencent.p643u.ArrayMap;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.f9.h */
/* loaded from: classes.dex */
public class FirebaseApp {

    /* renamed from: j */
    public static final Object f9148j = new Object();

    /* renamed from: k */
    public static final Executor f9149k = new ExecutorC1939d(null);
    @GuardedBy("LOCK")

    /* renamed from: l */
    public static final Map<String, FirebaseApp> f9150l = new ArrayMap();

    /* renamed from: a */
    public final Context f9151a;

    /* renamed from: b */
    public final String f9152b;

    /* renamed from: c */
    public final FirebaseOptions f9153c;

    /* renamed from: d */
    public final ComponentRuntime f9154d;

    /* renamed from: g */
    public final Lazy<DataCollectionConfigStorage> f9157g;

    /* renamed from: h */
    public final Provider<DefaultHeartBeatController> f9158h;

    /* renamed from: e */
    public final AtomicBoolean f9155e = new AtomicBoolean(false);

    /* renamed from: f */
    public final AtomicBoolean f9156f = new AtomicBoolean();

    /* renamed from: i */
    public final List<AbstractC1937b> f9159i = new CopyOnWriteArrayList();

    /* compiled from: FirebaseApp.java */
    /* renamed from: tencent.f9.h$b */
    /* loaded from: classes.dex */
    public interface AbstractC1937b {
        /* renamed from: a */
        void mo8601a(boolean z);
    }

    /* compiled from: FirebaseApp.java */
    @TargetApi(14)
    /* renamed from: tencent.f9.h$c */
    /* loaded from: classes.dex */
    public static class C1938c implements ComponentCallbacks2C1504a.AbstractC1505a {

        /* renamed from: a */
        public static AtomicReference<C1938c> f9160a = new AtomicReference<>();

        @Override // tencent.p122d7.ComponentCallbacks2C1504a.AbstractC1505a
        /* renamed from: a */
        public void mo8600a(boolean z) {
            Object obj = FirebaseApp.f9148j;
            synchronized (FirebaseApp.f9148j) {
                Iterator it = new ArrayList(FirebaseApp.f9150l.values()).iterator();
                while (it.hasNext()) {
                    FirebaseApp hVar = (FirebaseApp) it.next();
                    if (hVar.f9155e.get()) {
                        Log.d("FirebaseApp", "Notifying background state change listeners.");
                        for (AbstractC1937b bVar : hVar.f9159i) {
                            bVar.mo8601a(z);
                        }
                    }
                }
            }
        }
    }

    /* compiled from: FirebaseApp.java */
    /* renamed from: tencent.f9.h$d */
    /* loaded from: classes.dex */
    public static class ExecutorC1939d implements Executor {

        /* renamed from: a */
        public static final Handler f9161a = new Handler(Looper.getMainLooper());

        public ExecutorC1939d(C1936a aVar) {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            f9161a.post(runnable);
        }
    }

    /* compiled from: FirebaseApp.java */
    @TargetApi(24)
    /* renamed from: tencent.f9.h$e */
    /* loaded from: classes.dex */
    public static class C1940e extends BroadcastReceiver {

        /* renamed from: b */
        public static AtomicReference<C1940e> f9162b = new AtomicReference<>();

        /* renamed from: a */
        public final Context f9163a;

        public C1940e(Context context) {
            this.f9163a = context;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Object obj = FirebaseApp.f9148j;
            synchronized (FirebaseApp.f9148j) {
                for (FirebaseApp hVar : FirebaseApp.f9150l.values()) {
                    hVar.m8605d();
                }
            }
            this.f9163a.unregisterReceiver(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00be A[LOOP:1: B:24:0x00b8->B:26:0x00be, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public FirebaseApp(final android.content.Context r9, java.lang.String r10, tencent.p188f9.FirebaseOptions r11) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p188f9.FirebaseApp.<init>(android.content.Context, java.lang.String, tencent.f9.j):void");
    }

    /* renamed from: b */
    public static FirebaseApp m8607b() {
        FirebaseApp hVar;
        synchronized (f9148j) {
            hVar = f9150l.get("[DEFAULT]");
            if (hVar == null) {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + C2386e.m8130a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return hVar;
    }

    /* renamed from: e */
    public static FirebaseApp m8604e(Context context, FirebaseOptions jVar) {
        FirebaseApp hVar;
        AtomicReference<C1938c> atomicReference = C1938c.f9160a;
        boolean z = true;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            if (C1938c.f9160a.get() == null) {
                C1938c cVar = new C1938c();
                if (C1938c.f9160a.compareAndSet(null, cVar)) {
                    ComponentCallbacks2C1504a aVar = ComponentCallbacks2C1504a.f7403e;
                    synchronized (aVar) {
                        if (!aVar.f7407d) {
                            application.registerActivityLifecycleCallbacks(aVar);
                            application.registerComponentCallbacks(aVar);
                            aVar.f7407d = true;
                        }
                    }
                    synchronized (aVar) {
                        aVar.f7406c.add(cVar);
                    }
                }
            }
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f9148j) {
            Map<String, FirebaseApp> map = f9150l;
            if (map.containsKey("[DEFAULT]")) {
                z = false;
            }
            C5817h0.m2420u(z, "FirebaseApp name [DEFAULT] already exists!");
            C5817h0.m2430p(context, "Application context cannot be null.");
            hVar = new FirebaseApp(context, "[DEFAULT]", jVar);
            map.put("[DEFAULT]", hVar);
        }
        hVar.m8605d();
        return hVar;
    }

    /* renamed from: a */
    public final void m8608a() {
        C5817h0.m2420u(!this.f9156f.get(), "FirebaseApp was deleted");
    }

    /* renamed from: c */
    public String m8606c() {
        StringBuilder sb = new StringBuilder();
        m8608a();
        byte[] bytes = this.f9152b.getBytes(Charset.defaultCharset());
        String str = null;
        sb.append(bytes == null ? null : Base64.encodeToString(bytes, 11));
        sb.append("+");
        m8608a();
        byte[] bytes2 = this.f9153c.f9165b.getBytes(Charset.defaultCharset());
        if (bytes2 != null) {
            str = Base64.encodeToString(bytes2, 11);
        }
        sb.append(str);
        return sb.toString();
    }

    /* renamed from: d */
    public final void m8605d() {
        HashMap hashMap;
        if (!AppOpsManagerCompat.m8990r(this.f9151a)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            m8608a();
            sb.append(this.f9152b);
            Log.i("FirebaseApp", sb.toString());
            Context context = this.f9151a;
            if (C1940e.f9162b.get() == null) {
                C1940e eVar = new C1940e(context);
                if (C1940e.f9162b.compareAndSet(null, eVar)) {
                    context.registerReceiver(eVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                    return;
                }
                return;
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Device unlocked: initializing all Firebase APIs for app ");
        m8608a();
        sb2.append(this.f9152b);
        Log.i("FirebaseApp", sb2.toString());
        ComponentRuntime rVar = this.f9154d;
        boolean g = m8602g();
        if (rVar.f11723f.compareAndSet(null, Boolean.valueOf(g))) {
            synchronized (rVar) {
                hashMap = new HashMap(rVar.f11718a);
            }
            rVar.m7748f(hashMap, g);
        }
        this.f9158h.get().m8598b();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FirebaseApp)) {
            return false;
        }
        String str = this.f9152b;
        FirebaseApp hVar = (FirebaseApp) obj;
        hVar.m8608a();
        return str.equals(hVar.f9152b);
    }

    /* renamed from: f */
    public boolean m8603f() {
        boolean z;
        m8608a();
        DataCollectionConfigStorage aVar = this.f9157g.get();
        synchronized (aVar) {
            z = aVar.f13723d;
        }
        return z;
    }

    /* renamed from: g */
    public boolean m8602g() {
        m8608a();
        return "[DEFAULT]".equals(this.f9152b);
    }

    public int hashCode() {
        return this.f9152b.hashCode();
    }

    public String toString() {
        C1883i iVar = new C1883i(this);
        iVar.m8668a("name", this.f9152b);
        iVar.m8668a("options", this.f9153c);
        return iVar.toString();
    }
}
