package com.alipay.p101b.p102a.p103a.p108d;

import com.alipay.p101b.p102a.p103a.p104a.C1603a;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* renamed from: com.alipay.b.a.a.d.a */
/* loaded from: classes.dex */
public final class C1618a {

    /* renamed from: a */
    private String f11044a;

    /* renamed from: b */
    private String f11045b;

    /* renamed from: c */
    private String f11046c;

    /* renamed from: d */
    private String f11047d;

    /* renamed from: e */
    private String f11048e;

    /* renamed from: f */
    private String f11049f;

    /* renamed from: g */
    private String f11050g;

    public C1618a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f11044a = str;
        this.f11045b = str2;
        this.f11046c = str3;
        this.f11047d = str4;
        this.f11048e = str5;
        this.f11049f = str6;
        this.f11050g = str7;
    }

    public final String toString() {
        String str;
        StringBuilder sb;
        String str2;
        StringBuilder sb2;
        String str3;
        StringBuilder sb3;
        StringBuffer stringBuffer = new StringBuffer(new SimpleDateFormat("yyyyMMddHHmmssSSS").format(Calendar.getInstance().getTime()));
        stringBuffer.append("," + this.f11044a);
        stringBuffer.append("," + this.f11045b);
        stringBuffer.append("," + this.f11046c);
        stringBuffer.append("," + this.f11047d);
        if (C1603a.m32958a(this.f11048e) || this.f11048e.length() < 20) {
            sb = new StringBuilder(",");
            str = this.f11048e;
        } else {
            sb = new StringBuilder(",");
            str = this.f11048e.substring(0, 20);
        }
        sb.append(str);
        stringBuffer.append(sb.toString());
        if (C1603a.m32958a(this.f11049f) || this.f11049f.length() < 20) {
            sb2 = new StringBuilder(",");
            str2 = this.f11049f;
        } else {
            sb2 = new StringBuilder(",");
            str2 = this.f11049f.substring(0, 20);
        }
        sb2.append(str2);
        stringBuffer.append(sb2.toString());
        if (C1603a.m32958a(this.f11050g) || this.f11050g.length() < 20) {
            sb3 = new StringBuilder(",");
            str3 = this.f11050g;
        } else {
            sb3 = new StringBuilder(",");
            str3 = this.f11050g.substring(0, 20);
        }
        sb3.append(str3);
        stringBuffer.append(sb3.toString());
        return stringBuffer.toString();
    }
}
