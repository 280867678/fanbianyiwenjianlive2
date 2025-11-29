package p007b.p008a.p009a.p011b;

import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.table.TableUtils;
import com.p056cz.db_ormlite.CollectionUtil;
import java.sql.SQLException;
import java.util.List;

/* renamed from: b.a.a.b.c */
public class C0579c<T> {

    /* renamed from: a */
    public Class<T> f135a;

    /* renamed from: b */
    public final String f136b;

    public C0579c(Class<T> cls) {
        this.f135a = cls;
        this.f136b = C0581e.m39a(cls);
    }

    /* renamed from: a */
    public String mo11215a() {
        return this.f136b;
    }

    /* renamed from: a */
    public final String mo11216a(List<String> list, List<String> list2) {
        StringBuilder sb = new StringBuilder("");
        if (list == null || list2 == null) {
            return sb.toString();
        }
        int i = 0;
        for (String str : list) {
            if (!CollectionUtil.existValue(str, list2)) {
                if (i != 0) {
                    sb.append(", ");
                }
                sb.append("`");
                sb.append(str);
                sb.append("`");
                i++;
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public void mo11217a(SQLiteDatabase sQLiteDatabase, ConnectionSource connectionSource) {
        List<C0578b> a = C0581e.m40a(sQLiteDatabase, this.f136b);
        List<C0578b> a2 = C0581e.m41a(connectionSource, this.f135a);
        if (a.isEmpty() && a2.isEmpty()) {
            Log.d("DatabaseHandler", "数据表结构都为空！不是合法的数据库bean！！！");
        } else if (a.isEmpty()) {
            Log.d("DatabaseHandler", "新增表");
            mo11220a(connectionSource);
        } else if (a2.isEmpty()) {
            Log.e("DatabaseHandler", "删除表");
            mo11222b(connectionSource);
        } else {
            mo11219a(sQLiteDatabase, connectionSource, a, a2);
        }
    }

    /* renamed from: a */
    public final void mo11218a(SQLiteDatabase sQLiteDatabase, ConnectionSource connectionSource, String str) {
        sQLiteDatabase.beginTransaction();
        String str2 = this.f136b + "_temp";
        try {
            sQLiteDatabase.execSQL("ALTER TABLE " + this.f136b + " RENAME TO " + str2);
            try {
                sQLiteDatabase.execSQL(TableUtils.getCreateTableStatements(connectionSource, this.f135a).get(0));
            } catch (Exception e) {
                e.printStackTrace();
                TableUtils.createTable(connectionSource, this.f135a);
            }
            sQLiteDatabase.execSQL("INSERT INTO " + this.f136b + " (" + str + ")  SELECT " + str + " FROM " + str2);
            StringBuilder sb = new StringBuilder();
            sb.append("DROP TABLE IF EXISTS ");
            sb.append(str2);
            sQLiteDatabase.execSQL(sb.toString());
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
        } catch (Exception e2) {
            e2.printStackTrace();
            throw new SQLException("upgrade database table struct fail");
        } catch (Throwable th) {
            sQLiteDatabase.endTransaction();
            throw th;
        }
    }

    /* renamed from: a */
    public final void mo11219a(SQLiteDatabase sQLiteDatabase, ConnectionSource connectionSource, List<C0578b> list, List<C0578b> list2) {
        if (C0581e.m49c(list, list2)) {
            Log.d("DatabaseHandler", "数据表已有字段的描述改变");
            mo11223c(connectionSource);
            return;
        }
        List<String> a = C0581e.m43a(list);
        List<String> a2 = C0581e.m43a(list2);
        if (!a.equals(a2)) {
            Log.d("DatabaseHandler", "表发生了变化");
            mo11218a(sQLiteDatabase, connectionSource, mo11216a(a, C0581e.m48b(a, a2)));
            return;
        }
        Log.i("DatabaseHandler", "表没有发生变化,不需要更新数据表");
    }

    /* renamed from: a */
    public void mo11220a(ConnectionSource connectionSource) {
        TableUtils.createTable(connectionSource, this.f135a);
    }

    /* renamed from: a */
    public void mo11221a(ConnectionSource connectionSource, int i, int i2) {
        mo11223c(connectionSource);
    }

    /* renamed from: b */
    public void mo11222b(ConnectionSource connectionSource) {
        TableUtils.dropTable(connectionSource, (Class) this.f135a, true);
    }

    /* renamed from: c */
    public final void mo11223c(ConnectionSource connectionSource) {
        mo11222b(connectionSource);
        mo11220a(connectionSource);
    }
}
