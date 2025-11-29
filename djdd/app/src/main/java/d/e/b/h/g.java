package d.e.b.h;

/* compiled from: DdProtocolParser.java */
/* loaded from: classes.dex */
public class g {

    /* compiled from: DdProtocolParser.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(String str, String str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(java.lang.String r7, d.e.b.h.g.a r8) {
        /*
            java.lang.String r0 = "ddip://"
            boolean r0 = r7.startsWith(r0)
            r1 = 0
            if (r0 != 0) goto L_0x000a
            return r1
        L_0x000a:
            java.lang.String r0 = "//"
            int r0 = r7.indexOf(r0)
            int r2 = r0 + 2
            java.lang.String r3 = "/"
            int r2 = r7.indexOf(r3, r2)
            int r3 = r2 + 1
            java.lang.String r4 = "?"
            int r4 = r7.indexOf(r4, r3)
            r5 = 1
            r6 = -1
            if (r0 == r6) goto L_0x005a
            if (r2 == r6) goto L_0x005a
            if (r4 != r6) goto L_0x002d
            java.lang.String r0 = r7.substring(r3)     // Catch: Exception -> 0x0059
            goto L_0x0031
        L_0x002d:
            java.lang.String r0 = r7.substring(r3, r4)     // Catch: Exception -> 0x0059
        L_0x0031:
            boolean r1 = com.duoduo.util.k0.e(r0)
            if (r1 != 0) goto L_0x0051
            if (r4 == r6) goto L_0x0051
            java.lang.String r1 = "="
            int r2 = r7.indexOf(r1)
            if (r2 == r6) goto L_0x0051
            int r1 = r7.indexOf(r1)
            int r1 = r1 + r5
            java.lang.String r7 = r7.substring(r1)
            java.lang.String r1 = "UTF-8"
            java.lang.String r7 = java.net.URLDecoder.decode(r7, r1)     // Catch: UnsupportedEncodingException -> 0x0051
            goto L_0x0053
        L_0x0051:
            java.lang.String r7 = ""
        L_0x0053:
            if (r8 == 0) goto L_0x005a
            r8.a(r0, r7)
            goto L_0x005a
        L_0x0059:
            return r1
        L_0x005a:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: d.e.b.h.g.a(java.lang.String, d.e.b.h.g$a):boolean");
    }
}
