package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import com.xiaomi.push.C16915e;

/* renamed from: com.xiaomi.push.service.ae */
/* loaded from: classes3.dex */
public class C17126ae {

    /* renamed from: a */
    private static C17126ae f54567a;

    /* renamed from: b */
    private Context f54568b;

    /* renamed from: c */
    private int f54569c = 0;

    private C17126ae(Context context) {
        this.f54568b = context.getApplicationContext();
    }

    /* renamed from: a */
    public static C17126ae m19468a(Context context) {
        if (f54567a == null) {
            f54567a = new C17126ae(context);
        }
        return f54567a;
    }

    /* renamed from: a */
    public boolean m19469a() {
        return C16915e.f53121a.contains("xmsf") || C16915e.f53121a.contains("xiaomi") || C16915e.f53121a.contains("miui");
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    public int m19467b() {
        int i = this.f54569c;
        if (i != 0) {
            return i;
        }
        if (Build.VERSION.SDK_INT >= 17) {
            try {
                this.f54569c = Settings.Global.getInt(this.f54568b.getContentResolver(), "device_provisioned", 0);
            } catch (Exception unused) {
            }
            return this.f54569c;
        }
        this.f54569c = Settings.Secure.getInt(this.f54568b.getContentResolver(), "device_provisioned", 0);
        return this.f54569c;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: c */
    public Uri m19466c() {
        return Build.VERSION.SDK_INT >= 17 ? Settings.Global.getUriFor("device_provisioned") : Settings.Secure.getUriFor("device_provisioned");
    }
}
