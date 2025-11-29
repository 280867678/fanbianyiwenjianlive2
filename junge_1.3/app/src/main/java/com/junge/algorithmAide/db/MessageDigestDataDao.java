package com.junge.algorithmAide.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.junge.algorithmAide.bean.MessageDigestData;
import g.a.a.a;
import g.a.a.f;
import g.a.a.h.c;

/* loaded from: classes.dex */
public class MessageDigestDataDao extends a<MessageDigestData, Long> {
    public static final String TABLENAME = "MESSAGE_DIGEST_DATA";

    /* loaded from: classes.dex */
    public static class Properties {
        public static final f Id = new f(0, Long.class, "id", true, "_id");
        public static final f MethodName = new f(1, String.class, "methodName", false, "METHOD_NAME");
        public static final f Results = new f(2, String.class, "results", false, "RESULTS");
        public static final f CallStack = new f(3, String.class, "callStack", false, "CALL_STACK");
        public static final f ParamText = new f(4, String.class, "paramText", false, "PARAM_TEXT");
        public static final f ParamBase64 = new f(5, String.class, "paramBase64", false, "PARAM_BASE64");
        public static final f Time = new f(6, Long.TYPE, "time", false, "TIME");
    }

    public MessageDigestDataDao(g.a.a.j.a aVar) {
        super(aVar);
    }

    public MessageDigestDataDao(g.a.a.j.a aVar, DaoSession daoSession) {
        super(aVar, daoSession);
    }

    public static void createTable(g.a.a.h.a aVar, boolean z) {
        String str = z ? "IF NOT EXISTS " : "";
        aVar.d("CREATE TABLE " + str + "\"MESSAGE_DIGEST_DATA\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"METHOD_NAME\" TEXT,\"RESULTS\" TEXT,\"CALL_STACK\" TEXT,\"PARAM_TEXT\" TEXT,\"PARAM_BASE64\" TEXT,\"TIME\" INTEGER NOT NULL );");
    }

    public static void dropTable(g.a.a.h.a aVar, boolean z) {
        StringBuilder i = b.a.a.a.a.i("DROP TABLE ");
        i.append(z ? "IF EXISTS " : "");
        i.append("\"MESSAGE_DIGEST_DATA\"");
        aVar.d(i.toString());
    }

    public final void bindValues(SQLiteStatement sQLiteStatement, MessageDigestData messageDigestData) {
        sQLiteStatement.clearBindings();
        Long id = messageDigestData.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String methodName = messageDigestData.getMethodName();
        if (methodName != null) {
            sQLiteStatement.bindString(2, methodName);
        }
        String results = messageDigestData.getResults();
        if (results != null) {
            sQLiteStatement.bindString(3, results);
        }
        String callStack = messageDigestData.getCallStack();
        if (callStack != null) {
            sQLiteStatement.bindString(4, callStack);
        }
        String paramText = messageDigestData.getParamText();
        if (paramText != null) {
            sQLiteStatement.bindString(5, paramText);
        }
        String paramBase64 = messageDigestData.getParamBase64();
        if (paramBase64 != null) {
            sQLiteStatement.bindString(6, paramBase64);
        }
        sQLiteStatement.bindLong(7, messageDigestData.getTime());
    }

    public final void bindValues(c cVar, MessageDigestData messageDigestData) {
        cVar.d();
        Long id = messageDigestData.getId();
        if (id != null) {
            cVar.c(1, id.longValue());
        }
        String methodName = messageDigestData.getMethodName();
        if (methodName != null) {
            cVar.b(2, methodName);
        }
        String results = messageDigestData.getResults();
        if (results != null) {
            cVar.b(3, results);
        }
        String callStack = messageDigestData.getCallStack();
        if (callStack != null) {
            cVar.b(4, callStack);
        }
        String paramText = messageDigestData.getParamText();
        if (paramText != null) {
            cVar.b(5, paramText);
        }
        String paramBase64 = messageDigestData.getParamBase64();
        if (paramBase64 != null) {
            cVar.b(6, paramBase64);
        }
        cVar.c(7, messageDigestData.getTime());
    }

    public Long getKey(MessageDigestData messageDigestData) {
        if (messageDigestData != null) {
            return messageDigestData.getId();
        }
        return null;
    }

    public boolean hasKey(MessageDigestData messageDigestData) {
        return messageDigestData.getId() != null;
    }

    @Override // g.a.a.a
    public final boolean isEntityUpdateable() {
        return true;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // g.a.a.a
    public MessageDigestData readEntity(Cursor cursor, int i) {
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
        return new MessageDigestData(valueOf, string, string2, string3, string4, cursor.isNull(i7) ? null : cursor.getString(i7), cursor.getLong(i + 6));
    }

    public void readEntity(Cursor cursor, MessageDigestData messageDigestData, int i) {
        int i2 = i + 0;
        String str = null;
        messageDigestData.setId(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)));
        int i3 = i + 1;
        messageDigestData.setMethodName(cursor.isNull(i3) ? null : cursor.getString(i3));
        int i4 = i + 2;
        messageDigestData.setResults(cursor.isNull(i4) ? null : cursor.getString(i4));
        int i5 = i + 3;
        messageDigestData.setCallStack(cursor.isNull(i5) ? null : cursor.getString(i5));
        int i6 = i + 4;
        messageDigestData.setParamText(cursor.isNull(i6) ? null : cursor.getString(i6));
        int i7 = i + 5;
        if (!cursor.isNull(i7)) {
            str = cursor.getString(i7);
        }
        messageDigestData.setParamBase64(str);
        messageDigestData.setTime(cursor.getLong(i + 6));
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

    public final Long updateKeyAfterInsert(MessageDigestData messageDigestData, long j) {
        messageDigestData.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }
}
