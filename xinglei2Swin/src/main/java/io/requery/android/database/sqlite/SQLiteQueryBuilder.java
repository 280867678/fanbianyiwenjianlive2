package io.requery.android.database.sqlite;

import android.database.Cursor;
import android.database.DatabaseUtils;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.os.CancellationSignal;
import io.requery.android.database.sqlite.SQLiteDatabase.CursorFactory;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

public class SQLiteQueryBuilder {
    private static final String TAG = "SQLiteQueryBuilder";
    private static final Pattern sLimitPattern = Pattern.compile("\\s*\\d+\\s*(,\\s*\\d+\\s*)?");
    private boolean mDistinct = false;
    private CursorFactory mFactory = null;
    private Map<String, String> mProjectionMap = null;
    private boolean mStrict;
    private String mTables = "";
    private StringBuilder mWhereClause = null;

    public void setDistinct(boolean z) {
        this.mDistinct = z;
    }

    public String getTables() {
        return this.mTables;
    }

    public void setTables(String str) {
        this.mTables = str;
    }

    public void appendWhere(CharSequence charSequence) {
        if (this.mWhereClause == null) {
            this.mWhereClause = new StringBuilder(charSequence.length() + 16);
        }
        if (this.mWhereClause.length() == 0) {
            this.mWhereClause.append('(');
        }
        this.mWhereClause.append(charSequence);
    }

    public void appendWhereEscapeString(String str) {
        if (this.mWhereClause == null) {
            this.mWhereClause = new StringBuilder(str.length() + 16);
        }
        if (this.mWhereClause.length() == 0) {
            this.mWhereClause.append('(');
        }
        DatabaseUtils.appendEscapedSQLString(this.mWhereClause, str);
    }

    public void setProjectionMap(Map<String, String> map) {
        this.mProjectionMap = map;
    }

    public void setCursorFactory(CursorFactory cursorFactory) {
        this.mFactory = cursorFactory;
    }

    public void setStrict(boolean z) {
        this.mStrict = z;
    }

    public static String buildQueryString(boolean z, String str, String[] strArr, String str2, String str3, String str4, String str5, String str6) {
        if (TextUtils.isEmpty(str3)) {
            if (!TextUtils.isEmpty(str4)) {
                throw new IllegalArgumentException("HAVING clauses are only permitted when using a groupBy clause");
            }
        }
        if (!TextUtils.isEmpty(str6)) {
            if (!sLimitPattern.matcher(str6).matches()) {
                str = new StringBuilder();
                str.append("invalid LIMIT clauses:");
                str.append(str6);
                throw new IllegalArgumentException(str.toString());
            }
        }
        StringBuilder stringBuilder = new StringBuilder(120);
        stringBuilder.append("SELECT ");
        if (z) {
            stringBuilder.append("DISTINCT ");
        }
        if (strArr == null || !strArr.length) {
            stringBuilder.append("* ");
        } else {
            appendColumns(stringBuilder, strArr);
        }
        stringBuilder.append("FROM ");
        stringBuilder.append(str);
        appendClause(stringBuilder, " WHERE ", str2);
        appendClause(stringBuilder, " GROUP BY ", str3);
        appendClause(stringBuilder, " HAVING ", str4);
        appendClause(stringBuilder, " ORDER BY ", str5);
        appendClause(stringBuilder, " LIMIT ", str6);
        return stringBuilder.toString();
    }

