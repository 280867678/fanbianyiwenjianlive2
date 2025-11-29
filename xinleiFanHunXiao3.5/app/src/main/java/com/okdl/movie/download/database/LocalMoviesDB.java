package com.okdl.movie.download.database;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import net.sqlcipher.Cursor;
import net.sqlcipher.database.SQLiteDatabase;
import net.sqlcipher.database.SQLiteOpenHelper;

/* loaded from: classes8.dex */
public class LocalMoviesDB extends SQLiteOpenHelper {
    public static final String DB_NAME = "movie_database.db";
    public static final int DB_VERSION = 1;
    private static final String MOVIES_CREATE_TABLE_SQL = "create table if not exists movies(id integer primary key autoincrement,md5 text not null,file_total integer not null,ts_number integer not null,info_path text not null,add_time timestamp default 0,is_finish integer not null);";
    public static final String TABLE_STUDENT = "movies";
    private DataBaseContext mContext;

    @Override // net.sqlcipher.database.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    public LocalMoviesDB(Context context) {
        super(context, DB_NAME, null, 1);
        this.mContext = (DataBaseContext) context;
    }

    @Override // net.sqlcipher.database.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(MOVIES_CREATE_TABLE_SQL);
    }

    public String getDBPath() {
        return this.mContext.getDatabasePath(DB_NAME).getAbsolutePath();
    }

    @Override // net.sqlcipher.database.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        super.onOpen(sQLiteDatabase);
    }

    public SQLiteDatabase getWriteDatabase() {
        return getWritableDatabase(DBHelper.dbKey);
    }

    public SQLiteDatabase getReadDatabase() {
        return getReadableDatabase(DBHelper.dbKey);
    }

    public List<Movies> queryAllMovies() {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor rawQuery = getReadDatabase().rawQuery("select * from movies", (String[]) null);
            while (rawQuery.moveToNext()) {
                Movies movies = new Movies();
                movies.setDBData(rawQuery);
                arrayList.add(movies);
            }
            rawQuery.close();
            getWriteDatabase().close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public void insert(Movies movies) {
        try {
            getWriteDatabase().execSQL(movies.insert());
            getWriteDatabase().close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(Movies movies) {
        try {
            getWriteDatabase().execSQL(movies.update());
            getWriteDatabase().close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(Movies movies) {
        try {
            getWriteDatabase().execSQL(movies.delete());
            getWriteDatabase().close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
