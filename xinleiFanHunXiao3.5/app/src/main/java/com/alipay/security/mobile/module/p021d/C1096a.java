package com.alipay.security.mobile.module.p021d;

import com.alipay.security.mobile.module.p017a.C1081a;
import com.seven.movie.commonres.utils.CommonUtils;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* renamed from: com.alipay.security.mobile.module.d.a */
/* loaded from: classes.dex */
public final class C1096a {

    /* renamed from: a */
    private String f752a;

    /* renamed from: b */
    private String f753b;

    /* renamed from: c */
    private String f754c;

    /* renamed from: d */
    private String f755d;

    /* renamed from: e */
    private String f756e;

    /* renamed from: f */
    private String f757f;

    /* renamed from: g */
    private String f758g;

    public C1096a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f752a = str;
        this.f753b = str2;
        this.f754c = str3;
        this.f755d = str4;
        this.f756e = str5;
        this.f757f = str6;
        this.f758g = str7;
    }

    public final String toString() {
        String str;
        StringBuilder sb;
        String str2;
        StringBuilder sb2;
        String str3;
        StringBuilder sb3;
        StringBuffer stringBuffer = new StringBuffer(new SimpleDateFormat("yyyyMMddHHmmssSSS").format(Calendar.getInstance().getTime()));
        stringBuffer.append(CommonUtils.COMMA_STR + this.f752a);
        stringBuffer.append(CommonUtils.COMMA_STR + this.f753b);
        stringBuffer.append(CommonUtils.COMMA_STR + this.f754c);
        stringBuffer.append(CommonUtils.COMMA_STR + this.f755d);
        if (C1081a.m1891a(this.f756e) || this.f756e.length() < 20) {
            sb = new StringBuilder(CommonUtils.COMMA_STR);
            str = this.f756e;
        } else {
            sb = new StringBuilder(CommonUtils.COMMA_STR);
            str = this.f756e.substring(0, 20);
        }
        sb.append(str);
        stringBuffer.append(sb.toString());
        if (C1081a.m1891a(this.f757f) || this.f757f.length() < 20) {
            sb2 = new StringBuilder(CommonUtils.COMMA_STR);
            str2 = this.f757f;
        } else {
            sb2 = new StringBuilder(CommonUtils.COMMA_STR);
            str2 = this.f757f.substring(0, 20);
        }
        sb2.append(str2);
        stringBuffer.append(sb2.toString());
        if (C1081a.m1891a(this.f758g) || this.f758g.length() < 20) {
            sb3 = new StringBuilder(CommonUtils.COMMA_STR);
            str3 = this.f758g;
        } else {
            sb3 = new StringBuilder(CommonUtils.COMMA_STR);
            str3 = this.f758g.substring(0, 20);
        }
        sb3.append(str3);
        stringBuffer.append(sb3.toString());
        return stringBuffer.toString();
    }
}
