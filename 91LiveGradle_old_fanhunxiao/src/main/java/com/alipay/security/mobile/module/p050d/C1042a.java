package com.alipay.security.mobile.module.p050d;

import com.alipay.security.mobile.module.p046a.C1027a;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* renamed from: com.alipay.security.mobile.module.d.a */
public final class C1042a {

    /* renamed from: a */
    private String f1137a;

    /* renamed from: b */
    private String f1138b;

    /* renamed from: c */
    private String f1139c;

    /* renamed from: d */
    private String f1140d;

    /* renamed from: e */
    private String f1141e;

    /* renamed from: f */
    private String f1142f;

    /* renamed from: g */
    private String f1143g;

    public C1042a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f1137a = str;
        this.f1138b = str2;
        this.f1139c = str3;
        this.f1140d = str4;
        this.f1141e = str5;
        this.f1142f = str6;
        this.f1143g = str7;
    }

    public final String toString() {
        String str;
        StringBuilder sb;
        String str2;
        StringBuilder sb2;
        String str3;
        StringBuilder sb3;
        StringBuffer stringBuffer = new StringBuffer(new SimpleDateFormat("yyyyMMddHHmmssSSS").format(Calendar.getInstance().getTime()));
        stringBuffer.append("," + this.f1137a);
        stringBuffer.append("," + this.f1138b);
        stringBuffer.append("," + this.f1139c);
        stringBuffer.append("," + this.f1140d);
        if (C1027a.m1466a(this.f1141e) || this.f1141e.length() < 20) {
            sb = new StringBuilder(",");
            str = this.f1141e;
        } else {
            sb = new StringBuilder(",");
            str = this.f1141e.substring(0, 20);
        }
        sb.append(str);
        stringBuffer.append(sb.toString());
        if (C1027a.m1466a(this.f1142f) || this.f1142f.length() < 20) {
            sb2 = new StringBuilder(",");
            str2 = this.f1142f;
        } else {
            sb2 = new StringBuilder(",");
            str2 = this.f1142f.substring(0, 20);
        }
        sb2.append(str2);
        stringBuffer.append(sb2.toString());
        if (C1027a.m1466a(this.f1143g) || this.f1143g.length() < 20) {
            sb3 = new StringBuilder(",");
            str3 = this.f1143g;
        } else {
            sb3 = new StringBuilder(",");
            str3 = this.f1143g.substring(0, 20);
        }
        sb3.append(str3);
        stringBuffer.append(sb3.toString());
        return stringBuffer.toString();
    }
}
