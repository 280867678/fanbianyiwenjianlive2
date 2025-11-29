package com.google.firebase;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.f0;
import com.google.android.gms.common.internal.y;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* loaded from: classes.dex */
public final class h {
    private static final String h = "google_api_key";
    private static final String i = "google_app_id";
    private static final String j = "firebase_database_url";
    private static final String k = "ga_trackingId";
    private static final String l = "gcm_defaultSenderId";
    private static final String m = "google_storage_bucket";
    private static final String n = "project_id";

    /* renamed from: a  reason: collision with root package name */
    private final String f7078a;

    /* renamed from: b  reason: collision with root package name */
    private final String f7079b;

    /* renamed from: c  reason: collision with root package name */
    private final String f7080c;

    /* renamed from: d  reason: collision with root package name */
    private final String f7081d;
    private final String e;
    private final String f;
    private final String g;

    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private String f7082a;

        /* renamed from: b  reason: collision with root package name */
        private String f7083b;

        /* renamed from: c  reason: collision with root package name */
        private String f7084c;

        /* renamed from: d  reason: collision with root package name */
        private String f7085d;
        private String e;
        private String f;
        private String g;

        public b() {
        }

        @NonNull
        public b a(@NonNull String str) {
            this.f7082a = a0.a(str, (Object) "ApiKey must be set.");
            return this;
        }

        @NonNull
        public b b(@NonNull String str) {
            this.f7083b = a0.a(str, (Object) "ApplicationId must be set.");
            return this;
        }

        @NonNull
        public b c(@Nullable String str) {
            this.f7084c = str;
            return this;
        }

        @NonNull
        @KeepForSdk
        public b d(@Nullable String str) {
            this.f7085d = str;
            return this;
        }

        @NonNull
        public b e(@Nullable String str) {
            this.e = str;
            return this;
        }

        @NonNull
        public b f(@Nullable String str) {
            this.g = str;
            return this;
        }

        @NonNull
        public b g(@Nullable String str) {
            this.f = str;
            return this;
        }

        public b(@NonNull h hVar) {
            this.f7083b = hVar.f7079b;
            this.f7082a = hVar.f7078a;
            this.f7084c = hVar.f7080c;
            this.f7085d = hVar.f7081d;
            this.e = hVar.e;
            this.f = hVar.f;
            this.g = hVar.g;
        }

        @NonNull
        public h a() {
            return new h(this.f7083b, this.f7082a, this.f7084c, this.f7085d, this.e, this.f, this.g);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return y.a(this.f7079b, hVar.f7079b) && y.a(this.f7078a, hVar.f7078a) && y.a(this.f7080c, hVar.f7080c) && y.a(this.f7081d, hVar.f7081d) && y.a(this.e, hVar.e) && y.a(this.f, hVar.f) && y.a(this.g, hVar.g);
    }

    public int hashCode() {
        return y.a(this.f7079b, this.f7078a, this.f7080c, this.f7081d, this.e, this.f, this.g);
    }

    public String toString() {
        return y.a(this).a("applicationId", this.f7079b).a("apiKey", this.f7078a).a("databaseUrl", this.f7080c).a("gcmSenderId", this.e).a("storageBucket", this.f).a("projectId", this.g).toString();
    }

    private h(@NonNull String str, @NonNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        a0.b(!com.google.android.gms.common.util.a0.b(str), "ApplicationId must be set.");
        this.f7079b = str;
        this.f7078a = str2;
        this.f7080c = str3;
        this.f7081d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
    }

    @Nullable
    public static h a(@NonNull Context context) {
        f0 f0Var = new f0(context);
        String a2 = f0Var.a(i);
        if (TextUtils.isEmpty(a2)) {
            return null;
        }
        return new h(a2, f0Var.a(h), f0Var.a(j), f0Var.a(k), f0Var.a(l), f0Var.a(m), f0Var.a(n));
    }

    @NonNull
    public String b() {
        return this.f7079b;
    }

    @Nullable
    public String c() {
        return this.f7080c;
    }

    @Nullable
    @KeepForSdk
    public String d() {
        return this.f7081d;
    }

    @Nullable
    public String e() {
        return this.e;
    }

    @Nullable
    public String f() {
        return this.g;
    }

    @Nullable
    public String g() {
        return this.f;
    }

    @NonNull
    public String a() {
        return this.f7078a;
    }
}
