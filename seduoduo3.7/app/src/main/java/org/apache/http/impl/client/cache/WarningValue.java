package org.apache.http.impl.client.cache;

import java.util.ArrayList;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.http.Header;
import org.apache.http.client.utils.DateUtils;

/* loaded from: classes3.dex */
public class WarningValue {

    /* renamed from: a */
    public static final Pattern f43601a = Pattern.compile("(((\\p{Alnum}([\\p{Alnum}-]*\\p{Alnum})?\\.)*\\p{Alpha}([\\p{Alnum}-]*\\p{Alnum})?\\.?)|(\\d+\\.\\d+\\.\\d+\\.\\d+))(\\:\\d*)?");

    /* renamed from: b */
    public static final Pattern f43602b = Pattern.compile("\"(((Mon|Tue|Wed|Thu|Fri|Sat|Sun), (\\d{2} (Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec) \\d{4}) (\\d{2}:\\d{2}:\\d{2}) GMT)|((Monday|Tuesday|Wednesday|Thursday|Friday|Saturday|Sunday), (\\d{2}-(Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec)-\\d{2}) (\\d{2}:\\d{2}:\\d{2}) GMT)|((Mon|Tue|Wed|Thu|Fri|Sat|Sun) ((Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec) ( |\\d)\\d) (\\d{2}:\\d{2}:\\d{2}) \\d{4}))\"");

    /* renamed from: c */
    public int f43603c;

    /* renamed from: d */
    public int f43604d;

    /* renamed from: e */
    public final String f43605e;

    /* renamed from: f */
    public int f43606f;

    /* renamed from: g */
    public String f43607g;

    /* renamed from: h */
    public String f43608h;

    /* renamed from: i */
    public Date f43609i;

    public WarningValue(String str, int i) {
        this.f43604d = i;
        this.f43603c = i;
        this.f43605e = str;
        m1123i();
    }

    /* renamed from: a */
    public static WarningValue[] m1135a(Header header) {
        ArrayList arrayList = new ArrayList();
        String value = header.getValue();
        int i = 0;
        while (i < value.length()) {
            try {
                WarningValue warningValue = new WarningValue(value, i);
                arrayList.add(warningValue);
                i = warningValue.f43603c;
            } catch (IllegalArgumentException unused) {
                int indexOf = value.indexOf(44, i);
                if (indexOf == -1) {
                    break;
                }
                i = indexOf + 1;
            }
        }
        return (WarningValue[]) arrayList.toArray(new WarningValue[0]);
    }

