package org.dom4j.p552a;

/* renamed from: org.dom4j.a.d */
/* loaded from: classes.dex */
public class C20366d implements AbstractC20364b {

    /* renamed from: a */
    private String f62696a;

    /* renamed from: b */
    private String f62697b;

    /* renamed from: c */
    private String f62698c;

    public C20366d() {
    }

    public C20366d(String str, String str2, String str3) {
        this.f62696a = str;
        this.f62697b = str2;
        this.f62698c = str3;
    }

    /* renamed from: a */
    public String m6876a() {
        return this.f62696a;
    }

    /* renamed from: a */
    public void m6875a(String str) {
        this.f62696a = str;
    }

    /* renamed from: b */
    public String m6874b() {
        return this.f62697b;
    }

    /* renamed from: b */
    public void m6873b(String str) {
        this.f62697b = str;
    }

    /* renamed from: c */
    public String m6872c() {
        return this.f62698c;
    }

    /* renamed from: c */
    public void m6871c(String str) {
        this.f62698c = str;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("<!ENTITY ");
        if (this.f62696a.startsWith("%")) {
            stringBuffer.append("% ");
            stringBuffer.append(this.f62696a.substring(1));
        } else {
            stringBuffer.append(this.f62696a);
        }
        if (this.f62697b != null) {
            stringBuffer.append(" PUBLIC \"");
            stringBuffer.append(this.f62697b);
            stringBuffer.append("\" ");
            if (this.f62698c != null) {
                stringBuffer.append("\"");
                stringBuffer.append(this.f62698c);
                stringBuffer.append("\" ");
            }
        } else if (this.f62698c != null) {
            stringBuffer.append(" SYSTEM \"");
            stringBuffer.append(this.f62698c);
            stringBuffer.append("\" ");
        }
        stringBuffer.append(">");
        return stringBuffer.toString();
    }
}
