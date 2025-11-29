package org.xutils.p602db.sqlite;

import android.text.TextUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.xutils.p602db.converter.ColumnConverterFactory;
import org.xutils.p602db.table.ColumnUtils;

/* renamed from: org.xutils.db.sqlite.WhereBuilder */
/* loaded from: classes3.dex */
public class WhereBuilder {

    /* renamed from: a */
    private final List<String> f66883a = new ArrayList();

    private WhereBuilder() {
    }

    /* renamed from: b */
    public static WhereBuilder m943b() {
        return new WhereBuilder();
    }

    /* renamed from: b */
    public static WhereBuilder m942b(String str, String str2, Object obj) {
        WhereBuilder whereBuilder = new WhereBuilder();
        whereBuilder.m944a(null, str, str2, obj);
        return whereBuilder;
    }

    public WhereBuilder and(String str, String str2, Object obj) {
        m944a(this.f66883a.size() == 0 ? null : "AND", str, str2, obj);
        return this;
    }

    public WhereBuilder and(WhereBuilder whereBuilder) {
        String str = this.f66883a.size() == 0 ? ConstantUtils.PLACEHOLDER_STR_ONE : "AND ";
        return expr(str + "(" + whereBuilder.toString() + ")");
    }

    /* renamed from: or */
    public WhereBuilder m941or(String str, String str2, Object obj) {
        m944a(this.f66883a.size() == 0 ? null : "OR", str, str2, obj);
        return this;
    }

    /* renamed from: or */
    public WhereBuilder m940or(WhereBuilder whereBuilder) {
        String str = this.f66883a.size() == 0 ? ConstantUtils.PLACEHOLDER_STR_ONE : "OR ";
        return expr(str + "(" + whereBuilder.toString() + ")");
    }

    public WhereBuilder expr(String str) {
        List<String> list = this.f66883a;
        list.add(ConstantUtils.PLACEHOLDER_STR_ONE + str);
        return this;
    }

    public int getWhereItemSize() {
        return this.f66883a.size();
    }

    public String toString() {
        if (this.f66883a.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (String str : this.f66883a) {
            sb.append(str);
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.List, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Iterable] */
    /* renamed from: a */
    private void m944a(String str, String str2, String str3, Object obj) {
        StringBuilder sb = new StringBuilder();
        if (this.f66883a.size() > 0) {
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
                        if (ColumnDbType.TEXT.equals(ColumnConverterFactory.getDbColumnType(convert2DbValueIfNeeded.getClass()))) {
                            String obj3 = convert2DbValueIfNeeded.toString();
                            if (obj3.indexOf(39) != -1) {
                                obj3 = obj3.replace("'", "''");
                            }
                            sb2.append("'");
                            sb2.append(obj3);
                            sb2.append("'");
                        } else {
                            sb2.append(convert2DbValueIfNeeded);
                        }
                        sb2.append(C16737c.f52602r);
                    }
                    sb2.deleteCharAt(sb2.length() - 1);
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
                            if (ColumnDbType.TEXT.equals(ColumnConverterFactory.getDbColumnType(convert2DbValueIfNeeded2.getClass()))) {
                                String obj4 = convert2DbValueIfNeeded2.toString();
                                if (obj4.indexOf(39) != -1) {
                                    obj4 = obj4.replace("'", "''");
                                }
                                String obj5 = convert2DbValueIfNeeded3.toString();
                                if (obj5.indexOf(39) != -1) {
                                    obj5 = obj5.replace("'", "''");
                                }
                                sb.append("'");
                                sb.append(obj4);
                                sb.append("'");
                                sb.append(" AND ");
                                sb.append("'");
                                sb.append(obj5);
                                sb.append("'");
                            } else {
                                sb.append(convert2DbValueIfNeeded2);
                                sb.append(" AND ");
                                sb.append(convert2DbValueIfNeeded3);
                            }
                        } else {
                            throw new IllegalArgumentException("value must have tow items.");
                        }
                    } else {
                        throw new IllegalArgumentException("value must have tow items.");
                    }
                } else {
                    throw new IllegalArgumentException("value must be an Array or an Iterable.");
                }
            } else {
                Object convert2DbValueIfNeeded4 = ColumnUtils.convert2DbValueIfNeeded(obj);
                if (ColumnDbType.TEXT.equals(ColumnConverterFactory.getDbColumnType(convert2DbValueIfNeeded4.getClass()))) {
                    String obj6 = convert2DbValueIfNeeded4.toString();
                    if (obj6.indexOf(39) != -1) {
                        obj6 = obj6.replace("'", "''");
                    }
                    sb.append("'");
                    sb.append(obj6);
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
        this.f66883a.add(sb.toString());
    }
}
