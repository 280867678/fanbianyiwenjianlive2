package com.fanchen.imovie.db;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.fanchen.imovie.entity.face.ISearchWord;

/* renamed from: com.fanchen.imovie.db.SearchHistoryHelper */
/* loaded from: classes.dex */
public class SearchHistoryHelper extends SQLiteOpenHelper {

    /* renamed from: com.fanchen.imovie.db.SearchHistoryHelper$1 */
    /* loaded from: classes.dex */
    public class C29211 implements ISearchWord {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("create table if not exists tab_search_history (id integer primary key autoincrement, history text)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
