package p465j.p466a.p467a.p469i;

import p465j.p466a.p467a.C7591d;
import p465j.p466a.p467a.C7594g;

/* renamed from: j.a.a.i.d */
/* loaded from: classes2.dex */
public class C7603d {

    /* renamed from: a */
    private static final char[] f27522a = "0123456789ABCDEF".toCharArray();

    /* renamed from: a */
    public static StringBuilder m32357a(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(".\"");
        sb.append(str2);
        sb.append('\"');
        return sb;
    }

    /* renamed from: b */
    public static StringBuilder m32358b(StringBuilder sb, String str, String[] strArr) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            m32357a(sb, str, strArr[i]);
            if (i < length - 1) {
                sb.append(',');
            }
        }
        return sb;
    }

    /* renamed from: c */
    public static StringBuilder m32359c(StringBuilder sb, String[] strArr) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            sb.append('\"');
            sb.append(strArr[i]);
            sb.append('\"');
            if (i < length - 1) {
                sb.append(',');
            }
        }
        return sb;
    }

    /* renamed from: d */
    public static StringBuilder m32360d(StringBuilder sb, String str, String[] strArr) {
        for (int i = 0; i < strArr.length; i++) {
            m32357a(sb, str, strArr[i]).append("=?");
            if (i < strArr.length - 1) {
                sb.append(',');
            }
        }
        return sb;
    }

    /* renamed from: e */
    public static StringBuilder m32361e(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 < i - 1) {
                sb.append("?,");
            } else {
                sb.append('?');
            }
        }
        return sb;
    }

    /* renamed from: f */
    public static StringBuilder m32362f(StringBuilder sb, String str, C7594g c7594g) {
        if (str != null) {
            sb.append(str);
            sb.append('.');
        }
        sb.append('\"');
        sb.append(c7594g.f27497e);
        sb.append('\"');
        return sb;
    }

    /* renamed from: g */
    public static String m32363g(String str, String[] strArr) {
        String str2 = '\"' + str + '\"';
        StringBuilder sb = new StringBuilder("DELETE FROM ");
        sb.append(str2);
        if (strArr != null && strArr.length > 0) {
            sb.append(" WHERE ");
            m32360d(sb, str2, strArr);
        }
        return sb.toString();
    }

    /* renamed from: h */
    public static String m32364h(String str, String str2, String[] strArr) {
        StringBuilder sb = new StringBuilder(str);
        sb.append('\"');
        sb.append(str2);
        sb.append('\"');
        sb.append(" (");
        m32359c(sb, strArr);
        sb.append(") VALUES (");
        m32361e(sb, strArr.length);
        sb.append(')');
        return sb.toString();
    }

    /* renamed from: i */
    public static String m32365i(String str, String str2, String[] strArr, boolean z) {
        if (str2 == null || str2.length() < 0) {
            throw new C7591d("Table alias required");
        }
        StringBuilder sb = new StringBuilder(z ? "SELECT DISTINCT " : "SELECT ");
        m32358b(sb, str2, strArr).append(" FROM ");
        sb.append('\"');
        sb.append(str);
        sb.append('\"');
        sb.append(' ');
        sb.append(str2);
        sb.append(' ');
        return sb.toString();
    }
}
