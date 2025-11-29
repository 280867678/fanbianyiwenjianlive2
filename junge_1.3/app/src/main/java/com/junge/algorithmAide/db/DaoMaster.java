package com.junge.algorithmAide.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import g.a.a.b;
import g.a.a.h.a;
import g.a.a.h.g;
import g.a.a.i.d;

/* loaded from: classes.dex */
public class DaoMaster extends b {
    public static final int SCHEMA_VERSION = 1;

    /* loaded from: classes.dex */
    public static class DevOpenHelper extends OpenHelper {
        public DevOpenHelper(Context context, String str) {
            super(context, str);
        }

        public DevOpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory) {
            super(context, str, cursorFactory);
        }

        @Override // g.a.a.h.b
        public void onUpgrade(a aVar, int i, int i2) {
            Log.i("greenDAO", "Upgrading schema from version " + i + " to " + i2 + " by dropping all tables");
            DaoMaster.dropAllTables(aVar, true);
            onCreate(aVar);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class OpenHelper extends g.a.a.h.b {
        public OpenHelper(Context context, String str) {
            super(context, str, 1);
        }

        public OpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory) {
            super(context, str, cursorFactory, 1);
        }

        @Override // g.a.a.h.b
        public void onCreate(a aVar) {
            Log.i("greenDAO", "Creating tables for schema version 1");
            DaoMaster.createAllTables(aVar, false);
        }
    }

    public DaoMaster(SQLiteDatabase sQLiteDatabase) {
        this(new g(sQLiteDatabase));
    }

    public DaoMaster(a aVar) {
        super(aVar, 1);
        registerDaoClass(CipherDataDao.class);
        registerDaoClass(DynamicClassDataDao.class);
        registerDaoClass(MessageDigestDataDao.class);
    }

    public static void createAllTables(a aVar, boolean z) {
        CipherDataDao.createTable(aVar, z);
        DynamicClassDataDao.createTable(aVar, z);
        MessageDigestDataDao.createTable(aVar, z);
    }

    public static void dropAllTables(a aVar, boolean z) {
        CipherDataDao.dropTable(aVar, z);
        DynamicClassDataDao.dropTable(aVar, z);
        MessageDigestDataDao.dropTable(aVar, z);
    }

    public static DaoSession newDevSession(Context context, String str) {
        return new DaoMaster(new DevOpenHelper(context, str).getWritableDb()).newSession();
    }

    @Override // g.a.a.b
    public DaoSession newSession() {
        return new DaoSession(this.db, d.Session, this.daoConfigMap);
    }

    @Override // g.a.a.b
    public DaoSession newSession(d dVar) {
        return new DaoSession(this.db, dVar, this.daoConfigMap);
    }
}
