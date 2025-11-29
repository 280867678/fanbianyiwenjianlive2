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
import androidx.p013b.ArrayMap;
import com.google.android.gms.common.C2752d;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.internal.AbstractC2716s;
import com.google.android.gms.common.api.internal.C2610aw;
import com.google.android.gms.common.api.internal.C2656cn;
import com.google.android.gms.common.api.internal.C2669d;
import com.google.android.gms.common.api.internal.C2672da;
import com.google.android.gms.common.api.internal.C2680dh;
import com.google.android.gms.common.api.internal.C2703j;
import com.google.android.gms.common.api.internal.C2705l;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.C2822b;
import com.google.android.gms.common.internal.C2865f;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.signin.AbstractC3788e;
import com.google.android.gms.signin.C3783a;
import com.google.android.gms.signin.C3785b;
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
/* renamed from: com.google.android.gms.common.api.i */
/* loaded from: classes.dex */
public abstract class AbstractC2581i {
    @KeepForSdk

    /* renamed from: a */
    public static final String f18873a = "<<default account>>";

    /* renamed from: b */
    public static final int f18874b = 1;

    /* renamed from: c */
    public static final int f18875c = 2;
    @GuardedBy("sAllClients")

    /* renamed from: d */
    private static final Set<AbstractC2581i> f18876d = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: com.google.android.gms.common.api.i$b */
    /* loaded from: classes.dex */
    public interface AbstractC2583b {

        /* renamed from: a */
        public static final int f18897a = 1;

        /* renamed from: b */
        public static final int f18898b = 2;

        /* renamed from: a */
        void mo19467a(int i);

        /* renamed from: a */
        void mo19466a(@Nullable Bundle bundle);
    }

    /* renamed from: com.google.android.gms.common.api.i$c */
    /* loaded from: classes.dex */
    public interface AbstractC2584c {
        /* renamed from: a */
        void mo19465a(@NonNull ConnectionResult connectionResult);
    }

    /* renamed from: a */
    public abstract ConnectionResult mo19706a(long j, @NonNull TimeUnit timeUnit);

    /* renamed from: a */
    public abstract void mo19705a(@NonNull FragmentActivity fragmentActivity);

    /* renamed from: a */
    public abstract void mo19702a(@NonNull AbstractC2583b bVar);

    /* renamed from: a */
    public abstract void mo19701a(@NonNull AbstractC2584c cVar);

