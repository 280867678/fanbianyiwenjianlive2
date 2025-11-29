package p468j.p469a.p470a.p472i;

import p468j.p469a.p470a.C7984d;
import p468j.p469a.p470a.C7987g;

/* renamed from: j.a.a.i.d */
/* loaded from: classes2.dex */
public class C7996d {

    /* renamed from: a */
    private static final char[] f31243a = "0123456789ABCDEF".toCharArray();

    /* renamed from: a */
    public static StringBuilder m449a(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(".\"");
        sb.append(str2);
        sb.append('\"');
        return sb;
    }

    /* renamed from: b */
    public static StringBuilder m448b(StringBuilder sb, String str, String[] strArr) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            m449a(sb, str, strArr[i]);
            if (i < length - 1) {
                sb.append(',');
            }
        }
        return sb;
    }

    /* renamed from: c */
    public static StringBuilder m447c(StringBuilder sb, String[] strArr) {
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
    public static StringBuilder m446d(StringBuilder sb, String str, String[] strArr) {
        for (int i = 0; i < strArr.length; i++) {
            m449a(sb, str, strArr[i]).append("=?");
            if (i < strArr.length - 1) {
                sb.append(',');
            }
        }
        return sb;
    }

    /* renamed from: e */
    public static StringBuilder m445e(StringBuilder sb, int i) {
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
    public static StringBuilder m444f(StringBuilder sb, String str, C7987g c7987g) {
        if (str != null) {
            sb.append(str);
            sb.append('.');
        }
        sb.append('\"');
        sb.append(c7987g.f31218e);
        sb.append('\"');
        return sb;
    }

    /* renamed from: g */
    public static String m443g(String str, String[] strArr) {
        String str2 = '\"' + str + '\"';
        StringBuilder sb = new StringBuilder("DELETE FROM ");
        sb.append(str2);
        if (strArr != null && strArr.length > 0) {
            sb.append(" WHERE ");
            m446d(sb, str2, strArr);
        }
        return sb.toString();
    }

    /* renamed from: h */
    public static String m442h(String str, String str2, String[] strArr) {
        StringBuilder sb = new StringBuilder(str);
        sb.append('\"');
        sb.append(str2);
        sb.append('\"');
        sb.append(" (");
        m447c(sb, strArr);
        sb.append(") VALUES (");
        m445e(sb, strArr.length);
        sb.append(')');
        return sb.toString();
    }

    /* renamed from: i */
    public static String m441i(String str, String str2, String[] strArr, boolean z) {
        if (str2 == null || str2.length() < 0) {
            throw new C7984d("Table alias required");
        }
        StringBuilder sb = new StringBuilder(z ? "SELECT DISTINCT " : "SELECT ");
        m448b(sb, str2, strArr).append(" FROM ");
        sb.append('\"');
        sb.append(str);
        sb.append('\"');
        sb.append(' ');
        sb.append(str2);
        sb.append(' ');
        return sb.toString();
    }
}
