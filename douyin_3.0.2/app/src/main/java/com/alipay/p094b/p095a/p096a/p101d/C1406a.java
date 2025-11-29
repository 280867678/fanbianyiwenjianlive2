package com.alipay.p094b.p095a.p096a.p101d;

import com.alipay.p094b.p095a.p096a.p097a.C1391a;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* renamed from: com.alipay.b.a.a.d.a */
/* loaded from: classes.dex */
public final class C1406a {

    /* renamed from: a */
    private String f9514a;

    /* renamed from: b */
    private String f9515b;

    /* renamed from: c */
    private String f9516c;

    /* renamed from: d */
    private String f9517d;

    /* renamed from: e */
    private String f9518e;

    /* renamed from: f */
    private String f9519f;

    /* renamed from: g */
    private String f9520g;

    public C1406a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f9514a = str;
        this.f9515b = str2;
        this.f9516c = str3;
        this.f9517d = str4;
        this.f9518e = str5;
        this.f9519f = str6;
        this.f9520g = str7;
    }

    public final String toString() {
        String str;
        StringBuilder sb;
        String str2;
        StringBuilder sb2;
        String str3;
        StringBuilder sb3;
        StringBuffer stringBuffer = new StringBuffer(new SimpleDateFormat("yyyyMMddHHmmssSSS").format(Calendar.getInstance().getTime()));
        stringBuffer.append("," + this.f9514a);
        stringBuffer.append("," + this.f9515b);
        stringBuffer.append("," + this.f9516c);
        stringBuffer.append("," + this.f9517d);
        if (C1391a.m29114a(this.f9518e) || this.f9518e.length() < 20) {
            sb = new StringBuilder(",");
            str = this.f9518e;
        } else {
            sb = new StringBuilder(",");
            str = this.f9518e.substring(0, 20);
        }
        sb.append(str);
        stringBuffer.append(sb.toString());
        if (C1391a.m29114a(this.f9519f) || this.f9519f.length() < 20) {
            sb2 = new StringBuilder(",");
            str2 = this.f9519f;
        } else {
            sb2 = new StringBuilder(",");
            str2 = this.f9519f.substring(0, 20);
        }
        sb2.append(str2);
        stringBuffer.append(sb2.toString());
        if (C1391a.m29114a(this.f9520g) || this.f9520g.length() < 20) {
            sb3 = new StringBuilder(",");
            str3 = this.f9520g;
        } else {
            sb3 = new StringBuilder(",");
            str3 = this.f9520g.substring(0, 20);
        }
        sb3.append(str3);
        stringBuffer.append(sb3.toString());
        return stringBuffer.toString();
    }
}
