package com.tencent.beacon.p023a.p027d;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.tencent.beacon.p023a.p025b.AttaReport;
import com.tencent.beacon.p023a.p026c.BeaconInfo;
import com.tencent.beacon.p023a.p028e.ELog;

/* renamed from: com.tencent.beacon.a.d.c */
/* loaded from: classes2.dex */
public class DBOpenHelper extends SQLiteOpenHelper {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DBOpenHelper(String str) {
        super(r0, "beacon_db_" + str, (SQLiteDatabase.CursorFactory) null, 1);
        Context c = BeaconInfo.m13006d().m13008c();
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
