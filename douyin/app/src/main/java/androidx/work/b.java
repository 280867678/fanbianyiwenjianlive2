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

/* compiled from: Constraints.java */
/* loaded from: classes.dex */
public final class b {
    public static final b i = new a().a();
    @ColumnInfo(name = "required_network_type")

    /* renamed from: a  reason: collision with root package name */
    private NetworkType f2172a;
    @ColumnInfo(name = "requires_charging")

    /* renamed from: b  reason: collision with root package name */
    private boolean f2173b;
    @ColumnInfo(name = "requires_device_idle")

    /* renamed from: c  reason: collision with root package name */
    private boolean f2174c;
    @ColumnInfo(name = "requires_battery_not_low")

    /* renamed from: d  reason: collision with root package name */
    private boolean f2175d;
    @ColumnInfo(name = "requires_storage_not_low")
    private boolean e;
    @ColumnInfo(name = "trigger_content_update_delay")
    private long f;
    @ColumnInfo(name = "trigger_max_content_delay")
    private long g;
    @ColumnInfo(name = "content_uri_triggers")
    private c h;

    /* compiled from: Constraints.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        boolean f2176a = false;

        /* renamed from: b  reason: collision with root package name */
        boolean f2177b = false;

        /* renamed from: c  reason: collision with root package name */
        NetworkType f2178c = NetworkType.NOT_REQUIRED;

        /* renamed from: d  reason: collision with root package name */
        boolean f2179d = false;
        boolean e = false;
        long f = -1;
        long g = -1;
        c h = new c();

        @NonNull
        public a a(@NonNull NetworkType networkType) {
            this.f2178c = networkType;
            return this;
        }

        @NonNull
        public a b(boolean z) {
            this.f2176a = z;
            return this;
        }

        @NonNull
        @RequiresApi(23)
        public a c(boolean z) {
            this.f2177b = z;
            return this;
        }

        @NonNull
        public a d(boolean z) {
            this.e = z;
            return this;
        }

        @NonNull
        public a a(boolean z) {
            this.f2179d = z;
            return this;
        }

        @NonNull
        @RequiresApi(24)
        public a b(long j, @NonNull TimeUnit timeUnit) {
            this.f = timeUnit.toMillis(j);
            return this;
        }

        @NonNull
        @RequiresApi(24)
        public a a(@NonNull Uri uri, boolean z) {
            this.h.a(uri, z);
            return this;
        }

        @NonNull
        @RequiresApi(26)
        public a b(Duration duration) {
            this.f = duration.toMillis();
            return this;
        }

        @NonNull
        @RequiresApi(24)
        public a a(long j, @NonNull TimeUnit timeUnit) {
            this.g = timeUnit.toMillis(j);
            return this;
        }

        @NonNull
        @RequiresApi(26)
        public a a(Duration duration) {
            this.g = duration.toMillis();
            return this;
        }

        @NonNull
        public b a() {
            return new b(this);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public b() {
        this.f2172a = NetworkType.NOT_REQUIRED;
        this.f = -1L;
        this.g = -1L;
        this.h = new c();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void a(@NonNull NetworkType networkType) {
        this.f2172a = networkType;
    }

    @NonNull
    public NetworkType b() {
        return this.f2172a;
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void c(boolean z) {
        this.f2174c = z;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void d(boolean z) {
        this.e = z;
    }

    @RequiresApi(24)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean e() {
        return this.h.b() > 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f2173b == bVar.f2173b && this.f2174c == bVar.f2174c && this.f2175d == bVar.f2175d && this.e == bVar.e && this.f == bVar.f && this.g == bVar.g && this.f2172a == bVar.f2172a) {
            return this.h.equals(bVar.h);
        }
        return false;
    }

    public boolean f() {
        return this.f2175d;
    }

    public boolean g() {
        return this.f2173b;
    }

    @RequiresApi(23)
    public boolean h() {
        return this.f2174c;
    }

    public int hashCode() {
        long j = this.f;
        long j2 = this.g;
        return (((((((((((((this.f2172a.hashCode() * 31) + (this.f2173b ? 1 : 0)) * 31) + (this.f2174c ? 1 : 0)) * 31) + (this.f2175d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.h.hashCode();
    }

    public boolean i() {
        return this.e;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void a(boolean z) {
        this.f2175d = z;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void b(boolean z) {
        this.f2173b = z;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public long c() {
        return this.f;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public long d() {
        return this.g;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void a(long j) {
        this.f = j;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void b(long j) {
        this.g = j;
    }

    @RequiresApi(24)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void a(@Nullable c cVar) {
        this.h = cVar;
    }

    @NonNull
    @RequiresApi(24)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public c a() {
        return this.h;
    }

    b(a aVar) {
        this.f2172a = NetworkType.NOT_REQUIRED;
        this.f = -1L;
        this.g = -1L;
        this.h = new c();
        this.f2173b = aVar.f2176a;
        this.f2174c = Build.VERSION.SDK_INT >= 23 && aVar.f2177b;
        this.f2172a = aVar.f2178c;
        this.f2175d = aVar.f2179d;
        this.e = aVar.e;
        if (Build.VERSION.SDK_INT >= 24) {
            this.h = aVar.h;
            this.f = aVar.f;
            this.g = aVar.g;
        }
    }

    public b(@NonNull b bVar) {
        this.f2172a = NetworkType.NOT_REQUIRED;
        this.f = -1L;
        this.g = -1L;
        this.h = new c();
        this.f2173b = bVar.f2173b;
        this.f2174c = bVar.f2174c;
        this.f2172a = bVar.f2172a;
        this.f2175d = bVar.f2175d;
        this.e = bVar.e;
        this.h = bVar.h;
    }
}
