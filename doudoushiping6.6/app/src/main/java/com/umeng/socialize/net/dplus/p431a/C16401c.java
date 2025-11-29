package com.umeng.socialize.net.dplus.p431a;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.umeng.socialize.utils.C16504c;

/* renamed from: com.umeng.socialize.net.dplus.a.c */
/* loaded from: classes5.dex */
public class C16401c extends SQLiteOpenHelper {

    /* renamed from: a */
    private static Context f51352a;

    /* renamed from: b */
    private String f51353b = null;

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    public C16401c(Context context) {
        super(context, C16399a.f51342e, (SQLiteDatabase.CursorFactory) null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        m22936a(sQLiteDatabase);
        m22935b(sQLiteDatabase);
        m22934c(sQLiteDatabase);
        m22933d(sQLiteDatabase);
        m22932e(sQLiteDatabase);
    }

    /* renamed from: a */
    private void m22936a(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f51353b = "create table if not exists stats (Id integer primary key,_json TEXT)";
            sQLiteDatabase.execSQL(this.f51353b);
        } catch (SQLException e) {
            C16504c.m22572d("StandardDBHelper createStatsTable=" + e.getMessage());
        }
    }

    /* renamed from: b */
    private void m22935b(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f51353b = "create table if not exists s_e (Id integer primary key,_json TEXT)";
            sQLiteDatabase.execSQL(this.f51353b);
        } catch (SQLException e) {
            C16504c.m22572d("StandardDBHelper createStatsTable=" + e.getMessage());
        }
    }

    /* renamed from: c */
    private void m22934c(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f51353b = "create table if not exists auth (Id integer primary key,_json TEXT)";
            sQLiteDatabase.execSQL(this.f51353b);
        } catch (SQLException e) {
            C16504c.m22572d("StandardDBHelper createStatsTable=" + e.getMessage());
        }
    }

    /* renamed from: d */
    private void m22933d(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f51353b = "create table if not exists userinfo (Id integer primary key,_json TEXT)";
            sQLiteDatabase.execSQL(this.f51353b);
        } catch (SQLException e) {
            C16504c.m22572d("StandardDBHelper createStatsTable=" + e.getMessage());
        }
    }

    /* renamed from: e */
    private void m22932e(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f51353b = "create table if not exists dau (Id integer primary key,_json TEXT)";
            sQLiteDatabase.execSQL(this.f51353b);
        } catch (SQLException e) {
            C16504c.m22572d("StandardDBHelper createStatsTable=" + e.getMessage());
        }
    }
}