    /* renamed from: b */
    public void m1134b() {
        while (this.f43603c < this.f43605e.length()) {
            char charAt = this.f43605e.charAt(this.f43603c);
            if (charAt != '\t') {
                if (charAt != '\r') {
                    if (charAt != ' ') {
                        return;
                    }
                } else if (this.f43603c + 2 < this.f43605e.length() && this.f43605e.charAt(this.f43603c + 1) == '\n') {
                    if (this.f43605e.charAt(this.f43603c + 2) == ' ' || this.f43605e.charAt(this.f43603c + 2) == '\t') {
                        this.f43603c += 2;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f43603c++;
        }
    }

    /* renamed from: b */
    public final boolean m1133b(char c) {
        return c >= 0 && c <= 127;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004f, code lost:
        r7.f43603c++;
        r0 = true;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m1132c() {
        /*
            r7 = this;
            java.lang.String r0 = r7.f43605e
            int r1 = r7.f43603c
            char r0 = r0.charAt(r1)
            r1 = 0
            r2 = 34
            if (r0 != r2) goto L6f
            int r0 = r7.f43603c
            r3 = 1
            int r0 = r0 + r3
            r7.f43603c = r0
            r0 = 0
        L14:
            int r4 = r7.f43603c
            java.lang.String r5 = r7.f43605e
            int r5 = r5.length()
            if (r4 >= r5) goto L68
            if (r0 != 0) goto L68
            java.lang.String r4 = r7.f43605e
            int r5 = r7.f43603c
            char r4 = r4.charAt(r5)
            int r5 = r7.f43603c
            int r5 = r5 + r3
            java.lang.String r6 = r7.f43605e
            int r6 = r6.length()
            if (r5 >= r6) goto L4d
            r5 = 92
            if (r4 != r5) goto L4d
            java.lang.String r5 = r7.f43605e
            int r6 = r7.f43603c
            int r6 = r6 + r3
            char r5 = r5.charAt(r6)
            boolean r5 = r7.m1133b(r5)
            if (r5 == 0) goto L4d
            int r4 = r7.f43603c
            int r4 = r4 + 2
            r7.f43603c = r4
            goto L14
        L4d:
            if (r4 != r2) goto L56
            int r0 = r7.f43603c
            int r0 = r0 + r3
            r7.f43603c = r0
            r0 = 1
            goto L14
        L56:
            if (r4 == r2) goto L64
            boolean r4 = r7.m1131c(r4)
            if (r4 != 0) goto L64
            int r4 = r7.f43603c
            int r4 = r4 + r3
            r7.f43603c = r4
            goto L14
        L64:
            r7.m1121k()
            throw r1
        L68:
            if (r0 == 0) goto L6b
            return
        L6b:
            r7.m1121k()
            throw r1
        L6f:
            r7.m1121k()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.http.impl.client.cache.WarningValue.m1132c():void");
    }

    /* renamed from: c */
    public final boolean m1131c(char c) {
        return c == 127 || (c >= 0 && c <= 31);
    }

    /* renamed from: d */
    public void m1130d() {
        if (m1127e(this.f43605e.charAt(this.f43603c))) {
            while (this.f43603c < this.f43605e.length() && m1127e(this.f43605e.charAt(this.f43603c))) {
                this.f43603c++;
            }
            return;
        }
        m1121k();
        throw null;
    }

    /* renamed from: d */
    public final boolean m1129d(char c) {
        return c == '(' || c == ')' || c == '<' || c == '>' || c == '@' || c == ',' || c == ';' || c == ':' || c == '\\' || c == '\"' || c == '/' || c == '[' || c == ']' || c == '?' || c == '=' || c == '{' || c == '}' || c == ' ' || c == '\t';
    }

    /* renamed from: e */
    public final boolean m1127e(char c) {
        return m1133b(c) && !m1131c(c) && !m1129d(c);
    }

    /* renamed from: f */
    public void m1126f() {
        if (this.f43603c + 4 > this.f43605e.length() || !Character.isDigit(this.f43605e.charAt(this.f43603c)) || !Character.isDigit(this.f43605e.charAt(this.f43603c + 1)) || !Character.isDigit(this.f43605e.charAt(this.f43603c + 2)) || this.f43605e.charAt(this.f43603c + 3) != ' ') {
            m1121k();
            throw null;
        }
        String str = this.f43605e;
        int i = this.f43603c;
        this.f43606f = Integer.parseInt(str.substring(i, i + 3));
        this.f43603c += 4;
    }

    /* renamed from: g */
    public void m1125g() {
        int i = this.f43603c;
        Matcher matcher = f43602b.matcher(this.f43605e.substring(i));
        if (matcher.lookingAt()) {
            this.f43603c += matcher.end();
            this.f43609i = DateUtils.m1955a(this.f43605e.substring(i + 1, this.f43603c - 1));
            return;
        }
        m1121k();
        throw null;
    }

    /* renamed from: h */
    public void m1124h() {
        int i = this.f43603c;
        m1132c();
        this.f43608h = this.f43605e.substring(i, this.f43603c);
    }

    /* renamed from: i */
    public void m1123i() {
        m1134b();
        m1126f();
        m1128e();
        m1124h();
        if (this.f43603c + 1 < this.f43605e.length() && this.f43605e.charAt(this.f43603c) == ' ' && this.f43605e.charAt(this.f43603c + 1) == '\"') {
            m1136a(' ');
            m1125g();
        }
        m1134b();
        if (this.f43603c != this.f43605e.length()) {
            m1136a(',');
        }
    }

    /* renamed from: j */
    public Date m1122j() {
        return this.f43609i;
    }

    /* renamed from: k */
    public final void m1121k() {
        String substring = this.f43605e.substring(this.f43604d);
        throw new IllegalArgumentException("Bad warn code \"" + substring + "\"");
    }

    public String toString() {
        return this.f43609i != null ? String.format("%d %s %s \"%s\"", Integer.valueOf(this.f43606f), this.f43607g, this.f43608h, DateUtils.m1952a(this.f43609i)) : String.format("%d %s %s", Integer.valueOf(this.f43606f), this.f43607g, this.f43608h);
    }

    /* renamed from: e */
    public void m1128e() {
        int i = this.f43603c;
        try {
            m1137a();
            this.f43607g = this.f43605e.substring(i, this.f43603c);
            m1136a(' ');
        } catch (IllegalArgumentException unused) {
            this.f43603c = i;
            m1130d();
            this.f43607g = this.f43605e.substring(i, this.f43603c);
            m1136a(' ');
        }
    }

    /* renamed from: a */
    public void m1137a() {
        Matcher matcher = f43601a.matcher(this.f43605e.substring(this.f43603c));
        if (!matcher.find()) {
            m1121k();
            throw null;
        } else if (matcher.start() == 0) {
            this.f43603c += matcher.end();
        } else {
            m1121k();
            throw null;
        }
    }

    /* renamed from: a */
    public void m1136a(char c) {
        if (this.f43603c + 1 > this.f43605e.length() || c != this.f43605e.charAt(this.f43603c)) {
            m1121k();
            throw null;
        } else {
            this.f43603c++;
        }
    }
}
