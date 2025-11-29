package org.apache.http.cookie;

import java.util.Locale;
import org.apache.http.util.Args;
import org.apache.http.util.TextUtils;

/* loaded from: classes3.dex */
public final class CookieOrigin {

    /* renamed from: a */
    public final String f42923a;

    /* renamed from: b */
    public final int f42924b;

    /* renamed from: c */
    public final String f42925c;

    /* renamed from: d */
    public final boolean f42926d;

    public CookieOrigin(String str, int i, String str2, boolean z) {
        Args.m470b(str, "Host");
        Args.m478a(i, "Port");
        Args.m475a(str2, "Path");
        this.f42923a = str.toLowerCase(Locale.ROOT);
        this.f42924b = i;
        if (!TextUtils.m426b(str2)) {
            this.f42925c = str2;
        } else {
            this.f42925c = "/";
        }
        this.f42926d = z;
    }

    /* renamed from: a */
    public String m1758a() {
        return this.f42923a;
    }

    /* renamed from: b */
    public String m1757b() {
        return this.f42925c;
    }

    /* renamed from: c */
    public int m1756c() {
        return this.f42924b;
    }

    /* renamed from: d */
    public boolean m1755d() {
        return this.f42926d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        if (this.f42926d) {
            sb.append("(secure)");
        }
        sb.append(this.f42923a);
        sb.append(':');
        sb.append(Integer.toString(this.f42924b));
        sb.append(this.f42925c);
        sb.append(']');
        return sb.toString();
    }
}
