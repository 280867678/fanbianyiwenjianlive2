package b.a.a.b;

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

/* loaded from: classes2.dex */
public class e {
    public static <T> String a(Class<T> cls) {
        DatabaseTable databaseTable = (DatabaseTable) cls.getAnnotation(DatabaseTable.class);
        if (databaseTable != null && databaseTable.tableName() != null && databaseTable.tableName().length() > 0) {
            return databaseTable.tableName();
        }
        String entityName = JavaxPersistence.getEntityName(cls);
        return entityName == null ? cls.getSimpleName().toLowerCase() : entityName;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0055, code lost:
        if (0 == 0) goto L_0x0058;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0058, code lost:
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List<b> a(SQLiteDatabase sQLiteDatabase, String str) {
        String str2;
        List<b> arrayList = new ArrayList<>();
        Cursor cursor = null;
        try {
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
                        arrayList = a(cursor.getString(columnIndex));
                    }
                } else {
                    str2 = "数据库操作失败";
                }
                Log.i("DatabaseUtil", str2);
            } catch (Exception e) {
                Log.e("DatabaseUtil", "create old table statements fail", e);
            }
        } finally {
            if (0 != 0) {
                cursor.close();
            }
        }
    }

    public static <T> List<b> a(ConnectionSource connectionSource, Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        try {
            return a(TableUtils.getCreateTableStatements(connectionSource, cls).get(0));
        } catch (SQLException e) {
            Log.e("DatabaseUtil", "create new table statements fail", e);
            return arrayList;
        }
    }

    public static List<b> a(String str) {
        String[] split;
        ArrayList arrayList = new ArrayList();
        for (String str2 : str.substring(str.indexOf("(") + 1, str.length() - 1).split(", ")) {
            if (str2.contains("(") || str2.contains(")")) {
                str2 = str2.replace("(", "").replace(")", "");
            }
            String trim = str2.trim();
            if (trim.startsWith("`")) {
                String[] split2 = trim.split("` ");
                arrayList.add(new b(split2[0].replace("`", ""), split2[1]));
            } else {
                boolean contains = trim.contains(",");
                String[] split3 = trim.split(" `");
                if (contains) {
                    for (String str3 : split3[1].replace("`", "").split(",")) {
                        a(arrayList, str3, "UniqueCombo");
                    }
                } else {
                    a(arrayList, split3[1].replace("`", ""), split3[0]);
                }
            }
        }
        return arrayList;
    }

    public static List<String> a(List<b> list) {
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        for (b bVar : list) {
            arrayList.add(bVar.b());
        }
        return arrayList;
    }

    public static List<String> a(List<String> list, List<String> list2) {
        ArrayList arrayList = new ArrayList();
        if (!(list == null || list2 == null)) {
            for (String str : list) {
                boolean z = false;
                Iterator<String> it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    String next = it2.next();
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

    public static void a(List<b> list, String str, String str2) {
        if (list == null || list.isEmpty()) {
            Log.e("DatabaseUtil", "list is null.");
        } else if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            Log.e("DatabaseUtil", "columnName is null or limit is null.");
        } else {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                b bVar = list.get(i);
                if (str.equals(bVar.b())) {
                    bVar.a(bVar.a() + ConstantUtils.PLACEHOLDER_STR_ONE + str2);
                    return;
                }
            }
            list.add(new b(str, str2));
        }
    }

    public static boolean a(b bVar, b bVar2) {
        if (bVar == null || bVar2 == null) {
            return false;
        }
        String b2 = bVar.b();
        String a2 = bVar.a();
        if (b2 == null || !b2.equals(bVar2.b())) {
            return false;
        }
        String a3 = bVar2.a();
        if (a2 == null && a3 == null) {
            return false;
        }
        return a2 == null || a3 == null || !a2.equals(a3);
    }

    public static boolean a(List<b> list, b bVar) {
        if (bVar == null || TextUtils.isEmpty(bVar.b())) {
            return false;
        }
        for (b bVar2 : list) {
            if (a(bVar, bVar2)) {
                return true;
            }
        }
        return false;
    }

    public static List<String> b(List<String> list, List<String> list2) {
        return a(list, list2);
    }

    public static boolean c(List<b> list, List<b> list2) {
        if (!(list == null || list2 == null)) {
            for (b bVar : list) {
                if (a(list2, bVar)) {
                    return true;
                }
            }
        }
        return false;
    }
}
