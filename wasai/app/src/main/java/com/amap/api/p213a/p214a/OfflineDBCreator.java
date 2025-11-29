package com.amap.api.p213a.p214a;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.tencent.open.SocialConstants;

/* renamed from: com.amap.api.a.a.av */
/* loaded from: classes.dex */
public class OfflineDBCreator implements DBCreator {

    /* renamed from: a */
    private static volatile OfflineDBCreator f8700a;

    @Override // com.amap.api.p213a.p214a.DBCreator
    /* renamed from: b */
    public String mo14670b() {
        return "offlineDbV4.db";
    }

    @Override // com.amap.api.p213a.p214a.DBCreator
    /* renamed from: c */
    public int mo14669c() {
        return 2;
    }

    /* renamed from: a */
    public static OfflineDBCreator m16045a() {
        if (f8700a == null) {
            synchronized (OfflineDBCreator.class) {
                if (f8700a == null) {
                    f8700a = new OfflineDBCreator();
                }
            }
        }
        return f8700a;
    }

    private OfflineDBCreator() {
    }

    @Override // com.amap.api.p213a.p214a.DBCreator
    /* renamed from: a */
    public void mo14672a(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS update_item (_id integer primary key autoincrement, title  TEXT, url TEXT,mAdcode TEXT,fileName TEXT,version TEXT,lLocalLength INTEGER,lRemoteLength INTEGER,localPath TEXT,mIndex INTEGER,isProvince INTEGER NOT NULL,mCompleteCode INTEGER,mCityCode TEXT,mState INTEGER,mPinyin TEXT, UNIQUE(mAdcode));");
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS update_item_file (_id integer primary key autoincrement,mAdcode TTEXT, file TEXT);");
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS update_item_download_info (_id integer primary key autoincrement,mAdcode TEXT,fileLength integer,splitter integer,startPos integer,endPos integer, UNIQUE(mAdcode));");
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "DB", "onCreate");
                th.printStackTrace();
            }
        }
    }

    @Override // com.amap.api.p213a.p214a.DBCreator
    /* renamed from: a */
    public void mo14671a(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (sQLiteDatabase != null && i == 1) {
            sQLiteDatabase.execSQL("ALTER TABLE update_item ADD COLUMN mPinyin TEXT;");
            Cursor query = sQLiteDatabase.query("update_item", null, null, null, null, null, null);
            if (query == null) {
                sQLiteDatabase.close();
                sQLiteDatabase = null;
            }
            if (query != null) {
                while (query.moveToNext()) {
                    String string = query.getString(query.getColumnIndex(SocialConstants.PARAM_URL));
                    String substring = string.substring(string.lastIndexOf("/") + 1);
                    sQLiteDatabase.execSQL("update update_item set mPinyin=? where url =?", new String[]{substring.substring(0, substring.lastIndexOf(".")), string});
                }
                query.close();
            }
        }
    }
}
