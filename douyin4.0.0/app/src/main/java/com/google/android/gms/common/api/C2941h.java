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
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.C2917a.AbstractC2921d;
import com.google.android.gms.common.api.internal.AbstractC3075p;
import com.google.android.gms.common.api.internal.AbstractC3081u;
import com.google.android.gms.common.api.internal.AbstractC3083w;
import com.google.android.gms.common.api.internal.AbstractC3086y;
import com.google.android.gms.common.api.internal.BinderC3011cf;
import com.google.android.gms.common.api.internal.C2955ae;
import com.google.android.gms.common.api.internal.C2977b;
import com.google.android.gms.common.api.internal.C2994bq;
import com.google.android.gms.common.api.internal.C3031cz;
import com.google.android.gms.common.api.internal.C3032d;
import com.google.android.gms.common.api.internal.C3058g;
import com.google.android.gms.common.api.internal.C3068l;
import com.google.android.gms.common.api.internal.C3072m;
import com.google.android.gms.common.api.internal.C3076q;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.C3228f;
import com.google.android.gms.tasks.AbstractC4189k;
import com.google.android.gms.tasks.C4190l;
import java.util.Collections;
import java.util.Set;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.h */
/* loaded from: classes.dex */
public class C2941h<O extends C2917a.AbstractC2921d> {

    /* renamed from: a */
    protected final C3058g f20885a;

    /* renamed from: b */
    private final Context f20886b;

    /* renamed from: c */
    private final C2917a<O> f20887c;

    /* renamed from: d */
    private final O f20888d;

    /* renamed from: e */
    private final C3031cz<O> f20889e;

    /* renamed from: f */
    private final Looper f20890f;

    /* renamed from: g */
    private final int f20891g;

    /* renamed from: h */
    private final AbstractC2944i f20892h;

    /* renamed from: i */
    private final AbstractC3081u f20893i;

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.h$a */
    /* loaded from: classes.dex */
    public static class C2942a {
        @KeepForSdk

        /* renamed from: a */
        public static final C2942a f20894a = new C2943a().m22382a();

        /* renamed from: b */
        public final AbstractC3081u f20895b;

        /* renamed from: c */
        public final Looper f20896c;

        @KeepForSdk
        /* renamed from: com.google.android.gms.common.api.h$a$a */
        /* loaded from: classes.dex */
        public static class C2943a {

            /* renamed from: a */
            private AbstractC3081u f20897a;

            /* renamed from: b */
            private Looper f20898b;

            @KeepForSdk
            /* renamed from: a */
            public C2943a m22380a(AbstractC3081u uVar) {
                C3156aa.m21634a(uVar, "StatusExceptionMapper must not be null.");
                this.f20897a = uVar;
                return this;
            }

            @KeepForSdk
            /* renamed from: a */
            public C2943a m22381a(Looper looper) {
                C3156aa.m21634a(looper, "Looper must not be null.");
                this.f20898b = looper;
                return this;
            }

            @KeepForSdk
            /* renamed from: a */
            public C2942a m22382a() {
                if (this.f20897a == null) {
                    this.f20897a = new C2977b();
                }
                if (this.f20898b == null) {
                    this.f20898b = Looper.getMainLooper();
                }
                return new C2942a(this.f20897a, this.f20898b);
            }
        }

