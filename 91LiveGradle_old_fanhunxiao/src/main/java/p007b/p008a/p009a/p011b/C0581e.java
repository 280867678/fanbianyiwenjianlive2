package p007b.p008a.p009a.p011b;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Log;
import com.j256.ormlite.misc.JavaxPersistence;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.table.DatabaseTable;
import com.j256.ormlite.table.TableUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: b.a.a.b.e */
public class C0581e {
    /* renamed from: a */
    public static <T> String m39a(Class<T> cls) {
        DatabaseTable databaseTable = (DatabaseTable) cls.getAnnotation(DatabaseTable.class);
        if (databaseTable != null && databaseTable.tableName() != null && databaseTable.tableName().length() > 0) {
            return databaseTable.tableName();
        }
        String entityName = JavaxPersistence.getEntityName(cls);
        return entityName == null ? cls.getSimpleName().toLowerCase() : entityName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r7v9. Raw type applied. Possible types: java.util.List<b.a.a.b.b> */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0049, code lost:
        if (r3 == null) goto L_0x0058;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x004b, code lost:
        r3.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0055, code lost:
        if (0 == 0) goto L_0x0058;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0058, code lost:
        return r1;
     */
    /* renamed from: a */
    public static List<C0578b> m40a(SQLiteDatabase sQLiteDatabase, String str) {
        String str2;
        List arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            String[] strArr = new String[2];
            strArr[0] = "table";
            strArr[1] = str;
            cursor = sQLiteDatabase.rawQuery("select * from sqlite_master where type = ? AND name = ?", strArr);
            if (cursor != null) {
                cursor.moveToFirst();
                int columnIndex = cursor.getColumnIndex("sql");
                if (-1 == columnIndex || cursor.getCount() <= 0) {
                    str2 = "不存在旧表";
                } else {
                    arrayList = m42a(cursor.getString(columnIndex));
                }
            } else {
                str2 = "数据库操作失败";
            }
            Log.i("DatabaseUtil", str2);
        } catch (Exception e) {
            Log.e("DatabaseUtil", "create old table statements fail", e);
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static <T> List<C0578b> m41a(ConnectionSource connectionSource, Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        try {
            return m42a(TableUtils.getCreateTableStatements(connectionSource, cls).get(0));
        } catch (SQLException e) {
            Log.e("DatabaseUtil", "create new table statements fail", e);
            return arrayList;
        }
    }

    /* renamed from: a */
    public static List<C0578b> m42a(String str) {
        ArrayList arrayList = new ArrayList();
        String[] split = str.substring(str.indexOf("(") + 1, str.length() - 1).split(", ");
        for (String str2 : split) {
            if (str2.contains("(") || str2.contains(")")) {
                str2 = str2.replace("(", "").replace(")", "");
            }
            String trim = str2.trim();
            if (trim.startsWith("`")) {
                String[] split2 = trim.split("` ");
                arrayList.add(new C0578b(split2[0].replace("`", ""), split2[1]));
            } else {
                boolean contains = trim.contains(",");
                String[] split3 = trim.split(" `");
                if (contains) {
                    for (String str3 : split3[1].replace("`", "").split(",")) {
                        m45a(arrayList, str3, "UniqueCombo");
                    }
                } else {
                    m45a(arrayList, split3[1].replace("`", ""), split3[0]);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static List<String> m43a(List<C0578b> list) {
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        for (C0578b bVar : list) {
            arrayList.add(bVar.mo11213b());
        }
        return arrayList;
    }

    /* renamed from: a */
    public static List<String> m44a(List<String> list, List<String> list2) {
        ArrayList arrayList = new ArrayList();
        if (!(list == null || list2 == null)) {
            for (String str : list) {
                boolean z = false;
                Iterator<String> it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String next = it.next();
                    if (next != null && next.equals(str)) {
                        z = true;
                        break;
                    }
                }
                if (!z) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static void m45a(List<C0578b> list, String str, String str2) {
        if (list == null || list.isEmpty()) {
            Log.e("DatabaseUtil", "list is null.");
        } else if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            Log.e("DatabaseUtil", "columnName is null or limit is null.");
        } else {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C0578b bVar = list.get(i);
                if (str.equals(bVar.mo11213b())) {
                    bVar.mo11212a(bVar.mo11211a() + ConstantUtils.PLACEHOLDER_STR_ONE + str2);
                    return;
                }
            }
            list.add(new C0578b(str, str2));
        }
    }

    /* renamed from: a */
    public static boolean m46a(C0578b bVar, C0578b bVar2) {
        if (bVar == null || bVar2 == null) {
            return false;
        }
        String b = bVar.mo11213b();
        String a = bVar.mo11211a();
        if (b == null || !b.equals(bVar2.mo11213b())) {
            return false;
        }
        String a2 = bVar2.mo11211a();
        if (a == null && a2 == null) {
            return false;
        }
        return a == null || a2 == null || !a.equals(a2);
    }

    /* renamed from: a */
    public static boolean m47a(List<C0578b> list, C0578b bVar) {
        if (bVar == null || TextUtils.isEmpty(bVar.mo11213b())) {
            return false;
        }
        for (C0578b bVar2 : list) {
            if (m46a(bVar, bVar2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static List<String> m48b(List<String> list, List<String> list2) {
        return m44a(list, list2);
    }

    /* renamed from: c */
    public static boolean m49c(List<C0578b> list, List<C0578b> list2) {
        if (!(list == null || list2 == null)) {
            for (C0578b bVar : list) {
                if (m47a(list2, bVar)) {
                    return true;
                }
            }
        }
        return false;
    }
}
