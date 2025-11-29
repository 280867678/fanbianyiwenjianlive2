package com.facebook.stetho.inspector.database;

import android.annotation.TargetApi;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import com.facebook.stetho.common.Util;
import com.facebook.stetho.inspector.protocol.module.BaseDatabaseDriver.ExecuteResultHandler;
import com.facebook.stetho.inspector.protocol.module.Database.ExecuteSQLResponse;
import com.facebook.stetho.inspector.protocol.module.DatabaseDriver2;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.concurrent.ThreadSafe;
import org.eclipse.jetty.http.HttpMethods;

@ThreadSafe
public class SqliteDatabaseDriver extends DatabaseDriver2<SqliteDatabaseDriver$SqliteDatabaseDescriptor> {
    private static final String[] UNINTERESTING_FILENAME_SUFFIXES = new String[]{"-journal", "-shm", "-uid", "-wal"};
    private final DatabaseConnectionProvider mDatabaseConnectionProvider;
    private final DatabaseFilesProvider mDatabaseFilesProvider;

    @Deprecated
    public SqliteDatabaseDriver(Context context) {
        this(context, new DefaultDatabaseFilesProvider(context), new DefaultDatabaseConnectionProvider());
    }

    @Deprecated
    public SqliteDatabaseDriver(Context context, DatabaseFilesProvider databaseFilesProvider) {
        this(context, databaseFilesProvider, new DefaultDatabaseConnectionProvider());
    }

    public SqliteDatabaseDriver(Context context, DatabaseFilesProvider databaseFilesProvider, DatabaseConnectionProvider databaseConnectionProvider) {
        super(context);
        this.mDatabaseFilesProvider = databaseFilesProvider;
        this.mDatabaseConnectionProvider = databaseConnectionProvider;
    }

    public List<SqliteDatabaseDriver$SqliteDatabaseDescriptor> getDatabaseNames() {
        List arrayList = new ArrayList();
        List databaseFiles = this.mDatabaseFilesProvider.getDatabaseFiles();
        Collections.sort(databaseFiles);
        for (File sqliteDatabaseDriver$SqliteDatabaseDescriptor : tidyDatabaseList(databaseFiles)) {
            arrayList.add(new SqliteDatabaseDriver$SqliteDatabaseDescriptor(sqliteDatabaseDriver$SqliteDatabaseDescriptor));
        }
        return arrayList;
    }

    static List<File> tidyDatabaseList(List<File> list) {
        Set hashSet = new HashSet(list);
        List<File> arrayList = new ArrayList();
        for (File file : list) {
            String path = file.getPath();
            String removeSuffix = removeSuffix(path, UNINTERESTING_FILENAME_SUFFIXES);
            if (removeSuffix.equals(path) || !hashSet.contains(new File(removeSuffix))) {
                arrayList.add(file);
            }
        }
        return arrayList;
    }

    private static String removeSuffix(String str, String[] strArr) {
        for (String str2 : strArr) {
            if (str.endsWith(str2)) {
                return str.substring(0, str.length() - str2.length());
            }
        }
        return str;
    }

    public List<String> getTableNames(SqliteDatabaseDriver$SqliteDatabaseDescriptor sqliteDatabaseDriver$SqliteDatabaseDescriptor) throws SQLiteException {
        Cursor rawQuery;
        sqliteDatabaseDriver$SqliteDatabaseDescriptor = openDatabase(sqliteDatabaseDriver$SqliteDatabaseDescriptor);
        try {
            rawQuery = sqliteDatabaseDriver$SqliteDatabaseDescriptor.rawQuery("SELECT name FROM sqlite_master WHERE type IN (?, ?)", new String[]{"table", "view"});
            List<String> arrayList = new ArrayList();
            while (rawQuery.moveToNext()) {
                arrayList.add(rawQuery.getString(0));
            }
            rawQuery.close();
            sqliteDatabaseDriver$SqliteDatabaseDescriptor.close();
            return arrayList;
        } catch (Throwable th) {
            sqliteDatabaseDriver$SqliteDatabaseDescriptor.close();
        }
    }

