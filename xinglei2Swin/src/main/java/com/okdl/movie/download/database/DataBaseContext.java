package com.okdl.movie.download.database;

import android.content.Context;
import android.content.ContextWrapper;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabase.CursorFactory;
import java.io.File;

public class DataBaseContext extends ContextWrapper {
    public String rootPath;

    public DataBaseContext(Context context, String str) {
        super(context);
        this.rootPath = str;
    }

    public File getDatabasePath(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.rootPath);
        stringBuilder.append(str);
        return new File(stringBuilder.toString());
    }

    public SQLiteDatabase openOrCreateDatabase(String str, int i, CursorFactory cursorFactory) {
        return super.openOrCreateDatabase(getDatabasePath(str).getAbsolutePath(), i, cursorFactory);
    }

    public SQLiteDatabase openOrCreateDatabase(String str, int i, CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler) {
        return super.openOrCreateDatabase(getDatabasePath(str).getAbsolutePath(), i, cursorFactory, databaseErrorHandler);
    }
}
