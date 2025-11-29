package com.umeng.analytics.pro;

import android.content.Context;
import org.repackage.com.zui.opendeviceidlibrary.OpenDeviceId;

/* renamed from: com.umeng.analytics.pro.ae */
/* loaded from: classes.dex */
public class C6438ae implements AbstractC6576z {

    /* renamed from: a */
    private static final int f23935a = 1;

    /* renamed from: b */
    private OpenDeviceId f23936b;

    /* renamed from: c */
    private boolean f23937c = false;

    /* renamed from: d */
    private boolean f23938d = false;

    @Override // com.umeng.analytics.pro.AbstractC6576z
    /* renamed from: a */
    public String mo23512a(Context context) {
        if (context == null) {
            return null;
        }
        if (!this.f23937c) {
            OpenDeviceId openDeviceId = new OpenDeviceId();
            this.f23936b = openDeviceId;
            this.f23938d = openDeviceId.mo26525a(context, (OpenDeviceId.CallBack<String>) null) == 1;
            this.f23937c = true;
        }
        C6447al.m28125a("getOAID", "isSupported", Boolean.valueOf(this.f23938d));
        if (this.f23938d && this.f23936b.mo26529c()) {
            return this.f23936b.mo26526a();
        }
        return null;
    }
}
