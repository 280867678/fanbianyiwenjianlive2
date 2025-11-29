package b.a.a.b;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.j256.ormlite.android.AndroidDatabaseConnection;
import com.j256.ormlite.android.apptools.OrmLiteSqliteOpenHelper;
import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.support.DatabaseConnection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class i extends OrmLiteSqliteOpenHelper {

    /* renamed from: a  reason: collision with root package name */
    public List<c> f48a;

    /* renamed from: b  reason: collision with root package name */
    public Map<String, Dao> f49b = new HashMap();

    public i(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, str, cursorFactory, i);
    }

    public void a(ConnectionSource connectionSource, int i, int i2) {
        Log.i("OrmLiteDatabaseHelper", "数据库降级了 oldVersion = " + i + " newVersion = " + i2);
        try {
            for (c cVar : this.f48a) {
                cVar.a(connectionSource, i, i2);
            }
        } catch (SQLException e) {
            Log.e("OrmLiteDatabaseHelper", "database downgrade fail", e);
        }
    }

    public <T> void a(Class<T> cls) {
        if (this.f48a == null) {
            this.f48a = new ArrayList();
        }
        c cVar = new c(cls);
        if (a(cVar)) {
            this.f48a.add(cVar);
        }
    }

    public boolean a(c cVar) {
        if (this.f48a == null || cVar == null) {
            return false;
        }
        String a2 = cVar.a();
        for (c cVar2 : this.f48a) {
            if (a2.equals(cVar2.a())) {
                return false;
            }
        }
        return true;
    }

    @Override // com.j256.ormlite.android.apptools.OrmLiteSqliteOpenHelper, android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public void close() {
        super.close();
        synchronized (this) {
            Iterator<Map.Entry<String, Dao>> it2 = this.f49b.entrySet().iterator();
            while (it2.hasNext()) {
                it2.next().getValue();
                it2.remove();
            }
        }
    }

    @Override // com.j256.ormlite.android.apptools.OrmLiteSqliteOpenHelper
    public synchronized Dao getDao(Class cls) {
        Dao dao;
        String simpleName = cls.getSimpleName();
        if (this.f49b.containsKey(simpleName)) {
            dao = this.f49b.get(simpleName);
        } else {
            try {
                dao = super.getDao(cls);
                this.f49b.put(simpleName, dao);
            } catch (SQLException e) {
                Log.e("OrmLiteDatabaseHelper", "database operate fail", e);
                return null;
            }
        }
        return dao;
    }

    @Override // com.j256.ormlite.android.apptools.OrmLiteSqliteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase, ConnectionSource connectionSource) {
        try {
            for (c cVar : this.f48a) {
                cVar.a(connectionSource);
            }
        } catch (SQLException e) {
            Log.e("OrmLiteDatabaseHelper", "database create fail", e);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        ConnectionSource connectionSource = getConnectionSource();
        DatabaseConnection specialConnection = connectionSource.getSpecialConnection();
        boolean z = true;
        if (specialConnection == null) {
            specialConnection = new AndroidDatabaseConnection(sQLiteDatabase, true, this.cancelQueriesEnabled);
            try {
                connectionSource.saveSpecialConnection(specialConnection);
            } catch (SQLException e) {
                throw new IllegalStateException("Could not save special connection", e);
            }
        } else {
            z = false;
        }
        try {
            a(connectionSource, i, i2);
        } finally {
            if (z) {
                connectionSource.clearSpecialConnection(specialConnection);
            }
        }
    }

    @Override // com.j256.ormlite.android.apptools.OrmLiteSqliteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, ConnectionSource connectionSource, int i, int i2) {
        Log.i("OrmLiteDatabaseHelper", "数据库升级了 oldVersion = " + i + " newVersion = " + i2);
        try {
            for (c cVar : this.f48a) {
                cVar.a(sQLiteDatabase, connectionSource);
            }
        } catch (SQLException e) {
            Log.e("OrmLiteDatabaseHelper", "database upgrade fail", e);
        }
    }
}
