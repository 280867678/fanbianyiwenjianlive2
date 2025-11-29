package com.okdl.movie.download.database;

import android.content.Context;
import com.common.use.util.FileUtils;
import com.common.use.util.StringUtils;
import java.util.List;
import net.sqlcipher.Cursor;
import net.sqlcipher.database.SQLiteDatabase;

/* loaded from: classes7.dex */
public class DBHelper {
    public static String dbKey = "sdfx233sf#$msd";
    private static DBHelper instance;
    private LocalMoviesDB mDBOpenHelper;

    public static DBHelper getInstance() {
        if (instance == null) {
            instance = new DBHelper();
        }
        return instance;
    }

    public void initDatabase(Context context, String str, String str2) {
        FileUtils.createOrExistsDir(str2);
        SQLiteDatabase.loadLibs(context);
        if (StringUtils.isNotEmpty(str)) {
            dbKey = str;
        }
        this.mDBOpenHelper = getDBOpenHelper(new DataBaseContext(context, str2));
    }

    private LocalMoviesDB getDBOpenHelper(DataBaseContext dataBaseContext) {
        if (this.mDBOpenHelper == null) {
            this.mDBOpenHelper = new LocalMoviesDB(dataBaseContext);
        }
        return this.mDBOpenHelper;
    }

    public SQLiteDatabase getWriteDatabase() {
        return this.mDBOpenHelper.getWriteDatabase();
    }

    public SQLiteDatabase getReadDatabase() {
        return this.mDBOpenHelper.getReadDatabase();
    }

    public String getDbKey() {
        return dbKey;
    }

    public void setDbKey(String str) {
        dbKey = str;
    }

    public void closeDB() {
        SQLiteDatabase writeDatabase = getWriteDatabase();
        if (writeDatabase != null) {
            writeDatabase.close();
        }
    }

    protected boolean isTableExist(String str) {
        Cursor rawQuery = getWriteDatabase().rawQuery("select name from sqlite_master where type='table';", (String[]) null);
        while (rawQuery.moveToNext()) {
            if (rawQuery.getString(0).equals(str)) {
                return true;
            }
        }
        return false;
    }

    public String fetchDBPath() {
        return this.mDBOpenHelper.getDBPath();
    }

    public void insertMovie(Movies movies) {
        this.mDBOpenHelper.insert(movies);
    }

    public List<Movies> queryAllMovies() {
        return this.mDBOpenHelper.queryAllMovies();
    }

    public void update(Movies movies) {
        this.mDBOpenHelper.update(movies);
    }

    public void delete(Movies movies) {
        this.mDBOpenHelper.delete(movies);
    }
}
