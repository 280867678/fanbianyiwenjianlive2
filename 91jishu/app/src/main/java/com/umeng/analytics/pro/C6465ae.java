package com.umeng.analytics.pro;

import android.content.Context;
import org.repackage.com.zui.opendeviceidlibrary.OpenDeviceId;

/* renamed from: com.umeng.analytics.pro.ae */
/* loaded from: classes.dex */
public class C6465ae implements AbstractC6603z {

    /* renamed from: a */
    private static final int f26096a = 1;

    /* renamed from: b */
    private OpenDeviceId f26097b;

    /* renamed from: c */
    private boolean f26098c = false;

    /* renamed from: d */
    private boolean f26099d = false;

    @Override // com.umeng.analytics.pro.AbstractC6603z
    /* renamed from: a */
    public String mo3467a(Context context) {
        if (context == null) {
            return null;
        }
        if (!this.f26098c) {
            OpenDeviceId openDeviceId = new OpenDeviceId();
            this.f26097b = openDeviceId;
            this.f26099d = openDeviceId.m31a(context, (OpenDeviceId.CallBack<String>) null) == 1;
            this.f26098c = true;
        }
        C6474al.m3997a("getOAID", "isSupported", Boolean.valueOf(this.f26099d));
        if (this.f26099d && this.f26097b.m23c()) {
            return this.f26097b.m32a();
        }
        return null;
    }
}
