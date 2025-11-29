package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import com.xiaomi.push.C6295ab;

/* renamed from: com.xiaomi.push.service.bc */
/* loaded from: classes2.dex */
public class C6687bc {

    /* renamed from: a */
    private static C6687bc f25968a;

    /* renamed from: a */
    private int f25969a = 0;

    /* renamed from: a */
    private Context f25970a;

    private C6687bc(Context context) {
        this.f25970a = context.getApplicationContext();
    }

    /* renamed from: a */
    public static C6687bc m612a(Context context) {
        if (f25968a == null) {
            f25968a = new C6687bc(context);
        }
        return f25968a;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public int m615a() {
        int i = this.f25969a;
        if (i != 0) {
            return i;
        }
        if (Build.VERSION.SDK_INT >= 17) {
            try {
                this.f25969a = Settings.Global.getInt(this.f25970a.getContentResolver(), "device_provisioned", 0);
            } catch (Exception unused) {
            }
            return this.f25969a;
        }
        this.f25969a = Settings.Secure.getInt(this.f25970a.getContentResolver(), "device_provisioned", 0);
        return this.f25969a;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public Uri m614a() {
        return Build.VERSION.SDK_INT >= 17 ? Settings.Global.getUriFor("device_provisioned") : Settings.Secure.getUriFor("device_provisioned");
    }

    /* renamed from: a */
    public boolean m613a() {
        return C6295ab.f23979a.contains("xmsf") || C6295ab.f23979a.contains("xiaomi") || C6295ab.f23979a.contains("miui");
    }
}
