package com.huawei.updatesdk.service.otaupdate;

import android.content.Intent;

/* renamed from: com.huawei.updatesdk.service.otaupdate.f */
/* loaded from: classes.dex */
public class C3588f {

    /* renamed from: a */
    private static final Object f16672a = new Object();

    /* renamed from: b */
    private static C3588f f16673b = null;

    /* renamed from: c */
    private AbstractC3579a f16674c;

    /* renamed from: a */
    public static C3588f m7368a() {
        C3588f fVar;
        synchronized (f16672a) {
            if (f16673b == null) {
                f16673b = new C3588f();
            }
            fVar = f16673b;
        }
        return fVar;
    }

    /* renamed from: a */
    public void m7367a(int i) {
        AbstractC3579a aVar = this.f16674c;
        if (aVar != null) {
            aVar.mo7398a(i);
        }
    }

    /* renamed from: a */
    public void m7366a(Intent intent) {
        AbstractC3579a aVar = this.f16674c;
        if (aVar != null) {
            aVar.mo7395b(intent);
        }
    }

    /* renamed from: a */
    public void m7365a(AbstractC3579a aVar) {
        this.f16674c = aVar;
    }

    /* renamed from: b */
    public void m7364b(Intent intent) {
        AbstractC3579a aVar = this.f16674c;
        if (aVar != null) {
            aVar.mo7397a(intent);
        }
    }
}
