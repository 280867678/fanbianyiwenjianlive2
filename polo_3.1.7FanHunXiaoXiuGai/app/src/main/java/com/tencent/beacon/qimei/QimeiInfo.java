package com.tencent.beacon.qimei;

import android.os.Build;
import android.text.TextUtils;
import com.tencent.beacon.p023a.p026c.BeaconInfo;
import com.tencent.beacon.p023a.p026c.DeviceInfo;
import com.tencent.beacon.p023a.p028e.ELog;
import com.tencent.beacon.p023a.p028e.RootUtil;
import com.tencent.beacon.pack.QimeiPackage;
import java.util.HashMap;

/* renamed from: com.tencent.beacon.qimei.a */
/* loaded from: classes2.dex */
public class QimeiInfo {

    /* renamed from: a */
    public static QimeiInfo f10194a;

    /* renamed from: b */
    public String f10195b = "";

    /* renamed from: c */
    public Qimei f10196c;

    /* renamed from: d */
    public String f10197d;

    /* renamed from: e */
    public String f10198e;

    /* renamed from: f */
    public String f10199f;

    /* renamed from: g */
    public String f10200g;

    /* renamed from: h */
    public String f10201h;

    /* renamed from: i */
    public String f10202i;

    /* renamed from: j */
    public String f10203j;

    /* renamed from: k */
    public String f10204k;

    /* renamed from: l */
    public boolean f10205l;

    /* renamed from: m */
    public String f10206m;

    public QimeiInfo() {
        this.f10197d = "";
        this.f10198e = "";
        this.f10199f = "";
        this.f10200g = "";
        this.f10201h = "";
        this.f10202i = "";
        this.f10203j = "";
        this.f10204k = "";
        this.f10205l = false;
        this.f10206m = "";
        DeviceInfo k = DeviceInfo.m12984k();
        this.f10197d = k.m12987h();
        this.f10198e = k.m12981n();
        this.f10199f = k.m12985j();
        this.f10200g = k.m12991d();
        this.f10201h = "";
        this.f10202i = Build.MODEL;
        this.f10203j = Build.BRAND;
        this.f10204k = k.m12975t();
        this.f10206m = k.m12978q();
        this.f10205l = RootUtil.m12893d();
        m12530d();
    }

    /* renamed from: a */
    public static synchronized QimeiInfo m12534a() {
        QimeiInfo aVar;
        synchronized (QimeiInfo.class) {
            if (f10194a == null) {
                f10194a = new QimeiInfo();
            }
            aVar = f10194a;
        }
        return aVar;
    }

    /* renamed from: d */
    private synchronized void m12530d() {
        this.f10196c = new Qimei();
        String a = QimeiUtil.m12517a(BeaconInfo.m13006d().m13008c());
        if (!TextUtils.isEmpty(a)) {
            this.f10195b = a;
        }
        ELog.m12909a("[qimei] final jceRequest qimeiJson: " + this.f10195b, new Object[0]);
        HashMap<String, String> a2 = QimeiUtil.m12515a(this.f10195b);
        if (a2 != null) {
            this.f10196c.m12535b(a2.get("A3"));
            this.f10196c.m12537a(a2.get("A153"));
            this.f10196c.m12536a(a2);
            QimeiUtil.m12512b(BeaconInfo.m13006d().m13008c(), this.f10196c.toString());
        }
    }

    /* renamed from: b */
    public Qimei m12532b() {
        return this.f10196c;
    }

    /* renamed from: c */
    public QimeiPackage m12531c() {
        QimeiPackage qimeiPackage = new QimeiPackage();
        String str = this.f10197d;
        if (str == null) {
            str = "";
        }
        qimeiPackage.imei = str;
        String str2 = this.f10199f;
        if (str2 == null) {
            str2 = "";
        }
        qimeiPackage.imsi = str2;
        String str3 = this.f10198e;
        if (str3 == null) {
            str3 = "";
        }
        qimeiPackage.mac = str3;
        String str4 = this.f10200g;
        if (str4 == null) {
            str4 = "";
        }
        qimeiPackage.androidId = str4;
        String str5 = this.f10195b;
        if (str5 == null) {
            str5 = "";
        }
        qimeiPackage.qimei = str5;
        String str6 = this.f10202i;
        if (str6 == null) {
            str6 = "";
        }
        qimeiPackage.model = str6;
        String str7 = this.f10203j;
        if (str7 == null) {
            str7 = "";
        }
        qimeiPackage.brand = str7;
        String str8 = this.f10204k;
        if (str8 == null) {
            str8 = "";
        }
        qimeiPackage.osVersion = str8;
        qimeiPackage.broot = this.f10205l;
        String str9 = this.f10201h;
        if (str9 == null) {
            str9 = "";
        }
        qimeiPackage.f10175qq = str9;
        String str10 = this.f10206m;
        if (str10 == null) {
            str10 = "";
        }
        qimeiPackage.cid = str10;
        return qimeiPackage;
    }

    /* renamed from: a */
    public synchronized void m12533a(Qimei qimei) {
        this.f10196c = qimei;
    }
}
