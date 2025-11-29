package i.a.a;

import android.app.Activity;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.RestrictTo;
import android.support.annotation.Size;
import android.support.annotation.StyleRes;
import i.a.a.e.e;
import java.util.Arrays;
import pub.devrel.easypermissions.R$string;

/* compiled from: PermissionRequest.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final e f14790a;

    /* renamed from: b  reason: collision with root package name */
    public final String[] f14791b;

    /* renamed from: c  reason: collision with root package name */
    public final int f14792c;

    /* renamed from: d  reason: collision with root package name */
    public final String f14793d;

    /* renamed from: e  reason: collision with root package name */
    public final String f14794e;

    /* renamed from: f  reason: collision with root package name */
    public final String f14795f;

    /* renamed from: g  reason: collision with root package name */
    public final int f14796g;

    /* compiled from: PermissionRequest.java */
    /* renamed from: i.a.a.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0187b {

        /* renamed from: a  reason: collision with root package name */
        public final e f14797a;

        /* renamed from: b  reason: collision with root package name */
        public final int f14798b;

        /* renamed from: c  reason: collision with root package name */
        public final String[] f14799c;

        /* renamed from: d  reason: collision with root package name */
        public String f14800d;

        /* renamed from: e  reason: collision with root package name */
        public String f14801e;

        /* renamed from: f  reason: collision with root package name */
        public String f14802f;

        /* renamed from: g  reason: collision with root package name */
        public int f14803g = -1;

        public C0187b(@NonNull Activity activity, int i2, @Size(min = 1) @NonNull String... strArr) {
            this.f14797a = e.a(activity);
            this.f14798b = i2;
            this.f14799c = strArr;
        }

        @NonNull
        public C0187b a(@Nullable String str) {
            this.f14800d = str;
            return this;
        }

        @NonNull
        public b a() {
            if (this.f14800d == null) {
                this.f14800d = this.f14797a.a().getString(R$string.rationale_ask);
            }
            if (this.f14801e == null) {
                this.f14801e = this.f14797a.a().getString(17039370);
            }
            if (this.f14802f == null) {
                this.f14802f = this.f14797a.a().getString(17039360);
            }
            return new b(this.f14797a, this.f14799c, this.f14798b, this.f14800d, this.f14801e, this.f14802f, this.f14803g);
        }
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public e a() {
        return this.f14790a;
    }

    @NonNull
    public String b() {
        return this.f14795f;
    }

    @NonNull
    public String[] c() {
        return (String[]) this.f14791b.clone();
    }

    @NonNull
    public String d() {
        return this.f14794e;
    }

    @NonNull
    public String e() {
        return this.f14793d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return Arrays.equals(this.f14791b, bVar.f14791b) && this.f14792c == bVar.f14792c;
    }

    public int f() {
        return this.f14792c;
    }

    @StyleRes
    public int g() {
        return this.f14796g;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f14791b) * 31) + this.f14792c;
    }

    public String toString() {
        return "PermissionRequest{mHelper=" + this.f14790a + ", mPerms=" + Arrays.toString(this.f14791b) + ", mRequestCode=" + this.f14792c + ", mRationale='" + this.f14793d + "', mPositiveButtonText='" + this.f14794e + "', mNegativeButtonText='" + this.f14795f + "', mTheme=" + this.f14796g + '}';
    }

    public b(e eVar, String[] strArr, int i2, String str, String str2, String str3, int i3) {
        this.f14790a = eVar;
        this.f14791b = (String[]) strArr.clone();
        this.f14792c = i2;
        this.f14793d = str;
        this.f14794e = str2;
        this.f14795f = str3;
        this.f14796g = i3;
    }
}
