package p067e.p068a.p089u.p090a.p091d;

import java.util.ArrayList;
import java.util.List;
import p067e.p068a.p097w.StringUtils;

/* renamed from: e.a.u.a.d.e0 */
/* loaded from: classes.dex */
public class XmlWriter {

    /* renamed from: a */
    public List<String> f12013a = new ArrayList();

    /* renamed from: b */
    public StringBuilder f12014b = new StringBuilder();

    /* renamed from: a */
    public XmlWriter m10602a(String str) {
        StringBuilder sb = this.f12014b;
        sb.append("<");
        sb.append(str);
        sb.append(">");
        this.f12013a.add(str);
        return this;
    }

    /* renamed from: b */
    public byte[] m10600b() {
        return toString().getBytes(StringUtils.f12095a);
    }

    public String toString() {
        return this.f12014b.toString();
    }

    /* renamed from: b */
    public XmlWriter m10599b(String str) {
        m10601a(str, this.f12014b);
        return this;
    }

    /* renamed from: a */
    public XmlWriter m10603a() {
        List<String> list = this.f12013a;
        StringBuilder sb = this.f12014b;
        sb.append("</");
        sb.append(list.remove(list.size() - 1));
        sb.append(">");
        return this;
    }

    /* renamed from: a */
    public final void m10601a(String str, StringBuilder sb) {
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
                this.f12014b.append(str2);
                i2 = i + 1;
            }
            i++;
        }
        if (i2 < i) {
            this.f12014b.append((CharSequence) str, i2, i);
        }
    }
}
