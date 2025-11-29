package com.alipay.security.mobile.module.d;

import java.text.SimpleDateFormat;
import java.util.Calendar;

public final class a {
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;

    public a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
    }

    public final String toString() {
        String substring;
        StringBuffer stringBuffer = new StringBuffer(new SimpleDateFormat("yyyyMMddHHmmssSSS").format(Calendar.getInstance().getTime()));
        String str = ",";
        StringBuilder stringBuilder = new StringBuilder(str);
        stringBuilder.append(this.a);
        stringBuffer.append(stringBuilder.toString());
        stringBuilder = new StringBuilder(str);
        stringBuilder.append(this.b);
        stringBuffer.append(stringBuilder.toString());
        stringBuilder = new StringBuilder(str);
        stringBuilder.append(this.c);
        stringBuffer.append(stringBuilder.toString());
        stringBuilder = new StringBuilder(str);
        stringBuilder.append(this.d);
        stringBuffer.append(stringBuilder.toString());
        if (!com.alipay.security.mobile.module.a.a.a(this.e)) {
            if (this.e.length() >= 20) {
                stringBuilder = new StringBuilder(str);
                substring = this.e.substring(0, 20);
                stringBuilder.append(substring);
                stringBuffer.append(stringBuilder.toString());
                if (!com.alipay.security.mobile.module.a.a.a(this.f)) {
                    if (this.f.length() < 20) {
                        stringBuilder = new StringBuilder(str);
                        substring = this.f.substring(0, 20);
                        stringBuilder.append(substring);
                        stringBuffer.append(stringBuilder.toString());
                        if (!com.alipay.security.mobile.module.a.a.a(this.g)) {
                            if (this.g.length() >= 20) {
                                stringBuilder = new StringBuilder(str);
                                str = this.g.substring(0, 20);
                                stringBuilder.append(str);
                                stringBuffer.append(stringBuilder.toString());
                                return stringBuffer.toString();
                            }
                        }
                        stringBuilder = new StringBuilder(str);
                        str = this.g;
                        stringBuilder.append(str);
                        stringBuffer.append(stringBuilder.toString());
                        return stringBuffer.toString();
                    }
                }
                stringBuilder = new StringBuilder(str);
                substring = this.f;
                stringBuilder.append(substring);
                stringBuffer.append(stringBuilder.toString());
                if (com.alipay.security.mobile.module.a.a.a(this.g)) {
                    if (this.g.length() >= 20) {
                        stringBuilder = new StringBuilder(str);
                        str = this.g.substring(0, 20);
                        stringBuilder.append(str);
                        stringBuffer.append(stringBuilder.toString());
                        return stringBuffer.toString();
                    }
                }
                stringBuilder = new StringBuilder(str);
                str = this.g;
                stringBuilder.append(str);
                stringBuffer.append(stringBuilder.toString());
                return stringBuffer.toString();
            }
        }
        stringBuilder = new StringBuilder(str);
        substring = this.e;
        stringBuilder.append(substring);
        stringBuffer.append(stringBuilder.toString());
        if (com.alipay.security.mobile.module.a.a.a(this.f)) {
            if (this.f.length() < 20) {
                stringBuilder = new StringBuilder(str);
                substring = this.f.substring(0, 20);
                stringBuilder.append(substring);
                stringBuffer.append(stringBuilder.toString());
                if (com.alipay.security.mobile.module.a.a.a(this.g)) {
                    if (this.g.length() >= 20) {
                        stringBuilder = new StringBuilder(str);
                        str = this.g.substring(0, 20);
                        stringBuilder.append(str);
                        stringBuffer.append(stringBuilder.toString());
                        return stringBuffer.toString();
                    }
                }
                stringBuilder = new StringBuilder(str);
                str = this.g;
                stringBuilder.append(str);
                stringBuffer.append(stringBuilder.toString());
                return stringBuffer.toString();
            }
        }
        stringBuilder = new StringBuilder(str);
        substring = this.f;
        stringBuilder.append(substring);
        stringBuffer.append(stringBuilder.toString());
        if (com.alipay.security.mobile.module.a.a.a(this.g)) {
            if (this.g.length() >= 20) {
                stringBuilder = new StringBuilder(str);
                str = this.g.substring(0, 20);
                stringBuilder.append(str);
                stringBuffer.append(stringBuilder.toString());
                return stringBuffer.toString();
            }
        }
        stringBuilder = new StringBuilder(str);
        str = this.g;
        stringBuilder.append(str);
        stringBuffer.append(stringBuilder.toString());
        return stringBuffer.toString();
    }
}
