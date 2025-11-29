package b.k.a;

import java.util.regex.Pattern;

/* compiled from: SupportSQLiteQueryBuilder.java */
/* loaded from: classes.dex */
public final class g {
    private static final Pattern j = Pattern.compile("\\s*\\d+\\s*(,\\s*\\d+\\s*)?");

    /* renamed from: b  reason: collision with root package name */
    private final String f2553b;

    /* renamed from: d  reason: collision with root package name */
    private String f2555d;
    private Object[] e;

    /* renamed from: a  reason: collision with root package name */
    private boolean f2552a = false;

    /* renamed from: c  reason: collision with root package name */
    private String[] f2554c = null;
    private String f = null;
    private String g = null;
    private String h = null;
    private String i = null;

    private g(String str) {
        this.f2553b = str;
    }

    public static g e(String str) {
        return new g(str);
    }

    private static boolean f(String str) {
        return str == null || str.length() == 0;
    }

    public g a(String[] strArr) {
        this.f2554c = strArr;
        return this;
    }

    public g b() {
        this.f2552a = true;
        return this;
    }

    public g c(String str) {
        if (f(str) || j.matcher(str).matches()) {
            this.i = str;
            return this;
        }
        throw new IllegalArgumentException("invalid LIMIT clauses:" + str);
    }

    public g d(String str) {
        this.h = str;
        return this;
    }

    public g a(String str, Object[] objArr) {
        this.f2555d = str;
        this.e = objArr;
        return this;
    }

    public g b(String str) {
        this.g = str;
        return this;
    }

    public g a(String str) {
        this.f = str;
        return this;
    }

    public f a() {
        if (!f(this.f) || f(this.g)) {
            StringBuilder sb = new StringBuilder(120);
            sb.append("SELECT ");
            if (this.f2552a) {
                sb.append("DISTINCT ");
            }
            String[] strArr = this.f2554c;
            if (strArr == null || strArr.length == 0) {
                sb.append(" * ");
            } else {
                a(sb, strArr);
            }
            sb.append(" FROM ");
            sb.append(this.f2553b);
            a(sb, " WHERE ", this.f2555d);
            a(sb, " GROUP BY ", this.f);
            a(sb, " HAVING ", this.g);
            a(sb, " ORDER BY ", this.h);
            a(sb, " LIMIT ", this.i);
            return new b(sb.toString(), this.e);
        }
        throw new IllegalArgumentException("HAVING clauses are only permitted when using a groupBy clause");
    }

    private static void a(StringBuilder sb, String str, String str2) {
        if (!f(str2)) {
            sb.append(str);
            sb.append(str2);
        }
    }

    private static void a(StringBuilder sb, String[] strArr) {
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
}
