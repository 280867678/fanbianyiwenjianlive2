package org.dom4j.p552a;

import com.alipay.sdk.util.C2794j;

/* renamed from: org.dom4j.a.e */
/* loaded from: classes.dex */
public class C20367e implements AbstractC20364b {

    /* renamed from: a */
    private String f62699a;

    /* renamed from: b */
    private String f62700b;

    public C20367e() {
    }

    public C20367e(String str, String str2) {
        this.f62699a = str;
        this.f62700b = str2;
    }

    /* renamed from: a */
    public String m6870a() {
        return this.f62699a;
    }

    /* renamed from: a */
    public void m6869a(String str) {
        this.f62699a = str;
    }

    /* renamed from: b */
    public String m6868b() {
        return this.f62700b;
    }

    /* renamed from: b */
    public void m6867b(String str) {
        this.f62700b = str;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("<!ENTITY ");
        if (this.f62699a.startsWith("%")) {
            stringBuffer.append("% ");
            stringBuffer.append(this.f62699a.substring(1));
        } else {
            stringBuffer.append(this.f62699a);
        }
        stringBuffer.append(" \"");
        stringBuffer.append(m6866c(this.f62700b));
        stringBuffer.append("\">");
        return stringBuffer.toString();
    }

    /* renamed from: c */
    private String m6866c(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt == '\"') {
                stringBuffer.append("&#34;");
            } else if (charAt == '<') {
                stringBuffer.append("&#38;#60;");
            } else if (charAt == '>') {
                stringBuffer.append("&#62;");
            } else if (charAt == '&') {
                stringBuffer.append("&#38;#38;");
            } else if (charAt == '\'') {
                stringBuffer.append("&#39;");
            } else if (charAt < ' ') {
                stringBuffer.append("&#" + ((int) charAt) + C2794j.f5764b);
            } else {
                stringBuffer.append(charAt);
            }
        }
        return stringBuffer.toString();
    }
}
