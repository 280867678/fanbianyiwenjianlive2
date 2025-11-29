package com.google.android.gms.measurement.a;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import androidx.annotation.Size;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.internal.measurement.ic;
import com.google.android.gms.measurement.internal.c6;
import com.google.android.gms.measurement.internal.g6;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
@KeepForSdk
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final ic f6408a;

    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
    @KeepForSdk
    /* renamed from: com.google.android.gms.measurement.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0232a {
        @KeepForSdk

        /* renamed from: a  reason: collision with root package name */
        public static final String f6409a = "origin";
        @KeepForSdk

        /* renamed from: b  reason: collision with root package name */
        public static final String f6410b = "name";
        @KeepForSdk

        /* renamed from: c  reason: collision with root package name */
        public static final String f6411c = "value";
        @KeepForSdk

        /* renamed from: d  reason: collision with root package name */
        public static final String f6412d = "trigger_event_name";
        @KeepForSdk
        public static final String e = "trigger_timeout";
        @KeepForSdk
        public static final String f = "timed_out_event_name";
        @KeepForSdk
        public static final String g = "timed_out_event_params";
        @KeepForSdk
        public static final String h = "triggered_event_name";
        @KeepForSdk
        public static final String i = "triggered_event_params";
        @KeepForSdk
        public static final String j = "time_to_live";
        @KeepForSdk
        public static final String k = "expired_event_name";
        @KeepForSdk
        public static final String l = "expired_event_params";
        @KeepForSdk
        public static final String m = "creation_timestamp";
        @KeepForSdk
        public static final String n = "active";
        @KeepForSdk
        public static final String o = "triggered_timestamp";

        private C0232a() {
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
    @ShowFirstParty
    @KeepForSdk
    /* loaded from: classes.dex */
    public interface b extends c6 {
        @Override // com.google.android.gms.measurement.internal.c6
        @ShowFirstParty
        @KeepForSdk
        @WorkerThread
        void a(String str, String str2, Bundle bundle, long j);
    }

    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
    @ShowFirstParty
    @KeepForSdk
    /* loaded from: classes.dex */
    public interface c extends g6 {
        @Override // com.google.android.gms.measurement.internal.g6
        @ShowFirstParty
        @KeepForSdk
        @WorkerThread
        void a(String str, String str2, Bundle bundle, long j);
    }

    public a(ic icVar) {
        this.f6408a = icVar;
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WAKE_LOCK"})
    @KeepForSdk
    public static a a(@NonNull Context context) {
        return ic.a(context).a();
    }

    @KeepForSdk
    public void b(String str, String str2, Bundle bundle) {
        this.f6408a.a(str, str2, bundle);
    }

    @KeepForSdk
    public void c(@NonNull Bundle bundle) {
        this.f6408a.a(bundle);
    }

    @Nullable
    @KeepForSdk
    public String d() {
        return this.f6408a.g();
    }

    @Nullable
    @KeepForSdk
    public String e() {
        return this.f6408a.f();
    }

    @Nullable
    @KeepForSdk
    public String f() {
        return this.f6408a.c();
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WAKE_LOCK"})
    @KeepForSdk
    public static a a(@NonNull Context context, @NonNull String str, @NonNull String str2, @NonNull String str3, Bundle bundle) {
        return ic.a(context, str, str2, str3, bundle).a();
    }

    @KeepForSdk
    public void b(@NonNull @Size(min = 1) String str) {
        this.f6408a.c(str);
    }

    @Nullable
    @KeepForSdk
    public String c() {
        return this.f6408a.d();
    }

    @ShowFirstParty
    @KeepForSdk
    public void b(c cVar) {
        this.f6408a.b(cVar);
    }

    @KeepForSdk
    @WorkerThread
    public int c(@NonNull @Size(min = 1) String str) {
        return this.f6408a.d(str);
    }

    @KeepForSdk
    public void a(boolean z) {
        this.f6408a.a(z);
    }

    @KeepForSdk
    public Bundle b(Bundle bundle) {
        return this.f6408a.a(bundle, true);
    }

    @KeepForSdk
    public void a(String str, String str2, Bundle bundle, long j) {
        this.f6408a.a(str, str2, bundle, j);
    }

    @KeepForSdk
    public String b() {
        return this.f6408a.i();
    }

    @KeepForSdk
    public void a(String str, String str2, Object obj) {
        this.f6408a.a(str, str2, obj);
    }

    @KeepForSdk
    @WorkerThread
    public Map<String, Object> a(@Nullable String str, @Nullable @Size(max = 24, min = 1) String str2, boolean z) {
        return this.f6408a.a(str, str2, z);
    }

    @KeepForSdk
    public void a(@NonNull @Size(max = 24, min = 1) String str, @Nullable String str2, @Nullable Bundle bundle) {
        this.f6408a.b(str, str2, bundle);
    }

    @KeepForSdk
    @WorkerThread
    public List<Bundle> a(@Nullable String str, @Nullable @Size(max = 23, min = 1) String str2) {
        return this.f6408a.b(str, str2);
    }

    @KeepForSdk
    public long a() {
        return this.f6408a.e();
    }

    @KeepForSdk
    public void a(@NonNull @Size(min = 1) String str) {
        this.f6408a.b(str);
    }

    @ShowFirstParty
    @KeepForSdk
    @WorkerThread
    public void a(b bVar) {
        this.f6408a.a(bVar);
    }

    @ShowFirstParty
    @KeepForSdk
    public void a(c cVar) {
        this.f6408a.a(cVar);
    }

    @KeepForSdk
    public void a(Bundle bundle) {
        this.f6408a.a(bundle, false);
    }

    @KeepForSdk
    public void a(@NonNull Activity activity, @Nullable @Size(max = 36, min = 1) String str, @Nullable @Size(max = 36, min = 1) String str2) {
        this.f6408a.a(activity, str, str2);
    }
}
