package tencent.p712w6;

import android.text.TextUtils;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: tencent.w6.v */
/* loaded from: classes.dex */
public final class HttpUtil {

    /* renamed from: a */
    public static final Pattern f23549a = Pattern.compile("bytes (\\d+)-(\\d+)/(?:\\d+|\\*)");

    /* renamed from: b */
    public static final Pattern f23550b = Pattern.compile("bytes (?:(?:\\d+-\\d+)|\\*)/(\\d+)");

    /* renamed from: a */
    public static String m1856a(long j, long j2) {
        if (j == 0 && j2 == -1) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("bytes=");
        sb.append(j);
        sb.append("-");
        if (j2 != -1) {
            sb.append((j + j2) - 1);
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0034  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long m1855b(java.lang.String r9, java.lang.String r10) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            java.lang.String r1 = "]"
            java.lang.String r2 = "HttpUtil"
            if (r0 != 0) goto L2c
            long r3 = java.lang.Long.parseLong(r9)     // Catch: java.lang.NumberFormatException -> Lf
            goto L2e
        Lf:
            r0 = 28
            int r0 = tencent.p583s1.outline.m3657I(r9, r0)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r0)
            java.lang.String r0 = "Unexpected Content-Length ["
            r3.append(r0)
            r3.append(r9)
            r3.append(r1)
            java.lang.String r0 = r3.toString()
            android.util.Log.e(r2, r0)
        L2c:
            r3 = -1
        L2e:
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            if (r0 != 0) goto Lbc
            java.util.regex.Pattern r0 = tencent.p712w6.HttpUtil.f23549a
            java.util.regex.Matcher r0 = r0.matcher(r10)
            boolean r5 = r0.matches()
            if (r5 == 0) goto Lbc
            r5 = 2
            java.lang.String r5 = r0.group(r5)     // Catch: java.lang.NumberFormatException -> L9f
            java.util.Objects.requireNonNull(r5)     // Catch: java.lang.NumberFormatException -> L9f
            long r5 = java.lang.Long.parseLong(r5)     // Catch: java.lang.NumberFormatException -> L9f
            r7 = 1
            java.lang.String r0 = r0.group(r7)     // Catch: java.lang.NumberFormatException -> L9f
            java.util.Objects.requireNonNull(r0)     // Catch: java.lang.NumberFormatException -> L9f
            long r7 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> L9f
            long r5 = r5 - r7
            r7 = 1
            long r5 = r5 + r7
            r7 = 0
            int r0 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r0 >= 0) goto L64
            r3 = r5
            goto Lbc
        L64:
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 == 0) goto Lbc
            java.lang.String r0 = java.lang.String.valueOf(r9)     // Catch: java.lang.NumberFormatException -> L9f
            int r0 = r0.length()     // Catch: java.lang.NumberFormatException -> L9f
            int r0 = r0 + 26
            java.lang.String r7 = java.lang.String.valueOf(r10)     // Catch: java.lang.NumberFormatException -> L9f
            int r7 = r7.length()     // Catch: java.lang.NumberFormatException -> L9f
            int r0 = r0 + r7
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.NumberFormatException -> L9f
            r7.<init>(r0)     // Catch: java.lang.NumberFormatException -> L9f
            java.lang.String r0 = "Inconsistent headers ["
            r7.append(r0)     // Catch: java.lang.NumberFormatException -> L9f
            r7.append(r9)     // Catch: java.lang.NumberFormatException -> L9f
            java.lang.String r9 = "] ["
            r7.append(r9)     // Catch: java.lang.NumberFormatException -> L9f
            r7.append(r10)     // Catch: java.lang.NumberFormatException -> L9f
            r7.append(r1)     // Catch: java.lang.NumberFormatException -> L9f
            java.lang.String r9 = r7.toString()     // Catch: java.lang.NumberFormatException -> L9f
            android.util.Log.w(r2, r9)     // Catch: java.lang.NumberFormatException -> L9f
            long r3 = java.lang.Math.max(r3, r5)     // Catch: java.lang.NumberFormatException -> L9f
            goto Lbc
        L9f:
            r9 = 27
            int r9 = tencent.p583s1.outline.m3657I(r10, r9)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r9)
            java.lang.String r9 = "Unexpected Content-Range ["
            r0.append(r9)
            r0.append(r10)
            r0.append(r1)
            java.lang.String r9 = r0.toString()
            android.util.Log.e(r2, r9)
        Lbc:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p712w6.HttpUtil.m1855b(java.lang.String, java.lang.String):long");
    }

    /* renamed from: c */
    public static long m1854c(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        Matcher matcher = f23550b.matcher(str);
        if (!matcher.matches()) {
            return -1L;
        }
        String group = matcher.group(1);
        Objects.requireNonNull(group);
        return Long.parseLong(group);
    }
}
