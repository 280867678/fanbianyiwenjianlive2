package com.junge.algorithmAide.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.junge.algorithmAide.bean.CipherData;
import g.a.a.a;
import g.a.a.f;
import g.a.a.h.c;

/* loaded from: classes.dex */
public class CipherDataDao extends a<CipherData, Long> {
    public static final String TABLENAME = "CIPHER_DATA";

    /* loaded from: classes.dex */
    public static class Properties {
        public static final f Id = new f(0, Long.class, "id", true, "_id");
        public static final f MethodName = new f(1, String.class, "methodName", false, "METHOD_NAME");
        public static final f ResultsBase64 = new f(2, String.class, "resultsBase64", false, "RESULTS_BASE64");
        public static final f CallStack = new f(3, String.class, "callStack", false, "CALL_STACK");
        public static final f ParamBase64 = new f(4, String.class, "paramBase64", false, "PARAM_BASE64");
        public static final f KeyBase64 = new f(5, String.class, "keyBase64", false, "KEY_BASE64");
        public static final f IvBase64 = new f(6, String.class, "ivBase64", false, "IV_BASE64");
        public static final f Type = new f(7, Integer.TYPE, "type", false, "TYPE");
        public static final f Time = new f(8, Long.TYPE, "time", false, "TIME");
        public static final f KeyType = new f(9, String.class, "keyType", false, "KEY_TYPE");
    }

    public CipherDataDao(g.a.a.j.a aVar) {
        super(aVar);
    }

    public CipherDataDao(g.a.a.j.a aVar, DaoSession daoSession) {
        super(aVar, daoSession);
    }

    public static void createTable(g.a.a.h.a aVar, boolean z) {
        String str = z ? "IF NOT EXISTS " : "";
        aVar.d("CREATE TABLE " + str + "\"CIPHER_DATA\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"METHOD_NAME\" TEXT,\"RESULTS_BASE64\" TEXT,\"CALL_STACK\" TEXT,\"PARAM_BASE64\" TEXT,\"KEY_BASE64\" TEXT,\"IV_BASE64\" TEXT,\"TYPE\" INTEGER NOT NULL ,\"TIME\" INTEGER NOT NULL ,\"KEY_TYPE\" TEXT);");
    }

    public static void dropTable(g.a.a.h.a aVar, boolean z) {
        StringBuilder i = b.a.a.a.a.i("DROP TABLE ");
        i.append(z ? "IF EXISTS " : "");
        i.append("\"CIPHER_DATA\"");
        aVar.d(i.toString());
    }

    public final void bindValues(SQLiteStatement sQLiteStatement, CipherData cipherData) {
        sQLiteStatement.clearBindings();
        Long id = cipherData.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String methodName = cipherData.getMethodName();
        if (methodName != null) {
            sQLiteStatement.bindString(2, methodName);
        }
        String resultsBase64 = cipherData.getResultsBase64();
        if (resultsBase64 != null) {
            sQLiteStatement.bindString(3, resultsBase64);
        }
        String callStack = cipherData.getCallStack();
        if (callStack != null) {
            sQLiteStatement.bindString(4, callStack);
        }
        String paramBase64 = cipherData.getParamBase64();
        if (paramBase64 != null) {
            sQLiteStatement.bindString(5, paramBase64);
        }
        String keyBase64 = cipherData.getKeyBase64();
        if (keyBase64 != null) {
            sQLiteStatement.bindString(6, keyBase64);
        }
        String ivBase64 = cipherData.getIvBase64();
        if (ivBase64 != null) {
            sQLiteStatement.bindString(7, ivBase64);
        }
        sQLiteStatement.bindLong(8, cipherData.getType());
        sQLiteStatement.bindLong(9, cipherData.getTime());
        String keyType = cipherData.getKeyType();
        if (keyType != null) {
            sQLiteStatement.bindString(10, keyType);
        }
    }

    public final void bindValues(c cVar, CipherData cipherData) {
        cVar.d();
        Long id = cipherData.getId();
        if (id != null) {
            cVar.c(1, id.longValue());
        }
        String methodName = cipherData.getMethodName();
        if (methodName != null) {
            cVar.b(2, methodName);
        }
        String resultsBase64 = cipherData.getResultsBase64();
        if (resultsBase64 != null) {
            cVar.b(3, resultsBase64);
        }
        String callStack = cipherData.getCallStack();
        if (callStack != null) {
            cVar.b(4, callStack);
        }
        String paramBase64 = cipherData.getParamBase64();
        if (paramBase64 != null) {
            cVar.b(5, paramBase64);
        }
        String keyBase64 = cipherData.getKeyBase64();
        if (keyBase64 != null) {
            cVar.b(6, keyBase64);
        }
        String ivBase64 = cipherData.getIvBase64();
        if (ivBase64 != null) {
            cVar.b(7, ivBase64);
        }
        cVar.c(8, cipherData.getType());
        cVar.c(9, cipherData.getTime());
        String keyType = cipherData.getKeyType();
        if (keyType != null) {
            cVar.b(10, keyType);
        }
    }

    public Long getKey(CipherData cipherData) {
        if (cipherData != null) {
            return cipherData.getId();
        }
        return null;
    }

    public boolean hasKey(CipherData cipherData) {
        return cipherData.getId() != null;
    }

    @Override // g.a.a.a
    public final boolean isEntityUpdateable() {
        return true;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // g.a.a.a
    public CipherData readEntity(Cursor cursor, int i) {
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
        String string5 = cursor.isNull(i7) ? null : cursor.getString(i7);
        int i8 = i + 6;
        String string6 = cursor.isNull(i8) ? null : cursor.getString(i8);
        int i9 = cursor.getInt(i + 7);
        long j = cursor.getLong(i + 8);
        int i10 = i + 9;
        return new CipherData(valueOf, string, string2, string3, string4, string5, string6, i9, j, cursor.isNull(i10) ? null : cursor.getString(i10));
    }

    public void readEntity(Cursor cursor, CipherData cipherData, int i) {
        int i2 = i + 0;
        String str = null;
        cipherData.setId(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)));
        int i3 = i + 1;
        cipherData.setMethodName(cursor.isNull(i3) ? null : cursor.getString(i3));
        int i4 = i + 2;
        cipherData.setResultsBase64(cursor.isNull(i4) ? null : cursor.getString(i4));
        int i5 = i + 3;
        cipherData.setCallStack(cursor.isNull(i5) ? null : cursor.getString(i5));
        int i6 = i + 4;
        cipherData.setParamBase64(cursor.isNull(i6) ? null : cursor.getString(i6));
        int i7 = i + 5;
        cipherData.setKeyBase64(cursor.isNull(i7) ? null : cursor.getString(i7));
        int i8 = i + 6;
        cipherData.setIvBase64(cursor.isNull(i8) ? null : cursor.getString(i8));
        cipherData.setType(cursor.getInt(i + 7));
        cipherData.setTime(cursor.getLong(i + 8));
        int i9 = i + 9;
        if (!cursor.isNull(i9)) {
            str = cursor.getString(i9);
        }
        cipherData.setKeyType(str);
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

    public final Long updateKeyAfterInsert(CipherData cipherData, long j) {
        cipherData.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }
}
