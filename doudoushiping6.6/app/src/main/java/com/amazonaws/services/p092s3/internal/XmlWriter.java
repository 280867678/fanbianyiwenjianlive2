package com.amazonaws.services.p092s3.internal;

import com.amazonaws.util.StringUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amazonaws.services.s3.internal.XmlWriter */
/* loaded from: classes2.dex */
public class XmlWriter {

    /* renamed from: c */
    static final /* synthetic */ boolean f8443c = !XmlWriter.class.desiredAssertionStatus();

    /* renamed from: a */
    List<String> f8444a = new ArrayList();

    /* renamed from: b */
    StringBuilder f8445b = new StringBuilder();

    /* renamed from: a */
    public XmlWriter m63234a(String str) {
        StringBuilder sb = this.f8445b;
        sb.append("<");
        sb.append(str);
        sb.append(">");
        this.f8444a.add(str);
        return this;
    }

    /* renamed from: a */
    public XmlWriter m63232a(String str, String str2, String str3) {
        StringBuilder sb = this.f8445b;
        sb.append("<");
        sb.append(str);
        m63233a(str2, str3);
        this.f8445b.append(">");
        this.f8444a.add(str);
        return this;
    }

    /* renamed from: a */
    public XmlWriter m63230a(String str, String[] strArr, String[] strArr2) {
        StringBuilder sb = this.f8445b;
        sb.append("<");
        sb.append(str);
        for (int i = 0; i < Math.min(strArr.length, strArr2.length); i++) {
            m63233a(strArr[i], strArr2[i]);
        }
        this.f8445b.append(">");
        this.f8444a.add(str);
        return this;
    }

    /* renamed from: a */
    public XmlWriter m63235a() {
        if (f8443c || this.f8444a.size() > 0) {
            List<String> list = this.f8444a;
            StringBuilder sb = this.f8445b;
            sb.append("</");
            sb.append(list.remove(list.size() - 1));
            sb.append(">");
            return this;
        }
        throw new AssertionError();
    }

    /* renamed from: b */
    public byte[] m63229b() {
        if (f8443c || this.f8444a.size() == 0) {
            return toString().getBytes(StringUtils.f9201a);
        }
        throw new AssertionError();
    }

    public String toString() {
        return this.f8445b.toString();
    }

    /* renamed from: b */
    public XmlWriter m63228b(String str) {
        m63231a(str, this.f8445b);
        return this;
    }

    /* renamed from: a */
    private void m63233a(String str, String str2) {
        StringBuilder sb = this.f8445b;
        sb.append(' ');
        sb.append(str);
        sb.append("=\"");
        m63231a(str2, this.f8445b);
        this.f8445b.append("\"");
    }

    /* renamed from: a */
    private void m63231a(String str, StringBuilder sb) {
        if (str == null) {
            str = "";
        }
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i < length) {
            char charAt = str.charAt(i);
            String str2 = charAt != '\t' ? charAt != '\n' ? charAt != '\r' ? charAt != '\"' ? charAt != '&' ? charAt != '<' ? charAt != '>' ? null : "&gt;" : "&lt;" : "&amp;" : "&quot;" : "&#13;" : "&#10;" : "&#9;";
            if (str2 != null) {
                if (i2 < i) {
                    sb.append((CharSequence) str, i2, i);
                }
                this.f8445b.append(str2);
                i2 = i + 1;
            }
            i++;
        }
        if (i2 < i) {
            this.f8445b.append((CharSequence) str, i2, i);
        }
    }
}
