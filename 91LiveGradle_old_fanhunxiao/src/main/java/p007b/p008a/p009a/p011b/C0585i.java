package p007b.p008a.p009a.p011b;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.j256.ormlite.android.AndroidDatabaseConnection;
import com.j256.ormlite.android.apptools.OrmLiteSqliteOpenHelper;
import com.j256.ormlite.dao.AbstractC2116Dao;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.support.DatabaseConnection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: b.a.a.b.i */
public class C0585i extends OrmLiteSqliteOpenHelper {

    /* renamed from: a */
    public List<C0579c> f145a;

    /* renamed from: b */
    public Map<String, AbstractC2116Dao> f146b = new HashMap();

    public C0585i(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, str, cursorFactory, i);
    }

    /* renamed from: a */
    public void mo11233a(ConnectionSource connectionSource, int i, int i2) {
        Log.i("OrmLiteDatabaseHelper", "数据库降级了 oldVersion = " + i + " newVersion = " + i2);
        try {
            for (C0579c cVar : this.f145a) {
                cVar.mo11221a(connectionSource, i, i2);
            }
        } catch (SQLException e) {
            Log.e("OrmLiteDatabaseHelper", "database downgrade fail", e);
        }
    }

    /* renamed from: a */
    public <T> void mo11234a(Class<T> cls) {
        if (this.f145a == null) {
            this.f145a = new ArrayList();
        }
        C0579c cVar = new C0579c(cls);
        if (mo11235a(cVar)) {
            this.f145a.add(cVar);
        }
    }

    /* renamed from: a */
    public boolean mo11235a(C0579c cVar) {
        if (this.f145a == null || cVar == null) {
            return false;
        }
        String a = cVar.mo11215a();
        for (C0579c cVar2 : this.f145a) {
            if (a.equals(cVar2.mo11215a())) {
                return false;
            }
        }
        return true;
    }

    @Override // com.j256.ormlite.android.apptools.OrmLiteSqliteOpenHelper, java.lang.AutoCloseable
    public void close() {
        super.close();
        synchronized (this) {
            Iterator<Map.Entry<String, AbstractC2116Dao>> it = this.f146b.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue();
                it.remove();
            }
        }
    }

    @Override // com.j256.ormlite.android.apptools.OrmLiteSqliteOpenHelper
    public synchronized AbstractC2116Dao getDao(Class cls) {
        AbstractC2116Dao dao;
        String simpleName = cls.getSimpleName();
        if (this.f146b.containsKey(simpleName)) {
            dao = this.f146b.get(simpleName);
        } else {
            try {
                dao = super.getDao(cls);
                this.f146b.put(simpleName, dao);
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
            for (C0579c cVar : this.f145a) {
                cVar.mo11220a(connectionSource);
            }
        } catch (SQLException e) {
            Log.e("OrmLiteDatabaseHelper", "database create fail", e);
        }
    }

    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        ConnectionSource connectionSource = getConnectionSource();
        DatabaseConnection specialConnection = connectionSource.getSpecialConnection();
        boolean z = true;
        if (specialConnection == null) {
            specialConnection = new AndroidDatabaseConnection(sQLiteDatabase, z, this.cancelQueriesEnabled);
            try {
                connectionSource.saveSpecialConnection(specialConnection);
            } catch (SQLException e) {
                throw new IllegalStateException("Could not save special connection", e);
            }
        } else {
            z = false;
        }
        try {
            mo11233a(connectionSource, i, i2);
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
            for (C0579c cVar : this.f145a) {
                cVar.mo11217a(sQLiteDatabase, connectionSource);
            }
        } catch (SQLException e) {
            Log.e("OrmLiteDatabaseHelper", "database upgrade fail", e);
        }
    }
}
