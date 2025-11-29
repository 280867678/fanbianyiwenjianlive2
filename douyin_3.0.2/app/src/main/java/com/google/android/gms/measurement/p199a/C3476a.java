package com.google.android.gms.measurement.p199a;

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
import com.google.android.gms.internal.measurement.C3418mi;
import com.google.android.gms.measurement.internal.AbstractC3650gc;
import com.google.android.gms.measurement.internal.AbstractC3654gg;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
@KeepForSdk
/* renamed from: com.google.android.gms.measurement.a.a */
/* loaded from: classes.dex */
public class C3476a {

    /* renamed from: a */
    private final C3418mi f20622a;

    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
    @KeepForSdk
    /* renamed from: com.google.android.gms.measurement.a.a$a */
    /* loaded from: classes.dex */
    public static final class C3477a {
        @KeepForSdk

        /* renamed from: a */
        public static final String f20623a = "origin";
        @KeepForSdk

        /* renamed from: b */
        public static final String f20624b = "name";
        @KeepForSdk

        /* renamed from: c */
        public static final String f20625c = "value";
        @KeepForSdk

        /* renamed from: d */
        public static final String f20626d = "trigger_event_name";
        @KeepForSdk

        /* renamed from: e */
        public static final String f20627e = "trigger_timeout";
        @KeepForSdk

        /* renamed from: f */
        public static final String f20628f = "timed_out_event_name";
        @KeepForSdk

        /* renamed from: g */
        public static final String f20629g = "timed_out_event_params";
        @KeepForSdk

        /* renamed from: h */
        public static final String f20630h = "triggered_event_name";
        @KeepForSdk

        /* renamed from: i */
        public static final String f20631i = "triggered_event_params";
        @KeepForSdk

        /* renamed from: j */
        public static final String f20632j = "time_to_live";
        @KeepForSdk

        /* renamed from: k */
        public static final String f20633k = "expired_event_name";
        @KeepForSdk

        /* renamed from: l */
        public static final String f20634l = "expired_event_params";
        @KeepForSdk

        /* renamed from: m */
        public static final String f20635m = "creation_timestamp";
        @KeepForSdk

        /* renamed from: n */
        public static final String f20636n = "active";
        @KeepForSdk

        /* renamed from: o */
        public static final String f20637o = "triggered_timestamp";

        private C3477a() {
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: com.google.android.gms.measurement.a.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC3478b extends AbstractC3650gc {
        @Override // com.google.android.gms.measurement.internal.AbstractC3650gc
        @ShowFirstParty
        @KeepForSdk
        @WorkerThread
        /* renamed from: a */
        void mo16205a(String str, String str2, Bundle bundle, long j);
    }

    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: com.google.android.gms.measurement.a.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC3479c extends AbstractC3654gg {
        @Override // com.google.android.gms.measurement.internal.AbstractC3654gg
        @ShowFirstParty
        @KeepForSdk
        @WorkerThread
        /* renamed from: a */
        void mo14233a(String str, String str2, Bundle bundle, long j);
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WAKE_LOCK"})
    @KeepForSdk
    /* renamed from: a */
    public static C3476a m16574a(@NonNull Context context) {
        return C3418mi.m17303a(context).m17308a();
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WAKE_LOCK"})
    @KeepForSdk
    /* renamed from: a */
    public static C3476a m16573a(@NonNull Context context, @NonNull String str, @NonNull String str2, @NonNull String str3, Bundle bundle) {
        return C3418mi.m17301a(context, str, str2, str3, bundle).m17308a();
    }

    public C3476a(C3418mi miVar) {
        this.f20622a = miVar;
    }

    @KeepForSdk
    /* renamed from: a */
    public void m16563a(boolean z) {
        this.f20622a.m17278a(z);
    }

    @KeepForSdk
    /* renamed from: a */
    public void m16567a(String str, String str2, Bundle bundle) {
        this.f20622a.m17284a(str, str2, bundle);
    }

    @KeepForSdk
    /* renamed from: a */
    public void m16566a(String str, String str2, Bundle bundle, long j) {
        this.f20622a.m17283a(str, str2, bundle, j);
    }

    @KeepForSdk
    /* renamed from: a */
    public void m16565a(String str, String str2, Object obj) {
        this.f20622a.m17281a(str, str2, obj);
    }

    @KeepForSdk
    @WorkerThread
    /* renamed from: a */
    public Map<String, Object> m16564a(@Nullable String str, @Nullable @Size(max = 24, min = 1) String str2, boolean z) {
        return this.f20622a.m17279a(str, str2, z);
    }

    @KeepForSdk
    /* renamed from: a */
    public void m16572a(@NonNull Bundle bundle) {
        this.f20622a.m17299a(bundle);
    }

    @KeepForSdk
    /* renamed from: b */
    public void m16558b(@NonNull @Size(max = 24, min = 1) String str, @Nullable String str2, @Nullable Bundle bundle) {
        this.f20622a.m17270b(str, str2, bundle);
    }

    @KeepForSdk
    @WorkerThread
    /* renamed from: a */
    public List<Bundle> m16568a(@Nullable String str, @Nullable @Size(max = 23, min = 1) String str2) {
        return this.f20622a.m17271b(str, str2);
    }

    @Nullable
    @KeepForSdk
    /* renamed from: a */
    public String m16576a() {
        return this.f20622a.m17257f();
    }

    @Nullable
    @KeepForSdk
    /* renamed from: b */
    public String m16562b() {
        return this.f20622a.m17255g();
    }

    @Nullable
    @KeepForSdk
    /* renamed from: c */
    public String m16557c() {
        return this.f20622a.m17263d();
    }

    @Nullable
    @KeepForSdk
    /* renamed from: d */
    public String m16554d() {
        return this.f20622a.m17268c();
    }

    @KeepForSdk
    /* renamed from: e */
    public long m16553e() {
        return this.f20622a.m17259e();
    }

    @KeepForSdk
    /* renamed from: a */
    public void m16569a(@NonNull @Size(min = 1) String str) {
        this.f20622a.m17272b(str);
    }

    @KeepForSdk
    /* renamed from: b */
    public void m16559b(@NonNull @Size(min = 1) String str) {
        this.f20622a.m17265c(str);
    }

    @ShowFirstParty
    @KeepForSdk
    @WorkerThread
    /* renamed from: a */
    public void m16571a(AbstractC3478b bVar) {
        this.f20622a.m17290a(bVar);
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: a */
    public void m16570a(AbstractC3479c cVar) {
        this.f20622a.m17289a(cVar);
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: b */
    public void m16560b(AbstractC3479c cVar) {
        this.f20622a.m17273b(cVar);
    }

    @KeepForSdk
    /* renamed from: b */
    public Bundle m16561b(Bundle bundle) {
        return this.f20622a.m17298a(bundle, true);
    }

    @KeepForSdk
    /* renamed from: c */
    public void m16556c(Bundle bundle) {
        this.f20622a.m17298a(bundle, false);
    }

    @KeepForSdk
    @WorkerThread
    /* renamed from: c */
    public int m16555c(@NonNull @Size(min = 1) String str) {
        return this.f20622a.m17260d(str);
    }

    @KeepForSdk
    /* renamed from: a */
    public void m16575a(@NonNull Activity activity, @Nullable @Size(max = 36, min = 1) String str, @Nullable @Size(max = 36, min = 1) String str2) {
        this.f20622a.m17304a(activity, str, str2);
    }

    @KeepForSdk
    /* renamed from: f */
    public String m16552f() {
        return this.f20622a.m17251i();
    }
}
