package com.umeng.analytics.pro;

import android.content.Context;
import org.repackage.com.zui.opendeviceidlibrary.OpenDeviceId;

/* compiled from: LenovoDeviceIdSupplier.java */
/* loaded from: classes6.dex */
public class ae implements z {

    /* renamed from: a  reason: collision with root package name */
    private static final int f4958a = 1;

    /* renamed from: b  reason: collision with root package name */
    private OpenDeviceId f4959b;
    private boolean c = false;
    private boolean d = false;

    @Override // com.umeng.analytics.pro.z
    public String a(Context context) {
        if (context == null) {
            return null;
        }
        if (!this.c) {
            OpenDeviceId openDeviceId = new OpenDeviceId();
            this.f4959b = openDeviceId;
            this.d = openDeviceId.a(context, (OpenDeviceId.CallBack<String>) null) == 1;
            this.c = true;
        }
        al.a("getOAID", "isSupported", Boolean.valueOf(this.d));
        if (this.d && this.f4959b.c()) {
            return this.f4959b.a();
        }
        return null;
    }
}