    /* renamed from: b */
    public abstract void mo19689b(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    /* renamed from: b */
    public abstract boolean mo19693b(@NonNull C2554a<?> aVar);

    /* renamed from: b */
    public abstract boolean mo19692b(@NonNull AbstractC2583b bVar);

    /* renamed from: b */
    public abstract boolean mo19691b(@NonNull AbstractC2584c cVar);

    @NonNull
    /* renamed from: c */
    public abstract ConnectionResult mo19687c(@NonNull C2554a<?> aVar);

    /* renamed from: c */
    public abstract void mo19686c(@NonNull AbstractC2583b bVar);

    /* renamed from: c */
    public abstract void mo19685c(@NonNull AbstractC2584c cVar);

    /* renamed from: e */
    public abstract void mo19682e();

    /* renamed from: f */
    public abstract ConnectionResult mo19681f();

    /* renamed from: g */
    public abstract void mo19680g();

    /* renamed from: h */
    public abstract void mo19679h();

    /* renamed from: i */
    public abstract AbstractC2727k<Status> mo19678i();

    /* renamed from: j */
    public abstract boolean mo19677j();

    /* renamed from: k */
    public abstract boolean mo19676k();

    /* renamed from: a */
    public static void m19793a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        synchronized (f18876d) {
            int i = 0;
            String concat = String.valueOf(str).concat("  ");
            for (AbstractC2581i iVar : f18876d) {
                i++;
                printWriter.append((CharSequence) str).append("GoogleApiClient#").println(i);
                iVar.mo19689b(concat, fileDescriptor, printWriter, strArr);
            }
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static Set<AbstractC2581i> m19794a() {
        Set<AbstractC2581i> set;
        synchronized (f18876d) {
            set = f18876d;
        }
        return set;
    }

    @KeepForSdk
    /* renamed from: a */
    public <A extends C2554a.AbstractC2556b, R extends AbstractC2736p, T extends C2669d.AbstractC2670a<R, A>> T mo19648a(@NonNull T t) {
        throw new UnsupportedOperationException();
    }

    @KeepForSdk
    /* renamed from: b */
    public <A extends C2554a.AbstractC2556b, T extends C2669d.AbstractC2670a<? extends AbstractC2736p, A>> T mo19645b(@NonNull T t) {
        throw new UnsupportedOperationException();
    }

    @KeepForSdk
    /* renamed from: a */
    public <L> C2705l<L> mo19695a(@NonNull L l) {
        throw new UnsupportedOperationException();
    }

    @NonNull
    @KeepForSdk
    /* renamed from: a */
    public <C extends C2554a.AbstractC2566f> C mo19704a(@NonNull C2554a.C2557c<C> cVar) {
        throw new UnsupportedOperationException();
    }

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.i$a */
    /* loaded from: classes.dex */
    public static final class C2582a {

        /* renamed from: a */
        private Account f18877a;

        /* renamed from: b */
        private final Set<Scope> f18878b;

        /* renamed from: c */
        private final Set<Scope> f18879c;

        /* renamed from: d */
        private int f18880d;

        /* renamed from: e */
        private View f18881e;

        /* renamed from: f */
        private String f18882f;

        /* renamed from: g */
        private String f18883g;

        /* renamed from: h */
        private final Map<C2554a<?>, C2865f.C2867b> f18884h;

        /* renamed from: i */
        private boolean f18885i;

        /* renamed from: j */
        private final Context f18886j;

        /* renamed from: k */
        private final Map<C2554a<?>, C2554a.AbstractC2558d> f18887k;

        /* renamed from: l */
        private C2703j f18888l;

        /* renamed from: m */
        private int f18889m;

        /* renamed from: n */
        private AbstractC2584c f18890n;

        /* renamed from: o */
        private Looper f18891o;

        /* renamed from: p */
        private C2752d f18892p;

        /* renamed from: q */
        private C2554a.AbstractC2555a<? extends AbstractC3788e, C3783a> f18893q;

        /* renamed from: r */
        private final ArrayList<AbstractC2583b> f18894r;

        /* renamed from: s */
        private final ArrayList<AbstractC2584c> f18895s;

        /* renamed from: t */
        private boolean f18896t;

        @KeepForSdk
        public C2582a(@NonNull Context context) {
            this.f18878b = new HashSet();
            this.f18879c = new HashSet();
            this.f18884h = new ArrayMap();
            this.f18885i = false;
            this.f18887k = new ArrayMap();
            this.f18889m = -1;
            this.f18892p = C2752d.m19299a();
            this.f18893q = C3785b.f21572a;
            this.f18894r = new ArrayList<>();
            this.f18895s = new ArrayList<>();
            this.f18896t = false;
            this.f18886j = context;
            this.f18891o = context.getMainLooper();
            this.f18882f = context.getPackageName();
            this.f18883g = context.getClass().getName();
        }

        @KeepForSdk
        public C2582a(@NonNull Context context, @NonNull AbstractC2583b bVar, @NonNull AbstractC2584c cVar) {
            this(context);
            C2793aa.m19049a(bVar, "Must provide a connected listener");
            this.f18894r.add(bVar);
            C2793aa.m19049a(cVar, "Must provide a connection failed listener");
            this.f18895s.add(cVar);
        }

        /* renamed from: a */
        public final C2582a m19789a(@NonNull Handler handler) {
            C2793aa.m19049a(handler, (Object) "Handler must not be null");
            this.f18891o = handler.getLooper();
            return this;
        }

        /* renamed from: a */
        public final C2582a m19779a(@NonNull AbstractC2583b bVar) {
            C2793aa.m19049a(bVar, "Listener must not be null");
            this.f18894r.add(bVar);
            return this;
        }

        /* renamed from: a */
        public final C2582a m19778a(@NonNull AbstractC2584c cVar) {
            C2793aa.m19049a(cVar, "Listener must not be null");
            this.f18895s.add(cVar);
            return this;
        }

        /* renamed from: a */
        public final C2582a m19788a(@NonNull View view) {
            C2793aa.m19049a(view, "View must not be null");
            this.f18881e = view;
            return this;
        }

        /* renamed from: a */
        public final C2582a m19785a(@NonNull Scope scope) {
            C2793aa.m19049a(scope, "Scope must not be null");
            this.f18878b.add(scope);
            return this;
        }

        @KeepForSdk
        /* renamed from: a */
        public final C2582a m19776a(String[] strArr) {
            for (String str : strArr) {
                this.f18878b.add(new Scope(str));
            }
            return this;
        }

        /* renamed from: a */
        public final C2582a m19784a(@NonNull C2554a<? extends C2554a.AbstractC2558d.AbstractC2563e> aVar) {
            C2793aa.m19049a(aVar, "Api must not be null");
            this.f18887k.put(aVar, null);
            List<Scope> a = aVar.m19859a().m19852a(null);
            this.f18879c.addAll(a);
            this.f18878b.addAll(a);
            return this;
        }

        /* renamed from: a */
        public final C2582a m19780a(@NonNull C2554a<? extends C2554a.AbstractC2558d.AbstractC2563e> aVar, Scope... scopeArr) {
            C2793aa.m19049a(aVar, "Api must not be null");
            this.f18887k.put(aVar, null);
            m19781a((C2554a<C2554a<? extends C2554a.AbstractC2558d.AbstractC2563e>>) aVar, (C2554a<? extends C2554a.AbstractC2558d.AbstractC2563e>) null, scopeArr);
            return this;
        }

        /* renamed from: a */
        public final <O extends C2554a.AbstractC2558d.AbstractC2561c> C2582a m19783a(@NonNull C2554a<O> aVar, @NonNull O o) {
            C2793aa.m19049a(aVar, "Api must not be null");
            C2793aa.m19049a(o, "Null options are not permitted for this Api");
            this.f18887k.put(aVar, o);
            List<Scope> a = aVar.m19859a().m19852a(o);
            this.f18879c.addAll(a);
            this.f18878b.addAll(a);
            return this;
        }

        /* renamed from: a */
        public final <O extends C2554a.AbstractC2558d.AbstractC2561c> C2582a m19782a(@NonNull C2554a<O> aVar, @NonNull O o, Scope... scopeArr) {
            C2793aa.m19049a(aVar, "Api must not be null");
            C2793aa.m19049a(o, "Null options are not permitted for this Api");
            this.f18887k.put(aVar, o);
            m19781a((C2554a<C2554a<O>>) aVar, (C2554a<O>) o, scopeArr);
            return this;
        }

        /* renamed from: a */
        public final C2582a m19777a(String str) {
            this.f18877a = str == null ? null : new Account(str, C2822b.f19461a);
            return this;
        }

        /* renamed from: a */
        public final C2582a m19791a() {
            return m19777a("<<default account>>");
        }

        /* renamed from: a */
        public final C2582a m19790a(int i) {
            this.f18880d = i;
            return this;
        }

        /* renamed from: a */
        public final C2582a m19787a(@NonNull FragmentActivity fragmentActivity, int i, @Nullable AbstractC2584c cVar) {
            C2703j jVar = new C2703j((Activity) fragmentActivity);
            C2793aa.m19041b(i >= 0, "clientId must be non-negative");
            this.f18889m = i;
            this.f18890n = cVar;
            this.f18888l = jVar;
            return this;
        }

        /* renamed from: a */
        public final C2582a m19786a(@NonNull FragmentActivity fragmentActivity, @Nullable AbstractC2584c cVar) {
            return m19787a(fragmentActivity, 0, cVar);
        }

        @VisibleForTesting
        @KeepForSdk
        /* renamed from: b */
        public final C2865f m19775b() {
            return new C2865f(this.f18877a, this.f18878b, this.f18884h, this.f18880d, this.f18881e, this.f18882f, this.f18883g, this.f18887k.containsKey(C3785b.f21573b) ? (C3783a) this.f18887k.get(C3785b.f21573b) : C3783a.f21563a, false);
        }

        /* renamed from: c */
        public final AbstractC2581i m19774c() {
            C2793aa.m19041b(!this.f18887k.isEmpty(), "must call addApi() to add at least one API");
            C2865f b = m19775b();
            C2554a<?> aVar = null;
            Map<C2554a<?>, C2865f.C2867b> g = b.m18924g();
            ArrayMap aVar2 = new ArrayMap();
            ArrayMap aVar3 = new ArrayMap();
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (C2554a<?> aVar4 : this.f18887k.keySet()) {
                C2554a.AbstractC2558d dVar = this.f18887k.get(aVar4);
                boolean z2 = g.get(aVar4) != null;
                aVar2.put(aVar4, Boolean.valueOf(z2));
                C2680dh dhVar = new C2680dh(aVar4, z2);
                arrayList.add(dhVar);
                C2554a.AbstractC2555a<?, ?> b2 = aVar4.m19858b();
                C2554a.AbstractC2566f a = b2.mo15645a(this.f18886j, this.f18891o, b, dVar, dhVar, dhVar);
                aVar3.put(aVar4.m19857c(), a);
                if (b2.m19853a() == 1) {
                    z = dVar != null;
                }
                if (a.m19843g()) {
                    if (aVar == null) {
                        aVar = aVar4;
                    } else {
                        String d = aVar4.m19856d();
                        String d2 = aVar.m19856d();
                        StringBuilder sb = new StringBuilder(String.valueOf(d).length() + 21 + String.valueOf(d2).length());
                        sb.append(d);
                        sb.append(" cannot be used with ");
                        sb.append(d2);
                        throw new IllegalStateException(sb.toString());
                    }
                }
            }
            if (aVar != null) {
                if (!z) {
                    C2793aa.m19044a(this.f18877a == null, "Must not set an account in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead", aVar.m19856d());
                    C2793aa.m19044a(this.f18878b.equals(this.f18879c), "Must not set scopes in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead.", aVar.m19856d());
                } else {
                    String d3 = aVar.m19856d();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(d3).length() + 82);
                    sb2.append("With using ");
                    sb2.append(d3);
                    sb2.append(", GamesOptions can only be specified within GoogleSignInOptions.Builder");
                    throw new IllegalStateException(sb2.toString());
                }
            }
            C2610aw awVar = new C2610aw(this.f18886j, new ReentrantLock(), this.f18891o, b, this.f18892p, this.f18893q, aVar2, this.f18894r, this.f18895s, aVar3, this.f18889m, C2610aw.m19696a((Iterable<C2554a.AbstractC2566f>) aVar3.values(), true), arrayList, false);
            synchronized (AbstractC2581i.f18876d) {
                AbstractC2581i.f18876d.add(awVar);
            }
            if (this.f18889m >= 0) {
                C2672da.m19586b(this.f18888l).m19589a(this.f18889m, awVar, this.f18890n);
            }
            return awVar;
        }

        /* renamed from: a */
        private final <O extends C2554a.AbstractC2558d> void m19781a(C2554a<O> aVar, O o, Scope... scopeArr) {
            HashSet hashSet = new HashSet(aVar.m19859a().m19852a(o));
            for (Scope scope : scopeArr) {
                hashSet.add(scope);
            }
            this.f18884h.put(aVar, new C2865f.C2867b(hashSet));
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public boolean mo19703a(@NonNull C2554a<?> aVar) {
        throw new UnsupportedOperationException();
    }

    @KeepForSdk
    /* renamed from: b */
    public Context mo19647b() {
        throw new UnsupportedOperationException();
    }

    @KeepForSdk
    /* renamed from: c */
    public Looper mo19644c() {
        throw new UnsupportedOperationException();
    }

    @KeepForSdk
    /* renamed from: a */
    public boolean mo19697a(AbstractC2716s sVar) {
        throw new UnsupportedOperationException();
    }

    @KeepForSdk
    /* renamed from: d */
    public void mo19683d() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: a */
    public void mo19707a(int i) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: a */
    public void mo19649a(C2656cn cnVar) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: b */
    public void mo19646b(C2656cn cnVar) {
        throw new UnsupportedOperationException();
    }
}