    public ExecuteSQLResponse executeSQL(SqliteDatabaseDriver$SqliteDatabaseDescriptor sqliteDatabaseDriver$SqliteDatabaseDescriptor, String str, ExecuteResultHandler<ExecuteSQLResponse> executeResultHandler) throws SQLiteException {
        Util.throwIfNull(str);
        Util.throwIfNull(executeResultHandler);
        sqliteDatabaseDriver$SqliteDatabaseDescriptor = openDatabase(sqliteDatabaseDriver$SqliteDatabaseDescriptor);
        try {
            String toUpperCase = getFirstWord(str).toUpperCase();
            int i = -1;
            switch (toUpperCase.hashCode()) {
                case -2130463047:
                    if (toUpperCase.equals("INSERT")) {
                        i = 2;
                        break;
                    }
                    break;
                case -1926899396:
                    if (toUpperCase.equals("PRAGMA")) {
                        i = 4;
                        break;
                    }
                    break;
                case -1852692228:
                    if (toUpperCase.equals("SELECT")) {
                        i = 3;
                        break;
                    }
                    break;
                case -1785516855:
                    if (toUpperCase.equals("UPDATE")) {
                        i = 0;
                        break;
                    }
                    break;
                case -591179561:
                    if (toUpperCase.equals("EXPLAIN")) {
                        i = 5;
                        break;
                    }
                    break;
                case 2012838315:
                    if (toUpperCase.equals(HttpMethods.DELETE)) {
                        i = 1;
                        break;
                    }
                    break;
                default:
                    break;
            }
            ExecuteSQLResponse executeSQLResponse;
            if (i == 0 || i == 1) {
                executeSQLResponse = (ExecuteSQLResponse) executeUpdateDelete(sqliteDatabaseDriver$SqliteDatabaseDescriptor, str, executeResultHandler);
                sqliteDatabaseDriver$SqliteDatabaseDescriptor.close();
                return executeSQLResponse;
            } else if (i == 2) {
                executeSQLResponse = (ExecuteSQLResponse) executeInsert(sqliteDatabaseDriver$SqliteDatabaseDescriptor, str, executeResultHandler);
                sqliteDatabaseDriver$SqliteDatabaseDescriptor.close();
                return executeSQLResponse;
            } else if (i == 3 || i == 4 || i == 5) {
                executeSQLResponse = (ExecuteSQLResponse) executeSelect(sqliteDatabaseDriver$SqliteDatabaseDescriptor, str, executeResultHandler);
                sqliteDatabaseDriver$SqliteDatabaseDescriptor.close();
                return executeSQLResponse;
            } else {
                executeSQLResponse = (ExecuteSQLResponse) executeRawQuery(sqliteDatabaseDriver$SqliteDatabaseDescriptor, str, executeResultHandler);
                return executeSQLResponse;
            }
        } finally {
            sqliteDatabaseDriver$SqliteDatabaseDescriptor.close();
        }
    }

    private static String getFirstWord(String str) {
        str = str.trim();
        int indexOf = str.indexOf(32);
        return indexOf >= 0 ? str.substring(0, indexOf) : str;
    }

    @TargetApi(11)
    private <T> T executeUpdateDelete(SQLiteDatabase sQLiteDatabase, String str, ExecuteResultHandler<T> executeResultHandler) {
        return executeResultHandler.handleUpdateDelete(sQLiteDatabase.compileStatement(str).executeUpdateDelete());
    }

    private <T> T executeInsert(SQLiteDatabase sQLiteDatabase, String str, ExecuteResultHandler<T> executeResultHandler) {
        return executeResultHandler.handleInsert(sQLiteDatabase.compileStatement(str).executeInsert());
    }

    private <T> T executeSelect(SQLiteDatabase sQLiteDatabase, String str, ExecuteResultHandler<T> executeResultHandler) {
        sQLiteDatabase = sQLiteDatabase.rawQuery(str, null);
        try {
            str = executeResultHandler.handleSelect(sQLiteDatabase);
            return str;
        } finally {
            sQLiteDatabase.close();
        }
    }

    private <T> T executeRawQuery(SQLiteDatabase sQLiteDatabase, String str, ExecuteResultHandler<T> executeResultHandler) {
        sQLiteDatabase.execSQL(str);
        return executeResultHandler.handleRawQuery();
    }

    private SQLiteDatabase openDatabase(SqliteDatabaseDriver$SqliteDatabaseDescriptor sqliteDatabaseDriver$SqliteDatabaseDescriptor) throws SQLiteException {
        Util.throwIfNull(sqliteDatabaseDriver$SqliteDatabaseDescriptor);
        return this.mDatabaseConnectionProvider.openDatabase(sqliteDatabaseDriver$SqliteDatabaseDescriptor.file);
    }
}
