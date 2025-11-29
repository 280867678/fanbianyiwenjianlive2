package com.umeng.analytics.pro;

import android.content.Context;
import org.repackage.com.zui.opendeviceidlibrary.OpenDeviceId;

/* renamed from: com.umeng.analytics.pro.ae */
/* loaded from: classes2.dex */
public class C6807ae implements AbstractC6945z {

    /* renamed from: a */
    private static final int f26854a = 1;

    /* renamed from: b */
    private OpenDeviceId f26855b;

    /* renamed from: c */
    private boolean f26856c = false;

    /* renamed from: d */
    private boolean f26857d = false;

    @Override // com.umeng.analytics.pro.AbstractC6945z
    /* renamed from: a */
    public String mo3596a(Context context) {
        if (context == null) {
            return null;
        }
        if (!this.f26856c) {
            OpenDeviceId openDeviceId = new OpenDeviceId();
            this.f26855b = openDeviceId;
            this.f26857d = openDeviceId.m31a(context, (OpenDeviceId.CallBack<String>) null) == 1;
            this.f26856c = true;
        }
        C6816al.m4126a("getOAID", "isSupported", Boolean.valueOf(this.f26857d));
        if (this.f26857d && this.f26855b.m23c()) {
            return this.f26855b.m32a();
        }
        return null;
    }
}
