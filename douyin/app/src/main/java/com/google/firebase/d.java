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
import androidx.core.os.o;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.c;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.y;
import com.google.android.gms.common.util.v;
import com.google.android.gms.common.util.x;
import com.google.firebase.components.g;
import com.google.firebase.components.m;
import com.google.firebase.components.r;
import com.google.firebase.o.f;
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
/* loaded from: classes.dex */
public class d {
    private static final String j = "FirebaseApp";
    @NonNull
    public static final String k = "[DEFAULT]";
    private static final Object l = new Object();
    private static final Executor m = new ExecutorC0242d();
    @GuardedBy("LOCK")
    static final Map<String, d> n = new b.b.a();
    private static final String o = "fire-android";
    private static final String p = "fire-core";

    /* renamed from: a  reason: collision with root package name */
    private final Context f7067a;

    /* renamed from: b  reason: collision with root package name */
    private final String f7068b;

    /* renamed from: c  reason: collision with root package name */
    private final h f7069c;

    /* renamed from: d  reason: collision with root package name */
    private final m f7070d;
    private final r<com.google.firebase.l.a> g;
    private final AtomicBoolean e = new AtomicBoolean(false);
    private final AtomicBoolean f = new AtomicBoolean();
    private final List<b> h = new CopyOnWriteArrayList();
    private final List<com.google.firebase.e> i = new CopyOnWriteArrayList();

    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    @KeepForSdk
    /* loaded from: classes.dex */
    public interface b {
        @KeepForSdk
        void a(boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    @TargetApi(14)
    /* loaded from: classes.dex */
    public static class c implements c.a {

        /* renamed from: a  reason: collision with root package name */
        private static AtomicReference<c> f7071a = new AtomicReference<>();

        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(Context context) {
            if (v.c() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (f7071a.get() == null) {
                    c cVar = new c();
                    if (f7071a.compareAndSet(null, cVar)) {
                        com.google.android.gms.common.api.internal.c.a(application);
                        com.google.android.gms.common.api.internal.c.b().a(cVar);
                    }
                }
            }
        }

        @Override // com.google.android.gms.common.api.internal.c.a
        public void a(boolean z) {
            synchronized (d.l) {
                Iterator it = new ArrayList(d.n.values()).iterator();
                while (it.hasNext()) {
                    d dVar = (d) it.next();
                    if (dVar.e.get()) {
                        dVar.c(z);
                    }
                }
            }
        }
    }

    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    /* renamed from: com.google.firebase.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class ExecutorC0242d implements Executor {
        private static final Handler o0 = new Handler(Looper.getMainLooper());

        private ExecutorC0242d() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            o0.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    @TargetApi(24)
    /* loaded from: classes.dex */
    public static class e extends BroadcastReceiver {

        /* renamed from: b  reason: collision with root package name */
        private static AtomicReference<e> f7072b = new AtomicReference<>();

        /* renamed from: a  reason: collision with root package name */
        private final Context f7073a;

        public e(Context context) {
            this.f7073a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(Context context) {
            if (f7072b.get() == null) {
                e eVar = new e(context);
                if (f7072b.compareAndSet(null, eVar)) {
                    context.registerReceiver(eVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (d.l) {
                for (d dVar : d.n.values()) {
                    dVar.m();
                }
            }
            a();
        }

        public void a() {
            this.f7073a.unregisterReceiver(this);
        }
    }

    protected d(Context context, String str, h hVar) {
        this.f7067a = (Context) a0.a(context);
        this.f7068b = a0.b(str);
        this.f7069c = (h) a0.a(hVar);
        this.f7070d = new m(m, g.a(context).a(), com.google.firebase.components.e.a(context, Context.class, new Class[0]), com.google.firebase.components.e.a(this, d.class, new Class[0]), com.google.firebase.components.e.a(hVar, h.class, new Class[0]), f.a(o, ""), f.a(p, com.google.firebase.a.f), com.google.firebase.o.c.b());
        this.g = new r<>(com.google.firebase.c.a(this, context));
    }

    private void i() {
        a0.b(!this.f.get(), "FirebaseApp was deleted");
    }

    @VisibleForTesting
    public static void j() {
        synchronized (l) {
            n.clear();
        }
    }

    private static List<String> k() {
        ArrayList arrayList = new ArrayList();
        synchronized (l) {
            for (d dVar : n.values()) {
                arrayList.add(dVar.c());
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    @NonNull
    public static d l() {
        d dVar;
        synchronized (l) {
            dVar = n.get(k);
            if (dVar == null) {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + x.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        if (!o.a(this.f7067a)) {
            e.b(this.f7067a);
        } else {
            this.f7070d.a(g());
        }
    }

    private void n() {
        for (com.google.firebase.e eVar : this.i) {
            eVar.a(this.f7068b, this.f7069c);
        }
    }

    @NonNull
    public String c() {
        i();
        return this.f7068b;
    }

    @NonNull
    public h d() {
        i();
        return this.f7069c;
    }

    @KeepForSdk
    public String e() {
        return com.google.android.gms.common.util.c.c(c().getBytes(Charset.defaultCharset())) + "+" + com.google.android.gms.common.util.c.c(d().b().getBytes(Charset.defaultCharset()));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        return this.f7068b.equals(((d) obj).c());
    }

    @KeepForSdk
    public boolean f() {
        i();
        return this.g.get().a();
    }

    @KeepForSdk
    @VisibleForTesting
    public boolean g() {
        return k.equals(c());
    }

    public int hashCode() {
        return this.f7068b.hashCode();
    }

    public String toString() {
        return y.a(this).a("name", this.f7068b).a("options", this.f7069c).toString();
    }

    @NonNull
    public Context b() {
        i();
        return this.f7067a;
    }

    @NonNull
    public static List<d> a(@NonNull Context context) {
        ArrayList arrayList;
        synchronized (l) {
            arrayList = new ArrayList(n.values());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(boolean z) {
        Log.d(j, "Notifying background state change listeners.");
        for (b bVar : this.h) {
            bVar.a(z);
        }
    }

    @Nullable
    public static d b(@NonNull Context context) {
        synchronized (l) {
            if (n.containsKey(k)) {
                return l();
            }
            h a2 = h.a(context);
            if (a2 == null) {
                Log.w(j, "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return a(context, a2);
        }
    }

    @NonNull
    public static d a(@NonNull String str) {
        d dVar;
        List<String> k2;
        String str2;
        synchronized (l) {
            dVar = n.get(b(str));
            if (dVar == null) {
                if (k().isEmpty()) {
                    str2 = "";
                } else {
                    str2 = "Available app names: " + TextUtils.join(", ", k2);
                }
                throw new IllegalStateException(String.format("FirebaseApp with name %s doesn't exist. %s", str, str2));
            }
        }
        return dVar;
    }

    @KeepForSdk
    public void b(boolean z) {
        i();
        this.g.get().a(z);
    }

    @KeepForSdk
    public void b(b bVar) {
        i();
        this.h.remove(bVar);
    }

    @NonNull
    public static d a(@NonNull Context context, @NonNull h hVar) {
        return a(context, hVar, k);
    }

    @KeepForSdk
    public void b(@NonNull com.google.firebase.e eVar) {
        i();
        a0.a(eVar);
        this.i.remove(eVar);
    }

    @NonNull
    public static d a(@NonNull Context context, @NonNull h hVar, @NonNull String str) {
        d dVar;
        c.b(context);
        String b2 = b(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (l) {
            boolean z = !n.containsKey(b2);
            a0.b(z, "FirebaseApp name " + b2 + " already exists!");
            a0.a(context, "Application context cannot be null.");
            dVar = new d(context, b2, hVar);
            n.put(b2, dVar);
        }
        dVar.m();
        return dVar;
    }

    private static String b(@NonNull String str) {
        return str.trim();
    }

    public void a() {
        if (this.f.compareAndSet(false, true)) {
            synchronized (l) {
                n.remove(this.f7068b);
            }
            n();
        }
    }

    @KeepForSdk
    public <T> T a(Class<T> cls) {
        i();
        return (T) this.f7070d.a(cls);
    }

    public void a(boolean z) {
        i();
        if (this.e.compareAndSet(!z, z)) {
            boolean a2 = com.google.android.gms.common.api.internal.c.b().a();
            if (z && a2) {
                c(true);
            } else if (!z && a2) {
                c(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ com.google.firebase.l.a a(d dVar, Context context) {
        return new com.google.firebase.l.a(context, dVar.e(), (com.google.firebase.i.c) dVar.f7070d.a(com.google.firebase.i.c.class));
    }

    @KeepForSdk
    public void a(b bVar) {
        i();
        if (this.e.get() && com.google.android.gms.common.api.internal.c.b().a()) {
            bVar.a(true);
        }
        this.h.add(bVar);
    }

    @KeepForSdk
    public void a(@NonNull com.google.firebase.e eVar) {
        i();
        a0.a(eVar);
        this.i.add(eVar);
    }

    @KeepForSdk
    public static String a(String str, h hVar) {
        return com.google.android.gms.common.util.c.c(str.getBytes(Charset.defaultCharset())) + "+" + com.google.android.gms.common.util.c.c(hVar.b().getBytes(Charset.defaultCharset()));
    }
}
