package com.alipay.security.mobile.module.p329d;

import com.alipay.security.mobile.module.p325a.C2654a;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* renamed from: com.alipay.security.mobile.module.d.a */
/* loaded from: classes.dex */
public final class C2669a {

    /* renamed from: a */
    public String f9039a;

    /* renamed from: b */
    public String f9040b;

    /* renamed from: c */
    public String f9041c;

    /* renamed from: d */
    public String f9042d;

    /* renamed from: e */
    public String f9043e;

    /* renamed from: f */
    public String f9044f;

    /* renamed from: g */
    public String f9045g;

    public C2669a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f9039a = str;
        this.f9040b = str2;
        this.f9041c = str3;
        this.f9042d = str4;
        this.f9043e = str5;
        this.f9044f = str6;
        this.f9045g = str7;
    }

    public final String toString() {
        String str;
        StringBuilder sb;
        String str2;
        StringBuilder sb2;
        String str3;
        StringBuilder sb3;
        StringBuffer stringBuffer = new StringBuffer(new SimpleDateFormat("yyyyMMddHHmmssSSS").format(Calendar.getInstance().getTime()));
        stringBuffer.append("," + this.f9039a);
        stringBuffer.append("," + this.f9040b);
        stringBuffer.append("," + this.f9041c);
        stringBuffer.append("," + this.f9042d);
        if (C2654a.m35321a(this.f9043e) || this.f9043e.length() < 20) {
            sb = new StringBuilder(",");
            str = this.f9043e;
        } else {
            sb = new StringBuilder(",");
            str = this.f9043e.substring(0, 20);
        }
        sb.append(str);
        stringBuffer.append(sb.toString());
        if (C2654a.m35321a(this.f9044f) || this.f9044f.length() < 20) {
            sb2 = new StringBuilder(",");
            str2 = this.f9044f;
        } else {
            sb2 = new StringBuilder(",");
            str2 = this.f9044f.substring(0, 20);
        }
        sb2.append(str2);
        stringBuffer.append(sb2.toString());
        if (C2654a.m35321a(this.f9045g) || this.f9045g.length() < 20) {
            sb3 = new StringBuilder(",");
            str3 = this.f9045g;
        } else {
            sb3 = new StringBuilder(",");
            str3 = this.f9045g.substring(0, 20);
        }
        sb3.append(str3);
        stringBuffer.append(sb3.toString());
        return stringBuffer.toString();
    }
}
