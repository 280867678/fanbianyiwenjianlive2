package com.google.firebase;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.C3164af;
import com.google.android.gms.common.internal.C3262y;
import com.google.android.gms.common.util.C3308aa;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* renamed from: com.google.firebase.h */
/* loaded from: classes2.dex */
public final class C4446h {

    /* renamed from: a */
    private static final String f25120a = "google_api_key";

    /* renamed from: b */
    private static final String f25121b = "google_app_id";

    /* renamed from: c */
    private static final String f25122c = "firebase_database_url";

    /* renamed from: d */
    private static final String f25123d = "ga_trackingId";

    /* renamed from: e */
    private static final String f25124e = "gcm_defaultSenderId";

    /* renamed from: f */
    private static final String f25125f = "google_storage_bucket";

    /* renamed from: g */
    private static final String f25126g = "project_id";

    /* renamed from: h */
    private final String f25127h;

    /* renamed from: i */
    private final String f25128i;

    /* renamed from: j */
    private final String f25129j;

    /* renamed from: k */
    private final String f25130k;

    /* renamed from: l */
    private final String f25131l;

    /* renamed from: m */
    private final String f25132m;

    /* renamed from: n */
    private final String f25133n;

    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    /* renamed from: com.google.firebase.h$a */
    /* loaded from: classes2.dex */
    public static final class C4448a {

        /* renamed from: a */
        private String f25134a;

        /* renamed from: b */
        private String f25135b;

        /* renamed from: c */
        private String f25136c;

        /* renamed from: d */
        private String f25137d;

        /* renamed from: e */
        private String f25138e;

        /* renamed from: f */
        private String f25139f;

        /* renamed from: g */
        private String f25140g;

        public C4448a() {
        }

        public C4448a(@NonNull C4446h hVar) {
            this.f25135b = hVar.f25128i;
            this.f25134a = hVar.f25127h;
            this.f25136c = hVar.f25129j;
            this.f25137d = hVar.f25130k;
            this.f25138e = hVar.f25131l;
            this.f25139f = hVar.f25132m;
            this.f25140g = hVar.f25133n;
        }

        @NonNull
        /* renamed from: a */
        public C4448a m16661a(@NonNull String str) {
            this.f25134a = C3156aa.m21632a(str, (Object) "ApiKey must be set.");
            return this;
        }

        @NonNull
        /* renamed from: b */
        public C4448a m16660b(@NonNull String str) {
            this.f25135b = C3156aa.m21632a(str, (Object) "ApplicationId must be set.");
            return this;
        }

        @NonNull
        /* renamed from: c */
        public C4448a m16659c(@Nullable String str) {
            this.f25136c = str;
            return this;
        }

        @NonNull
        @KeepForSdk
        /* renamed from: d */
        public C4448a m16658d(@Nullable String str) {
            this.f25137d = str;
            return this;
        }

        @NonNull
        /* renamed from: e */
        public C4448a m16657e(@Nullable String str) {
            this.f25138e = str;
            return this;
        }

        @NonNull
        /* renamed from: f */
        public C4448a m16656f(@Nullable String str) {
            this.f25139f = str;
            return this;
        }

        @NonNull
        /* renamed from: g */
        public C4448a m16655g(@Nullable String str) {
            this.f25140g = str;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C4446h m16662a() {
            return new C4446h(this.f25135b, this.f25134a, this.f25136c, this.f25137d, this.f25138e, this.f25139f, this.f25140g);
        }
    }

    private C4446h(@NonNull String str, @NonNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        C3156aa.m21630a(!C3308aa.m21100b(str), "ApplicationId must be set.");
        this.f25128i = str;
        this.f25127h = str2;
        this.f25129j = str3;
        this.f25130k = str4;
        this.f25131l = str5;
        this.f25132m = str6;
        this.f25133n = str7;
    }

    @Nullable
    /* renamed from: a */
    public static C4446h m16676a(@NonNull Context context) {
        C3164af afVar = new C3164af(context);
        String a = afVar.m21619a(f25121b);
        if (TextUtils.isEmpty(a)) {
            return null;
        }
        return new C4446h(a, afVar.m21619a(f25120a), afVar.m21619a(f25122c), afVar.m21619a(f25123d), afVar.m21619a(f25124e), afVar.m21619a(f25125f), afVar.m21619a(f25126g));
    }

    @NonNull
    /* renamed from: a */
    public String m16677a() {
        return this.f25127h;
    }

    @NonNull
    /* renamed from: b */
    public String m16674b() {
        return this.f25128i;
    }

    @Nullable
    /* renamed from: c */
    public String m16672c() {
        return this.f25129j;
    }

    @Nullable
    @KeepForSdk
    /* renamed from: d */
    public String m16670d() {
        return this.f25130k;
    }

    @Nullable
    /* renamed from: e */
    public String m16668e() {
        return this.f25131l;
    }

    @Nullable
    /* renamed from: f */
    public String m16666f() {
        return this.f25132m;
    }

    @Nullable
    /* renamed from: g */
    public String m16664g() {
        return this.f25133n;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C4446h)) {
            return false;
        }
        C4446h hVar = (C4446h) obj;
        return C3262y.m21261a(this.f25128i, hVar.f25128i) && C3262y.m21261a(this.f25127h, hVar.f25127h) && C3262y.m21261a(this.f25129j, hVar.f25129j) && C3262y.m21261a(this.f25130k, hVar.f25130k) && C3262y.m21261a(this.f25131l, hVar.f25131l) && C3262y.m21261a(this.f25132m, hVar.f25132m) && C3262y.m21261a(this.f25133n, hVar.f25133n);
    }

    public int hashCode() {
        return C3262y.m21260a(this.f25128i, this.f25127h, this.f25129j, this.f25130k, this.f25131l, this.f25132m, this.f25133n);
    }

    public String toString() {
        return C3262y.m21262a(this).m21259a("applicationId", this.f25128i).m21259a("apiKey", this.f25127h).m21259a("databaseUrl", this.f25129j).m21259a("gcmSenderId", this.f25131l).m21259a("storageBucket", this.f25132m).m21259a("projectId", this.f25133n).toString();
    }
}
