package com.google.android.gms.common.api;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.C2554a.AbstractC2558d;
import com.google.android.gms.common.api.internal.AbstractC2712p;
import com.google.android.gms.common.api.internal.AbstractC2718u;
import com.google.android.gms.common.api.internal.AbstractC2720w;
import com.google.android.gms.common.api.internal.AbstractC2723y;
import com.google.android.gms.common.api.internal.BinderC2648cf;
import com.google.android.gms.common.api.internal.C2592ae;
import com.google.android.gms.common.api.internal.C2614b;
import com.google.android.gms.common.api.internal.C2631bq;
import com.google.android.gms.common.api.internal.C2668cz;
import com.google.android.gms.common.api.internal.C2669d;
import com.google.android.gms.common.api.internal.C2695g;
import com.google.android.gms.common.api.internal.C2705l;
import com.google.android.gms.common.api.internal.C2709m;
import com.google.android.gms.common.api.internal.C2713q;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.C2865f;
import com.google.android.gms.tasks.AbstractC3826k;
import com.google.android.gms.tasks.C3827l;
import java.util.Collections;
import java.util.Set;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.h */
/* loaded from: classes.dex */
public class C2578h<O extends C2554a.AbstractC2558d> {

    /* renamed from: a */
    protected final C2695g f18859a;

    /* renamed from: b */
    private final Context f18860b;

    /* renamed from: c */
    private final C2554a<O> f18861c;

    /* renamed from: d */
    private final O f18862d;

    /* renamed from: e */
    private final C2668cz<O> f18863e;

    /* renamed from: f */
    private final Looper f18864f;

    /* renamed from: g */
    private final int f18865g;

    /* renamed from: h */
    private final AbstractC2581i f18866h;

    /* renamed from: i */
    private final AbstractC2718u f18867i;

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.h$a */
    /* loaded from: classes.dex */
    public static class C2579a {
        @KeepForSdk

        /* renamed from: a */
        public static final C2579a f18868a = new C2580a().m19797a();

        /* renamed from: b */
        public final AbstractC2718u f18869b;

        /* renamed from: c */
        public final Looper f18870c;

        @KeepForSdk
        /* renamed from: com.google.android.gms.common.api.h$a$a */
        /* loaded from: classes.dex */
        public static class C2580a {

            /* renamed from: a */
            private AbstractC2718u f18871a;

            /* renamed from: b */
            private Looper f18872b;

            @KeepForSdk
            /* renamed from: a */
            public C2580a m19795a(AbstractC2718u uVar) {
                C2793aa.m19049a(uVar, "StatusExceptionMapper must not be null.");
                this.f18871a = uVar;
                return this;
            }

            @KeepForSdk
            /* renamed from: a */
            public C2580a m19796a(Looper looper) {
                C2793aa.m19049a(looper, "Looper must not be null.");
                this.f18872b = looper;
                return this;
            }

            @KeepForSdk
            /* renamed from: a */
            public C2579a m19797a() {
                if (this.f18871a == null) {
                    this.f18871a = new C2614b();
                }
                if (this.f18872b == null) {
                    this.f18872b = Looper.getMainLooper();
                }
                return new C2579a(this.f18871a, this.f18872b);
            }
        }

