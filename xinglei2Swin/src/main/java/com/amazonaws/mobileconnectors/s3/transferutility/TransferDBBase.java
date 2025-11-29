package com.amazonaws.mobileconnectors.s3.transferutility;

import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import android.text.TextUtils;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;

class TransferDBBase {
    private static final String BASE_PATH = "transfers";
    private static final Object LOCK = new Object();
    private static final Log LOGGER = LogFactory.getLog(TransferDBBase.class);
    private static final int TRANSFERS = 10;
    private static final int TRANSFER_ID = 20;
    private static final int TRANSFER_PART = 30;
    private static final int TRANSFER_STATE = 40;
    private final Uri contentUri;
    private final Context context;
    private SQLiteDatabase database = this.databaseHelper.getWritableDatabase();
    private final TransferDatabaseHelper databaseHelper = new TransferDatabaseHelper(this.context);
    private final UriMatcher uriMatcher;

    public TransferDBBase(Context context) {
        this.context = context;
        context = context.getApplicationContext().getPackageName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("content://");
        stringBuilder.append(context);
        stringBuilder.append("/");
        String str = BASE_PATH;
        stringBuilder.append(str);
        this.contentUri = Uri.parse(stringBuilder.toString());
        this.uriMatcher = new UriMatcher(-1);
        this.uriMatcher.addURI(context, str, 10);
        this.uriMatcher.addURI(context, "transfers/#", 20);
        this.uriMatcher.addURI(context, "transfers/part/#", 30);
        this.uriMatcher.addURI(context, "transfers/state/*", 40);
    }

    TransferDatabaseHelper getDatabaseHelper() {
        return this.databaseHelper;
    }

    public void closeDBHelper() {
        this.databaseHelper.close();
    }

    public Uri getContentUri() {
        return this.contentUri;
    }

    public Uri insert(Uri uri, ContentValues contentValues) {
        int match = this.uriMatcher.match(uri);
        ensureDatabaseOpen();
        if (match == 10) {
            uri = this.database.insertOrThrow(TransferTable.TABLE_TRANSFER, null, contentValues);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("transfers/");
            stringBuilder.append(uri);
            return Uri.parse(stringBuilder.toString());
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("Unknown URI: ");
        stringBuilder.append(uri);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables(TransferTable.TABLE_TRANSFER);
        int match = this.uriMatcher.match(uri);
        if (match == 10) {
            sQLiteQueryBuilder.appendWhere("part_num=0");
        } else if (match == 20) {
            r1 = new StringBuilder();
            r1.append("_id=");
            r1.append(uri.getLastPathSegment());
            sQLiteQueryBuilder.appendWhere(r1.toString());
        } else if (match == 30) {
            r1 = new StringBuilder();
            r1.append("main_upload_id=");
            r1.append(uri.getLastPathSegment());
            sQLiteQueryBuilder.appendWhere(r1.toString());
        } else if (match == 40) {
            sQLiteQueryBuilder.appendWhere("state=");
            sQLiteQueryBuilder.appendWhereEscapeString(uri.getLastPathSegment());
        } else {
            str = new StringBuilder();
            str.append("Unknown URI: ");
            str.append(uri);
            throw new IllegalArgumentException(str.toString());
        }
        ensureDatabaseOpen();
        return sQLiteQueryBuilder.query(this.database, strArr, str, strArr2, null, null, str2);
    }

    public synchronized int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        int match = this.uriMatcher.match(uri);
        ensureDatabaseOpen();
        if (match == 10) {
            uri = this.database.update(TransferTable.TABLE_TRANSFER, contentValues, str, strArr);
        } else if (match == 20) {
            uri = uri.getLastPathSegment();
            if (TextUtils.isEmpty(str)) {
                str = this.database;
                strArr = TransferTable.TABLE_TRANSFER;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("_id=");
                stringBuilder.append(uri);
                uri = str.update(strArr, contentValues, stringBuilder.toString(), null);
            } else {
                SQLiteDatabase sQLiteDatabase = this.database;
                String str2 = TransferTable.TABLE_TRANSFER;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("_id=");
                stringBuilder2.append(uri);
                stringBuilder2.append(" and ");
                stringBuilder2.append(str);
                uri = sQLiteDatabase.update(str2, contentValues, stringBuilder2.toString(), strArr);
            }
        } else {
            str = new StringBuilder();
            str.append("Unknown URI: ");
            str.append(uri);
            throw new IllegalArgumentException(str.toString());
        }
        return uri;
    }

    public int delete(Uri uri, String str, String[] strArr) {
        int match = this.uriMatcher.match(uri);
        ensureDatabaseOpen();
        String str2 = TransferTable.TABLE_TRANSFER;
        if (match == 10) {
            return this.database.delete(str2, str, strArr);
        }
        if (match == 20) {
            uri = uri.getLastPathSegment();
            String str3 = "_id=";
            if (TextUtils.isEmpty(str)) {
                str = this.database;
                strArr = new StringBuilder();
                strArr.append(str3);
                strArr.append(uri);
                return str.delete(str2, strArr.toString(), null);
            }
            SQLiteDatabase sQLiteDatabase = this.database;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str3);
            stringBuilder.append(uri);
            stringBuilder.append(" and ");
            stringBuilder.append(str);
            return sQLiteDatabase.delete(str2, stringBuilder.toString(), strArr);
        }
        strArr = new StringBuilder();
        strArr.append("Unknown URI: ");
        strArr.append(uri);
        throw new IllegalArgumentException(strArr.toString());
    }

    public int bulkInsert(Uri uri, ContentValues[] contentValuesArr) {
        String str = TransferTable.TABLE_TRANSFER;
        int match = this.uriMatcher.match(uri);
        ensureDatabaseOpen();
        if (match == 10) {
            uri = null;
            try {
                this.database.beginTransaction();
                uri = (int) this.database.insertOrThrow(str, null, contentValuesArr[0]);
                for (match = 1; match < contentValuesArr.length; match++) {
                    contentValuesArr[match].put(TransferTable.COLUMN_MAIN_UPLOAD_ID, Integer.valueOf(uri));
                    this.database.insertOrThrow(str, null, contentValuesArr[match]);
                }
                this.database.setTransactionSuccessful();
            } catch (ContentValues[] contentValuesArr2) {
                LOGGER.error("bulkInsert error : ", contentValuesArr2);
            } catch (Throwable th) {
                this.database.endTransaction();
            }
            this.database.endTransaction();
            return uri;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unknown URI: ");
        stringBuilder.append(uri);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    private void ensureDatabaseOpen() {
        synchronized (LOCK) {
            if (!this.database.isOpen()) {
                this.database = this.databaseHelper.getWritableDatabase();
            }
        }
    }

    SQLiteDatabase getDatabase() {
        SQLiteDatabase sQLiteDatabase;
        synchronized (LOCK) {
            sQLiteDatabase = this.database;
        }
        return sQLiteDatabase;
    }
}
