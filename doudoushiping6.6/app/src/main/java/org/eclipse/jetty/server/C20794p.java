package org.eclipse.jetty.server;

import com.xiaomi.mipush.sdk.C16737c;
import java.util.Enumeration;
import java.util.List;
import java.util.StringTokenizer;
import org.eclipse.jetty.http.C20551j;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.fourthline.cling.model.message.header.ContentRangeHeader;

/* renamed from: org.eclipse.jetty.server.p */
/* loaded from: classes.dex */
public class C20794p {

    /* renamed from: c */
    private static final AbstractC20904e f64683c = C20902d.m3444a(C20794p.class);

    /* renamed from: a */
    long f64684a;

    /* renamed from: b */
    long f64685b;

    public C20794p(long j, long j2) {
        this.f64684a = 0L;
        this.f64685b = 0L;
        this.f64684a = j;
        this.f64685b = j2;
    }

    /* renamed from: a */
    public long m4247a() {
        return this.f64684a;
    }

    /* renamed from: b */
    public long m4244b() {
        return this.f64685b;
    }

    /* renamed from: a */
    public static List m4245a(Enumeration enumeration, long j) {
        int indexOf;
        long parseLong;
        long j2;
        Object obj = null;
        while (enumeration.hasMoreElements()) {
            StringTokenizer stringTokenizer = new StringTokenizer((String) enumeration.nextElement(), "=,", false);
            Object obj2 = obj;
            String str = null;
            while (true) {
                try {
                    if (stringTokenizer.hasMoreTokens()) {
                        try {
                            str = stringTokenizer.nextToken().trim();
                            indexOf = str.indexOf(45);
                        } catch (NumberFormatException e) {
                            f64683c.mo3414a("Bad range format: {}", str);
                            f64683c.mo3390d(e);
                        }
                        if (indexOf >= 0) {
                            int i = indexOf + 1;
                            if (str.indexOf(C16737c.f52603s, i) < 0) {
                                if (indexOf == 0) {
                                    if (i < str.length()) {
                                        j2 = Long.parseLong(str.substring(i).trim());
                                        parseLong = -1;
                                    } else {
                                        f64683c.mo3414a("Bad range format: {}", str);
                                    }
                                } else if (i < str.length()) {
                                    parseLong = Long.parseLong(str.substring(0, indexOf).trim());
                                    j2 = Long.parseLong(str.substring(i).trim());
                                } else {
                                    parseLong = Long.parseLong(str.substring(0, indexOf).trim());
                                    j2 = -1;
                                }
                                if (!(parseLong == -1 && j2 == -1) && (parseLong == -1 || j2 == -1 || parseLong <= j2)) {
                                    if (parseLong < j) {
                                        obj2 = LazyList.add(obj2, new C20794p(parseLong, j2));
                                    }
                                }
                            }
                        }
                        if (!C20551j.f63434i.equals(str)) {
                            f64683c.mo3414a("Bad range format: {}", str);
                            break;
                        }
                    }
                } catch (Exception e2) {
                    f64683c.mo3414a("Bad range format: {}", str);
                    f64683c.mo3390d(e2);
                }
            }
            obj = obj2;
        }
        return LazyList.getList(obj, true);
    }

    /* renamed from: a */
    public long m4246a(long j) {
        long j2 = this.f64684a;
        if (j2 >= 0) {
            return j2;
        }
        long j3 = j - this.f64685b;
        if (j3 < 0) {
            return 0L;
        }
        return j3;
    }

    /* renamed from: b */
    public long m4243b(long j) {
        if (this.f64684a < 0) {
            return j - 1;
        }
        long j2 = this.f64685b;
        return (j2 < 0 || j2 >= j) ? j - 1 : j2;
    }

    /* renamed from: c */
    public long m4242c(long j) {
        return (m4243b(j) - m4246a(j)) + 1;
    }

    /* renamed from: d */
    public String m4241d(long j) {
        StringBuilder sb = new StringBuilder(40);
        sb.append(ContentRangeHeader.PREFIX);
        sb.append(m4246a(j));
        sb.append('-');
        sb.append(m4243b(j));
        sb.append("/");
        sb.append(j);
        return sb.toString();
    }

    /* renamed from: e */
    public static String m4240e(long j) {
        StringBuilder sb = new StringBuilder(40);
        sb.append("bytes */");
        sb.append(j);
        return sb.toString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(60);
        sb.append(Long.toString(this.f64684a));
        sb.append(C16737c.f52579I);
        sb.append(Long.toString(this.f64685b));
        return sb.toString();
    }
}
