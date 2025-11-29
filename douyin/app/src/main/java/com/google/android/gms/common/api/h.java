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
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.d;
import com.google.android.gms.common.api.internal.b;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.api.internal.e0;
import com.google.android.gms.common.api.internal.f2;
import com.google.android.gms.common.api.internal.g;
import com.google.android.gms.common.api.internal.l;
import com.google.android.gms.common.api.internal.m;
import com.google.android.gms.common.api.internal.p;
import com.google.android.gms.common.api.internal.q;
import com.google.android.gms.common.api.internal.q1;
import com.google.android.gms.common.api.internal.u;
import com.google.android.gms.common.api.internal.w;
import com.google.android.gms.common.api.internal.y;
import com.google.android.gms.common.api.internal.z2;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.f;
import com.google.android.gms.tasks.k;
import com.google.android.gms.tasks.l;
import java.util.Collections;
import java.util.Set;

@KeepForSdk
/* loaded from: classes.dex */
public class h<O extends a.d> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f5752a;

    /* renamed from: b  reason: collision with root package name */
    private final com.google.android.gms.common.api.a<O> f5753b;

    /* renamed from: c  reason: collision with root package name */
    private final O f5754c;

    /* renamed from: d  reason: collision with root package name */
    private final z2<O> f5755d;
    private final Looper e;
    private final int f;
    private final i g;
    private final u h;
    protected final g i;

    @KeepForSdk
    /* loaded from: classes.dex */
    public static class a {
        @KeepForSdk

        /* renamed from: c  reason: collision with root package name */
        public static final a f5756c = new C0216a().a();

        /* renamed from: a  reason: collision with root package name */
        public final u f5757a;

        /* renamed from: b  reason: collision with root package name */
        public final Looper f5758b;

        @KeepForSdk
        private a(u uVar, Account account, Looper looper) {
            this.f5757a = uVar;
            this.f5758b = looper;
        }

        @KeepForSdk
        /* renamed from: com.google.android.gms.common.api.h$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0216a {

            /* renamed from: a  reason: collision with root package name */
            private u f5759a;

            /* renamed from: b  reason: collision with root package name */
            private Looper f5760b;

            @KeepForSdk
            public C0216a a(u uVar) {
                a0.a(uVar, "StatusExceptionMapper must not be null.");
                this.f5759a = uVar;
                return this;
            }

            @KeepForSdk
            public C0216a a(Looper looper) {
                a0.a(looper, "Looper must not be null.");
                this.f5760b = looper;
                return this;
            }

            @KeepForSdk
            public a a() {
                if (this.f5759a == null) {
                    this.f5759a = new b();
                }
                if (this.f5760b == null) {
                    this.f5760b = Looper.getMainLooper();
                }
                return new a(this.f5759a, this.f5760b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public h(@NonNull Context context, com.google.android.gms.common.api.a<O> aVar, Looper looper) {
        a0.a(context, "Null context is not permitted.");
        a0.a(aVar, "Api must not be null.");
        a0.a(looper, "Looper must not be null.");
        this.f5752a = context.getApplicationContext();
        this.f5753b = aVar;
        this.f5754c = null;
        this.e = looper;
        this.f5755d = z2.a(aVar);
        this.g = new q1(this);
        this.i = g.a(this.f5752a);
        this.f = this.i.b();
        this.h = new b();
    }

    private final <A extends a.b, T extends d.a<? extends p, A>> T a(int i, @NonNull T t) {
        t.g();
        this.i.a(this, i, (d.a<? extends p, a.b>) t);
        return t;
    }

    @KeepForSdk
    public <A extends a.b, T extends d.a<? extends p, A>> T b(@NonNull T t) {
        return (T) a(0, (int) t);
    }

    @KeepForSdk
    public <A extends a.b, T extends d.a<? extends p, A>> T c(@NonNull T t) {
        return (T) a(1, (int) t);
    }

    public final com.google.android.gms.common.api.a<O> d() {
        return this.f5753b;
    }

    @KeepForSdk
    public O e() {
        return this.f5754c;
    }

    @KeepForSdk
    public Context f() {
        return this.f5752a;
    }

    public final int g() {
        return this.f;
    }

    @KeepForSdk
    public Looper h() {
        return this.e;
    }

    public final z2<O> i() {
        return this.f5755d;
    }

    @KeepForSdk
    public <TResult, A extends a.b> k<TResult> b(w<A, TResult> wVar) {
        return a(0, wVar);
    }

    @KeepForSdk
    public <TResult, A extends a.b> k<TResult> c(w<A, TResult> wVar) {
        return a(1, wVar);
    }

    private final <TResult, A extends a.b> k<TResult> a(int i, @NonNull w<A, TResult> wVar) {
        l lVar = new l();
        this.i.a(this, i, wVar, lVar, this.h);
        return lVar.a();
    }

    @KeepForSdk
    protected f.a b() {
        Account account;
        Set<Scope> set;
        GoogleSignInAccount a2;
        GoogleSignInAccount a3;
        f.a aVar = new f.a();
        O o = this.f5754c;
        if (!(o instanceof a.d.b) || (a3 = ((a.d.b) o).a()) == null) {
            O o2 = this.f5754c;
            account = o2 instanceof a.d.AbstractC0214a ? ((a.d.AbstractC0214a) o2).f() : null;
        } else {
            account = a3.X();
        }
        f.a a4 = aVar.a(account);
        O o3 = this.f5754c;
        if (!(o3 instanceof a.d.b) || (a2 = ((a.d.b) o3).a()) == null) {
            set = Collections.emptySet();
        } else {
            set = a2.g0();
        }
        return a4.a(set).a(this.f5752a.getClass().getName()).b(this.f5752a.getPackageName());
    }

    @KeepForSdk
    protected k<Boolean> c() {
        return this.i.b((h<?>) this);
    }

    @KeepForSdk
    public <A extends a.b, T extends d.a<? extends p, A>> T a(@NonNull T t) {
        return (T) a(2, (int) t);
    }

    @KeepForSdk
    public <TResult, A extends a.b> k<TResult> a(w<A, TResult> wVar) {
        return a(2, wVar);
    }

    @KeepForSdk
    @Deprecated
    public <A extends a.b, T extends p<A, ?>, U extends y<A, ?>> k<Void> a(@NonNull T t, U u) {
        a0.a(t);
        a0.a(u);
        a0.a(t.b(), "Listener has already been released.");
        a0.a(u.a(), "Listener has already been released.");
        a0.a(t.b().equals(u.a()), "Listener registration and unregistration methods must be constructed with the same ListenerHolder.");
        return this.i.a(this, (p<a.b, ?>) t, (y<a.b, ?>) u);
    }

    @KeepForSdk
    @Deprecated
    public h(@NonNull Context context, com.google.android.gms.common.api.a<O> aVar, @Nullable O o, Looper looper, u uVar) {
        this(context, aVar, o, new a.C0216a().a(looper).a(uVar).a());
    }

    @KeepForSdk
    @MainThread
    public h(@NonNull Activity activity, com.google.android.gms.common.api.a<O> aVar, @Nullable O o, a aVar2) {
        a0.a(activity, "Null activity is not permitted.");
        a0.a(aVar, "Api must not be null.");
        a0.a(aVar2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        this.f5752a = activity.getApplicationContext();
        this.f5753b = aVar;
        this.f5754c = o;
        this.e = aVar2.f5758b;
        this.f5755d = z2.a(this.f5753b, this.f5754c);
        this.g = new q1(this);
        this.i = g.a(this.f5752a);
        this.f = this.i.b();
        this.h = aVar2.f5757a;
        if (!(activity instanceof GoogleApiActivity)) {
            e0.a(activity, this.i, (z2<?>) this.f5755d);
        }
        this.i.a((h<?>) this);
    }

    @KeepForSdk
    public <A extends a.b> k<Void> a(@NonNull q<A, ?> qVar) {
        a0.a(qVar);
        a0.a(qVar.f5869a.b(), "Listener has already been released.");
        a0.a(qVar.f5870b.a(), "Listener has already been released.");
        return this.i.a(this, qVar.f5869a, qVar.f5870b);
    }

    @KeepForSdk
    public k<Boolean> a(@NonNull l.a<?> aVar) {
        a0.a(aVar, "Listener key cannot be null.");
        return this.i.a(this, aVar);
    }

    @KeepForSdk
    public <L> com.google.android.gms.common.api.internal.l<L> a(@NonNull L l, String str) {
        return m.b(l, this.e, str);
    }

    @WorkerThread
    public a.f a(Looper looper, g.a<O> aVar) {
        return this.f5753b.d().a(this.f5752a, looper, b().a(), this.f5754c, aVar, aVar);
    }

    @KeepForSdk
    public h(@NonNull Context context, com.google.android.gms.common.api.a<O> aVar, @Nullable O o, a aVar2) {
        a0.a(context, "Null context is not permitted.");
        a0.a(aVar, "Api must not be null.");
        a0.a(aVar2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        this.f5752a = context.getApplicationContext();
        this.f5753b = aVar;
        this.f5754c = o;
        this.e = aVar2.f5758b;
        this.f5755d = z2.a(this.f5753b, this.f5754c);
        this.g = new q1(this);
        this.i = g.a(this.f5752a);
        this.f = this.i.b();
        this.h = aVar2.f5757a;
        this.i.a((h<?>) this);
    }

    @KeepForSdk
    public i a() {
        return this.g;
    }

    public f2 a(Context context, Handler handler) {
        return new f2(context, handler, b().a());
    }

    @KeepForSdk
    @Deprecated
    public h(@NonNull Activity activity, com.google.android.gms.common.api.a<O> aVar, @Nullable O o, u uVar) {
        this(activity, (com.google.android.gms.common.api.a) aVar, (a.d) o, new a.C0216a().a(uVar).a(activity.getMainLooper()).a());
    }

    @KeepForSdk
    @Deprecated
    public h(@NonNull Context context, com.google.android.gms.common.api.a<O> aVar, @Nullable O o, u uVar) {
        this(context, aVar, o, new a.C0216a().a(uVar).a());
    }
}
