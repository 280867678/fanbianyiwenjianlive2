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
    public static final Constraints f8065a = new C1114a().m30955a();
    @ColumnInfo(name = "required_network_type")

    /* renamed from: b */
    private NetworkType f8066b;
    @ColumnInfo(name = "requires_charging")

    /* renamed from: c */
    private boolean f8067c;
    @ColumnInfo(name = "requires_device_idle")

    /* renamed from: d */
    private boolean f8068d;
    @ColumnInfo(name = "requires_battery_not_low")

    /* renamed from: e */
    private boolean f8069e;
    @ColumnInfo(name = "requires_storage_not_low")

    /* renamed from: f */
    private boolean f8070f;
    @ColumnInfo(name = "trigger_content_update_delay")

    /* renamed from: g */
    private long f8071g;
    @ColumnInfo(name = "trigger_max_content_delay")

    /* renamed from: h */
    private long f8072h;
    @ColumnInfo(name = "content_uri_triggers")

    /* renamed from: i */
    private ContentUriTriggers f8073i;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Constraints() {
        this.f8066b = NetworkType.NOT_REQUIRED;
        this.f8071g = -1L;
        this.f8072h = -1L;
        this.f8073i = new ContentUriTriggers();
    }

    Constraints(C1114a aVar) {
        this.f8066b = NetworkType.NOT_REQUIRED;
        this.f8071g = -1L;
        this.f8072h = -1L;
        this.f8073i = new ContentUriTriggers();
        this.f8067c = aVar.f8074a;
        this.f8068d = Build.VERSION.SDK_INT >= 23 && aVar.f8075b;
        this.f8066b = aVar.f8076c;
        this.f8069e = aVar.f8077d;
        this.f8070f = aVar.f8078e;
        if (Build.VERSION.SDK_INT >= 24) {
            this.f8073i = aVar.f8081h;
            this.f8071g = aVar.f8079f;
            this.f8072h = aVar.f8080g;
        }
    }

    public Constraints(@NonNull Constraints bVar) {
        this.f8066b = NetworkType.NOT_REQUIRED;
        this.f8071g = -1L;
        this.f8072h = -1L;
        this.f8073i = new ContentUriTriggers();
        this.f8067c = bVar.f8067c;
        this.f8068d = bVar.f8068d;
        this.f8066b = bVar.f8066b;
        this.f8069e = bVar.f8069e;
        this.f8070f = bVar.f8070f;
        this.f8073i = bVar.f8073i;
    }

    @NonNull
    /* renamed from: a */
    public NetworkType m30972a() {
        return this.f8066b;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public void m30970a(@NonNull NetworkType networkType) {
        this.f8066b = networkType;
    }

    /* renamed from: b */
    public boolean m30967b() {
        return this.f8067c;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public void m30968a(boolean z) {
        this.f8067c = z;
    }

    @RequiresApi(23)
    /* renamed from: c */
    public boolean m30964c() {
        return this.f8068d;
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: b */
    public void m30965b(boolean z) {
        this.f8068d = z;
    }

    /* renamed from: d */
    public boolean m30962d() {
        return this.f8069e;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: c */
    public void m30963c(boolean z) {
        this.f8069e = z;
    }

    /* renamed from: e */
    public boolean m30960e() {
        return this.f8070f;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: d */
    public void m30961d(boolean z) {
        this.f8070f = z;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: f */
    public long m30959f() {
        return this.f8071g;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public void m30971a(long j) {
        this.f8071g = j;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: g */
    public long m30958g() {
        return this.f8072h;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: b */
    public void m30966b(long j) {
        this.f8072h = j;
    }

    @RequiresApi(24)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public void m30969a(@Nullable ContentUriTriggers cVar) {
        this.f8073i = cVar;
    }

    @NonNull
    @RequiresApi(24)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: h */
    public ContentUriTriggers m30957h() {
        return this.f8073i;
    }

    @RequiresApi(24)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: i */
    public boolean m30956i() {
        return this.f8073i.m30942b() > 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Constraints bVar = (Constraints) obj;
        if (this.f8067c == bVar.f8067c && this.f8068d == bVar.f8068d && this.f8069e == bVar.f8069e && this.f8070f == bVar.f8070f && this.f8071g == bVar.f8071g && this.f8072h == bVar.f8072h && this.f8066b == bVar.f8066b) {
            return this.f8073i.equals(bVar.f8073i);
        }
        return false;
    }

    public int hashCode() {
        long j = this.f8071g;
        long j2 = this.f8072h;
        return (((((((((((((this.f8066b.hashCode() * 31) + (this.f8067c ? 1 : 0)) * 31) + (this.f8068d ? 1 : 0)) * 31) + (this.f8069e ? 1 : 0)) * 31) + (this.f8070f ? 1 : 0)) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.f8073i.hashCode();
    }

    /* compiled from: Constraints.java */
    /* renamed from: androidx.work.b$a */
    /* loaded from: classes.dex */
    public static final class C1114a {

        /* renamed from: a */
        boolean f8074a = false;

        /* renamed from: b */
        boolean f8075b = false;

        /* renamed from: c */
        NetworkType f8076c = NetworkType.NOT_REQUIRED;

        /* renamed from: d */
        boolean f8077d = false;

        /* renamed from: e */
        boolean f8078e = false;

        /* renamed from: f */
        long f8079f = -1;

        /* renamed from: g */
        long f8080g = -1;

        /* renamed from: h */
        ContentUriTriggers f8081h = new ContentUriTriggers();

        @NonNull
        /* renamed from: a */
        public C1114a m30950a(boolean z) {
            this.f8074a = z;
            return this;
        }

        @NonNull
        @RequiresApi(23)
        /* renamed from: b */
        public C1114a m30947b(boolean z) {
            this.f8075b = z;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1114a m30952a(@NonNull NetworkType networkType) {
            this.f8076c = networkType;
            return this;
        }

        @NonNull
        /* renamed from: c */
        public C1114a m30946c(boolean z) {
            this.f8077d = z;
            return this;
        }

        @NonNull
        /* renamed from: d */
        public C1114a m30945d(boolean z) {
            this.f8078e = z;
            return this;
        }

        @NonNull
        @RequiresApi(24)
        /* renamed from: a */
        public C1114a m30953a(@NonNull Uri uri, boolean z) {
            this.f8081h.m30943a(uri, z);
            return this;
        }

        @NonNull
        @RequiresApi(24)
        /* renamed from: a */
        public C1114a m30954a(long j, @NonNull TimeUnit timeUnit) {
            this.f8079f = timeUnit.toMillis(j);
            return this;
        }

        @NonNull
        @RequiresApi(26)
        /* renamed from: a */
        public C1114a m30951a(Duration duration) {
            this.f8079f = duration.toMillis();
            return this;
        }

        @NonNull
        @RequiresApi(24)
        /* renamed from: b */
        public C1114a m30949b(long j, @NonNull TimeUnit timeUnit) {
            this.f8080g = timeUnit.toMillis(j);
            return this;
        }

        @NonNull
        @RequiresApi(26)
        /* renamed from: b */
        public C1114a m30948b(Duration duration) {
            this.f8080g = duration.toMillis();
            return this;
        }

        @NonNull
        /* renamed from: a */
        public Constraints m30955a() {
            return new Constraints(this);
        }
    }
}
