package com.tencent.beacon.qimei;

import android.os.Build;
import android.text.TextUtils;
import com.tencent.beacon.a.c.c;
import com.tencent.beacon.a.c.e;
import com.tencent.beacon.a.e.d;
import com.tencent.beacon.pack.QimeiPackage;
import java.util.HashMap;

/* compiled from: QimeiInfo.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static a f6241a;

    /* renamed from: b  reason: collision with root package name */
    public String f6242b = "";

    /* renamed from: c  reason: collision with root package name */
    public Qimei f6243c;

    /* renamed from: d  reason: collision with root package name */
    public String f6244d;

    /* renamed from: e  reason: collision with root package name */
    public String f6245e;

    /* renamed from: f  reason: collision with root package name */
    public String f6246f;

    /* renamed from: g  reason: collision with root package name */
    public String f6247g;

    /* renamed from: h  reason: collision with root package name */
    public String f6248h;

    /* renamed from: i  reason: collision with root package name */
    public String f6249i;
    public String j;
    public String k;
    public boolean l;
    public String m;

    public a() {
        this.f6244d = "";
        this.f6245e = "";
        this.f6246f = "";
        this.f6247g = "";
        this.f6248h = "";
        this.f6249i = "";
        this.j = "";
        this.k = "";
        this.l = false;
        this.m = "";
        e k = e.k();
        this.f6244d = k.h();
        this.f6245e = k.n();
        this.f6246f = k.j();
        this.f6247g = k.d();
        this.f6248h = "";
        this.f6249i = Build.MODEL;
        this.j = Build.BRAND;
        this.k = k.t();
        this.m = k.q();
        this.l = d.d();
        d();
    }

    public static synchronized a a() {
        a aVar;
        synchronized (a.class) {
            if (f6241a == null) {
                f6241a = new a();
            }
            aVar = f6241a;
        }
        return aVar;
    }

    private synchronized void d() {
        this.f6243c = new Qimei();
        String a2 = f.a(c.d().c());
        if (!TextUtils.isEmpty(a2)) {
            this.f6242b = a2;
        }
        com.tencent.beacon.a.e.c.a("[qimei] final jceRequest qimeiJson: " + this.f6242b, new Object[0]);
        HashMap<String, String> a3 = f.a(this.f6242b);
        if (a3 != null) {
            this.f6243c.b(a3.get("A3"));
            this.f6243c.a(a3.get("A153"));
            this.f6243c.a(a3);
            f.b(c.d().c(), this.f6243c.toString());
        }
    }

    public Qimei b() {
        return this.f6243c;
    }

    public QimeiPackage c() {
        QimeiPackage qimeiPackage = new QimeiPackage();
        String str = this.f6244d;
        if (str == null) {
            str = "";
        }
        qimeiPackage.imei = str;
        String str2 = this.f6246f;
        if (str2 == null) {
            str2 = "";
        }
        qimeiPackage.imsi = str2;
        String str3 = this.f6245e;
        if (str3 == null) {
            str3 = "";
        }
        qimeiPackage.mac = str3;
        String str4 = this.f6247g;
        if (str4 == null) {
            str4 = "";
        }
        qimeiPackage.androidId = str4;
        String str5 = this.f6242b;
        if (str5 == null) {
            str5 = "";
        }
        qimeiPackage.qimei = str5;
        String str6 = this.f6249i;
        if (str6 == null) {
            str6 = "";
        }
        qimeiPackage.model = str6;
        String str7 = this.j;
        if (str7 == null) {
            str7 = "";
        }
        qimeiPackage.brand = str7;
        String str8 = this.k;
        if (str8 == null) {
            str8 = "";
        }
        qimeiPackage.osVersion = str8;
        qimeiPackage.broot = this.l;
        String str9 = this.f6248h;
        if (str9 == null) {
            str9 = "";
        }
        qimeiPackage.qq = str9;
        String str10 = this.m;
        if (str10 == null) {
            str10 = "";
        }
        qimeiPackage.cid = str10;
        return qimeiPackage;
    }

    public synchronized void a(Qimei qimei) {
        this.f6243c = qimei;
    }
}
