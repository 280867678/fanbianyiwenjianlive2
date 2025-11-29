package androidx.work;

import android.net.Uri;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.room.ColumnInfo;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

/* renamed from: androidx.work.b */
/* loaded from: classes.dex */
public final class Constraints {

    /* renamed from: a */
    public static final Constraints f9463a = new C1298a().m34927a();
    @ColumnInfo(name = "required_network_type")

    /* renamed from: b */
    private NetworkType f9464b;
    @ColumnInfo(name = "requires_charging")

    /* renamed from: c */
    private boolean f9465c;
    @ColumnInfo(name = "requires_device_idle")

    /* renamed from: d */
    private boolean f9466d;
    @ColumnInfo(name = "requires_battery_not_low")

    /* renamed from: e */
    private boolean f9467e;
    @ColumnInfo(name = "requires_storage_not_low")

    /* renamed from: f */
    private boolean f9468f;
    @ColumnInfo(name = "trigger_content_update_delay")

    /* renamed from: g */
    private long f9469g;
    @ColumnInfo(name = "trigger_max_content_delay")

    /* renamed from: h */
    private long f9470h;
    @ColumnInfo(name = "content_uri_triggers")

    /* renamed from: i */
    private ContentUriTriggers f9471i;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Constraints() {
        this.f9464b = NetworkType.NOT_REQUIRED;
        this.f9469g = -1L;
        this.f9470h = -1L;
        this.f9471i = new ContentUriTriggers();
    }

    Constraints(C1298a aVar) {
        this.f9464b = NetworkType.NOT_REQUIRED;
        this.f9469g = -1L;
        this.f9470h = -1L;
        this.f9471i = new ContentUriTriggers();
        this.f9465c = aVar.f9472a;
        this.f9466d = Build.VERSION.SDK_INT >= 23 && aVar.f9473b;
        this.f9464b = aVar.f9474c;
        this.f9467e = aVar.f9475d;
        this.f9468f = aVar.f9476e;
        if (Build.VERSION.SDK_INT >= 24) {
            this.f9471i = aVar.f9479h;
            this.f9469g = aVar.f9477f;
            this.f9470h = aVar.f9478g;
        }
    }

    public Constraints(@NonNull Constraints bVar) {
        this.f9464b = NetworkType.NOT_REQUIRED;
        this.f9469g = -1L;
        this.f9470h = -1L;
        this.f9471i = new ContentUriTriggers();
        this.f9465c = bVar.f9465c;
        this.f9466d = bVar.f9466d;
        this.f9464b = bVar.f9464b;
        this.f9467e = bVar.f9467e;
        this.f9468f = bVar.f9468f;
        this.f9471i = bVar.f9471i;
    }

    @NonNull
    /* renamed from: a */
    public NetworkType m34944a() {
        return this.f9464b;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public void m34942a(@NonNull NetworkType networkType) {
        this.f9464b = networkType;
    }

    /* renamed from: b */
    public boolean m34939b() {
        return this.f9465c;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public void m34940a(boolean z) {
        this.f9465c = z;
    }

    @RequiresApi(23)
    /* renamed from: c */
    public boolean m34936c() {
        return this.f9466d;
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: b */
    public void m34937b(boolean z) {
        this.f9466d = z;
    }

    /* renamed from: d */
    public boolean m34934d() {
        return this.f9467e;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: c */
    public void m34935c(boolean z) {
        this.f9467e = z;
    }

    /* renamed from: e */
    public boolean m34932e() {
        return this.f9468f;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: d */
    public void m34933d(boolean z) {
        this.f9468f = z;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: f */
    public long m34931f() {
        return this.f9469g;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public void m34943a(long j) {
        this.f9469g = j;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: g */
    public long m34930g() {
        return this.f9470h;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: b */
    public void m34938b(long j) {
        this.f9470h = j;
    }

    @RequiresApi(24)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public void m34941a(@Nullable ContentUriTriggers cVar) {
        this.f9471i = cVar;
    }

    @NonNull
    @RequiresApi(24)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: h */
    public ContentUriTriggers m34929h() {
        return this.f9471i;
    }

    @RequiresApi(24)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: i */
    public boolean m34928i() {
        return this.f9471i.m34914b() > 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Constraints bVar = (Constraints) obj;
        if (this.f9465c == bVar.f9465c && this.f9466d == bVar.f9466d && this.f9467e == bVar.f9467e && this.f9468f == bVar.f9468f && this.f9469g == bVar.f9469g && this.f9470h == bVar.f9470h && this.f9464b == bVar.f9464b) {
            return this.f9471i.equals(bVar.f9471i);
        }
        return false;
    }

    public int hashCode() {
        long j = this.f9469g;
        long j2 = this.f9470h;
        return (((((((((((((this.f9464b.hashCode() * 31) + (this.f9465c ? 1 : 0)) * 31) + (this.f9466d ? 1 : 0)) * 31) + (this.f9467e ? 1 : 0)) * 31) + (this.f9468f ? 1 : 0)) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.f9471i.hashCode();
    }

    /* compiled from: Constraints.java */
    /* renamed from: androidx.work.b$a */
    /* loaded from: classes.dex */
    public static final class C1298a {

        /* renamed from: a */
        boolean f9472a = false;

        /* renamed from: b */
        boolean f9473b = false;

        /* renamed from: c */
        NetworkType f9474c = NetworkType.NOT_REQUIRED;

        /* renamed from: d */
        boolean f9475d = false;

        /* renamed from: e */
        boolean f9476e = false;

        /* renamed from: f */
        long f9477f = -1;

        /* renamed from: g */
        long f9478g = -1;

        /* renamed from: h */
        ContentUriTriggers f9479h = new ContentUriTriggers();

        @NonNull
        /* renamed from: a */
        public C1298a m34922a(boolean z) {
            this.f9472a = z;
            return this;
        }

        @NonNull
        @RequiresApi(23)
        /* renamed from: b */
        public C1298a m34919b(boolean z) {
            this.f9473b = z;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1298a m34924a(@NonNull NetworkType networkType) {
            this.f9474c = networkType;
            return this;
        }

        @NonNull
        /* renamed from: c */
        public C1298a m34918c(boolean z) {
            this.f9475d = z;
            return this;
        }

        @NonNull
        /* renamed from: d */
        public C1298a m34917d(boolean z) {
            this.f9476e = z;
            return this;
        }

        @NonNull
        @RequiresApi(24)
        /* renamed from: a */
        public C1298a m34925a(@NonNull Uri uri, boolean z) {
            this.f9479h.m34915a(uri, z);
            return this;
        }

        @NonNull
        @RequiresApi(24)
        /* renamed from: a */
        public C1298a m34926a(long j, @NonNull TimeUnit timeUnit) {
            this.f9477f = timeUnit.toMillis(j);
            return this;
        }

        @NonNull
        @RequiresApi(26)
        /* renamed from: a */
        public C1298a m34923a(Duration duration) {
            this.f9477f = duration.toMillis();
            return this;
        }

        @NonNull
        @RequiresApi(24)
        /* renamed from: b */
        public C1298a m34921b(long j, @NonNull TimeUnit timeUnit) {
            this.f9478g = timeUnit.toMillis(j);
            return this;
        }

        @NonNull
        @RequiresApi(26)
        /* renamed from: b */
        public C1298a m34920b(Duration duration) {
            this.f9478g = duration.toMillis();
            return this;
        }

        @NonNull
        /* renamed from: a */
        public Constraints m34927a() {
            return new Constraints(this);
        }
    }
}
