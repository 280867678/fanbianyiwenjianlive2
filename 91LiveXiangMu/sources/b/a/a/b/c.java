package b.a.a.b;

import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.cz.db_ormlite.CollectionUtil;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.table.TableUtils;
import java.sql.SQLException;
import java.util.List;

/* loaded from: classes2.dex */
public class c<T> {

    /* renamed from: a  reason: collision with root package name */
    public Class<T> f29a;

    /* renamed from: b  reason: collision with root package name */
    public final String f30b;

    public c(Class<T> cls) {
        this.f29a = cls;
        this.f30b = e.a(cls);
    }

    public String a() {
        return this.f30b;
    }

    public final String a(List<String> list, List<String> list2) {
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

    public void a(SQLiteDatabase sQLiteDatabase, ConnectionSource connectionSource) {
        List<b> a2 = e.a(sQLiteDatabase, this.f30b);
        List<b> a3 = e.a(connectionSource, this.f29a);
        if (a2.isEmpty() && a3.isEmpty()) {
            Log.d("DatabaseHandler", "数据表结构都为空！不是合法的数据库bean！！！");
        } else if (a2.isEmpty()) {
            Log.d("DatabaseHandler", "新增表");
            a(connectionSource);
        } else if (a3.isEmpty()) {
            Log.e("DatabaseHandler", "删除表");
            b(connectionSource);
        } else {
            a(sQLiteDatabase, connectionSource, a2, a3);
        }
    }

    public final void a(SQLiteDatabase sQLiteDatabase, ConnectionSource connectionSource, String str) {
        sQLiteDatabase.beginTransaction();
        String str2 = this.f30b + "_temp";
        try {
            try {
                sQLiteDatabase.execSQL("ALTER TABLE " + this.f30b + " RENAME TO " + str2);
                try {
                    sQLiteDatabase.execSQL(TableUtils.getCreateTableStatements(connectionSource, this.f29a).get(0));
                } catch (Exception e) {
                    e.printStackTrace();
                    TableUtils.createTable(connectionSource, this.f29a);
                }
                StringBuilder sb = new StringBuilder();
                sb.append("INSERT INTO ");
                sb.append(this.f30b);
                sb.append(" (");
                sb.append(str);
                sb.append(")  SELECT ");
                sb.append(str);
                sb.append(" FROM ");
                sb.append(str2);
                sQLiteDatabase.execSQL(sb.toString());
                StringBuilder sb2 = new StringBuilder();
                sb2.append("DROP TABLE IF EXISTS ");
                sb2.append(str2);
                sQLiteDatabase.execSQL(sb2.toString());
                sQLiteDatabase.setTransactionSuccessful();
            } catch (Exception e2) {
                e2.printStackTrace();
                throw new SQLException("upgrade database table struct fail");
            }
        } finally {
            sQLiteDatabase.endTransaction();
        }
    }

    public final void a(SQLiteDatabase sQLiteDatabase, ConnectionSource connectionSource, List<b> list, List<b> list2) {
        if (e.c(list, list2)) {
            Log.d("DatabaseHandler", "数据表已有字段的描述改变");
            c(connectionSource);
            return;
        }
        List<String> a2 = e.a(list);
        List<String> a3 = e.a(list2);
        if (!a2.equals(a3)) {
            Log.d("DatabaseHandler", "表发生了变化");
            a(sQLiteDatabase, connectionSource, a(a2, e.b(a2, a3)));
            return;
        }
        Log.i("DatabaseHandler", "表没有发生变化,不需要更新数据表");
    }

    public void a(ConnectionSource connectionSource) {
        TableUtils.createTable(connectionSource, this.f29a);
    }

    public void a(ConnectionSource connectionSource, int i, int i2) {
        c(connectionSource);
    }

    public void b(ConnectionSource connectionSource) {
        TableUtils.dropTable(connectionSource, (Class) this.f29a, true);
    }

    public final void c(ConnectionSource connectionSource) {
        b(connectionSource);
        a(connectionSource);
    }
}
