package com.alipay.p188b.p189a.p190a.p195d;

import com.alipay.p188b.p189a.p190a.p191a.C1831a;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* renamed from: com.alipay.b.a.a.d.a */
/* loaded from: classes.dex */
public final class C1846a {

    /* renamed from: a */
    private String f8108a;

    /* renamed from: b */
    private String f8109b;

    /* renamed from: c */
    private String f8110c;

    /* renamed from: d */
    private String f8111d;

    /* renamed from: e */
    private String f8112e;

    /* renamed from: f */
    private String f8113f;

    /* renamed from: g */
    private String f8114g;

    public C1846a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f8108a = str;
        this.f8109b = str2;
        this.f8110c = str3;
        this.f8111d = str4;
        this.f8112e = str5;
        this.f8113f = str6;
        this.f8114g = str7;
    }

    public final String toString() {
        String str;
        StringBuilder sb;
        String str2;
        StringBuilder sb2;
        String str3;
        StringBuilder sb3;
        StringBuffer stringBuffer = new StringBuffer(new SimpleDateFormat("yyyyMMddHHmmssSSS").format(Calendar.getInstance().getTime()));
        stringBuffer.append("," + this.f8108a);
        stringBuffer.append("," + this.f8109b);
        stringBuffer.append("," + this.f8110c);
        stringBuffer.append("," + this.f8111d);
        if (C1831a.m16621a(this.f8112e) || this.f8112e.length() < 20) {
            sb = new StringBuilder(",");
            str = this.f8112e;
        } else {
            sb = new StringBuilder(",");
            str = this.f8112e.substring(0, 20);
        }
        sb.append(str);
        stringBuffer.append(sb.toString());
        if (C1831a.m16621a(this.f8113f) || this.f8113f.length() < 20) {
            sb2 = new StringBuilder(",");
            str2 = this.f8113f;
        } else {
            sb2 = new StringBuilder(",");
            str2 = this.f8113f.substring(0, 20);
        }
        sb2.append(str2);
        stringBuffer.append(sb2.toString());
        if (C1831a.m16621a(this.f8114g) || this.f8114g.length() < 20) {
            sb3 = new StringBuilder(",");
            str3 = this.f8114g;
        } else {
            sb3 = new StringBuilder(",");
            str3 = this.f8114g.substring(0, 20);
        }
        sb3.append(str3);
        stringBuffer.append(sb3.toString());
        return stringBuffer.toString();
    }
}
