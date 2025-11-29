package com.tencent.beacon.a.d;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.tencent.beacon.a.b.d;

/* compiled from: DBOpenHelper.java */
/* loaded from: classes2.dex */
public class c extends SQLiteOpenHelper {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public c(java.lang.String r4) {
        /*
            r3 = this;
            com.tencent.beacon.a.c.c r0 = com.tencent.beacon.a.c.c.d()
            android.content.Context r0 = r0.c()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "beacon_db_"
            r1.append(r2)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r1 = 0
            r2 = 1
            r3.<init>(r0, r4, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.beacon.a.d.c.<init>(java.lang.String):void");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        super.onConfigure(sQLiteDatabase);
        sQLiteDatabase.setPageSize(4096L);
        sQLiteDatabase.enableWriteAheadLogging();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        com.tencent.beacon.a.e.c.a("[DB]", 0, "DBOpenHelper onCreate.", new Object[0]);
        try {
            for (String str : b.f5965a) {
                sQLiteDatabase.execSQL(str);
            }
        } catch (SQLException e2) {
            d b2 = d.b();
            b2.a("601", "error msg: " + e2.getMessage(), e2);
            com.tencent.beacon.a.e.c.b("[DB] crate db table error!", new Object[0]);
            com.tencent.beacon.a.e.c.a(e2);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        super.onDowngrade(sQLiteDatabase, i2, i3);
        com.tencent.beacon.a.e.c.a("[DB]", 0, "OpenHelper onDowngrade %d to %d.", Integer.valueOf(i2), Integer.valueOf(i3));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        com.tencent.beacon.a.e.c.a("[DB]", 0, "OpenHelper onUpgrade: %d to %d.", Integer.valueOf(i2), Integer.valueOf(i3));
    }
}
