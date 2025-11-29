package com.tencent.beacon.p023a.p027d;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.tencent.beacon.p023a.p025b.AttaReport;
import com.tencent.beacon.p023a.p028e.ELog;

/* renamed from: com.tencent.beacon.a.d.c */
/* loaded from: classes2.dex */
public class DBOpenHelper extends SQLiteOpenHelper {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public DBOpenHelper(java.lang.String r4) {
        /*
            r3 = this;
            com.tencent.beacon.a.c.c r0 = com.tencent.beacon.p023a.p026c.BeaconInfo.m13006d()
            android.content.Context r0 = r0.m13008c()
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
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.beacon.p023a.p027d.DBOpenHelper.<init>(java.lang.String):void");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        super.onConfigure(sQLiteDatabase);
        sQLiteDatabase.setPageSize(4096L);
        sQLiteDatabase.enableWriteAheadLogging();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        ELog.m12911a("[DB]", 0, "DBOpenHelper onCreate.", new Object[0]);
        try {
            for (String str : DBConst.f9873a) {
                sQLiteDatabase.execSQL(str);
            }
        } catch (SQLException e) {
            AttaReport b = AttaReport.m13056b();
            b.m13059a("601", "error msg: " + e.getMessage(), e);
            ELog.m12904b("[DB] crate db table error!", new Object[0]);
            ELog.m12908a(e);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        super.onDowngrade(sQLiteDatabase, i, i2);
        ELog.m12911a("[DB]", 0, "OpenHelper onDowngrade %d to %d.", Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        ELog.m12911a("[DB]", 0, "OpenHelper onUpgrade: %d to %d.", Integer.valueOf(i), Integer.valueOf(i2));
    }
}
