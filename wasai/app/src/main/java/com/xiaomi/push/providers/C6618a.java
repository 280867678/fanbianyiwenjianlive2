package com.xiaomi.push.providers;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;

/* renamed from: com.xiaomi.push.providers.a */
/* loaded from: classes2.dex */
public class C6618a extends SQLiteOpenHelper {

    /* renamed from: a */
    private static int f25749a = 1;

    /* renamed from: a */
    public static final Object f25750a = new Object();

    /* renamed from: a */
    private static final String[] f25751a = {"package_name", "TEXT", "message_ts", " LONG DEFAULT 0 ", "bytes", " LONG DEFAULT 0 ", "network_type", " INT DEFAULT -1 ", "rcv", " INT DEFAULT -1 ", "imsi", "TEXT"};

    public C6618a(Context context) {
        super(context, "traffic.db", (SQLiteDatabase.CursorFactory) null, f25749a);
    }

    /* renamed from: a */
    private void m913a(SQLiteDatabase sQLiteDatabase) {
        StringBuilder sb = new StringBuilder("CREATE TABLE traffic(_id INTEGER  PRIMARY KEY ,");
        for (int i = 0; i < f25751a.length - 1; i += 2) {
            if (i != 0) {
                sb.append(",");
            }
            sb.append(f25751a[i]);
            sb.append(" ");
            sb.append(f25751a[i + 1]);
        }
        sb.append(");");
        sQLiteDatabase.execSQL(sb.toString());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        synchronized (f25750a) {
            try {
                m913a(sQLiteDatabase);
            } catch (SQLException e) {
                AbstractC6188c.m3170a(e);
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
