package com.amazonaws.mobileconnectors.s3.transferutility;

import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import android.text.TextUtils;
import cn.jiguang.net.HttpUtils;
import com.amazonaws.logging.LogFactory;

/* loaded from: classes.dex */
class TransferDBBase {
    private static final Object f = new Object();
    private final Context a;
    private final Uri b;
    private final UriMatcher c = new UriMatcher(-1);
    private final TransferDatabaseHelper d;
    private SQLiteDatabase e;

    static {
        LogFactory.a(TransferDBBase.class);
    }

    public TransferDBBase(Context context) {
        this.a = context;
        String packageName = context.getApplicationContext().getPackageName();
        this.d = new TransferDatabaseHelper(this.a);
        this.e = this.d.getWritableDatabase();
        this.b = Uri.parse("content://" + packageName + HttpUtils.PATHS_SEPARATOR + "transfers");
        this.c.addURI(packageName, "transfers", 10);
        this.c.addURI(packageName, "transfers/#", 20);
        this.c.addURI(packageName, "transfers/part/#", 30);
        this.c.addURI(packageName, "transfers/state/*", 40);
    }

    private void b() {
        synchronized (f) {
            if (!this.e.isOpen()) {
                this.e = this.d.getWritableDatabase();
            }
        }
    }

    public Uri a() {
        return this.b;
    }

    public Cursor a(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables("awstransfer");
        int match = this.c.match(uri);
        if (match == 10) {
            sQLiteQueryBuilder.appendWhere("part_num=0");
        } else if (match == 20) {
            sQLiteQueryBuilder.appendWhere("_id=" + uri.getLastPathSegment());
        } else if (match == 30) {
            sQLiteQueryBuilder.appendWhere("main_upload_id=" + uri.getLastPathSegment());
        } else if (match == 40) {
            sQLiteQueryBuilder.appendWhere("state=");
            sQLiteQueryBuilder.appendWhereEscapeString(uri.getLastPathSegment());
        } else {
            throw new IllegalArgumentException("Unknown URI: " + uri);
        }
        b();
        return sQLiteQueryBuilder.query(this.e, strArr, str, strArr2, null, null, str2);
    }

    public synchronized int a(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        int i;
        int match = this.c.match(uri);
        b();
        if (match == 10) {
            i = this.e.update("awstransfer", contentValues, str, strArr);
        } else if (match == 20) {
            String lastPathSegment = uri.getLastPathSegment();
            if (TextUtils.isEmpty(str)) {
                SQLiteDatabase sQLiteDatabase = this.e;
                i = sQLiteDatabase.update("awstransfer", contentValues, "_id=" + lastPathSegment, null);
            } else {
                SQLiteDatabase sQLiteDatabase2 = this.e;
                i = sQLiteDatabase2.update("awstransfer", contentValues, "_id=" + lastPathSegment + " and " + str, strArr);
            }
        } else {
            throw new IllegalArgumentException("Unknown URI: " + uri);
        }
        return i;
    }

    public int a(Uri uri, String str, String[] strArr) {
        int match = this.c.match(uri);
        b();
        if (match == 10) {
            return this.e.delete("awstransfer", str, strArr);
        }
        if (match == 20) {
            String lastPathSegment = uri.getLastPathSegment();
            if (TextUtils.isEmpty(str)) {
                SQLiteDatabase sQLiteDatabase = this.e;
                return sQLiteDatabase.delete("awstransfer", "_id=" + lastPathSegment, null);
            }
            SQLiteDatabase sQLiteDatabase2 = this.e;
            return sQLiteDatabase2.delete("awstransfer", "_id=" + lastPathSegment + " and " + str, strArr);
        }
        throw new IllegalArgumentException("Unknown URI: " + uri);
    }
}
