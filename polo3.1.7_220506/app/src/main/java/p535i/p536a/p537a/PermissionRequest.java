package p535i.p536a.p537a;

import android.app.Activity;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.RestrictTo;
import android.support.annotation.Size;
import android.support.annotation.StyleRes;
import java.util.Arrays;
import p535i.p536a.p537a.p538e.PermissionHelper;
import pub.devrel.easypermissions.R$string;

/* renamed from: i.a.a.b */
/* loaded from: classes2.dex */
public final class PermissionRequest {

    /* renamed from: a */
    public final PermissionHelper f21090a;

    /* renamed from: b */
    public final String[] f21091b;

    /* renamed from: c */
    public final int f21092c;

    /* renamed from: d */
    public final String f21093d;

    /* renamed from: e */
    public final String f21094e;

    /* renamed from: f */
    public final String f21095f;

    /* renamed from: g */
    public final int f21096g;

    /* compiled from: PermissionRequest.java */
    /* renamed from: i.a.a.b$b */
    /* loaded from: classes2.dex */
    public static final class C6275b {

        /* renamed from: a */
        public final PermissionHelper f21097a;

        /* renamed from: b */
        public final int f21098b;

        /* renamed from: c */
        public final String[] f21099c;

        /* renamed from: d */
        public String f21100d;

        /* renamed from: e */
        public String f21101e;

        /* renamed from: f */
        public String f21102f;

        /* renamed from: g */
        public int f21103g = -1;

        public C6275b(@NonNull Activity activity, int i, @Size(min = 1) @NonNull String... strArr) {
            this.f21097a = PermissionHelper.m144a(activity);
            this.f21098b = i;
            this.f21099c = strArr;
        }

        @NonNull
        /* renamed from: a */
        public C6275b m149a(@Nullable String str) {
            this.f21100d = str;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public PermissionRequest m150a() {
            if (this.f21100d == null) {
                this.f21100d = this.f21097a.mo138a().getString(R$string.rationale_ask);
            }
            if (this.f21101e == null) {
                this.f21101e = this.f21097a.mo138a().getString(17039370);
            }
            if (this.f21102f == null) {
                this.f21102f = this.f21097a.mo138a().getString(17039360);
            }
            return new PermissionRequest(this.f21097a, this.f21099c, this.f21098b, this.f21100d, this.f21101e, this.f21102f, this.f21103g);
        }
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public PermissionHelper m157a() {
        return this.f21090a;
    }

    @NonNull
    /* renamed from: b */
    public String m156b() {
        return this.f21095f;
    }

    @NonNull
    /* renamed from: c */
    public String[] m155c() {
        return (String[]) this.f21091b.clone();
    }

    @NonNull
    /* renamed from: d */
    public String m154d() {
        return this.f21094e;
    }

    @NonNull
    /* renamed from: e */
    public String m153e() {
        return this.f21093d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PermissionRequest.class != obj.getClass()) {
            return false;
        }
        PermissionRequest bVar = (PermissionRequest) obj;
        return Arrays.equals(this.f21091b, bVar.f21091b) && this.f21092c == bVar.f21092c;
    }

    /* renamed from: f */
    public int m152f() {
        return this.f21092c;
    }

    @StyleRes
    /* renamed from: g */
    public int m151g() {
        return this.f21096g;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f21091b) * 31) + this.f21092c;
    }

    public String toString() {
        return "PermissionRequest{mHelper=" + this.f21090a + ", mPerms=" + Arrays.toString(this.f21091b) + ", mRequestCode=" + this.f21092c + ", mRationale='" + this.f21093d + "', mPositiveButtonText='" + this.f21094e + "', mNegativeButtonText='" + this.f21095f + "', mTheme=" + this.f21096g + '}';
    }

    public PermissionRequest(PermissionHelper eVar, String[] strArr, int i, String str, String str2, String str3, int i2) {
        this.f21090a = eVar;
        this.f21091b = (String[]) strArr.clone();
        this.f21092c = i;
        this.f21093d = str;
        this.f21094e = str2;
        this.f21095f = str3;
        this.f21096g = i2;
    }
}
