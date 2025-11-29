package androidx.work;

import android.annotation.SuppressLint;
import android.os.Build;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* compiled from: Configuration.java */
/* loaded from: classes.dex */
public final class a {
    @SuppressLint({"MinMaxConstant"})
    public static final int k = 20;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    final Executor f2164a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    final Executor f2165b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    final t f2166c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    final i f2167d;
    @NonNull
    final o e;
    final int f;
    final int g;
    final int h;
    final int i;
    private final boolean j;

    /* compiled from: Configuration.java */
    /* renamed from: androidx.work.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0066a {

        /* renamed from: a  reason: collision with root package name */
        Executor f2168a;

        /* renamed from: b  reason: collision with root package name */
        t f2169b;

        /* renamed from: c  reason: collision with root package name */
        i f2170c;

        /* renamed from: d  reason: collision with root package name */
        Executor f2171d;
        o e;
        int f;
        int g;
        int h;
        int i;

        public C0066a() {
            this.f = 4;
            this.g = 0;
            this.h = Integer.MAX_VALUE;
            this.i = 20;
        }

        @NonNull
        public C0066a a(@NonNull t tVar) {
            this.f2169b = tVar;
            return this;
        }

        @NonNull
        public C0066a b(@NonNull Executor executor) {
            this.f2171d = executor;
            return this;
        }

        @NonNull
        public C0066a a(@NonNull i iVar) {
            this.f2170c = iVar;
            return this;
        }

        @NonNull
        public C0066a b(int i) {
            this.f = i;
            return this;
        }

        @NonNull
        public C0066a a(@NonNull Executor executor) {
            this.f2168a = executor;
            return this;
        }

        @NonNull
        public C0066a a(int i, int i2) {
            if (i2 - i >= 1000) {
                this.g = i;
                this.h = i2;
                return this;
            }
            throw new IllegalArgumentException("WorkManager needs a range of at least 1000 job ids.");
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public C0066a(@NonNull a aVar) {
            this.f2168a = aVar.f2164a;
            this.f2169b = aVar.f2166c;
            this.f2170c = aVar.f2167d;
            this.f2171d = aVar.f2165b;
            this.f = aVar.f;
            this.g = aVar.g;
            this.h = aVar.h;
            this.i = aVar.i;
            this.e = aVar.e;
        }

        @NonNull
        public C0066a a(int i) {
            if (i >= 20) {
                this.i = Math.min(i, 50);
                return this;
            }
            throw new IllegalArgumentException("WorkManager needs to be able to schedule at least 20 jobs in JobScheduler.");
        }

        @NonNull
        public C0066a a(@NonNull o oVar) {
            this.e = oVar;
            return this;
        }

        @NonNull
        public a a() {
            return new a(this);
        }
    }

    /* compiled from: Configuration.java */
    /* loaded from: classes.dex */
    public interface b {
        @NonNull
        a a();
    }

    a(@NonNull C0066a aVar) {
        Executor executor = aVar.f2168a;
        if (executor == null) {
            this.f2164a = k();
        } else {
            this.f2164a = executor;
        }
        Executor executor2 = aVar.f2171d;
        if (executor2 == null) {
            this.j = true;
            this.f2165b = k();
        } else {
            this.j = false;
            this.f2165b = executor2;
        }
        t tVar = aVar.f2169b;
        if (tVar == null) {
            this.f2166c = t.a();
        } else {
            this.f2166c = tVar;
        }
        i iVar = aVar.f2170c;
        if (iVar == null) {
            this.f2167d = i.a();
        } else {
            this.f2167d = iVar;
        }
        o oVar = aVar.e;
        if (oVar == null) {
            this.e = new androidx.work.impl.a();
        } else {
            this.e = oVar;
        }
        this.f = aVar.f;
        this.g = aVar.g;
        this.h = aVar.h;
        this.i = aVar.i;
    }

    @NonNull
    private Executor k() {
        return Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)));
    }

    @NonNull
    public Executor a() {
        return this.f2164a;
    }

    @NonNull
    public i b() {
        return this.f2167d;
    }

    public int c() {
        return this.h;
    }

    @IntRange(from = 20, to = 50)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int d() {
        if (Build.VERSION.SDK_INT == 23) {
            return this.i / 2;
        }
        return this.i;
    }

    public int e() {
        return this.g;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int f() {
        return this.f;
    }

    @NonNull
    public o g() {
        return this.e;
    }

    @NonNull
    public Executor h() {
        return this.f2165b;
    }

    @NonNull
    public t i() {
        return this.f2166c;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean j() {
        return this.j;
    }
}
