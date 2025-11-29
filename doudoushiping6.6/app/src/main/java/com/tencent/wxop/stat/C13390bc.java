package com.tencent.wxop.stat;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.tencent.wxop.stat.common.C13410r;
import com.tencent.wxop.stat.common.StatLogger;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.bc */
/* loaded from: classes5.dex */
public class C13390bc extends SQLiteOpenHelper {

    /* renamed from: a */
    private String f46837a;

    /* renamed from: b */
    private Context f46838b;

    public C13390bc(Context context, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 3);
        StatLogger statLogger;
        this.f46837a = "";
        this.f46838b = null;
        this.f46837a = str;
        this.f46838b = context.getApplicationContext();
        if (StatConfig.isDebugEnable()) {
            statLogger = C13381au.f46800h;
            statLogger.m26285i("SQLiteOpenHelper " + this.f46837a);
        }
    }

    /* renamed from: a */
    private void m26291a(SQLiteDatabase sQLiteDatabase) {
        Throwable th;
        StatLogger statLogger;
        Cursor query;
        Cursor cursor = null;
        String str = null;
        try {
            query = sQLiteDatabase.query("user", null, null, null, null, null, null);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            ContentValues contentValues = new ContentValues();
            if (query.moveToNext()) {
                str = query.getString(0);
                query.getInt(1);
                query.getString(2);
                query.getLong(3);
                contentValues.put("uid", C13410r.m26193b(str));
            }
            if (str != null) {
                sQLiteDatabase.update("user", contentValues, "uid=?", new String[]{str});
            }
            if (query != null) {
                query.close();
            }
        } catch (Throwable th3) {
            th = th3;
            cursor = query;
            try {
                statLogger = C13381au.f46800h;
                statLogger.m26286e(th);
                if (cursor != null) {
                    cursor.close();
                }
            } catch (Throwable th4) {
                Cursor cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th4;
            }
        }
    }

    /* renamed from: b */
    private void m26290b(SQLiteDatabase sQLiteDatabase) {
        StatLogger statLogger;
        Cursor cursor = null;
        try {
            cursor = sQLiteDatabase.query("events", null, null, null, null, null, null);
            ArrayList<C13391bd> arrayList = new ArrayList();
            while (cursor.moveToNext()) {
                arrayList.add(new C13391bd(cursor.getLong(0), cursor.getString(1), cursor.getInt(2), cursor.getInt(3)));
            }
            ContentValues contentValues = new ContentValues();
            for (C13391bd bdVar : arrayList) {
                contentValues.put(C16398a.f51310e, C13410r.m26193b(bdVar.f46840b));
                sQLiteDatabase.update("events", contentValues, "event_id=?", new String[]{Long.toString(bdVar.f46839a)});
            }
        } catch (Throwable th) {
            try {
                statLogger = C13381au.f46800h;
                statLogger.m26286e(th);
                if (cursor != null) {
                    cursor.close();
                }
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public synchronized void close() {
        super.close();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("create table if not exists events(event_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, content TEXT, status INTEGER, send_count INTEGER, timestamp LONG)");
        sQLiteDatabase.execSQL("create table if not exists user(uid TEXT PRIMARY KEY, user_type INTEGER, app_ver TEXT, ts INTEGER)");
        sQLiteDatabase.execSQL("create table if not exists config(type INTEGER PRIMARY KEY NOT NULL, content TEXT, md5sum TEXT, version INTEGER)");
        sQLiteDatabase.execSQL("create table if not exists keyvalues(key TEXT PRIMARY KEY NOT NULL, value TEXT)");
        sQLiteDatabase.execSQL("CREATE INDEX if not exists status_idx ON events(status)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        StatLogger statLogger;
        statLogger = C13381au.f46800h;
        statLogger.debug("upgrade DB from oldVersion " + i + " to newVersion " + i2);
        if (i == 1) {
            sQLiteDatabase.execSQL("create table if not exists keyvalues(key TEXT PRIMARY KEY NOT NULL, value TEXT)");
            m26291a(sQLiteDatabase);
            m26290b(sQLiteDatabase);
        }
        if (i == 2) {
            m26291a(sQLiteDatabase);
            m26290b(sQLiteDatabase);
        }
    }
}
