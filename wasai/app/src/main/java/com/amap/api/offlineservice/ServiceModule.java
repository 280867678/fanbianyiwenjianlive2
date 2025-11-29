package com.amap.api.offlineservice;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import com.amap.api.maps.offlinemap.OfflineMapActivity;

/* renamed from: com.amap.api.offlineservice.a */
/* loaded from: classes.dex */
public abstract class ServiceModule {

    /* renamed from: a */
    protected OfflineMapActivity f12328a = null;

    /* renamed from: a */
    public abstract void mo12668a();

    /* renamed from: a */
    public abstract void mo12665a(View view);

    /* renamed from: b */
    public abstract RelativeLayout mo12663b();

    /* renamed from: c */
    public abstract void mo12662c();

    /* renamed from: e */
    public boolean mo12661e() {
        return true;
    }

    /* renamed from: f */
    public void m12660f() {
    }

    /* renamed from: g */
    public void m12659g() {
    }

    /* renamed from: h */
    public void m12658h() {
    }

    /* renamed from: i */
    public void m12657i() {
    }

    /* renamed from: a */
    public void m12664a(OfflineMapActivity offlineMapActivity) {
        this.f12328a = offlineMapActivity;
    }

    /* renamed from: a */
    public void m12666a(Bundle bundle) {
        this.f12328a.showScr();
    }

    /* renamed from: a */
    public int m12667a(float f) {
        OfflineMapActivity offlineMapActivity = this.f12328a;
        return offlineMapActivity != null ? (int) ((f * (offlineMapActivity.getResources().getDisplayMetrics().densityDpi / 160.0f)) + 0.5f) : (int) f;
    }
}
