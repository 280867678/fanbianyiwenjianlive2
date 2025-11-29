package com.google.firebase;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.StringResourceValueReader;
import com.google.android.gms.common.util.Strings;

/* loaded from: classes2.dex */
public final class FirebaseOptions {

    /* renamed from: a */
    public final String f26725a;

    /* renamed from: b */
    public final String f26726b;

    /* renamed from: c */
    public final String f26727c;

    /* renamed from: d */
    public final String f26728d;

    /* renamed from: e */
    public final String f26729e;

    /* renamed from: f */
    public final String f26730f;

    /* renamed from: g */
    public final String f26731g;

    /* loaded from: classes2.dex */
    public static final class Builder {
    }

    public FirebaseOptions(@NonNull String str, @NonNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        Preconditions.m24849b(!Strings.m24734a(str), "ApplicationId must be set.");
        this.f26726b = str;
        this.f26725a = str2;
        this.f26727c = str3;
        this.f26728d = str4;
        this.f26729e = str5;
        this.f26730f = str6;
        this.f26731g = str7;
    }

    @Nullable
    /* renamed from: a */
    public static FirebaseOptions m16668a(@NonNull Context context) {
        StringResourceValueReader stringResourceValueReader = new StringResourceValueReader(context);
        String a = stringResourceValueReader.m24847a("google_app_id");
        if (TextUtils.isEmpty(a)) {
            return null;
        }
        return new FirebaseOptions(a, stringResourceValueReader.m24847a("google_api_key"), stringResourceValueReader.m24847a("firebase_database_url"), stringResourceValueReader.m24847a("ga_trackingId"), stringResourceValueReader.m24847a("gcm_defaultSenderId"), stringResourceValueReader.m24847a("google_storage_bucket"), stringResourceValueReader.m24847a("project_id"));
    }

    @NonNull
    /* renamed from: b */
    public String m16667b() {
        return this.f26726b;
    }

    @Nullable
    /* renamed from: c */
    public String m16666c() {
        return this.f26729e;
    }

    @Nullable
    /* renamed from: d */
    public String m16665d() {
        return this.f26731g;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FirebaseOptions)) {
            return false;
        }
        FirebaseOptions firebaseOptions = (FirebaseOptions) obj;
        return Objects.m24863a(this.f26726b, firebaseOptions.f26726b) && Objects.m24863a(this.f26725a, firebaseOptions.f26725a) && Objects.m24863a(this.f26727c, firebaseOptions.f26727c) && Objects.m24863a(this.f26728d, firebaseOptions.f26728d) && Objects.m24863a(this.f26729e, firebaseOptions.f26729e) && Objects.m24863a(this.f26730f, firebaseOptions.f26730f) && Objects.m24863a(this.f26731g, firebaseOptions.f26731g);
    }

    public int hashCode() {
        return Objects.m24862a(this.f26726b, this.f26725a, this.f26727c, this.f26728d, this.f26729e, this.f26730f, this.f26731g);
    }

    public String toString() {
        return Objects.m24864a(this).m24861a("applicationId", this.f26726b).m24861a("apiKey", this.f26725a).m24861a("databaseUrl", this.f26727c).m24861a("gcmSenderId", this.f26729e).m24861a("storageBucket", this.f26730f).m24861a("projectId", this.f26731g).toString();
    }

    @NonNull
    /* renamed from: a */
    public String m16669a() {
        return this.f26725a;
    }
}
