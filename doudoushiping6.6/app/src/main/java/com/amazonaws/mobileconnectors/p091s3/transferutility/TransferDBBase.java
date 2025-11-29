package com.amazonaws.mobileconnectors.p091s3.transferutility;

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

/* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferDBBase */
/* loaded from: classes2.dex */
class TransferDBBase {

    /* renamed from: b */
    private static final int f7525b = 10;

    /* renamed from: c */
    private static final int f7526c = 20;

    /* renamed from: d */
    private static final int f7527d = 30;

    /* renamed from: e */
    private static final int f7528e = 40;

    /* renamed from: f */
    private static final String f7529f = "transfers";

    /* renamed from: g */
    private final Context f7531g;

    /* renamed from: h */
    private final Uri f7532h;

    /* renamed from: i */
    private final UriMatcher f7533i = new UriMatcher(-1);

    /* renamed from: j */
    private final TransferDatabaseHelper f7534j;

    /* renamed from: k */
    private SQLiteDatabase f7535k;

    /* renamed from: a */
    private static final Log f7524a = LogFactory.m65837a(TransferDBBase.class);

    /* renamed from: l */
    private static final Object f7530l = new Object();

    public TransferDBBase(Context context) {
        this.f7531g = context;
        String packageName = context.getApplicationContext().getPackageName();
        this.f7534j = new TransferDatabaseHelper(this.f7531g);
        this.f7535k = this.f7534j.getWritableDatabase();
        this.f7532h = Uri.parse("content://" + packageName + "/" + f7529f);
        this.f7533i.addURI(packageName, f7529f, 10);
        this.f7533i.addURI(packageName, "transfers/#", 20);
        this.f7533i.addURI(packageName, "transfers/part/#", 30);
        this.f7533i.addURI(packageName, "transfers/state/*", 40);
    }

    /* renamed from: a */
    TransferDatabaseHelper m64767a() {
        return this.f7534j;
    }

    /* renamed from: b */
    public void m64761b() {
        this.f7534j.close();
    }

    /* renamed from: c */
    public Uri m64760c() {
        return this.f7532h;
    }

    /* renamed from: a */
    public Uri m64766a(Uri uri, ContentValues contentValues) {
        int match = this.f7533i.match(uri);
        m64758e();
        if (match == 10) {
            long insertOrThrow = this.f7535k.insertOrThrow(TransferTable.f7657a, null, contentValues);
            return Uri.parse("transfers/" + insertOrThrow);
        }
        throw new IllegalArgumentException("Unknown URI: " + uri);
    }

    /* renamed from: a */
    public Cursor m64762a(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables(TransferTable.f7657a);
        int match = this.f7533i.match(uri);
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
        m64758e();
        return sQLiteQueryBuilder.query(this.f7535k, strArr, str, strArr2, null, null, str2);
    }

    /* renamed from: a */
    public synchronized int m64765a(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        int i;
        int match = this.f7533i.match(uri);
        m64758e();
        if (match == 10) {
            i = this.f7535k.update(TransferTable.f7657a, contentValues, str, strArr);
        } else if (match == 20) {
            String lastPathSegment = uri.getLastPathSegment();
            if (TextUtils.isEmpty(str)) {
                SQLiteDatabase sQLiteDatabase = this.f7535k;
                i = sQLiteDatabase.update(TransferTable.f7657a, contentValues, "_id=" + lastPathSegment, null);
            } else {
                SQLiteDatabase sQLiteDatabase2 = this.f7535k;
                i = sQLiteDatabase2.update(TransferTable.f7657a, contentValues, "_id=" + lastPathSegment + " and " + str, strArr);
            }
        } else {
            throw new IllegalArgumentException("Unknown URI: " + uri);
        }
        return i;
    }

    /* renamed from: a */
    public int m64764a(Uri uri, String str, String[] strArr) {
        int match = this.f7533i.match(uri);
        m64758e();
        if (match == 10) {
            return this.f7535k.delete(TransferTable.f7657a, str, strArr);
        }
        if (match == 20) {
            String lastPathSegment = uri.getLastPathSegment();
            if (TextUtils.isEmpty(str)) {
                SQLiteDatabase sQLiteDatabase = this.f7535k;
                return sQLiteDatabase.delete(TransferTable.f7657a, "_id=" + lastPathSegment, null);
            }
            SQLiteDatabase sQLiteDatabase2 = this.f7535k;
            return sQLiteDatabase2.delete(TransferTable.f7657a, "_id=" + lastPathSegment + " and " + str, strArr);
        }
        throw new IllegalArgumentException("Unknown URI: " + uri);
    }

    /* renamed from: a */
    public int m64763a(Uri uri, ContentValues[] contentValuesArr) {
        int match = this.f7533i.match(uri);
        m64758e();
        if (match == 10) {
            int i = 0;
            try {
                try {
                    this.f7535k.beginTransaction();
                    i = (int) this.f7535k.insertOrThrow(TransferTable.f7657a, null, contentValuesArr[0]);
                    for (int i2 = 1; i2 < contentValuesArr.length; i2++) {
                        contentValuesArr[i2].put(TransferTable.f7659c, Integer.valueOf(i));
                        this.f7535k.insertOrThrow(TransferTable.f7657a, null, contentValuesArr[i2]);
                    }
                    this.f7535k.setTransactionSuccessful();
                } catch (Exception e) {
                    f7524a.mo65840e("bulkInsert error : ", e);
                }
                return i;
            } finally {
                this.f7535k.endTransaction();
            }
        } else {
            throw new IllegalArgumentException("Unknown URI: " + uri);
        }
    }

    /* renamed from: e */
    private void m64758e() {
        synchronized (f7530l) {
            if (!this.f7535k.isOpen()) {
                this.f7535k = this.f7534j.getWritableDatabase();
            }
        }
    }

    /* renamed from: d */
    SQLiteDatabase m64759d() {
        SQLiteDatabase sQLiteDatabase;
        synchronized (f7530l) {
            sQLiteDatabase = this.f7535k;
        }
        return sQLiteDatabase;
    }
}
