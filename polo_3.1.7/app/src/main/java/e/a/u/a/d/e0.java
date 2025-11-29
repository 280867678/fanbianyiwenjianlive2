package e.a.u.a.d;

import e.a.w.m;
import java.util.ArrayList;
import java.util.List;

/* compiled from: XmlWriter.java */
/* loaded from: classes.dex */
public class e0 {

    /* renamed from: a  reason: collision with root package name */
    public List<String> f7771a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public StringBuilder f7772b = new StringBuilder();

    public e0 a(String str) {
        StringBuilder sb = this.f7772b;
        sb.append("<");
        sb.append(str);
        sb.append(">");
        this.f7771a.add(str);
        return this;
    }

    public byte[] b() {
        return toString().getBytes(m.f7853a);
    }

    public String toString() {
        return this.f7772b.toString();
    }

    public e0 b(String str) {
        a(str, this.f7772b);
        return this;
    }

    public e0 a() {
        List<String> list = this.f7771a;
        StringBuilder sb = this.f7772b;
        sb.append("</");
        sb.append(list.remove(list.size() - 1));
        sb.append(">");
        return this;
    }

    public final void a(String str, StringBuilder sb) {
        if (str == null) {
            str = "";
        }
        int length = str.length();
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            char charAt = str.charAt(i2);
            String str2 = charAt != '\t' ? charAt != '\n' ? charAt != '\r' ? charAt != '\"' ? charAt != '&' ? charAt != '<' ? charAt != '>' ? null : "&gt;" : "&lt;" : "&amp;" : "&quot;" : "&#13;" : "&#10;" : "&#9;";
            if (str2 != null) {
                if (i3 < i2) {
                    sb.append((CharSequence) str, i3, i2);
                }
                this.f7772b.append(str2);
                i3 = i2 + 1;
            }
            i2++;
        }
        if (i3 < i2) {
            this.f7772b.append((CharSequence) str, i3, i2);
        }
    }
}
