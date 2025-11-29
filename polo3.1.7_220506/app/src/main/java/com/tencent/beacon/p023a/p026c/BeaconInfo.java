package com.tencent.beacon.p023a.p026c;

import android.content.Context;
import android.support.annotation.NonNull;
import com.tencent.beacon.module.BeaconModule;
import com.tencent.beacon.module.ModuleName;

/* renamed from: com.tencent.beacon.a.c.c */
/* loaded from: classes2.dex */
public class BeaconInfo {

    /* renamed from: a */
    public static volatile BeaconInfo f9841a;

    /* renamed from: b */
    public Context f9842b;

    /* renamed from: c */
    public byte f9843c;

    /* renamed from: d */
    public String f9844d;

    /* renamed from: f */
    public String f9846f;

    /* renamed from: g */
    public long f9847g;

    /* renamed from: e */
    public String f9845e = "";

    /* renamed from: h */
    public String f9848h = "";

    /* renamed from: i */
    public String f9849i = "";

    /* renamed from: j */
    public String f9850j = "";

    /* renamed from: k */
    public String f9851k = "";

    /* renamed from: l */
    public boolean f9852l = true;

    public BeaconInfo() {
        this.f9843c = (byte) -1;
        this.f9844d = "";
        this.f9846f = "";
        this.f9843c = (byte) 1;
        this.f9844d = "beacon";
        this.f9846f = "unknown";
    }

    /* renamed from: d */
    public static BeaconInfo m13006d() {
        if (f9841a == null) {
            synchronized (BeaconInfo.class) {
                if (f9841a == null) {
                    f9841a = new BeaconInfo();
                }
            }
        }
        return f9841a;
    }

    /* renamed from: a */
    public synchronized void m13015a(long j) {
        this.f9847g = j;
    }

    /* renamed from: b */
    public synchronized String m13010b() {
        return this.f9846f;
    }

    /* renamed from: c */
    public synchronized Context m13008c() {
        return this.f9842b;
    }

    /* renamed from: e */
    public String m13005e() {
        return this.f9851k;
    }

    @NonNull
    /* renamed from: f */
    public String m13004f() {
        return this.f9848h;
    }

    /* renamed from: g */
    public synchronized byte m13003g() {
        return this.f9843c;
    }

    /* renamed from: h */
    public synchronized String m13002h() {
        return this.f9844d;
    }

    /* renamed from: i */
    public String m13001i() {
        return "4.1.13";
    }

    /* renamed from: j */
    public synchronized long m13000j() {
        return this.f9847g;
    }

    /* renamed from: k */
    public String m12999k() {
        return this.f9850j;
    }

    /* renamed from: a */
    public synchronized void m13014a(Context context) {
        if (this.f9842b == null) {
            this.f9842b = context.getApplicationContext();
        }
    }

    /* renamed from: b */
    public void m13009b(String str) {
        this.f9846f = str;
    }

    /* renamed from: c */
    public void m13007c(String str) {
        this.f9848h = str;
    }

    /* renamed from: a */
    public void m13012a(String str) {
        this.f9849i = str;
    }

    /* renamed from: a */
    public String m13016a() {
        return this.f9849i;
    }

    /* renamed from: a */
    public BeaconModule m13013a(ModuleName moduleName) {
        return BeaconModule.f10159a.get(moduleName);
    }

    /* renamed from: a */
    public void m13011a(boolean z) {
        this.f9852l = z;
    }
}
