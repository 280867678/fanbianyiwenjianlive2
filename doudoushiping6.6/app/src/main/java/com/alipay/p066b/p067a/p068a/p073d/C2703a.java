package com.alipay.p066b.p067a.p068a.p073d;

import com.alipay.p066b.p067a.p068a.p069a.C2688a;
import com.xiaomi.mipush.sdk.C16737c;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* renamed from: com.alipay.b.a.a.d.a */
/* loaded from: classes2.dex */
public final class C2703a {

    /* renamed from: a */
    private String f5286a;

    /* renamed from: b */
    private String f5287b;

    /* renamed from: c */
    private String f5288c;

    /* renamed from: d */
    private String f5289d;

    /* renamed from: e */
    private String f5290e;

    /* renamed from: f */
    private String f5291f;

    /* renamed from: g */
    private String f5292g;

    public C2703a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f5286a = str;
        this.f5287b = str2;
        this.f5288c = str3;
        this.f5289d = str4;
        this.f5290e = str5;
        this.f5291f = str6;
        this.f5292g = str7;
    }

    public final String toString() {
        String str;
        StringBuilder sb;
        String str2;
        StringBuilder sb2;
        String str3;
        StringBuilder sb3;
        StringBuffer stringBuffer = new StringBuffer(new SimpleDateFormat("yyyyMMddHHmmssSSS").format(Calendar.getInstance().getTime()));
        stringBuffer.append(C16737c.f52602r + this.f5286a);
        stringBuffer.append(C16737c.f52602r + this.f5287b);
        stringBuffer.append(C16737c.f52602r + this.f5288c);
        stringBuffer.append(C16737c.f52602r + this.f5289d);
        if (C2688a.m67004a(this.f5290e) || this.f5290e.length() < 20) {
            sb = new StringBuilder(C16737c.f52602r);
            str = this.f5290e;
        } else {
            sb = new StringBuilder(C16737c.f52602r);
            str = this.f5290e.substring(0, 20);
        }
        sb.append(str);
        stringBuffer.append(sb.toString());
        if (C2688a.m67004a(this.f5291f) || this.f5291f.length() < 20) {
            sb2 = new StringBuilder(C16737c.f52602r);
            str2 = this.f5291f;
        } else {
            sb2 = new StringBuilder(C16737c.f52602r);
            str2 = this.f5291f.substring(0, 20);
        }
        sb2.append(str2);
        stringBuffer.append(sb2.toString());
        if (C2688a.m67004a(this.f5292g) || this.f5292g.length() < 20) {
            sb3 = new StringBuilder(C16737c.f52602r);
            str3 = this.f5292g;
        } else {
            sb3 = new StringBuilder(C16737c.f52602r);
            str3 = this.f5292g.substring(0, 20);
        }
        sb3.append(str3);
        stringBuffer.append(sb3.toString());
        return stringBuffer.toString();
    }
}
