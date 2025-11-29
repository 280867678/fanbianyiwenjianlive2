package com.google.android.gms.measurement.p219a;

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
import com.google.android.gms.internal.measurement.C3781mi;
import com.google.android.gms.measurement.internal.AbstractC4013gc;
import com.google.android.gms.measurement.internal.AbstractC4017gg;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
@KeepForSdk
/* renamed from: com.google.android.gms.measurement.a.a */
/* loaded from: classes.dex */
public class C3839a {

    /* renamed from: a */
    private final C3781mi f22648a;

    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
    @KeepForSdk
    /* renamed from: com.google.android.gms.measurement.a.a$a */
    /* loaded from: classes.dex */
    public static final class C3840a {
        @KeepForSdk

        /* renamed from: a */
        public static final String f22649a = "origin";
        @KeepForSdk

        /* renamed from: b */
        public static final String f22650b = "name";
        @KeepForSdk

        /* renamed from: c */
        public static final String f22651c = "value";
        @KeepForSdk

        /* renamed from: d */
        public static final String f22652d = "trigger_event_name";
        @KeepForSdk

        /* renamed from: e */
        public static final String f22653e = "trigger_timeout";
        @KeepForSdk

        /* renamed from: f */
        public static final String f22654f = "timed_out_event_name";
        @KeepForSdk

        /* renamed from: g */
        public static final String f22655g = "timed_out_event_params";
        @KeepForSdk

        /* renamed from: h */
        public static final String f22656h = "triggered_event_name";
        @KeepForSdk

        /* renamed from: i */
        public static final String f22657i = "triggered_event_params";
        @KeepForSdk

        /* renamed from: j */
        public static final String f22658j = "time_to_live";
        @KeepForSdk

        /* renamed from: k */
        public static final String f22659k = "expired_event_name";
        @KeepForSdk

        /* renamed from: l */
        public static final String f22660l = "expired_event_params";
        @KeepForSdk

        /* renamed from: m */
        public static final String f22661m = "creation_timestamp";
        @KeepForSdk

        /* renamed from: n */
        public static final String f22662n = "active";
        @KeepForSdk

        /* renamed from: o */
        public static final String f22663o = "triggered_timestamp";

        private C3840a() {
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: com.google.android.gms.measurement.a.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC3841b extends AbstractC4013gc {
        @Override // com.google.android.gms.measurement.internal.AbstractC4013gc
        @ShowFirstParty
        @KeepForSdk
        @WorkerThread
        /* renamed from: a */
        void mo18790a(String str, String str2, Bundle bundle, long j);
    }

    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: com.google.android.gms.measurement.a.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC3842c extends AbstractC4017gg {
        @Override // com.google.android.gms.measurement.internal.AbstractC4017gg
        @ShowFirstParty
        @KeepForSdk
        @WorkerThread
        /* renamed from: a */
        void mo16818a(String str, String str2, Bundle bundle, long j);
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WAKE_LOCK"})
    @KeepForSdk
    /* renamed from: a */
    public static C3839a m19159a(@NonNull Context context) {
        return C3781mi.m19888a(context).m19893a();
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WAKE_LOCK"})
    @KeepForSdk
    /* renamed from: a */
    public static C3839a m19158a(@NonNull Context context, @NonNull String str, @NonNull String str2, @NonNull String str3, Bundle bundle) {
        return C3781mi.m19886a(context, str, str2, str3, bundle).m19893a();
    }

    public C3839a(C3781mi miVar) {
        this.f22648a = miVar;
    }

    @KeepForSdk
    /* renamed from: a */
    public void m19148a(boolean z) {
        this.f22648a.m19863a(z);
    }

    @KeepForSdk
    /* renamed from: a */
    public void m19152a(String str, String str2, Bundle bundle) {
        this.f22648a.m19869a(str, str2, bundle);
    }

    @KeepForSdk
    /* renamed from: a */
    public void m19151a(String str, String str2, Bundle bundle, long j) {
        this.f22648a.m19868a(str, str2, bundle, j);
    }

    @KeepForSdk
    /* renamed from: a */
    public void m19150a(String str, String str2, Object obj) {
        this.f22648a.m19866a(str, str2, obj);
    }

    @KeepForSdk
    @WorkerThread
    /* renamed from: a */
    public Map<String, Object> m19149a(@Nullable String str, @Nullable @Size(max = 24, min = 1) String str2, boolean z) {
        return this.f22648a.m19864a(str, str2, z);
    }

    @KeepForSdk
    /* renamed from: a */
    public void m19157a(@NonNull Bundle bundle) {
        this.f22648a.m19884a(bundle);
    }

    @KeepForSdk
    /* renamed from: b */
    public void m19143b(@NonNull @Size(max = 24, min = 1) String str, @Nullable String str2, @Nullable Bundle bundle) {
        this.f22648a.m19855b(str, str2, bundle);
    }

    @KeepForSdk
    @WorkerThread
    /* renamed from: a */
    public List<Bundle> m19153a(@Nullable String str, @Nullable @Size(max = 23, min = 1) String str2) {
        return this.f22648a.m19856b(str, str2);
    }

    @Nullable
    @KeepForSdk
    /* renamed from: a */
    public String m19161a() {
        return this.f22648a.m19842f();
    }

    @Nullable
    @KeepForSdk
    /* renamed from: b */
    public String m19147b() {
        return this.f22648a.m19840g();
    }

    @Nullable
    @KeepForSdk
    /* renamed from: c */
    public String m19142c() {
        return this.f22648a.m19848d();
    }

    @Nullable
    @KeepForSdk
    /* renamed from: d */
    public String m19139d() {
        return this.f22648a.m19853c();
    }

    @KeepForSdk
    /* renamed from: e */
    public long m19138e() {
        return this.f22648a.m19844e();
    }

    @KeepForSdk
    /* renamed from: a */
    public void m19154a(@NonNull @Size(min = 1) String str) {
        this.f22648a.m19857b(str);
    }

    @KeepForSdk
    /* renamed from: b */
    public void m19144b(@NonNull @Size(min = 1) String str) {
        this.f22648a.m19850c(str);
    }

    @ShowFirstParty
    @KeepForSdk
    @WorkerThread
    /* renamed from: a */
    public void m19156a(AbstractC3841b bVar) {
        this.f22648a.m19875a(bVar);
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: a */
    public void m19155a(AbstractC3842c cVar) {
        this.f22648a.m19874a(cVar);
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: b */
    public void m19145b(AbstractC3842c cVar) {
        this.f22648a.m19858b(cVar);
    }

    @KeepForSdk
    /* renamed from: b */
    public Bundle m19146b(Bundle bundle) {
        return this.f22648a.m19883a(bundle, true);
    }

    @KeepForSdk
    /* renamed from: c */
    public void m19141c(Bundle bundle) {
        this.f22648a.m19883a(bundle, false);
    }

    @KeepForSdk
    @WorkerThread
    /* renamed from: c */
    public int m19140c(@NonNull @Size(min = 1) String str) {
        return this.f22648a.m19845d(str);
    }

    @KeepForSdk
    /* renamed from: a */
    public void m19160a(@NonNull Activity activity, @Nullable @Size(max = 36, min = 1) String str, @Nullable @Size(max = 36, min = 1) String str2) {
        this.f22648a.m19889a(activity, str, str2);
    }

    @KeepForSdk
    /* renamed from: f */
    public String m19137f() {
        return this.f22648a.m19836i();
    }
}
