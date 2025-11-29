package androidx.p046h.p047a;

import java.util.regex.Pattern;

/* renamed from: androidx.h.a.g */
/* loaded from: classes.dex */
public final class SupportSQLiteQueryBuilder {

    /* renamed from: a */
    private static final Pattern f6903a = Pattern.compile("\\s*\\d+\\s*(,\\s*\\d+\\s*)?");

    /* renamed from: c */
    private final String f6905c;

    /* renamed from: e */
    private String f6907e;

    /* renamed from: f */
    private Object[] f6908f;

    /* renamed from: b */
    private boolean f6904b = false;

    /* renamed from: d */
    private String[] f6906d = null;

    /* renamed from: g */
    private String f6909g = null;

    /* renamed from: h */
    private String f6910h = null;

    /* renamed from: i */
    private String f6911i = null;

    /* renamed from: j */
    private String f6912j = null;

    /* renamed from: a */
    public static SupportSQLiteQueryBuilder m37240a(String str) {
        return new SupportSQLiteQueryBuilder(str);
    }

    private SupportSQLiteQueryBuilder(String str) {
        this.f6905c = str;
    }

    /* renamed from: a */
    public SupportSQLiteQueryBuilder m37241a() {
        this.f6904b = true;
        return this;
    }

    /* renamed from: a */
    public SupportSQLiteQueryBuilder m37236a(String[] strArr) {
        this.f6906d = strArr;
        return this;
    }

    /* renamed from: a */
    public SupportSQLiteQueryBuilder m37239a(String str, Object[] objArr) {
        this.f6907e = str;
        this.f6908f = objArr;
        return this;
    }

    /* renamed from: b */
    public SupportSQLiteQueryBuilder m37234b(String str) {
        this.f6909g = str;
        return this;
    }

    /* renamed from: c */
    public SupportSQLiteQueryBuilder m37233c(String str) {
        this.f6910h = str;
        return this;
    }

    /* renamed from: d */
    public SupportSQLiteQueryBuilder m37232d(String str) {
        this.f6911i = str;
        return this;
    }

    /* renamed from: e */
    public SupportSQLiteQueryBuilder m37231e(String str) {
        if (m37230f(str) || f6903a.matcher(str).matches()) {
            this.f6912j = str;
            return this;
        }
        throw new IllegalArgumentException("invalid LIMIT clauses:" + str);
    }

    /* renamed from: b */
    public SupportSQLiteQuery m37235b() {
        if (!m37230f(this.f6909g) || m37230f(this.f6910h)) {
            StringBuilder sb = new StringBuilder(120);
            sb.append("SELECT ");
            if (this.f6904b) {
                sb.append("DISTINCT ");
            }
            String[] strArr = this.f6906d;
            if (strArr == null || strArr.length == 0) {
                sb.append(" * ");
            } else {
                m37237a(sb, strArr);
            }
            sb.append(" FROM ");
            sb.append(this.f6905c);
            m37238a(sb, " WHERE ", this.f6907e);
            m37238a(sb, " GROUP BY ", this.f6909g);
            m37238a(sb, " HAVING ", this.f6910h);
            m37238a(sb, " ORDER BY ", this.f6911i);
            m37238a(sb, " LIMIT ", this.f6912j);
            return new SimpleSQLiteQuery(sb.toString(), this.f6908f);
        }
        throw new IllegalArgumentException("HAVING clauses are only permitted when using a groupBy clause");
    }

    /* renamed from: a */
    private static void m37238a(StringBuilder sb, String str, String str2) {
        if (!m37230f(str2)) {
            sb.append(str);
            sb.append(str2);
        }
    }

    /* renamed from: a */
    private static void m37237a(StringBuilder sb, String[] strArr) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(str);
        }
        sb.append(' ');
    }

    /* renamed from: f */
    private static boolean m37230f(String str) {
        return str == null || str.length() == 0;
    }
}