        @KeepForSdk
        private C2579a(AbstractC2718u uVar, Account account, Looper looper) {
            this.f18869b = uVar;
            this.f18870c = looper;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public C2578h(@NonNull Context context, C2554a<O> aVar, Looper looper) {
        C2793aa.m19049a(context, "Null context is not permitted.");
        C2793aa.m19049a(aVar, "Api must not be null.");
        C2793aa.m19049a(looper, "Looper must not be null.");
        this.f18860b = context.getApplicationContext();
        this.f18861c = aVar;
        this.f18862d = null;
        this.f18864f = looper;
        this.f18863e = C2668cz.m19599a(aVar);
        this.f18866h = new C2631bq(this);
        this.f18859a = C2695g.m19498a(this.f18860b);
        this.f18865g = this.f18859a.m19482c();
        this.f18867i = new C2614b();
    }

    @KeepForSdk
    @Deprecated
    public C2578h(@NonNull Context context, C2554a<O> aVar, @Nullable O o, Looper looper, AbstractC2718u uVar) {
        this(context, aVar, o, new C2579a.C2580a().m19796a(looper).m19795a(uVar).m19797a());
    }

    @KeepForSdk
    @MainThread
    public C2578h(@NonNull Activity activity, C2554a<O> aVar, @Nullable O o, C2579a aVar2) {
        C2793aa.m19049a(activity, "Null activity is not permitted.");
        C2793aa.m19049a(aVar, "Api must not be null.");
        C2793aa.m19049a(aVar2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        this.f18860b = activity.getApplicationContext();
        this.f18861c = aVar;
        this.f18862d = o;
        this.f18864f = aVar2.f18870c;
        this.f18863e = C2668cz.m19598a(this.f18861c, this.f18862d);
        this.f18866h = new C2631bq(this);
        this.f18859a = C2695g.m19498a(this.f18860b);
        this.f18865g = this.f18859a.m19482c();
        this.f18867i = aVar2.f18869b;
        if (!(activity instanceof GoogleApiActivity)) {
            C2592ae.m19747a(activity, this.f18859a, (C2668cz<?>) this.f18863e);
        }
        this.f18859a.m19496a((C2578h<?>) this);
    }

    @KeepForSdk
    public C2578h(@NonNull Context context, C2554a<O> aVar, @Nullable O o, C2579a aVar2) {
        C2793aa.m19049a(context, "Null context is not permitted.");
        C2793aa.m19049a(aVar, "Api must not be null.");
        C2793aa.m19049a(aVar2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        this.f18860b = context.getApplicationContext();
        this.f18861c = aVar;
        this.f18862d = o;
        this.f18864f = aVar2.f18870c;
        this.f18863e = C2668cz.m19598a(this.f18861c, this.f18862d);
        this.f18866h = new C2631bq(this);
        this.f18859a = C2695g.m19498a(this.f18860b);
        this.f18865g = this.f18859a.m19482c();
        this.f18867i = aVar2.f18869b;
        this.f18859a.m19496a((C2578h<?>) this);
    }

    @KeepForSdk
    @Deprecated
    public C2578h(@NonNull Activity activity, C2554a<O> aVar, @Nullable O o, AbstractC2718u uVar) {
        this(activity, (C2554a) aVar, (C2554a.AbstractC2558d) o, new C2579a.C2580a().m19795a(uVar).m19796a(activity.getMainLooper()).m19797a());
    }

    @KeepForSdk
    @Deprecated
    public C2578h(@NonNull Context context, C2554a<O> aVar, @Nullable O o, AbstractC2718u uVar) {
        this(context, aVar, o, new C2579a.C2580a().m19795a(uVar).m19797a());
    }

    /* renamed from: a */
    private final <A extends C2554a.AbstractC2556b, T extends C2669d.AbstractC2670a<? extends AbstractC2736p, A>> T m19817a(int i, @NonNull T t) {
        t.m19763i();
        this.f18859a.m19495a(this, i, (C2669d.AbstractC2670a<? extends AbstractC2736p, C2554a.AbstractC2556b>) t);
        return t;
    }

    /* renamed from: a */
    private final <TResult, A extends C2554a.AbstractC2556b> AbstractC3826k<TResult> m19816a(int i, @NonNull AbstractC2720w<A, TResult> wVar) {
        C3827l lVar = new C3827l();
        this.f18859a.m19494a(this, i, wVar, lVar, this.f18867i);
        return lVar.m15567a();
    }

    @KeepForSdk
    /* renamed from: a */
    public <A extends C2554a.AbstractC2556b, T extends C2669d.AbstractC2670a<? extends AbstractC2736p, A>> T m19815a(@NonNull T t) {
        return (T) m19817a(0, (int) t);
    }

    @KeepForSdk
    /* renamed from: a */
    public <TResult, A extends C2554a.AbstractC2556b> AbstractC3826k<TResult> m19811a(AbstractC2720w<A, TResult> wVar) {
        return m19816a(0, wVar);
    }

    @KeepForSdk
    /* renamed from: b */
    public <A extends C2554a.AbstractC2556b, T extends C2669d.AbstractC2670a<? extends AbstractC2736p, A>> T m19808b(@NonNull T t) {
        return (T) m19817a(1, (int) t);
    }

    @KeepForSdk
    /* renamed from: b */
    public <TResult, A extends C2554a.AbstractC2556b> AbstractC3826k<TResult> m19807b(AbstractC2720w<A, TResult> wVar) {
        return m19816a(1, wVar);
    }

    @KeepForSdk
    /* renamed from: c */
    public <A extends C2554a.AbstractC2556b, T extends C2669d.AbstractC2670a<? extends AbstractC2736p, A>> T m19805c(@NonNull T t) {
        return (T) m19817a(2, (int) t);
    }

    @KeepForSdk
    /* renamed from: c */
    public <TResult, A extends C2554a.AbstractC2556b> AbstractC3826k<TResult> m19804c(AbstractC2720w<A, TResult> wVar) {
        return m19816a(2, wVar);
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: a */
    public <A extends C2554a.AbstractC2556b, T extends AbstractC2712p<A, ?>, U extends AbstractC2723y<A, ?>> AbstractC3826k<Void> m19813a(@NonNull T t, U u) {
        C2793aa.m19050a(t);
        C2793aa.m19050a(u);
        C2793aa.m19049a(t.m19393a(), "Listener has already been released.");
        C2793aa.m19049a(u.m19360a(), "Listener has already been released.");
        C2793aa.m19041b(t.m19393a().equals(u.m19360a()), "Listener registration and unregistration methods must be constructed with the same ListenerHolder.");
        return this.f18859a.m19492a(this, (AbstractC2712p<C2554a.AbstractC2556b, ?>) t, (AbstractC2723y<C2554a.AbstractC2556b, ?>) u);
    }

    @KeepForSdk
    /* renamed from: a */
    public <A extends C2554a.AbstractC2556b> AbstractC3826k<Void> m19812a(@NonNull C2713q<A, ?> qVar) {
        C2793aa.m19050a(qVar);
        C2793aa.m19049a(qVar.f19234a.m19393a(), "Listener has already been released.");
        C2793aa.m19049a(qVar.f19235b.m19360a(), "Listener has already been released.");
        return this.f18859a.m19492a(this, qVar.f19234a, qVar.f19235b);
    }

    @KeepForSdk
    /* renamed from: a */
    public AbstractC3826k<Boolean> m19814a(@NonNull C2705l.C2706a<?> aVar) {
        C2793aa.m19049a(aVar, "Listener key cannot be null.");
        return this.f18859a.m19493a(this, aVar);
    }

    @KeepForSdk
    /* renamed from: a */
    public <L> C2705l<L> m19810a(@NonNull L l, String str) {
        return C2709m.m19394b(l, this.f18864f, str);
    }

    @KeepForSdk
    /* renamed from: a */
    protected AbstractC3826k<Boolean> m19818a() {
        return this.f18859a.m19485b((C2578h<?>) this);
    }

    @WorkerThread
    /* renamed from: a */
    public C2554a.AbstractC2566f mo19543a(Looper looper, C2695g.C2696a<O> aVar) {
        return this.f18861c.m19858b().mo15645a(this.f18860b, looper, m19798i().m18908b(), this.f18862d, aVar, aVar);
    }

    /* renamed from: b */
    public final C2554a<O> m19809b() {
        return this.f18861c;
    }

    @KeepForSdk
    /* renamed from: c */
    public O m19806c() {
        return this.f18862d;
    }

    /* renamed from: d */
    public final C2668cz<O> m19803d() {
        return this.f18863e;
    }

    /* renamed from: e */
    public final int m19802e() {
        return this.f18865g;
    }

    @KeepForSdk
    /* renamed from: f */
    public AbstractC2581i m19801f() {
        return this.f18866h;
    }

    @KeepForSdk
    /* renamed from: g */
    public Looper m19800g() {
        return this.f18864f;
    }

    @KeepForSdk
    /* renamed from: h */
    public Context m19799h() {
        return this.f18860b;
    }

    @KeepForSdk
    /* renamed from: i */
    protected C2865f.C2866a m19798i() {
        Account account;
        Set<Scope> set;
        GoogleSignInAccount a;
        GoogleSignInAccount a2;
        C2865f.C2866a aVar = new C2865f.C2866a();
        O o = this.f18862d;
        if (!(o instanceof C2554a.AbstractC2558d.AbstractC2560b) || (a2 = ((C2554a.AbstractC2558d.AbstractC2560b) o).m19854a()) == null) {
            O o2 = this.f18862d;
            account = o2 instanceof C2554a.AbstractC2558d.AbstractC2559a ? ((C2554a.AbstractC2558d.AbstractC2559a) o2).m19855a() : null;
        } else {
            account = a2.m19985e();
        }
        C2865f.C2866a a3 = aVar.m18915a(account);
        O o3 = this.f18862d;
        if (!(o3 instanceof C2554a.AbstractC2558d.AbstractC2560b) || (a = ((C2554a.AbstractC2558d.AbstractC2560b) o3).m19854a()) == null) {
            set = Collections.emptySet();
        } else {
            set = a.m19976n();
        }
        return a3.m18910a(set).m18907b(this.f18860b.getClass().getName()).m18911a(this.f18860b.getPackageName());
    }

    /* renamed from: a */
    public BinderC2648cf mo19544a(Context context, Handler handler) {
        return new BinderC2648cf(context, handler, m19798i().m18908b());
    }
}
