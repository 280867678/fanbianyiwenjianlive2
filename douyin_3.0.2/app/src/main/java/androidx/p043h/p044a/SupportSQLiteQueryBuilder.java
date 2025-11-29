package androidx.p043h.p044a;

import java.util.regex.Pattern;

/* renamed from: androidx.h.a.g */
/* loaded from: classes.dex */
public final class SupportSQLiteQueryBuilder {

    /* renamed from: a */
    private static final Pattern f5448a = Pattern.compile("\\s*\\d+\\s*(,\\s*\\d+\\s*)?");

    /* renamed from: c */
    private final String f5450c;

    /* renamed from: e */
    private String f5452e;

    /* renamed from: f */
    private Object[] f5453f;

    /* renamed from: b */
    private boolean f5449b = false;

    /* renamed from: d */
    private String[] f5451d = null;

    /* renamed from: g */
    private String f5454g = null;

    /* renamed from: h */
    private String f5455h = null;

    /* renamed from: i */
    private String f5456i = null;

    /* renamed from: j */
    private String f5457j = null;

    /* renamed from: a */
    public static SupportSQLiteQueryBuilder m33559a(String str) {
        return new SupportSQLiteQueryBuilder(str);
    }

    private SupportSQLiteQueryBuilder(String str) {
        this.f5450c = str;
    }

    /* renamed from: a */
    public SupportSQLiteQueryBuilder m33560a() {
        this.f5449b = true;
        return this;
    }

    /* renamed from: a */
    public SupportSQLiteQueryBuilder m33555a(String[] strArr) {
        this.f5451d = strArr;
        return this;
    }

    /* renamed from: a */
    public SupportSQLiteQueryBuilder m33558a(String str, Object[] objArr) {
        this.f5452e = str;
        this.f5453f = objArr;
        return this;
    }

    /* renamed from: b */
    public SupportSQLiteQueryBuilder m33553b(String str) {
        this.f5454g = str;
        return this;
    }

    /* renamed from: c */
    public SupportSQLiteQueryBuilder m33552c(String str) {
        this.f5455h = str;
        return this;
    }

    /* renamed from: d */
    public SupportSQLiteQueryBuilder m33551d(String str) {
        this.f5456i = str;
        return this;
    }

    /* renamed from: e */
    public SupportSQLiteQueryBuilder m33550e(String str) {
        if (m33549f(str) || f5448a.matcher(str).matches()) {
            this.f5457j = str;
            return this;
        }
        throw new IllegalArgumentException("invalid LIMIT clauses:" + str);
    }

    /* renamed from: b */
    public SupportSQLiteQuery m33554b() {
        if (!m33549f(this.f5454g) || m33549f(this.f5455h)) {
            StringBuilder sb = new StringBuilder(120);
            sb.append("SELECT ");
            if (this.f5449b) {
                sb.append("DISTINCT ");
            }
            String[] strArr = this.f5451d;
            if (strArr == null || strArr.length == 0) {
                sb.append(" * ");
            } else {
                m33556a(sb, strArr);
            }
            sb.append(" FROM ");
            sb.append(this.f5450c);
            m33557a(sb, " WHERE ", this.f5452e);
            m33557a(sb, " GROUP BY ", this.f5454g);
            m33557a(sb, " HAVING ", this.f5455h);
            m33557a(sb, " ORDER BY ", this.f5456i);
            m33557a(sb, " LIMIT ", this.f5457j);
            return new SimpleSQLiteQuery(sb.toString(), this.f5453f);
        }
        throw new IllegalArgumentException("HAVING clauses are only permitted when using a groupBy clause");
    }

    /* renamed from: a */
    private static void m33557a(StringBuilder sb, String str, String str2) {
        if (!m33549f(str2)) {
            sb.append(str);
            sb.append(str2);
        }
    }

    /* renamed from: a */
    private static void m33556a(StringBuilder sb, String[] strArr) {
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
    private static boolean m33549f(String str) {
        return str == null || str.length() == 0;
    }
}
