package org.dom4j.p552a;

import com.tomatolive.library.utils.ConstantUtils;

/* renamed from: org.dom4j.a.a */
/* loaded from: classes.dex */
public class C20363a implements AbstractC20364b {

    /* renamed from: a */
    private String f62689a;

    /* renamed from: b */
    private String f62690b;

    /* renamed from: c */
    private String f62691c;

    /* renamed from: d */
    private String f62692d;

    /* renamed from: e */
    private String f62693e;

    public C20363a() {
    }

    public C20363a(String str, String str2, String str3, String str4, String str5) {
        this.f62689a = str;
        this.f62690b = str2;
        this.f62691c = str3;
        this.f62692d = str5;
        this.f62693e = str4;
    }

    /* renamed from: a */
    public String m6890a() {
        return this.f62689a;
    }

    /* renamed from: a */
    public void m6889a(String str) {
        this.f62689a = str;
    }

    /* renamed from: b */
    public String m6888b() {
        return this.f62690b;
    }

    /* renamed from: b */
    public void m6887b(String str) {
        this.f62690b = str;
    }

    /* renamed from: c */
    public String m6886c() {
        return this.f62691c;
    }

    /* renamed from: c */
    public void m6885c(String str) {
        this.f62691c = str;
    }

    /* renamed from: d */
    public String m6884d() {
        return this.f62692d;
    }

    /* renamed from: d */
    public void m6883d(String str) {
        this.f62692d = str;
    }

    /* renamed from: e */
    public String m6882e() {
        return this.f62693e;
    }

    /* renamed from: e */
    public void m6881e(String str) {
        this.f62693e = str;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("<!ATTLIST ");
        stringBuffer.append(this.f62689a);
        stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuffer.append(this.f62690b);
        stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuffer.append(this.f62691c);
        stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        String str = this.f62693e;
        if (str != null) {
            stringBuffer.append(str);
            if (this.f62693e.equals("#FIXED")) {
                stringBuffer.append(" \"");
                stringBuffer.append(this.f62692d);
                stringBuffer.append("\"");
            }
        } else {
            stringBuffer.append("\"");
            stringBuffer.append(this.f62692d);
            stringBuffer.append("\"");
        }
        stringBuffer.append(">");
        return stringBuffer.toString();
    }
}
