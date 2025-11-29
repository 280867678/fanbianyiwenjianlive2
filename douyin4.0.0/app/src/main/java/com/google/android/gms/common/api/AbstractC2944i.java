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
import com.google.android.gms.common.C3115d;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.internal.AbstractC3079s;
import com.google.android.gms.common.api.internal.C2973aw;
import com.google.android.gms.common.api.internal.C3019cn;
import com.google.android.gms.common.api.internal.C3032d;
import com.google.android.gms.common.api.internal.C3035da;
import com.google.android.gms.common.api.internal.C3043dh;
import com.google.android.gms.common.api.internal.C3066j;
import com.google.android.gms.common.api.internal.C3068l;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.C3185b;
import com.google.android.gms.common.internal.C3228f;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.signin.AbstractC4151e;
import com.google.android.gms.signin.C4146a;
import com.google.android.gms.signin.C4148b;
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
public abstract class AbstractC2944i {
    @KeepForSdk

    /* renamed from: a */
    public static final String f20899a = "<<default account>>";

    /* renamed from: b */
    public static final int f20900b = 1;

    /* renamed from: c */
    public static final int f20901c = 2;
    @GuardedBy("sAllClients")

    /* renamed from: d */
    private static final Set<AbstractC2944i> f20902d = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: com.google.android.gms.common.api.i$b */
    /* loaded from: classes.dex */
    public interface AbstractC2946b {

        /* renamed from: a */
        public static final int f20923a = 1;

        /* renamed from: b */
        public static final int f20924b = 2;

        /* renamed from: a */
        void mo22052a(int i);

        /* renamed from: a */
        void mo22051a(@Nullable Bundle bundle);
    }

    /* renamed from: com.google.android.gms.common.api.i$c */
    /* loaded from: classes.dex */
    public interface AbstractC2947c {
        /* renamed from: a */
        void mo22050a(@NonNull ConnectionResult connectionResult);
    }

    /* renamed from: a */
    public abstract ConnectionResult mo22291a(long j, @NonNull TimeUnit timeUnit);

    /* renamed from: a */
    public abstract void mo22290a(@NonNull FragmentActivity fragmentActivity);

    /* renamed from: a */
    public abstract void mo22287a(@NonNull AbstractC2946b bVar);

    /* renamed from: a */
    public abstract void mo22286a(@NonNull AbstractC2947c cVar);