        @KeepForSdk
        private C2942a(AbstractC3081u uVar, Account account, Looper looper) {
            this.f20895b = uVar;
            this.f20896c = looper;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public C2941h(@NonNull Context context, C2917a<O> aVar, Looper looper) {
        C3156aa.m21634a(context, "Null context is not permitted.");
        C3156aa.m21634a(aVar, "Api must not be null.");
        C3156aa.m21634a(looper, "Looper must not be null.");
        this.f20886b = context.getApplicationContext();
        this.f20887c = aVar;
        this.f20888d = null;
        this.f20890f = looper;
        this.f20889e = C3031cz.m22184a(aVar);
        this.f20892h = new C2994bq(this);
        this.f20885a = C3058g.m22083a(this.f20886b);
        this.f20891g = this.f20885a.m22067c();
        this.f20893i = new C2977b();
    }

    @KeepForSdk
    @Deprecated
    public C2941h(@NonNull Context context, C2917a<O> aVar, @Nullable O o, Looper looper, AbstractC3081u uVar) {
        this(context, aVar, o, new C2942a.C2943a().m22381a(looper).m22380a(uVar).m22382a());
    }

    @KeepForSdk
    @MainThread
    public C2941h(@NonNull Activity activity, C2917a<O> aVar, @Nullable O o, C2942a aVar2) {
        C3156aa.m21634a(activity, "Null activity is not permitted.");
        C3156aa.m21634a(aVar, "Api must not be null.");
        C3156aa.m21634a(aVar2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        this.f20886b = activity.getApplicationContext();
        this.f20887c = aVar;
        this.f20888d = o;
        this.f20890f = aVar2.f20896c;
        this.f20889e = C3031cz.m22183a(this.f20887c, this.f20888d);
        this.f20892h = new C2994bq(this);
        this.f20885a = C3058g.m22083a(this.f20886b);
        this.f20891g = this.f20885a.m22067c();
        this.f20893i = aVar2.f20895b;
        if (!(activity instanceof GoogleApiActivity)) {
            C2955ae.m22332a(activity, this.f20885a, (C3031cz<?>) this.f20889e);
        }
        this.f20885a.m22081a((C2941h<?>) this);
    }

    @KeepForSdk
    public C2941h(@NonNull Context context, C2917a<O> aVar, @Nullable O o, C2942a aVar2) {
        C3156aa.m21634a(context, "Null context is not permitted.");
        C3156aa.m21634a(aVar, "Api must not be null.");
        C3156aa.m21634a(aVar2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        this.f20886b = context.getApplicationContext();
        this.f20887c = aVar;
        this.f20888d = o;
        this.f20890f = aVar2.f20896c;
        this.f20889e = C3031cz.m22183a(this.f20887c, this.f20888d);
        this.f20892h = new C2994bq(this);
        this.f20885a = C3058g.m22083a(this.f20886b);
        this.f20891g = this.f20885a.m22067c();
        this.f20893i = aVar2.f20895b;
        this.f20885a.m22081a((C2941h<?>) this);
    }

    @KeepForSdk
    @Deprecated
    public C2941h(@NonNull Activity activity, C2917a<O> aVar, @Nullable O o, AbstractC3081u uVar) {
        this(activity, (C2917a) aVar, (C2917a.AbstractC2921d) o, new C2942a.C2943a().m22380a(uVar).m22381a(activity.getMainLooper()).m22382a());
    }

    @KeepForSdk
    @Deprecated
    public C2941h(@NonNull Context context, C2917a<O> aVar, @Nullable O o, AbstractC3081u uVar) {
        this(context, aVar, o, new C2942a.C2943a().m22380a(uVar).m22382a());
    }

    /* renamed from: a */
    private final <A extends C2917a.AbstractC2919b, T extends C3032d.AbstractC3033a<? extends AbstractC3099p, A>> T m22402a(int i, @NonNull T t) {
        t.m22348i();
        this.f20885a.m22080a(this, i, (C3032d.AbstractC3033a<? extends AbstractC3099p, C2917a.AbstractC2919b>) t);
        return t;
    }

    /* renamed from: a */
    private final <TResult, A extends C2917a.AbstractC2919b> AbstractC4189k<TResult> m22401a(int i, @NonNull AbstractC3083w<A, TResult> wVar) {
        C4190l lVar = new C4190l();
        this.f20885a.m22079a(this, i, wVar, lVar, this.f20893i);
        return lVar.m18152a();
    }

    @KeepForSdk
    /* renamed from: a */
    public <A extends C2917a.AbstractC2919b, T extends C3032d.AbstractC3033a<? extends AbstractC3099p, A>> T m22400a(@NonNull T t) {
        return (T) m22402a(0, (int) t);
    }

    @KeepForSdk
    /* renamed from: a */
    public <TResult, A extends C2917a.AbstractC2919b> AbstractC4189k<TResult> m22396a(AbstractC3083w<A, TResult> wVar) {
        return m22401a(0, wVar);
    }

    @KeepForSdk
    /* renamed from: b */
    public <A extends C2917a.AbstractC2919b, T extends C3032d.AbstractC3033a<? extends AbstractC3099p, A>> T m22393b(@NonNull T t) {
        return (T) m22402a(1, (int) t);
    }

    @KeepForSdk
    /* renamed from: b */
    public <TResult, A extends C2917a.AbstractC2919b> AbstractC4189k<TResult> m22392b(AbstractC3083w<A, TResult> wVar) {
        return m22401a(1, wVar);
    }

    @KeepForSdk
    /* renamed from: c */
    public <A extends C2917a.AbstractC2919b, T extends C3032d.AbstractC3033a<? extends AbstractC3099p, A>> T m22390c(@NonNull T t) {
        return (T) m22402a(2, (int) t);
    }

    @KeepForSdk
    /* renamed from: c */
    public <TResult, A extends C2917a.AbstractC2919b> AbstractC4189k<TResult> m22389c(AbstractC3083w<A, TResult> wVar) {
        return m22401a(2, wVar);
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: a */
    public <A extends C2917a.AbstractC2919b, T extends AbstractC3075p<A, ?>, U extends AbstractC3086y<A, ?>> AbstractC4189k<Void> m22398a(@NonNull T t, U u) {
        C3156aa.m21635a(t);
        C3156aa.m21635a(u);
        C3156aa.m21634a(t.m21978a(), "Listener has already been released.");
        C3156aa.m21634a(u.m21945a(), "Listener has already been released.");
        C3156aa.m21626b(t.m21978a().equals(u.m21945a()), "Listener registration and unregistration methods must be constructed with the same ListenerHolder.");
        return this.f20885a.m22077a(this, (AbstractC3075p<C2917a.AbstractC2919b, ?>) t, (AbstractC3086y<C2917a.AbstractC2919b, ?>) u);
    }

    @KeepForSdk
    /* renamed from: a */
    public <A extends C2917a.AbstractC2919b> AbstractC4189k<Void> m22397a(@NonNull C3076q<A, ?> qVar) {
        C3156aa.m21635a(qVar);
        C3156aa.m21634a(qVar.f21260a.m21978a(), "Listener has already been released.");
        C3156aa.m21634a(qVar.f21261b.m21945a(), "Listener has already been released.");
        return this.f20885a.m22077a(this, qVar.f21260a, qVar.f21261b);
    }

    @KeepForSdk
    /* renamed from: a */
    public AbstractC4189k<Boolean> m22399a(@NonNull C3068l.C3069a<?> aVar) {
        C3156aa.m21634a(aVar, "Listener key cannot be null.");
        return this.f20885a.m22078a(this, aVar);
    }

    @KeepForSdk
    /* renamed from: a */
    public <L> C3068l<L> m22395a(@NonNull L l, String str) {
        return C3072m.m21979b(l, this.f20890f, str);
    }

    @KeepForSdk
    /* renamed from: a */
    protected AbstractC4189k<Boolean> m22403a() {
        return this.f20885a.m22070b((C2941h<?>) this);
    }

    @WorkerThread
    /* renamed from: a */
    public C2917a.AbstractC2929f mo22128a(Looper looper, C3058g.C3059a<O> aVar) {
        return this.f20887c.m22443b().mo18230a(this.f20886b, looper, m22383i().m21493b(), this.f20888d, aVar, aVar);
    }

    /* renamed from: b */
    public final C2917a<O> m22394b() {
        return this.f20887c;
    }

    @KeepForSdk
    /* renamed from: c */
    public O m22391c() {
        return this.f20888d;
    }

    /* renamed from: d */
    public final C3031cz<O> m22388d() {
        return this.f20889e;
    }

    /* renamed from: e */
    public final int m22387e() {
        return this.f20891g;
    }

    @KeepForSdk
    /* renamed from: f */
    public AbstractC2944i m22386f() {
        return this.f20892h;
    }

    @KeepForSdk
    /* renamed from: g */
    public Looper m22385g() {
        return this.f20890f;
    }

    @KeepForSdk
    /* renamed from: h */
    public Context m22384h() {
        return this.f20886b;
    }

    @KeepForSdk
    /* renamed from: i */
    protected C3228f.C3229a m22383i() {
        Account account;
        Set<Scope> set;
        GoogleSignInAccount a;
        GoogleSignInAccount a2;
        C3228f.C3229a aVar = new C3228f.C3229a();
        O o = this.f20888d;
        if (!(o instanceof C2917a.AbstractC2921d.AbstractC2923b) || (a2 = ((C2917a.AbstractC2921d.AbstractC2923b) o).m22439a()) == null) {
            O o2 = this.f20888d;
            account = o2 instanceof C2917a.AbstractC2921d.AbstractC2922a ? ((C2917a.AbstractC2921d.AbstractC2922a) o2).m22440a() : null;
        } else {
            account = a2.m22570e();
        }
        C3228f.C3229a a3 = aVar.m21500a(account);
        O o3 = this.f20888d;
        if (!(o3 instanceof C2917a.AbstractC2921d.AbstractC2923b) || (a = ((C2917a.AbstractC2921d.AbstractC2923b) o3).m22439a()) == null) {
            set = Collections.emptySet();
        } else {
            set = a.m22561n();
        }
        return a3.m21495a(set).m21492b(this.f20886b.getClass().getName()).m21496a(this.f20886b.getPackageName());
    }

    /* renamed from: a */
    public BinderC3011cf mo22129a(Context context, Handler handler) {
        return new BinderC3011cf(context, handler, m22383i().m21493b());
    }
}
