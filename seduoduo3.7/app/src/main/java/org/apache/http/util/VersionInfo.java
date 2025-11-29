package org.apache.http.util;

import java.util.Map;

/* loaded from: classes3.dex */
public class VersionInfo {

    /* renamed from: a */
    public final String f44221a;

    /* renamed from: b */
    public final String f44222b;

    /* renamed from: c */
    public final String f44223c;

    /* renamed from: d */
    public final String f44224d;

    /* renamed from: e */
    public final String f44225e;

    public VersionInfo(String str, String str2, String str3, String str4, String str5) {
        Args.m475a(str, "Package identifier");
        this.f44221a = str;
        String str6 = "UNAVAILABLE";
        this.f44222b = str2 == null ? str6 : str2;
        this.f44223c = str3 == null ? str6 : str3;
        this.f44224d = str4 == null ? str6 : str4;
        this.f44225e = str5 != null ? str5 : str6;
    }

    /* renamed from: a */
    public final String m424a() {
        return this.f44223c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.f44221a.length() + 20 + this.f44222b.length() + this.f44223c.length() + this.f44224d.length() + this.f44225e.length());
        sb.append("VersionInfo(");
        sb.append(this.f44221a);
        sb.append(':');
        sb.append(this.f44222b);
        if (!"UNAVAILABLE".equals(this.f44223c)) {
            sb.append(':');
            sb.append(this.f44223c);
        }
        if (!"UNAVAILABLE".equals(this.f44224d)) {
            sb.append(':');
            sb.append(this.f44224d);
        }
        sb.append(')');
        if (!"UNAVAILABLE".equals(this.f44225e)) {
            sb.append('@');
            sb.append(this.f44225e);
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.apache.http.util.VersionInfo m423a(java.lang.String r4, java.lang.ClassLoader r5) {
        /*
            java.lang.String r0 = "Package identifier"
            org.apache.http.util.Args.m475a(r4, r0)
            if (r5 == 0) goto L8
            goto L10
        L8:
            java.lang.Thread r5 = java.lang.Thread.currentThread()
            java.lang.ClassLoader r5 = r5.getContextClassLoader()
        L10:
            r0 = 0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L46
            r1.<init>()     // Catch: java.io.IOException -> L46
            r2 = 46
            r3 = 47
            java.lang.String r2 = r4.replace(r2, r3)     // Catch: java.io.IOException -> L46
            r1.append(r2)     // Catch: java.io.IOException -> L46
            java.lang.String r2 = "/"
            r1.append(r2)     // Catch: java.io.IOException -> L46
            java.lang.String r2 = "version.properties"
            r1.append(r2)     // Catch: java.io.IOException -> L46
            java.lang.String r1 = r1.toString()     // Catch: java.io.IOException -> L46
            java.io.InputStream r1 = r5.getResourceAsStream(r1)     // Catch: java.io.IOException -> L46
            if (r1 == 0) goto L46
            java.util.Properties r2 = new java.util.Properties     // Catch: java.lang.Throwable -> L41
            r2.<init>()     // Catch: java.lang.Throwable -> L41
            r2.load(r1)     // Catch: java.lang.Throwable -> L41
            r1.close()     // Catch: java.io.IOException -> L47
            goto L47
        L41:
            r2 = move-exception
            r1.close()     // Catch: java.io.IOException -> L46
            throw r2     // Catch: java.io.IOException -> L46
        L46:
            r2 = r0
        L47:
            if (r2 == 0) goto L4d
            org.apache.http.util.VersionInfo r0 = m421a(r4, r2, r5)
        L4d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.http.util.VersionInfo.m423a(java.lang.String, java.lang.ClassLoader):org.apache.http.util.VersionInfo");
    }

    /* renamed from: a */
    public static VersionInfo m421a(String str, Map<?, ?> map, ClassLoader classLoader) {
        String str2;
        String str3;
        String str4;
        Args.m475a(str, "Package identifier");
        String str5 = null;
        if (map != null) {
            String str6 = (String) map.get("info.module");
            if (str6 != null && str6.length() < 1) {
                str6 = null;
            }
            String str7 = (String) map.get("info.release");
            if (str7 != null && (str7.length() < 1 || str7.equals("${pom.version}"))) {
                str7 = null;
            }
            String str8 = (String) map.get("info.timestamp");
            str2 = (str8 == null || (str8.length() >= 1 && !str8.equals("${mvn.timestamp}"))) ? str8 : null;
            str4 = str6;
            str3 = str7;
        } else {
            str4 = null;
            str3 = null;
            str2 = null;
        }
        if (classLoader != null) {
            str5 = classLoader.toString();
        }
        return new VersionInfo(str, str4, str3, str2, str5);
    }

    /* renamed from: a */
    public static String m422a(String str, String str2, Class<?> cls) {
        VersionInfo a = m423a(str2, cls.getClassLoader());
        return String.format("%s/%s (Java/%s)", str, a != null ? a.m424a() : "UNAVAILABLE", System.getProperty("java.version"));
    }
}