    /* renamed from: b */
    public abstract void mo22274b(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    /* renamed from: b */
    public abstract boolean mo22278b(@NonNull C2917a<?> aVar);

    /* renamed from: b */
    public abstract boolean mo22277b(@NonNull AbstractC2946b bVar);

    /* renamed from: b */
    public abstract boolean mo22276b(@NonNull AbstractC2947c cVar);

    @NonNull
    /* renamed from: c */
    public abstract ConnectionResult mo22272c(@NonNull C2917a<?> aVar);

    /* renamed from: c */
    public abstract void mo22271c(@NonNull AbstractC2946b bVar);

    /* renamed from: c */
    public abstract void mo22270c(@NonNull AbstractC2947c cVar);

    /* renamed from: e */
    public abstract void mo22267e();

    /* renamed from: f */
    public abstract ConnectionResult mo22266f();

    /* renamed from: g */
    public abstract void mo22265g();

    /* renamed from: h */
    public abstract void mo22264h();

    /* renamed from: i */
    public abstract AbstractC3090k<Status> mo22263i();

    /* renamed from: j */
    public abstract boolean mo22262j();

    /* renamed from: k */
    public abstract boolean mo22261k();

    /* renamed from: a */
    public static void m22378a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        synchronized (f20902d) {
            int i = 0;
            String concat = String.valueOf(str).concat("  ");
            for (AbstractC2944i iVar : f20902d) {
                i++;
                printWriter.append((CharSequence) str).append("GoogleApiClient#").println(i);
                iVar.mo22274b(concat, fileDescriptor, printWriter, strArr);
            }
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static Set<AbstractC2944i> m22379a() {
        Set<AbstractC2944i> set;
        synchronized (f20902d) {
            set = f20902d;
        }
        return set;
    }

    @KeepForSdk
    /* renamed from: a */
    public <A extends C2917a.AbstractC2919b, R extends AbstractC3099p, T extends C3032d.AbstractC3033a<R, A>> T mo22233a(@NonNull T t) {
        throw new UnsupportedOperationException();
    }

    @KeepForSdk
    /* renamed from: b */
    public <A extends C2917a.AbstractC2919b, T extends C3032d.AbstractC3033a<? extends AbstractC3099p, A>> T mo22230b(@NonNull T t) {
        throw new UnsupportedOperationException();
    }

    @KeepForSdk
    /* renamed from: a */
    public <L> C3068l<L> mo22280a(@NonNull L l) {
        throw new UnsupportedOperationException();
    }

    @NonNull
    @KeepForSdk
    /* renamed from: a */
    public <C extends C2917a.AbstractC2929f> C mo22289a(@NonNull C2917a.C2920c<C> cVar) {
        throw new UnsupportedOperationException();
    }

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.i$a */
    /* loaded from: classes.dex */
    public static final class C2945a {

        /* renamed from: a */
        private Account f20903a;

        /* renamed from: b */
        private final Set<Scope> f20904b;

        /* renamed from: c */
        private final Set<Scope> f20905c;

        /* renamed from: d */
        private int f20906d;

        /* renamed from: e */
        private View f20907e;

        /* renamed from: f */
        private String f20908f;

        /* renamed from: g */
        private String f20909g;

        /* renamed from: h */
        private final Map<C2917a<?>, C3228f.C3230b> f20910h;

        /* renamed from: i */
        private boolean f20911i;

        /* renamed from: j */
        private final Context f20912j;

        /* renamed from: k */
        private final Map<C2917a<?>, C2917a.AbstractC2921d> f20913k;

        /* renamed from: l */
        private C3066j f20914l;

        /* renamed from: m */
        private int f20915m;

        /* renamed from: n */
        private AbstractC2947c f20916n;

        /* renamed from: o */
        private Looper f20917o;

        /* renamed from: p */
        private C3115d f20918p;

        /* renamed from: q */
        private C2917a.AbstractC2918a<? extends AbstractC4151e, C4146a> f20919q;

        /* renamed from: r */
        private final ArrayList<AbstractC2946b> f20920r;

        /* renamed from: s */
        private final ArrayList<AbstractC2947c> f20921s;

        /* renamed from: t */
        private boolean f20922t;

        @KeepForSdk
        public C2945a(@NonNull Context context) {
            this.f20904b = new HashSet();
            this.f20905c = new HashSet();
            this.f20910h = new ArrayMap();
            this.f20911i = false;
            this.f20913k = new ArrayMap();
            this.f20915m = -1;
            this.f20918p = C3115d.m21884a();
            this.f20919q = C4148b.f23598a;
            this.f20920r = new ArrayList<>();
            this.f20921s = new ArrayList<>();
            this.f20922t = false;
            this.f20912j = context;
            this.f20917o = context.getMainLooper();
            this.f20908f = context.getPackageName();
            this.f20909g = context.getClass().getName();
        }

        @KeepForSdk
        public C2945a(@NonNull Context context, @NonNull AbstractC2946b bVar, @NonNull AbstractC2947c cVar) {
            this(context);
            C3156aa.m21634a(bVar, "Must provide a connected listener");
            this.f20920r.add(bVar);
            C3156aa.m21634a(cVar, "Must provide a connection failed listener");
            this.f20921s.add(cVar);
        }

        /* renamed from: a */
        public final C2945a m22374a(@NonNull Handler handler) {
            C3156aa.m21634a(handler, (Object) "Handler must not be null");
            this.f20917o = handler.getLooper();
            return this;
        }

        /* renamed from: a */
        public final C2945a m22364a(@NonNull AbstractC2946b bVar) {
            C3156aa.m21634a(bVar, "Listener must not be null");
            this.f20920r.add(bVar);
            return this;
        }

        /* renamed from: a */
        public final C2945a m22363a(@NonNull AbstractC2947c cVar) {
            C3156aa.m21634a(cVar, "Listener must not be null");
            this.f20921s.add(cVar);
            return this;
        }

        /* renamed from: a */
        public final C2945a m22373a(@NonNull View view) {
            C3156aa.m21634a(view, "View must not be null");
            this.f20907e = view;
            return this;
        }

        /* renamed from: a */
        public final C2945a m22370a(@NonNull Scope scope) {
            C3156aa.m21634a(scope, "Scope must not be null");
            this.f20904b.add(scope);
            return this;
        }

        @KeepForSdk
        /* renamed from: a */
        public final C2945a m22361a(String[] strArr) {
            for (String str : strArr) {
                this.f20904b.add(new Scope(str));
            }
            return this;
        }

        /* renamed from: a */
        public final C2945a m22369a(@NonNull C2917a<? extends C2917a.AbstractC2921d.AbstractC2926e> aVar) {
            C3156aa.m21634a(aVar, "Api must not be null");
            this.f20913k.put(aVar, null);
            List<Scope> a = aVar.m22444a().m22437a(null);
            this.f20905c.addAll(a);
            this.f20904b.addAll(a);
            return this;
        }

        /* renamed from: a */
        public final C2945a m22365a(@NonNull C2917a<? extends C2917a.AbstractC2921d.AbstractC2926e> aVar, Scope... scopeArr) {
            C3156aa.m21634a(aVar, "Api must not be null");
            this.f20913k.put(aVar, null);
            m22366a((C2917a<C2917a<? extends C2917a.AbstractC2921d.AbstractC2926e>>) aVar, (C2917a<? extends C2917a.AbstractC2921d.AbstractC2926e>) null, scopeArr);
            return this;
        }

        /* renamed from: a */
        public final <O extends C2917a.AbstractC2921d.AbstractC2924c> C2945a m22368a(@NonNull C2917a<O> aVar, @NonNull O o) {
            C3156aa.m21634a(aVar, "Api must not be null");
            C3156aa.m21634a(o, "Null options are not permitted for this Api");
            this.f20913k.put(aVar, o);
            List<Scope> a = aVar.m22444a().m22437a(o);
            this.f20905c.addAll(a);
            this.f20904b.addAll(a);
            return this;
        }

        /* renamed from: a */
        public final <O extends C2917a.AbstractC2921d.AbstractC2924c> C2945a m22367a(@NonNull C2917a<O> aVar, @NonNull O o, Scope... scopeArr) {
            C3156aa.m21634a(aVar, "Api must not be null");
            C3156aa.m21634a(o, "Null options are not permitted for this Api");
            this.f20913k.put(aVar, o);
            m22366a((C2917a<C2917a<O>>) aVar, (C2917a<O>) o, scopeArr);
            return this;
        }

        /* renamed from: a */
        public final C2945a m22362a(String str) {
            this.f20903a = str == null ? null : new Account(str, C3185b.f21487a);
            return this;
        }

        /* renamed from: a */
        public final C2945a m22376a() {
            return m22362a("<<default account>>");
        }

        /* renamed from: a */
        public final C2945a m22375a(int i) {
            this.f20906d = i;
            return this;
        }

        /* renamed from: a */
        public final C2945a m22372a(@NonNull FragmentActivity fragmentActivity, int i, @Nullable AbstractC2947c cVar) {
            C3066j jVar = new C3066j((Activity) fragmentActivity);
            C3156aa.m21626b(i >= 0, "clientId must be non-negative");
            this.f20915m = i;
            this.f20916n = cVar;
            this.f20914l = jVar;
            return this;
        }

        /* renamed from: a */
        public final C2945a m22371a(@NonNull FragmentActivity fragmentActivity, @Nullable AbstractC2947c cVar) {
            return m22372a(fragmentActivity, 0, cVar);
        }

        @VisibleForTesting
        @KeepForSdk
        /* renamed from: b */
        public final C3228f m22360b() {
            return new C3228f(this.f20903a, this.f20904b, this.f20910h, this.f20906d, this.f20907e, this.f20908f, this.f20909g, this.f20913k.containsKey(C4148b.f23599b) ? (C4146a) this.f20913k.get(C4148b.f23599b) : C4146a.f23589a, false);
        }

        /* renamed from: c */
        public final AbstractC2944i m22359c() {
            C3156aa.m21626b(!this.f20913k.isEmpty(), "must call addApi() to add at least one API");
            C3228f b = m22360b();
            C2917a<?> aVar = null;
            Map<C2917a<?>, C3228f.C3230b> g = b.m21509g();
            ArrayMap aVar2 = new ArrayMap();
            ArrayMap aVar3 = new ArrayMap();
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (C2917a<?> aVar4 : this.f20913k.keySet()) {
                C2917a.AbstractC2921d dVar = this.f20913k.get(aVar4);
                boolean z2 = g.get(aVar4) != null;
                aVar2.put(aVar4, Boolean.valueOf(z2));
                C3043dh dhVar = new C3043dh(aVar4, z2);
                arrayList.add(dhVar);
                C2917a.AbstractC2918a<?, ?> b2 = aVar4.m22443b();
                C2917a.AbstractC2929f a = b2.mo18230a(this.f20912j, this.f20917o, b, dVar, dhVar, dhVar);
                aVar3.put(aVar4.m22442c(), a);
                if (b2.m22438a() == 1) {
                    z = dVar != null;
                }
                if (a.m22428g()) {
                    if (aVar == null) {
                        aVar = aVar4;
                    } else {
                        String d = aVar4.m22441d();
                        String d2 = aVar.m22441d();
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
                    C3156aa.m21629a(this.f20903a == null, "Must not set an account in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead", aVar.m22441d());
                    C3156aa.m21629a(this.f20904b.equals(this.f20905c), "Must not set scopes in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead.", aVar.m22441d());
                } else {
                    String d3 = aVar.m22441d();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(d3).length() + 82);
                    sb2.append("With using ");
                    sb2.append(d3);
                    sb2.append(", GamesOptions can only be specified within GoogleSignInOptions.Builder");
                    throw new IllegalStateException(sb2.toString());
                }
            }
            C2973aw awVar = new C2973aw(this.f20912j, new ReentrantLock(), this.f20917o, b, this.f20918p, this.f20919q, aVar2, this.f20920r, this.f20921s, aVar3, this.f20915m, C2973aw.m22281a((Iterable<C2917a.AbstractC2929f>) aVar3.values(), true), arrayList, false);
            synchronized (AbstractC2944i.f20902d) {
                AbstractC2944i.f20902d.add(awVar);
            }
            if (this.f20915m >= 0) {
                C3035da.m22171b(this.f20914l).m22174a(this.f20915m, awVar, this.f20916n);
            }
            return awVar;
        }

        /* renamed from: a */
        private final <O extends C2917a.AbstractC2921d> void m22366a(C2917a<O> aVar, O o, Scope... scopeArr) {
            HashSet hashSet = new HashSet(aVar.m22444a().m22437a(o));
            for (Scope scope : scopeArr) {
                hashSet.add(scope);
            }
            this.f20910h.put(aVar, new C3228f.C3230b(hashSet));
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public boolean mo22288a(@NonNull C2917a<?> aVar) {
        throw new UnsupportedOperationException();
    }

    @KeepForSdk
    /* renamed from: b */
    public Context mo22232b() {
        throw new UnsupportedOperationException();
    }

    @KeepForSdk
    /* renamed from: c */
    public Looper mo22229c() {
        throw new UnsupportedOperationException();
    }

    @KeepForSdk
    /* renamed from: a */
    public boolean mo22282a(AbstractC3079s sVar) {
        throw new UnsupportedOperationException();
    }

    @KeepForSdk
    /* renamed from: d */
    public void mo22268d() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: a */
    public void mo22292a(int i) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: a */
    public void mo22234a(C3019cn cnVar) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: b */
    public void mo22231b(C3019cn cnVar) {
        throw new UnsupportedOperationException();
    }
}
