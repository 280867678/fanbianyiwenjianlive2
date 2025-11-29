package com.tencent.bugly.proguard;

import android.annotation.TargetApi;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.tencent.bugly.AbstractC3873a;
import com.tencent.bugly.crashreport.common.info.C3888a;
import com.tencent.bugly.crashreport.common.info.C3889b;
import java.io.File;
import java.util.List;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.q */
/* loaded from: classes.dex */
public final class C3960q extends SQLiteOpenHelper {

    /* renamed from: a */
    public static String f18558a = "bugly_db";

    /* renamed from: b */
    private static int f18559b = 15;

    /* renamed from: c */
    private Context f18560c;

    /* renamed from: d */
    private List<AbstractC3873a> f18561d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3960q(Context context, List<AbstractC3873a> list) {
        super(context, f18558a + "_", (SQLiteDatabase.CursorFactory) null, f18559b);
        C3888a.m6262a(context).getClass();
        this.f18560c = context;
        this.f18561d = list;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final synchronized void onCreate(SQLiteDatabase sQLiteDatabase) {
        StringBuilder sb = new StringBuilder();
        sb.setLength(0);
        sb.append(" CREATE TABLE IF NOT EXISTS t_ui");
        sb.append(" ( _id");
        sb.append(" INTEGER PRIMARY KEY");
        sb.append(" , _tm");
        sb.append(" int");
        sb.append(" , _ut");
        sb.append(" int");
        sb.append(" , _tp");
        sb.append(" int");
        sb.append(" , _dt");
        sb.append(" blob");
        sb.append(" , _pc");
        sb.append(" text");
        sb.append(" ) ");
        C3971x.m5866c(sb.toString(), new Object[0]);
        sQLiteDatabase.execSQL(sb.toString(), new String[0]);
        sb.setLength(0);
        sb.append(" CREATE TABLE IF NOT EXISTS t_lr");
        sb.append(" ( _id");
        sb.append(" INTEGER PRIMARY KEY");
        sb.append(" , _tp");
        sb.append(" int");
        sb.append(" , _tm");
        sb.append(" int");
        sb.append(" , _pc");
        sb.append(" text");
        sb.append(" , _th");
        sb.append(" text");
        sb.append(" , _dt");
        sb.append(" blob");
        sb.append(" ) ");
        C3971x.m5866c(sb.toString(), new Object[0]);
        sQLiteDatabase.execSQL(sb.toString(), new String[0]);
        sb.setLength(0);
        sb.append(" CREATE TABLE IF NOT EXISTS t_pf");
        sb.append(" ( _id");
        sb.append(" integer");
        sb.append(" , _tp");
        sb.append(" text");
        sb.append(" , _tm");
        sb.append(" int");
        sb.append(" , _dt");
        sb.append(" blob");
        sb.append(",primary key(_id");
        sb.append(",_tp");
        sb.append(" )) ");
        C3971x.m5866c(sb.toString(), new Object[0]);
        sQLiteDatabase.execSQL(sb.toString(), new String[0]);
        sb.setLength(0);
        sb.append(" CREATE TABLE IF NOT EXISTS t_cr");
        sb.append(" ( _id");
        sb.append(" INTEGER PRIMARY KEY");
        sb.append(" , _tm");
        sb.append(" int");
        sb.append(" , _s1");
        sb.append(" text");
        sb.append(" , _up");
        sb.append(" int");
        sb.append(" , _me");
        sb.append(" int");
        sb.append(" , _uc");
        sb.append(" int");
        sb.append(" , _dt");
        sb.append(" blob");
        sb.append(" ) ");
        C3971x.m5866c(sb.toString(), new Object[0]);
        sQLiteDatabase.execSQL(sb.toString(), new String[0]);
        sb.setLength(0);
        sb.append(" CREATE TABLE IF NOT EXISTS dl_1002");
        sb.append(" (_id");
        sb.append(" integer primary key autoincrement, _dUrl");
        sb.append(" varchar(100), _sFile");
        sb.append(" varchar(100), _sLen");
        sb.append(" INTEGER, _tLen");
        sb.append(" INTEGER, _MD5");
        sb.append(" varchar(100), _DLTIME");
        sb.append(" INTEGER)");
        C3971x.m5866c(sb.toString(), new Object[0]);
        sQLiteDatabase.execSQL(sb.toString(), new String[0]);
        sb.setLength(0);
        sb.append("CREATE TABLE IF NOT EXISTS ge_1002");
        sb.append(" (_id");
        sb.append(" integer primary key autoincrement, _time");
        sb.append(" INTEGER, _datas");
        sb.append(" blob)");
        C3971x.m5866c(sb.toString(), new Object[0]);
        sQLiteDatabase.execSQL(sb.toString(), new String[0]);
        sb.setLength(0);
        sb.append(" CREATE TABLE IF NOT EXISTS st_1002");
        sb.append(" ( _id");
        sb.append(" integer");
        sb.append(" , _tp");
        sb.append(" text");
        sb.append(" , _tm");
        sb.append(" int");
        sb.append(" , _dt");
        sb.append(" blob");
        sb.append(",primary key(_id");
        sb.append(",_tp");
        sb.append(" )) ");
        C3971x.m5866c(sb.toString(), new Object[0]);
        sQLiteDatabase.execSQL(sb.toString(), new String[0]);
        if (this.f18561d != null) {
            for (AbstractC3873a aVar : this.f18561d) {
                aVar.onDbCreate(sQLiteDatabase);
            }
        }
    }

    /* renamed from: a */
    private synchronized boolean m5906a(SQLiteDatabase sQLiteDatabase) {
        String[] strArr;
        try {
            for (String str : new String[]{"t_lr", "t_ui", "t_pf"}) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str, new String[0]);
            }
        } catch (Throwable th) {
            if (!C3971x.m5867b(th)) {
                th.printStackTrace();
            }
            return false;
        }
        return true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final synchronized void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        C3971x.m5865d("[Database] Upgrade %d to %d , drop tables!", Integer.valueOf(i), Integer.valueOf(i2));
        if (this.f18561d != null) {
            for (AbstractC3873a aVar : this.f18561d) {
                aVar.onDbUpgrade(sQLiteDatabase, i, i2);
            }
        }
        if (m5906a(sQLiteDatabase)) {
            onCreate(sQLiteDatabase);
            return;
        }
        C3971x.m5865d("[Database] Failed to drop, delete db.", new Object[0]);
        File databasePath = this.f18560c.getDatabasePath(f18558a);
        if (databasePath != null && databasePath.canWrite()) {
            databasePath.delete();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    @TargetApi(11)
    public final synchronized void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (C3889b.m6217c() >= 11) {
            C3971x.m5865d("[Database] Downgrade %d to %d drop tables.", Integer.valueOf(i), Integer.valueOf(i2));
            if (this.f18561d != null) {
                for (AbstractC3873a aVar : this.f18561d) {
                    aVar.onDbDowngrade(sQLiteDatabase, i, i2);
                }
            }
            if (m5906a(sQLiteDatabase)) {
                onCreate(sQLiteDatabase);
                return;
            }
            C3971x.m5865d("[Database] Failed to drop, delete db.", new Object[0]);
            File databasePath = this.f18560c.getDatabasePath(f18558a);
            if (databasePath != null && databasePath.canWrite()) {
                databasePath.delete();
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final synchronized SQLiteDatabase getReadableDatabase() {
        SQLiteDatabase sQLiteDatabase;
        sQLiteDatabase = null;
        int i = 0;
        while (sQLiteDatabase == null && i < 5) {
            i++;
            try {
                sQLiteDatabase = super.getReadableDatabase();
            } catch (Throwable unused) {
                C3971x.m5865d("[Database] Try to get db(count: %d).", Integer.valueOf(i));
                if (i == 5) {
                    C3971x.m5864e("[Database] Failed to get db.", new Object[0]);
                }
                try {
                    Thread.sleep(200L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
        return sQLiteDatabase;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final synchronized SQLiteDatabase getWritableDatabase() {
        SQLiteDatabase sQLiteDatabase;
        sQLiteDatabase = null;
        int i = 0;
        while (sQLiteDatabase == null && i < 5) {
            i++;
            sQLiteDatabase = super.getWritableDatabase();
        }
        if (sQLiteDatabase == null) {
            C3971x.m5865d("[Database] db error delay error record 1min.", new Object[0]);
        }
        return sQLiteDatabase;
    }
}
