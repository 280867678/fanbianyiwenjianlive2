package org1.greenrobot.greendao.p532j;

import org.greenrobot.greendao.DaoException;
import org1.greenrobot.greendao.Property;

/* renamed from: h.a.b.j.d */
/* loaded from: classes2.dex */
public class SqlUtils {
    static {
        "0123456789ABCDEF".toCharArray();
    }

    /* renamed from: a */
    public static StringBuilder m190a(StringBuilder sb, String str, Property fVar) {
        if (str != null) {
            sb.append(str);
            sb.append('.');
        }
        sb.append('\"');
        sb.append(fVar.f21019e);
        sb.append('\"');
        return sb;
    }

    /* renamed from: b */
    public static StringBuilder m185b(StringBuilder sb, String[] strArr) {
        for (int i = 0; i < strArr.length; i++) {
            m191a(sb, strArr[i]);
            sb.append("=?");
            if (i < strArr.length - 1) {
                sb.append(',');
            }
        }
        return sb;
    }

    /* renamed from: a */
    public static StringBuilder m191a(StringBuilder sb, String str) {
        sb.append('\"');
        sb.append(str);
        sb.append('\"');
        return sb;
    }

    /* renamed from: a */
    public static StringBuilder m189a(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(".\"");
        sb.append(str2);
        sb.append('\"');
        return sb;
    }

    /* renamed from: a */
    public static StringBuilder m188a(StringBuilder sb, String str, String[] strArr) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            m189a(sb, str, strArr[i]);
            if (i < length - 1) {
                sb.append(',');
            }
        }
        return sb;
    }

    /* renamed from: b */
    public static StringBuilder m186b(StringBuilder sb, String str, String[] strArr) {
        for (int i = 0; i < strArr.length; i++) {
            m189a(sb, str, strArr[i]);
            sb.append("=?");
            if (i < strArr.length - 1) {
                sb.append(',');
            }
        }
        return sb;
    }

    /* renamed from: a */
    public static StringBuilder m187a(StringBuilder sb, String[] strArr) {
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

    /* renamed from: a */
    public static StringBuilder m192a(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 < i - 1) {
                sb.append("?,");
            } else {
                sb.append('?');
            }
        }
        return sb;
    }

    /* renamed from: a */
    public static String m196a(String str, String str2, String[] strArr) {
        StringBuilder sb = new StringBuilder(str);
        sb.append('\"');
        sb.append(str2);
        sb.append('\"');
        sb.append(" (");
        m187a(sb, strArr);
        sb.append(") VALUES (");
        m192a(sb, strArr.length);
        sb.append(')');
        return sb.toString();
    }

    /* renamed from: a */
    public static String m195a(String str, String str2, String[] strArr, boolean z) {
        if (str2 == null || str2.length() < 0) {
            throw new DaoException("Table alias required");
        }
        StringBuilder sb = new StringBuilder(z ? "SELECT DISTINCT " : "SELECT ");
        m188a(sb, str2, strArr);
        sb.append(" FROM ");
        sb.append('\"');
        sb.append(str);
        sb.append('\"');
        sb.append(' ');
        sb.append(str2);
        sb.append(' ');
        return sb.toString();
    }

    /* renamed from: a */
    public static String m194a(String str, String[] strArr) {
        String str2 = '\"' + str + '\"';
        StringBuilder sb = new StringBuilder("DELETE FROM ");
        sb.append(str2);
        if (strArr != null && strArr.length > 0) {
            sb.append(" WHERE ");
            m186b(sb, str2, strArr);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String m193a(String str, String[] strArr, String[] strArr2) {
        String str2 = '\"' + str + '\"';
        StringBuilder sb = new StringBuilder("UPDATE ");
        sb.append(str2);
        sb.append(" SET ");
        m185b(sb, strArr);
        sb.append(" WHERE ");
        m186b(sb, str2, strArr2);
        return sb.toString();
    }
}