    private static void appendClause(StringBuilder stringBuilder, String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            stringBuilder.append(str);
            stringBuilder.append(str2);
        }
    }

    public static void appendColumns(StringBuilder stringBuilder, String[] strArr) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            if (str != null) {
                if (i > 0) {
                    stringBuilder.append(", ");
                }
                stringBuilder.append(str);
            }
        }
        stringBuilder.append(32);
    }

    public Cursor query(SQLiteDatabase sQLiteDatabase, String[] strArr, String str, String[] strArr2, String str2, String str3, String str4) {
        return query(sQLiteDatabase, strArr, str, strArr2, str2, str3, str4, null, null);
    }

    public Cursor query(SQLiteDatabase sQLiteDatabase, String[] strArr, String str, String[] strArr2, String str2, String str3, String str4, String str5) {
        return query(sQLiteDatabase, strArr, str, strArr2, str2, str3, str4, str5, null);
    }

    public Cursor query(SQLiteDatabase sQLiteDatabase, String[] strArr, String str, String[] strArr2, String str2, String str3, String str4, String str5, CancellationSignal cancellationSignal) {
        String str6 = str;
        if (this.mTables == null) {
            return null;
        }
        SQLiteDatabase sQLiteDatabase2;
        if (!r7.mStrict || str6 == null || str.length() <= 0) {
            sQLiteDatabase2 = sQLiteDatabase;
            CancellationSignal cancellationSignal2 = cancellationSignal;
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("(");
            stringBuilder.append(str);
            stringBuilder.append(")");
            sQLiteDatabase2 = sQLiteDatabase;
            sQLiteDatabase.validateSql(buildQuery(strArr, stringBuilder.toString(), str2, str3, str4, str5), cancellationSignal);
        }
        String buildQuery = buildQuery(strArr, str, str2, str3, str4, str5);
        String str7 = TAG;
        if (Log.isLoggable(str7, 3)) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Performing query: ");
            stringBuilder.append(buildQuery);
            Log.d(str7, stringBuilder.toString());
        }
        return sQLiteDatabase.rawQueryWithFactory(r7.mFactory, buildQuery, strArr2, SQLiteDatabase.findEditTable(r7.mTables), cancellationSignal);
    }

    public String buildQuery(String[] strArr, String str, String str2, String str3, String str4, String str5) {
        String[] computeProjection = computeProjection(strArr);
        strArr = new StringBuilder();
        StringBuilder stringBuilder = this.mWhereClause;
        Object obj = (stringBuilder == null || stringBuilder.length() <= 0) ? null : 1;
        if (obj != null) {
            strArr.append(this.mWhereClause.toString());
            strArr.append(')');
        }
        if (str != null && str.length() > 0) {
            if (obj != null) {
                strArr.append(" AND ");
            }
            strArr.append('(');
            strArr.append(str);
            strArr.append(')');
        }
        return buildQueryString(this.mDistinct, this.mTables, computeProjection, strArr.toString(), str2, str3, str4, str5);
    }

    public String buildUnionSubQuery(String str, String[] strArr, Set<String> set, int i, String str2, String str3, String str4, String str5) {
        String str6 = str;
        String[] strArr2 = strArr;
        int length = strArr2.length;
        String[] strArr3 = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            String str7 = strArr2[i2];
            Set<String> set2;
            if (str7.equals(str)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("'");
                stringBuilder.append(str2);
                stringBuilder.append("' AS ");
                stringBuilder.append(str);
                strArr3[i2] = stringBuilder.toString();
                set2 = set;
                int i3 = i;
            } else {
                String str8 = str2;
                set2 = set;
                if (i2 > i) {
                    if (!set.contains(str7)) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("NULL AS ");
                        stringBuilder2.append(str7);
                        strArr3[i2] = stringBuilder2.toString();
                    }
                }
                strArr3[i2] = str7;
            }
        }
        return buildQuery(strArr3, str3, str4, str5, null, null);
    }

    public String buildUnionQuery(String[] strArr, String str, String str2) {
        StringBuilder stringBuilder = new StringBuilder(128);
        int length = strArr.length;
        String str3 = this.mDistinct ? " UNION " : " UNION ALL ";
        for (int i = 0; i < length; i++) {
            if (i > 0) {
                stringBuilder.append(str3);
            }
            stringBuilder.append(strArr[i]);
        }
        appendClause(stringBuilder, " ORDER BY ", str);
        appendClause(stringBuilder, " LIMIT ", str2);
        return stringBuilder.toString();
    }

    private java.lang.String[] computeProjection(java.lang.String[] r6) {
        /* JADX: method processing error */
/*
Error: java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:410)
	at jadx.core.dex.visitors.regions.LoopRegionVisitor.fixIterableType(LoopRegionVisitor.java:308)
	at jadx.core.dex.visitors.regions.LoopRegionVisitor.checkIterableForEach(LoopRegionVisitor.java:249)
	at jadx.core.dex.visitors.regions.LoopRegionVisitor.processLoopRegion(LoopRegionVisitor.java:68)
	at jadx.core.dex.visitors.regions.LoopRegionVisitor.enterRegion(LoopRegionVisitor.java:52)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:56)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:58)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:58)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:58)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:58)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:58)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:18)
	at jadx.core.dex.visitors.regions.LoopRegionVisitor.visit(LoopRegionVisitor.java:46)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r5 = this;
        r0 = 0;
        if (r6 == 0) goto L_0x0053;
    L_0x0003:
        r1 = r6.length;
        if (r1 <= 0) goto L_0x0053;
    L_0x0006:
        r1 = r5.mProjectionMap;
        if (r1 == 0) goto L_0x0052;
    L_0x000a:
        r1 = r6.length;
        r1 = new java.lang.String[r1];
        r2 = r6.length;
    L_0x000e:
        if (r0 >= r2) goto L_0x0051;
    L_0x0010:
        r3 = r6[r0];
        r4 = r5.mProjectionMap;
        r4 = r4.get(r3);
        r4 = (java.lang.String) r4;
        if (r4 == 0) goto L_0x001f;
    L_0x001c:
        r1[r0] = r4;
        goto L_0x0035;
    L_0x001f:
        r4 = r5.mStrict;
        if (r4 != 0) goto L_0x0038;
    L_0x0023:
        r4 = " AS ";
        r4 = r3.contains(r4);
        if (r4 != 0) goto L_0x0033;
    L_0x002b:
        r4 = " as ";
        r4 = r3.contains(r4);
        if (r4 == 0) goto L_0x0038;
    L_0x0033:
        r1[r0] = r3;
    L_0x0035:
        r0 = r0 + 1;
        goto L_0x000e;
    L_0x0038:
        r1 = new java.lang.IllegalArgumentException;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "Invalid column ";
        r2.append(r3);
        r6 = r6[r0];
        r2.append(r6);
        r6 = r2.toString();
        r1.<init>(r6);
        throw r1;
    L_0x0051:
        return r1;
    L_0x0052:
        return r6;
    L_0x0053:
        r6 = r5.mProjectionMap;
        if (r6 == 0) goto L_0x008d;
    L_0x0057:
        r6 = r6.entrySet();
        r1 = r6.size();
        r1 = new java.lang.String[r1];
        r6 = r6.iterator();
    L_0x0065:
        r2 = r6.hasNext();
        if (r2 == 0) goto L_0x008c;
    L_0x006b:
        r2 = r6.next();
        r2 = (java.util.Map.Entry) r2;
        r3 = r2.getKey();
        r3 = (java.lang.String) r3;
        r4 = "_count";
        r3 = r3.equals(r4);
        if (r3 == 0) goto L_0x0080;
    L_0x007f:
        goto L_0x0065;
    L_0x0080:
        r3 = r0 + 1;
        r2 = r2.getValue();
        r2 = (java.lang.String) r2;
        r1[r0] = r2;
        r0 = r3;
        goto L_0x0065;
    L_0x008c:
        return r1;
    L_0x008d:
        r6 = 0;
        return r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.requery.android.database.sqlite.SQLiteQueryBuilder.computeProjection(java.lang.String[]):java.lang.String[]");
    }
}
