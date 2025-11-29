package com.google.android.gms.common.api;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import c.c.a.a.g.e;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.a3;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.api.internal.h3;
import com.google.android.gms.common.api.internal.j;
import com.google.android.gms.common.api.internal.l;
import com.google.android.gms.common.api.internal.n2;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.common.api.internal.w0;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.f;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import javax.annotation.concurrent.GuardedBy;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class i {
    @KeepForSdk

    /* renamed from: a  reason: collision with root package name */
    public static final String f5761a = "<<default account>>";
    @GuardedBy("sAllClients")

    /* renamed from: b  reason: collision with root package name */
    private static final Set<i> f5762b = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: c  reason: collision with root package name */
    public static final int f5763c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f5764d = 2;

    /* loaded from: classes.dex */
    public interface b {

        /* renamed from: a  reason: collision with root package name */
        public static final int f5769a = 1;

        /* renamed from: b  reason: collision with root package name */
        public static final int f5770b = 2;

        void a(@Nullable Bundle bundle);

        void g(int i);
    }

    /* loaded from: classes.dex */
    public interface c {
        void a(@NonNull ConnectionResult connectionResult);
    }

    public static void b(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        synchronized (f5762b) {
            int i = 0;
            String concat = String.valueOf(str).concat("  ");
            for (i iVar : f5762b) {
                i++;
                printWriter.append((CharSequence) str).append("GoogleApiClient#").println(i);
                iVar.a(concat, fileDescriptor, printWriter, strArr);
            }
        }
    }

    @KeepForSdk
    public static Set<i> k() {
        Set<i> set;
        synchronized (f5762b) {
            set = f5762b;
        }
        return set;
    }

    public abstract ConnectionResult a();

    public abstract ConnectionResult a(long j, @NonNull TimeUnit timeUnit);

    @NonNull
    public abstract ConnectionResult a(@NonNull com.google.android.gms.common.api.a<?> aVar);

    @KeepForSdk
    public <A extends a.b, R extends p, T extends d.a<R, A>> T a(@NonNull T t) {
        throw new UnsupportedOperationException();
    }

    public abstract void a(@NonNull FragmentActivity fragmentActivity);

    public abstract void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract boolean a(@NonNull b bVar);

    public abstract boolean a(@NonNull c cVar);

    public abstract k<Status> b();

    public abstract void b(@NonNull b bVar);

    public abstract void b(@NonNull c cVar);

    public abstract void c();

    public abstract void c(@NonNull b bVar);

    public abstract void c(@NonNull c cVar);

    public abstract boolean c(@NonNull com.google.android.gms.common.api.a<?> aVar);

    public abstract void d();

    @KeepForSdk
    public Context e() {
        throw new UnsupportedOperationException();
    }

    @KeepForSdk
    public Looper f() {
        throw new UnsupportedOperationException();
    }

    public abstract boolean g();

    public abstract boolean h();

    @KeepForSdk
    public void i() {
        throw new UnsupportedOperationException();
    }

    public abstract void j();

    @KeepForSdk
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private Account f5765a;

        /* renamed from: b  reason: collision with root package name */
        private final Set<Scope> f5766b;

        /* renamed from: c  reason: collision with root package name */
        private final Set<Scope> f5767c;

        /* renamed from: d  reason: collision with root package name */
        private int f5768d;
        private View e;
        private String f;
        private String g;
        private final Map<com.google.android.gms.common.api.a<?>, f.b> h;
        private boolean i;
        private final Context j;
        private final Map<com.google.android.gms.common.api.a<?>, a.d> k;
        private j l;
        private int m;
        private c n;
        private Looper o;
        private com.google.android.gms.common.d p;
        private a.AbstractC0213a<? extends e, c.c.a.a.g.a> q;
        private final ArrayList<b> r;
        private final ArrayList<c> s;
        private boolean t;

        @KeepForSdk
        public a(@NonNull Context context) {
            this.f5766b = new HashSet();
            this.f5767c = new HashSet();
            this.h = new b.b.a();
            this.i = false;
            this.k = new b.b.a();
            this.m = -1;
            this.p = com.google.android.gms.common.d.a();
            this.q = c.c.a.a.g.b.f2732c;
            this.r = new ArrayList<>();
            this.s = new ArrayList<>();
            this.t = false;
            this.j = context;
            this.o = context.getMainLooper();
            this.f = context.getPackageName();
            this.g = context.getClass().getName();
        }

        public final a a(@NonNull Handler handler) {
            a0.a(handler, (Object) "Handler must not be null");
            this.o = handler.getLooper();
            return this;
        }

        @VisibleForTesting
        @KeepForSdk
        public final f b() {
            c.c.a.a.g.a aVar = c.c.a.a.g.a.w0;
            if (this.k.containsKey(c.c.a.a.g.b.g)) {
                aVar = (c.c.a.a.g.a) this.k.get(c.c.a.a.g.b.g);
            }
            return new f(this.f5765a, this.f5766b, this.h, this.f5768d, this.e, this.f, this.g, aVar, false);
        }

        public final a c() {
            return a("<<default account>>");
        }

        public final a a(@NonNull b bVar) {
            a0.a(bVar, "Listener must not be null");
            this.r.add(bVar);
            return this;
        }

        public final a a(@NonNull c cVar) {
            a0.a(cVar, "Listener must not be null");
            this.s.add(cVar);
            return this;
        }

        public final a a(@NonNull View view) {
            a0.a(view, "View must not be null");
            this.e = view;
            return this;
        }

        public final a a(@NonNull Scope scope) {
            a0.a(scope, "Scope must not be null");
            this.f5766b.add(scope);
            return this;
        }

        @KeepForSdk
        public final a a(String[] strArr) {
            for (String str : strArr) {
                this.f5766b.add(new Scope(str));
            }
            return this;
        }

        public final a a(@NonNull com.google.android.gms.common.api.a<? extends a.d.e> aVar) {
            a0.a(aVar, "Api must not be null");
            this.k.put(aVar, null);
            List<Scope> a2 = aVar.c().a(null);
            this.f5767c.addAll(a2);
            this.f5766b.addAll(a2);
            return this;
        }

        @KeepForSdk
        public a(@NonNull Context context, @NonNull b bVar, @NonNull c cVar) {
            this(context);
            a0.a(bVar, "Must provide a connected listener");
            this.r.add(bVar);
            a0.a(cVar, "Must provide a connection failed listener");
            this.s.add(cVar);
        }

        public final a a(@NonNull com.google.android.gms.common.api.a<? extends a.d.e> aVar, Scope... scopeArr) {
            a0.a(aVar, "Api must not be null");
            this.k.put(aVar, null);
            a((com.google.android.gms.common.api.a<com.google.android.gms.common.api.a<? extends a.d.e>>) aVar, (com.google.android.gms.common.api.a<? extends a.d.e>) null, scopeArr);
            return this;
        }

        public final <O extends a.d.c> a a(@NonNull com.google.android.gms.common.api.a<O> aVar, @NonNull O o) {
            a0.a(aVar, "Api must not be null");
            a0.a(o, "Null options are not permitted for this Api");
            this.k.put(aVar, o);
            List<Scope> a2 = aVar.c().a(o);
            this.f5767c.addAll(a2);
            this.f5766b.addAll(a2);
            return this;
        }

        public final <O extends a.d.c> a a(@NonNull com.google.android.gms.common.api.a<O> aVar, @NonNull O o, Scope... scopeArr) {
            a0.a(aVar, "Api must not be null");
            a0.a(o, "Null options are not permitted for this Api");
            this.k.put(aVar, o);
            a((com.google.android.gms.common.api.a<com.google.android.gms.common.api.a<O>>) aVar, (com.google.android.gms.common.api.a<O>) o, scopeArr);
            return this;
        }

        public final a a(String str) {
            this.f5765a = str == null ? null : new Account(str, com.google.android.gms.common.internal.b.f5967a);
            return this;
        }

        public final a a(int i) {
            this.f5768d = i;
            return this;
        }

        public final a a(@NonNull FragmentActivity fragmentActivity, int i, @Nullable c cVar) {
            j jVar = new j((Activity) fragmentActivity);
            a0.a(i >= 0, "clientId must be non-negative");
            this.m = i;
            this.n = cVar;
            this.l = jVar;
            return this;
        }

        public final a a(@NonNull FragmentActivity fragmentActivity, @Nullable c cVar) {
            return a(fragmentActivity, 0, cVar);
        }

        public final i a() {
            a0.a(!this.k.isEmpty(), "must call addApi() to add at least one API");
            f b2 = b();
            com.google.android.gms.common.api.a<?> aVar = null;
            Map<com.google.android.gms.common.api.a<?>, f.b> g = b2.g();
            b.b.a aVar2 = new b.b.a();
            b.b.a aVar3 = new b.b.a();
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (com.google.android.gms.common.api.a<?> aVar4 : this.k.keySet()) {
                a.d dVar = this.k.get(aVar4);
                boolean z2 = g.get(aVar4) != null;
                aVar2.put(aVar4, Boolean.valueOf(z2));
                h3 h3Var = new h3(aVar4, z2);
                arrayList.add(h3Var);
                a.AbstractC0213a<?, ?> d2 = aVar4.d();
                a.f a2 = d2.a(this.j, this.o, b2, dVar, h3Var, h3Var);
                aVar3.put(aVar4.a(), a2);
                if (d2.a() == 1) {
                    z = dVar != null;
                }
                if (a2.c()) {
                    if (aVar == null) {
                        aVar = aVar4;
                    } else {
                        String b3 = aVar4.b();
                        String b4 = aVar.b();
                        StringBuilder sb = new StringBuilder(String.valueOf(b3).length() + 21 + String.valueOf(b4).length());
                        sb.append(b3);
                        sb.append(" cannot be used with ");
                        sb.append(b4);
                        throw new IllegalStateException(sb.toString());
                    }
                }
            }
            if (aVar != null) {
                if (!z) {
                    a0.b(this.f5765a == null, "Must not set an account in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead", aVar.b());
                    a0.b(this.f5766b.equals(this.f5767c), "Must not set scopes in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead.", aVar.b());
                } else {
                    String b5 = aVar.b();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(b5).length() + 82);
                    sb2.append("With using ");
                    sb2.append(b5);
                    sb2.append(", GamesOptions can only be specified within GoogleSignInOptions.Builder");
                    throw new IllegalStateException(sb2.toString());
                }
            }
            w0 w0Var = new w0(this.j, new ReentrantLock(), this.o, b2, this.p, this.q, aVar2, this.r, this.s, aVar3, this.m, w0.a((Iterable<a.f>) aVar3.values(), true), arrayList, false);
            synchronized (i.f5762b) {
                i.f5762b.add(w0Var);
            }
            if (this.m >= 0) {
                a3.b(this.l).a(this.m, w0Var, this.n);
            }
            return w0Var;
        }

        private final <O extends a.d> void a(com.google.android.gms.common.api.a<O> aVar, O o, Scope... scopeArr) {
            HashSet hashSet = new HashSet(aVar.c().a(o));
            for (Scope scope : scopeArr) {
                hashSet.add(scope);
            }
            this.h.put(aVar, new f.b(hashSet));
        }
    }

    @KeepForSdk
    public <L> l<L> a(@NonNull L l) {
        throw new UnsupportedOperationException();
    }

    @NonNull
    @KeepForSdk
    public <C extends a.f> C a(@NonNull a.c<C> cVar) {
        throw new UnsupportedOperationException();
    }

    @KeepForSdk
    public boolean a(s sVar) {
        throw new UnsupportedOperationException();
    }

    public void a(int i) {
        throw new UnsupportedOperationException();
    }

    public void a(n2 n2Var) {
        throw new UnsupportedOperationException();
    }

    @KeepForSdk
    public <A extends a.b, T extends d.a<? extends p, A>> T b(@NonNull T t) {
        throw new UnsupportedOperationException();
    }

    @KeepForSdk
    public boolean b(@NonNull com.google.android.gms.common.api.a<?> aVar) {
        throw new UnsupportedOperationException();
    }

    public void b(n2 n2Var) {
        throw new UnsupportedOperationException();
    }
}
