package com.yaoxiaowen.download.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.yaoxiaowen.download.config.InnerConstant;
import com.yaoxiaowen.download.utils.LogUtils;

/* loaded from: classes6.dex */
public class DbOpenHelper extends SQLiteOpenHelper {
    public static final String TAG = "DbOpenHelper";

    public DbOpenHelper(Context context) {
        super(context, InnerConstant.Db.NAME_DB, (SQLiteDatabase.CursorFactory) null, getVersionCode(context));
    }

    private static int getVersionCode(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Exception e) {
            LogUtils.e(TAG, "创建数据库失败 ");
            e.printStackTrace();
            return 0;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        LogUtils.i(TAG, "onCreate() -> info=create table if not exists download_info(id varchar(500),downloadUrl varchar(100),filePath varchar(100),size integer,downloadLocation integer,downloadStatus integer)");
        sQLiteDatabase.execSQL("create table if not exists download_info(id varchar(500),downloadUrl varchar(100),filePath varchar(100),size integer,downloadLocation integer,downloadStatus integer)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL("drop table if exists download_info");
        onCreate(sQLiteDatabase);
    }
}
