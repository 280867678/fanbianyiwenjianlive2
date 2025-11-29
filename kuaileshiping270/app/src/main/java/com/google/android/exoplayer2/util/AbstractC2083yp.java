package com.google.android.exoplayer2.util;

import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import java.util.ArrayList;

/* renamed from: com.google.android.exoplayer2.util.yp */
/* loaded from: classes3.dex */
public abstract class AbstractC2083yp implements AbstractC2119zp {
    public C1295cq OooO00o;
    public AbstractC2119zp OooO0O0;
    public C1221aq OooO0OO;
    public C1258bq OooO0Oo;

    public AbstractC2083yp(C1295cq cqVar) {
        C1907tw.OooO0o0(cqVar, "pb");
        this.OooO00o = cqVar;
        this.OooO0OO = new C1221aq(cqVar, this);
        this.OooO0Oo = new C1258bq(this.OooO00o, this);
        this.OooO0OO = new C1221aq(this.OooO00o, this);
        this.OooO0Oo = new C1258bq(this.OooO00o, this);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2119zp
    public void OooO0OO() {
        C2122zs zsVar;
        AbstractC2119zp zpVar = this.OooO0O0;
        if (zpVar == null) {
            zsVar = null;
        } else {
            zpVar.OooO00o();
            zsVar = C2122zs.OooO00o;
        }
        if (zsVar == null) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.OooO00o.OooOOO0);
            arrayList.addAll(this.OooO00o.OooOOO);
            arrayList.addAll(this.OooO00o.OooOO0O);
            if (this.OooO00o.OooOOoo()) {
                if (C1437gp.OooO0O0(this.OooO00o.OooO0OO(), "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                    this.OooO00o.OooOO0o.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                } else {
                    arrayList.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                }
            }
            if (this.OooO00o.OooOo0O() && Build.VERSION.SDK_INT >= 23 && this.OooO00o.OooO0o() >= 23) {
                if (Settings.canDrawOverlays(this.OooO00o.OooO0OO())) {
                    this.OooO00o.OooOO0o.add("android.permission.SYSTEM_ALERT_WINDOW");
                } else {
                    arrayList.add("android.permission.SYSTEM_ALERT_WINDOW");
                }
            }
            if (this.OooO00o.OooOo0o() && Build.VERSION.SDK_INT >= 23 && this.OooO00o.OooO0o() >= 23) {
                if (Settings.System.canWrite(this.OooO00o.OooO0OO())) {
                    this.OooO00o.OooOO0o.add("android.permission.WRITE_SETTINGS");
                } else {
                    arrayList.add("android.permission.WRITE_SETTINGS");
                }
            }
            if (this.OooO00o.OooOo0()) {
                if (Build.VERSION.SDK_INT < 30 || !Environment.isExternalStorageManager()) {
                    arrayList.add("android.permission.MANAGE_EXTERNAL_STORAGE");
                } else {
                    this.OooO00o.OooOO0o.add("android.permission.MANAGE_EXTERNAL_STORAGE");
                }
            }
            if (this.OooO00o.OooOo00()) {
                if (Build.VERSION.SDK_INT < 26 || this.OooO00o.OooO0o() < 26) {
                    arrayList.add("android.permission.REQUEST_INSTALL_PACKAGES");
                } else if (this.OooO00o.OooO0OO().getPackageManager().canRequestPackageInstalls()) {
                    this.OooO00o.OooOO0o.add("android.permission.REQUEST_INSTALL_PACKAGES");
                } else {
                    arrayList.add("android.permission.REQUEST_INSTALL_PACKAGES");
                }
            }
            AbstractC1577kp kpVar = this.OooO00o.OooOOo0;
            if (kpVar != null) {
                C1907tw.OooO0OO(kpVar);
                kpVar.OooO00o(arrayList.isEmpty(), new ArrayList(this.OooO00o.OooOO0o), arrayList);
            }
            this.OooO00o.OooO();
            this.OooO00o.OooOOo0();
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2119zp
    public C1221aq OooO0Oo() {
        return this.OooO0OO;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2119zp
    public C1258bq OooO0o0() {
        return this.OooO0Oo;
    }
}
