package p067e.p068a.p084r.p085a.p086a;

import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import android.text.TextUtils;
import com.amazonaws.logging.LogFactory;
import p067e.p068a.p075o.Log;

/* renamed from: e.a.r.a.a.c */
/* loaded from: classes.dex */
public class TransferDBBase {

    /* renamed from: f */
    public static final Log f11883f = LogFactory.m21444a(TransferDBBase.class);

    /* renamed from: g */
    public static final Object f11884g = new Object();

    /* renamed from: a */
    public final Context f11885a;

    /* renamed from: b */
    public final Uri f11886b;

    /* renamed from: c */
    public final UriMatcher f11887c = new UriMatcher(-1);

    /* renamed from: d */
    public final TransferDatabaseHelper f11888d;

    /* renamed from: e */
    public SQLiteDatabase f11889e;

    public TransferDBBase(Context context) {
        this.f11885a = context;
        String packageName = context.getApplicationContext().getPackageName();
        this.f11888d = new TransferDatabaseHelper(this.f11885a);
        this.f11889e = this.f11888d.getWritableDatabase();
        this.f11886b = Uri.parse("content://" + packageName + "/transfers");
        this.f11887c.addURI(packageName, "transfers", 10);
        this.f11887c.addURI(packageName, "transfers/#", 20);
        this.f11887c.addURI(packageName, "transfers/part/#", 30);
        this.f11887c.addURI(packageName, "transfers/state/*", 40);
    }

    /* renamed from: a */
    public Uri m10757a(Uri uri, ContentValues contentValues) {
        int match = this.f11887c.match(uri);
        m10758a();
        if (match == 10) {
            long insertOrThrow = this.f11889e.insertOrThrow("awstransfer", null, contentValues);
            return Uri.parse("transfers/" + insertOrThrow);
        }
        throw new IllegalArgumentException("Unknown URI: " + uri);
    }

    /* renamed from: b */
    public Uri m10752b() {
        return this.f11886b;
    }

    /* renamed from: a */
    public Cursor m10753a(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables("awstransfer");
        int match = this.f11887c.match(uri);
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
        m10758a();
        return sQLiteQueryBuilder.query(this.f11889e, strArr, str, strArr2, null, null, str2);
    }

    /* renamed from: a */
    public synchronized int m10756a(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        int i;
        int match = this.f11887c.match(uri);
        m10758a();
        if (match == 10) {
            i = this.f11889e.update("awstransfer", contentValues, str, strArr);
        } else if (match == 20) {
            String lastPathSegment = uri.getLastPathSegment();
            if (TextUtils.isEmpty(str)) {
                SQLiteDatabase sQLiteDatabase = this.f11889e;
                i = sQLiteDatabase.update("awstransfer", contentValues, "_id=" + lastPathSegment, null);
            } else {
                SQLiteDatabase sQLiteDatabase2 = this.f11889e;
                i = sQLiteDatabase2.update("awstransfer", contentValues, "_id=" + lastPathSegment + " and " + str, strArr);
            }
        } else {
            throw new IllegalArgumentException("Unknown URI: " + uri);
        }
        return i;
    }

    /* renamed from: a */
    public int m10755a(Uri uri, String str, String[] strArr) {
        int match = this.f11887c.match(uri);
        m10758a();
        if (match == 10) {
            return this.f11889e.delete("awstransfer", str, strArr);
        }
        if (match == 20) {
            String lastPathSegment = uri.getLastPathSegment();
            if (TextUtils.isEmpty(str)) {
                SQLiteDatabase sQLiteDatabase = this.f11889e;
                return sQLiteDatabase.delete("awstransfer", "_id=" + lastPathSegment, null);
            }
            SQLiteDatabase sQLiteDatabase2 = this.f11889e;
            return sQLiteDatabase2.delete("awstransfer", "_id=" + lastPathSegment + " and " + str, strArr);
        }
        throw new IllegalArgumentException("Unknown URI: " + uri);
    }

    /* renamed from: a */
    public int m10754a(Uri uri, ContentValues[] contentValuesArr) {
        int match = this.f11887c.match(uri);
        m10758a();
        if (match == 10) {
            int i = 0;
            try {
                try {
                    this.f11889e.beginTransaction();
                    i = (int) this.f11889e.insertOrThrow("awstransfer", null, contentValuesArr[0]);
                    for (int i2 = 1; i2 < contentValuesArr.length; i2++) {
                        contentValuesArr[i2].put("main_upload_id", Integer.valueOf(i));
                        this.f11889e.insertOrThrow("awstransfer", null, contentValuesArr[i2]);
                    }
                    this.f11889e.setTransactionSuccessful();
                } catch (Exception e) {
                    f11883f.mo10785c("bulkInsert error : ", e);
                }
                return i;
            } finally {
                this.f11889e.endTransaction();
            }
        } else {
            throw new IllegalArgumentException("Unknown URI: " + uri);
        }
    }

    /* renamed from: a */
    public final void m10758a() {
        synchronized (f11884g) {
            if (!this.f11889e.isOpen()) {
                this.f11889e = this.f11888d.getWritableDatabase();
            }
        }
    }
}
