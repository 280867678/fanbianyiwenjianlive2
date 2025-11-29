package com.junge.algorithmAide.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.junge.algorithmAide.bean.DynamicClassData;
import g.a.a.a;
import g.a.a.f;
import g.a.a.h.c;

/* loaded from: classes.dex */
public class DynamicClassDataDao extends a<DynamicClassData, Long> {
    public static final String TABLENAME = "DYNAMIC_CLASS_DATA";

    /* loaded from: classes.dex */
    public static class Properties {
        public static final f Id = new f(0, Long.class, "id", true, "_id");
        public static final f ClassName = new f(1, String.class, "className", false, "CLASS_NAME");
        public static final f MethodName = new f(2, String.class, "methodName", false, "METHOD_NAME");
        public static final f Results = new f(3, String.class, "results", false, "RESULTS");
        public static final f CallStack = new f(4, String.class, "callStack", false, "CALL_STACK");
        public static final f Param = new f(5, String.class, "param", false, "PARAM");
        public static final f Time = new f(6, Long.TYPE, "time", false, "TIME");
    }

    public DynamicClassDataDao(g.a.a.j.a aVar) {
        super(aVar);
    }

    public DynamicClassDataDao(g.a.a.j.a aVar, DaoSession daoSession) {
        super(aVar, daoSession);
    }

    public static void createTable(g.a.a.h.a aVar, boolean z) {
        String str = z ? "IF NOT EXISTS " : "";
        aVar.d("CREATE TABLE " + str + "\"DYNAMIC_CLASS_DATA\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"CLASS_NAME\" TEXT,\"METHOD_NAME\" TEXT,\"RESULTS\" TEXT,\"CALL_STACK\" TEXT,\"PARAM\" TEXT,\"TIME\" INTEGER NOT NULL );");
    }

    public static void dropTable(g.a.a.h.a aVar, boolean z) {
        StringBuilder i = b.a.a.a.a.i("DROP TABLE ");
        i.append(z ? "IF EXISTS " : "");
        i.append("\"DYNAMIC_CLASS_DATA\"");
        aVar.d(i.toString());
    }

    public final void bindValues(SQLiteStatement sQLiteStatement, DynamicClassData dynamicClassData) {
        sQLiteStatement.clearBindings();
        Long id = dynamicClassData.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String className = dynamicClassData.getClassName();
        if (className != null) {
            sQLiteStatement.bindString(2, className);
        }
        String methodName = dynamicClassData.getMethodName();
        if (methodName != null) {
            sQLiteStatement.bindString(3, methodName);
        }
        String results = dynamicClassData.getResults();
        if (results != null) {
            sQLiteStatement.bindString(4, results);
        }
        String callStack = dynamicClassData.getCallStack();
        if (callStack != null) {
            sQLiteStatement.bindString(5, callStack);
        }
        String param = dynamicClassData.getParam();
        if (param != null) {
            sQLiteStatement.bindString(6, param);
        }
        sQLiteStatement.bindLong(7, dynamicClassData.getTime());
    }

    public final void bindValues(c cVar, DynamicClassData dynamicClassData) {
        cVar.d();
        Long id = dynamicClassData.getId();
        if (id != null) {
            cVar.c(1, id.longValue());
        }
        String className = dynamicClassData.getClassName();
        if (className != null) {
            cVar.b(2, className);
        }
        String methodName = dynamicClassData.getMethodName();
        if (methodName != null) {
            cVar.b(3, methodName);
        }
        String results = dynamicClassData.getResults();
        if (results != null) {
            cVar.b(4, results);
        }
        String callStack = dynamicClassData.getCallStack();
        if (callStack != null) {
            cVar.b(5, callStack);
        }
        String param = dynamicClassData.getParam();
        if (param != null) {
            cVar.b(6, param);
        }
        cVar.c(7, dynamicClassData.getTime());
    }

    public Long getKey(DynamicClassData dynamicClassData) {
        if (dynamicClassData != null) {
            return dynamicClassData.getId();
        }
        return null;
    }

    public boolean hasKey(DynamicClassData dynamicClassData) {
        return dynamicClassData.getId() != null;
    }

    @Override // g.a.a.a
    public final boolean isEntityUpdateable() {
        return true;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // g.a.a.a
    public DynamicClassData readEntity(Cursor cursor, int i) {
        int i2 = i + 0;
        Long valueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        int i3 = i + 1;
        String string = cursor.isNull(i3) ? null : cursor.getString(i3);
        int i4 = i + 2;
        String string2 = cursor.isNull(i4) ? null : cursor.getString(i4);
        int i5 = i + 3;
        String string3 = cursor.isNull(i5) ? null : cursor.getString(i5);
        int i6 = i + 4;
        String string4 = cursor.isNull(i6) ? null : cursor.getString(i6);
        int i7 = i + 5;
        return new DynamicClassData(valueOf, string, string2, string3, string4, cursor.isNull(i7) ? null : cursor.getString(i7), cursor.getLong(i + 6));
    }

    public void readEntity(Cursor cursor, DynamicClassData dynamicClassData, int i) {
        int i2 = i + 0;
        String str = null;
        dynamicClassData.setId(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)));
        int i3 = i + 1;
        dynamicClassData.setClassName(cursor.isNull(i3) ? null : cursor.getString(i3));
        int i4 = i + 2;
        dynamicClassData.setMethodName(cursor.isNull(i4) ? null : cursor.getString(i4));
        int i5 = i + 3;
        dynamicClassData.setResults(cursor.isNull(i5) ? null : cursor.getString(i5));
        int i6 = i + 4;
        dynamicClassData.setCallStack(cursor.isNull(i6) ? null : cursor.getString(i6));
        int i7 = i + 5;
        if (!cursor.isNull(i7)) {
            str = cursor.getString(i7);
        }
        dynamicClassData.setParam(str);
        dynamicClassData.setTime(cursor.getLong(i + 6));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // g.a.a.a
    public Long readKey(Cursor cursor, int i) {
        int i2 = i + 0;
        if (cursor.isNull(i2)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i2));
    }

    public final Long updateKeyAfterInsert(DynamicClassData dynamicClassData, long j) {
        dynamicClassData.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }
}
