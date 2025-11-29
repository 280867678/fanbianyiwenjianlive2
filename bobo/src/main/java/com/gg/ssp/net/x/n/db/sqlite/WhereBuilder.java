package com.gg.ssp.net.x.n.db.sqlite;

import android.text.TextUtils;
import com.gg.ssp.net.x.n.db.table.ColumnUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class WhereBuilder {
    private final List<String> whereItems = new ArrayList();

    private WhereBuilder() {
    }

    public static WhereBuilder b() {
        return new WhereBuilder();
    }

    public static WhereBuilder b(String str, String str2, Object obj) {
        WhereBuilder whereBuilder = new WhereBuilder();
        whereBuilder.appendCondition(null, str, str2, obj);
        return whereBuilder;
    }

    public WhereBuilder and(String str, String str2, Object obj) {
        appendCondition(this.whereItems.size() == 0 ? null : "AND", str, str2, obj);
        return this;
    }

    public WhereBuilder and(WhereBuilder whereBuilder) {
        String str = this.whereItems.size() == 0 ? ConstantUtils.PLACEHOLDER_STR_ONE : "AND ";
        return expr(str + "(" + whereBuilder.toString() + ")");
    }

    public WhereBuilder or(String str, String str2, Object obj) {
        appendCondition(this.whereItems.size() == 0 ? null : "OR", str, str2, obj);
        return this;
    }

    public WhereBuilder or(WhereBuilder whereBuilder) {
        String str = this.whereItems.size() == 0 ? ConstantUtils.PLACEHOLDER_STR_ONE : "OR ";
        return expr(str + "(" + whereBuilder.toString() + ")");
    }

    public WhereBuilder expr(String str) {
        List<String> list = this.whereItems;
        list.add(ConstantUtils.PLACEHOLDER_STR_ONE + str);
        return this;
    }

    public int getWhereItemSize() {
        return this.whereItems.size();
    }

    public String toString() {
        if (this.whereItems.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (String str : this.whereItems) {
            sb.append(str);
        }
        return sb.toString();
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:76:0x00a8 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:80:0x0132 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.List, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARNING: Unknown variable types count: 2 */
    private void appendCondition(String str, String str2, String str3, Object obj) {
        StringBuilder sb = new StringBuilder();
        if (this.whereItems.size() > 0) {
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        }
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        }
        sb.append("\"");
        sb.append(str2);
        sb.append("\"");
        if ("!=".equals(str3)) {
            str3 = "<>";
        } else if ("==".equals(str3)) {
            str3 = "=";
        }
        if (obj != null) {
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(str3);
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            int i = 0;
            ?? r2 = 0;
            ?? r22 = 0;
            if ("IN".equalsIgnoreCase(str3)) {
                if (obj instanceof Iterable) {
                    r22 = (Iterable) obj;
                } else if (obj.getClass().isArray()) {
                    int length = Array.getLength(obj);
                    r22 = new ArrayList(length);
                    while (i < length) {
                        r22.add(Array.get(obj, i));
                        i++;
                    }
                }
                if (r22 != 0) {
                    StringBuilder sb2 = new StringBuilder("(");
                    for (Object obj2 : r22) {
                        Object convert2DbValueIfNeeded = ColumnUtils.convert2DbValueIfNeeded(obj2);
                        if (ColumnUtils.isTextColumnDbType(convert2DbValueIfNeeded)) {
                            String convert2SafeExpr = ColumnUtils.convert2SafeExpr(convert2DbValueIfNeeded);
                            sb2.append("'");
                            sb2.append(convert2SafeExpr);
                            sb2.append("'");
                        } else {
                            sb2.append(convert2DbValueIfNeeded);
                        }
                        sb2.append(",");
                    }
                    if (sb2.length() > 1) {
                        sb2.deleteCharAt(sb2.length() - 1);
                    }
                    sb2.append(")");
                    sb.append(sb2.toString());
                } else {
                    throw new IllegalArgumentException("value must be an Array or an Iterable.");
                }
            } else if ("BETWEEN".equalsIgnoreCase(str3)) {
                if (obj instanceof Iterable) {
                    r2 = (Iterable) obj;
                } else if (obj.getClass().isArray()) {
                    int length2 = Array.getLength(obj);
                    r2 = new ArrayList(length2);
                    while (i < length2) {
                        r2.add(Array.get(obj, i));
                        i++;
                    }
                }
                if (r2 != 0) {
                    Iterator it2 = r2.iterator();
                    if (it2.hasNext()) {
                        Object next = it2.next();
                        if (it2.hasNext()) {
                            Object next2 = it2.next();
                            Object convert2DbValueIfNeeded2 = ColumnUtils.convert2DbValueIfNeeded(next);
                            Object convert2DbValueIfNeeded3 = ColumnUtils.convert2DbValueIfNeeded(next2);
                            if (ColumnUtils.isTextColumnDbType(convert2DbValueIfNeeded2)) {
                                String convert2SafeExpr2 = ColumnUtils.convert2SafeExpr(convert2DbValueIfNeeded2);
                                String convert2SafeExpr3 = ColumnUtils.convert2SafeExpr(convert2DbValueIfNeeded3);
                                sb.append("'");
                                sb.append(convert2SafeExpr2);
                                sb.append("'");
                                sb.append(" AND ");
                                sb.append("'");
                                sb.append(convert2SafeExpr3);
                                sb.append("'");
                            } else {
                                sb.append(convert2DbValueIfNeeded2);
                                sb.append(" AND ");
                                sb.append(convert2DbValueIfNeeded3);
                            }
                        } else {
                            throw new IllegalArgumentException("value must contains tow items.");
                        }
                    } else {
                        throw new IllegalArgumentException("value must contains tow items.");
                    }
                } else {
                    throw new IllegalArgumentException("value must be an Array or an Iterable.");
                }
            } else {
                Object convert2DbValueIfNeeded4 = ColumnUtils.convert2DbValueIfNeeded(obj);
                if (ColumnUtils.isTextColumnDbType(convert2DbValueIfNeeded4)) {
                    String convert2SafeExpr4 = ColumnUtils.convert2SafeExpr(convert2DbValueIfNeeded4);
                    sb.append("'");
                    sb.append(convert2SafeExpr4);
                    sb.append("'");
                } else {
                    sb.append(convert2DbValueIfNeeded4);
                }
            }
        } else if ("=".equals(str3)) {
            sb.append(" IS NULL");
        } else if ("<>".equals(str3)) {
            sb.append(" IS NOT NULL");
        } else {
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(str3);
            sb.append(" NULL");
        }
        this.whereItems.add(sb.toString());
    }
}
