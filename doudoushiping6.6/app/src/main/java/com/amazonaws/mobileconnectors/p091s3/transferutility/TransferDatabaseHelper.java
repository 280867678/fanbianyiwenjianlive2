package com.amazonaws.mobileconnectors.p091s3.transferutility;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferDatabaseHelper */
/* loaded from: classes2.dex */
class TransferDatabaseHelper extends SQLiteOpenHelper {

    /* renamed from: a */
    private static final String f7541a = "awss3transfertable.db";

    /* renamed from: b */
    private static final int f7542b = 6;

    /* renamed from: c */
    private int f7543c;

    public TransferDatabaseHelper(Context context) {
        this(context, 6);
    }

    public TransferDatabaseHelper(Context context, int i) {
        super(context, f7541a, (SQLiteDatabase.CursorFactory) null, i);
        this.f7543c = i;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        TransferTable.m64669a(sQLiteDatabase, this.f7543c);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        TransferTable.m64668a(sQLiteDatabase, i, i2);
    }
}
