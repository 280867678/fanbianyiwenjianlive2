package e.a.r.a.a;

import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import android.text.TextUtils;
import com.amazonaws.logging.LogFactory;

/* compiled from: TransferDBBase.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: f  reason: collision with root package name */
    public static final e.a.o.c f7663f = LogFactory.a(c.class);

    /* renamed from: g  reason: collision with root package name */
    public static final Object f7664g = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final Context f7665a;

    /* renamed from: b  reason: collision with root package name */
    public final Uri f7666b;

    /* renamed from: c  reason: collision with root package name */
    public final UriMatcher f7667c = new UriMatcher(-1);

    /* renamed from: d  reason: collision with root package name */
    public final e f7668d;

    /* renamed from: e  reason: collision with root package name */
    public SQLiteDatabase f7669e;

    public c(Context context) {
        this.f7665a = context;
        String packageName = context.getApplicationContext().getPackageName();
        this.f7668d = new e(this.f7665a);
        this.f7669e = this.f7668d.getWritableDatabase();
        this.f7666b = Uri.parse("content://" + packageName + "/transfers");
        this.f7667c.addURI(packageName, "transfers", 10);
        this.f7667c.addURI(packageName, "transfers/#", 20);
        this.f7667c.addURI(packageName, "transfers/part/#", 30);
        this.f7667c.addURI(packageName, "transfers/state/*", 40);
    }

    public Uri a(Uri uri, ContentValues contentValues) {
        int match = this.f7667c.match(uri);
        a();
        if (match == 10) {
            long insertOrThrow = this.f7669e.insertOrThrow("awstransfer", null, contentValues);
            return Uri.parse("transfers/" + insertOrThrow);
        }
        throw new IllegalArgumentException("Unknown URI: " + uri);
    }

    public Uri b() {
        return this.f7666b;
    }

    public Cursor a(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables("awstransfer");
        int match = this.f7667c.match(uri);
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
        a();
        return sQLiteQueryBuilder.query(this.f7669e, strArr, str, strArr2, null, null, str2);
    }

    public synchronized int a(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        int i2;
        int match = this.f7667c.match(uri);
        a();
        if (match == 10) {
            i2 = this.f7669e.update("awstransfer", contentValues, str, strArr);
        } else if (match == 20) {
            String lastPathSegment = uri.getLastPathSegment();
            if (TextUtils.isEmpty(str)) {
                SQLiteDatabase sQLiteDatabase = this.f7669e;
                i2 = sQLiteDatabase.update("awstransfer", contentValues, "_id=" + lastPathSegment, null);
            } else {
                SQLiteDatabase sQLiteDatabase2 = this.f7669e;
                i2 = sQLiteDatabase2.update("awstransfer", contentValues, "_id=" + lastPathSegment + " and " + str, strArr);
            }
        } else {
            throw new IllegalArgumentException("Unknown URI: " + uri);
        }
        return i2;
    }

    public int a(Uri uri, String str, String[] strArr) {
        int match = this.f7667c.match(uri);
        a();
        if (match == 10) {
            return this.f7669e.delete("awstransfer", str, strArr);
        }
        if (match == 20) {
            String lastPathSegment = uri.getLastPathSegment();
            if (TextUtils.isEmpty(str)) {
                SQLiteDatabase sQLiteDatabase = this.f7669e;
                return sQLiteDatabase.delete("awstransfer", "_id=" + lastPathSegment, null);
            }
            SQLiteDatabase sQLiteDatabase2 = this.f7669e;
            return sQLiteDatabase2.delete("awstransfer", "_id=" + lastPathSegment + " and " + str, strArr);
        }
        throw new IllegalArgumentException("Unknown URI: " + uri);
    }

    public int a(Uri uri, ContentValues[] contentValuesArr) {
        int match = this.f7667c.match(uri);
        a();
        if (match == 10) {
            int i2 = 0;
            try {
                try {
                    this.f7669e.beginTransaction();
                    i2 = (int) this.f7669e.insertOrThrow("awstransfer", null, contentValuesArr[0]);
                    for (int i3 = 1; i3 < contentValuesArr.length; i3++) {
                        contentValuesArr[i3].put("main_upload_id", Integer.valueOf(i2));
                        this.f7669e.insertOrThrow("awstransfer", null, contentValuesArr[i3]);
                    }
                    this.f7669e.setTransactionSuccessful();
                } catch (Exception e2) {
                    f7663f.c("bulkInsert error : ", e2);
                }
                return i2;
            } finally {
                this.f7669e.endTransaction();
            }
        } else {
            throw new IllegalArgumentException("Unknown URI: " + uri);
        }
    }

    public final void a() {
        synchronized (f7664g) {
            if (!this.f7669e.isOpen()) {
                this.f7669e = this.f7668d.getWritableDatabase();
            }
        }
    }
}
