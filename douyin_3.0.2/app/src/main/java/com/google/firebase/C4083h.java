package com.google.firebase;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.C2801af;
import com.google.android.gms.common.internal.C2899y;
import com.google.android.gms.common.util.C2945aa;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* renamed from: com.google.firebase.h */
/* loaded from: classes.dex */
public final class C4083h {

    /* renamed from: a */
    private static final String f23094a = "google_api_key";

    /* renamed from: b */
    private static final String f23095b = "google_app_id";

    /* renamed from: c */
    private static final String f23096c = "firebase_database_url";

    /* renamed from: d */
    private static final String f23097d = "ga_trackingId";

    /* renamed from: e */
    private static final String f23098e = "gcm_defaultSenderId";

    /* renamed from: f */
    private static final String f23099f = "google_storage_bucket";

    /* renamed from: g */
    private static final String f23100g = "project_id";

    /* renamed from: h */
    private final String f23101h;

    /* renamed from: i */
    private final String f23102i;

    /* renamed from: j */
    private final String f23103j;

    /* renamed from: k */
    private final String f23104k;

    /* renamed from: l */
    private final String f23105l;

    /* renamed from: m */
    private final String f23106m;

    /* renamed from: n */
    private final String f23107n;

    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    /* renamed from: com.google.firebase.h$a */
    /* loaded from: classes.dex */
    public static final class C4085a {

        /* renamed from: a */
        private String f23108a;

        /* renamed from: b */
        private String f23109b;

        /* renamed from: c */
        private String f23110c;

        /* renamed from: d */
        private String f23111d;

        /* renamed from: e */
        private String f23112e;

        /* renamed from: f */
        private String f23113f;

        /* renamed from: g */
        private String f23114g;

        public C4085a() {
        }

        public C4085a(@NonNull C4083h hVar) {
            this.f23109b = hVar.f23102i;
            this.f23108a = hVar.f23101h;
            this.f23110c = hVar.f23103j;
            this.f23111d = hVar.f23104k;
            this.f23112e = hVar.f23105l;
            this.f23113f = hVar.f23106m;
            this.f23114g = hVar.f23107n;
        }

        @NonNull
        /* renamed from: a */
        public C4085a m14076a(@NonNull String str) {
            this.f23108a = C2793aa.m19047a(str, (Object) "ApiKey must be set.");
            return this;
        }

        @NonNull
        /* renamed from: b */
        public C4085a m14075b(@NonNull String str) {
            this.f23109b = C2793aa.m19047a(str, (Object) "ApplicationId must be set.");
            return this;
        }

        @NonNull
        /* renamed from: c */
        public C4085a m14074c(@Nullable String str) {
            this.f23110c = str;
            return this;
        }

        @NonNull
        @KeepForSdk
        /* renamed from: d */
        public C4085a m14073d(@Nullable String str) {
            this.f23111d = str;
            return this;
        }

        @NonNull
        /* renamed from: e */
        public C4085a m14072e(@Nullable String str) {
            this.f23112e = str;
            return this;
        }

        @NonNull
        /* renamed from: f */
        public C4085a m14071f(@Nullable String str) {
            this.f23113f = str;
            return this;
        }

        @NonNull
        /* renamed from: g */
        public C4085a m14070g(@Nullable String str) {
            this.f23114g = str;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C4083h m14077a() {
            return new C4083h(this.f23109b, this.f23108a, this.f23110c, this.f23111d, this.f23112e, this.f23113f, this.f23114g);
        }
    }

    private C4083h(@NonNull String str, @NonNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        C2793aa.m19045a(!C2945aa.m18515b(str), "ApplicationId must be set.");
        this.f23102i = str;
        this.f23101h = str2;
        this.f23103j = str3;
        this.f23104k = str4;
        this.f23105l = str5;
        this.f23106m = str6;
        this.f23107n = str7;
    }

    @Nullable
    /* renamed from: a */
    public static C4083h m14091a(@NonNull Context context) {
        C2801af afVar = new C2801af(context);
        String a = afVar.m19034a(f23095b);
        if (TextUtils.isEmpty(a)) {
            return null;
        }
        return new C4083h(a, afVar.m19034a(f23094a), afVar.m19034a(f23096c), afVar.m19034a(f23097d), afVar.m19034a(f23098e), afVar.m19034a(f23099f), afVar.m19034a(f23100g));
    }

    @NonNull
    /* renamed from: a */
    public String m14092a() {
        return this.f23101h;
    }

    @NonNull
    /* renamed from: b */
    public String m14089b() {
        return this.f23102i;
    }

    @Nullable
    /* renamed from: c */
    public String m14087c() {
        return this.f23103j;
    }

    @Nullable
    @KeepForSdk
    /* renamed from: d */
    public String m14085d() {
        return this.f23104k;
    }

    @Nullable
    /* renamed from: e */
    public String m14083e() {
        return this.f23105l;
    }

    @Nullable
    /* renamed from: f */
    public String m14081f() {
        return this.f23106m;
    }

    @Nullable
    /* renamed from: g */
    public String m14079g() {
        return this.f23107n;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C4083h)) {
            return false;
        }
        C4083h hVar = (C4083h) obj;
        return C2899y.m18676a(this.f23102i, hVar.f23102i) && C2899y.m18676a(this.f23101h, hVar.f23101h) && C2899y.m18676a(this.f23103j, hVar.f23103j) && C2899y.m18676a(this.f23104k, hVar.f23104k) && C2899y.m18676a(this.f23105l, hVar.f23105l) && C2899y.m18676a(this.f23106m, hVar.f23106m) && C2899y.m18676a(this.f23107n, hVar.f23107n);
    }

    public int hashCode() {
        return C2899y.m18675a(this.f23102i, this.f23101h, this.f23103j, this.f23104k, this.f23105l, this.f23106m, this.f23107n);
    }

    public String toString() {
        return C2899y.m18677a(this).m18674a("applicationId", this.f23102i).m18674a("apiKey", this.f23101h).m18674a("databaseUrl", this.f23103j).m18674a("gcmSenderId", this.f23105l).m18674a("storageBucket", this.f23106m).m18674a("projectId", this.f23107n).toString();
    }
}
