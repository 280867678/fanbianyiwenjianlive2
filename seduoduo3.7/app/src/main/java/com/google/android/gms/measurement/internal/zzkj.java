package com.google.android.gms.measurement.internal;

import android.app.ActivityManager;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzmn;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzkj {

    /* renamed from: a */
    public final /* synthetic */ zzkb f21896a;

    public zzkj(zzkb zzkbVar) {
        this.f21896a = zzkbVar;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22153a() {
        this.f21896a.mo22342c();
        if (this.f21896a.m22338k().m22486a(this.f21896a.mo22132a().mo24756b())) {
            this.f21896a.m22338k().f21446s.m22465a(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                this.f21896a.mo22086h().m22590A().m22567a("Detected application was in foreground");
                m22151b(this.f21896a.mo22132a().mo24756b(), false);
            }
        }
    }

    @VisibleForTesting
    @WorkerThread
    /* renamed from: b */
    public final void m22151b(long j, boolean z) {
        this.f21896a.mo22342c();
        if (this.f21896a.f21601a.m22387c()) {
            this.f21896a.m22338k().f21449v.m22459a(j);
            this.f21896a.mo22086h().m22590A().m22566a("Session started, time", Long.valueOf(this.f21896a.mo22132a().mo24757a()));
            Long valueOf = Long.valueOf(j / 1000);
            this.f21896a.m22632o().m22292a("auto", "_sid", valueOf, j);
            this.f21896a.m22338k().f21446s.m22465a(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", valueOf.longValue());
            if (this.f21896a.m22337l().m21929a(zzat.f21194na) && z) {
                bundle.putLong("_aib", 1L);
            }
            this.f21896a.m22632o().m22297a("auto", "_s", j, bundle);
            if (zzmn.m22982a() && this.f21896a.m22337l().m21929a(zzat.f21204sa)) {
                String a = this.f21896a.m22338k().f21427A.m22455a();
                if (!TextUtils.isEmpty(a)) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("_ffr", a);
                    this.f21896a.m22632o().m22297a("auto", "_ssr", j, bundle2);
                }
            }
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22152a(long j, boolean z) {
        this.f21896a.mo22342c();
        this.f21896a.m22176A();
        if (this.f21896a.m22338k().m22486a(j)) {
            this.f21896a.m22338k().f21446s.m22465a(true);
        }
        this.f21896a.m22338k().f21449v.m22459a(j);
        if (this.f21896a.m22338k().f21446s.m22466a()) {
            m22151b(j, z);
        }
    }
}
