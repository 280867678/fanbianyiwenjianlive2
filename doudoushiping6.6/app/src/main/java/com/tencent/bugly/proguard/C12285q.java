package com.tencent.bugly.proguard;

import android.annotation.TargetApi;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.tencent.bugly.AbstractC12197a;
import com.tencent.bugly.crashreport.common.info.C12213a;
import com.tencent.bugly.crashreport.common.info.C12214b;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.io.File;
import java.util.List;

/* renamed from: com.tencent.bugly.proguard.q */
/* loaded from: classes5.dex */
public final class C12285q extends SQLiteOpenHelper {

    /* renamed from: a */
    public static String f41893a = "bugly_db";

    /* renamed from: b */
    private static int f41894b = 15;

    /* renamed from: c */
    private Context f41895c;

    /* renamed from: d */
    private List<AbstractC12197a> f41896d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12285q(Context context, List<AbstractC12197a> list) {
        super(context, f41893a + AbstractC17582d.f55805a, (SQLiteDatabase.CursorFactory) null, f41894b);
        C12213a.m30993a(context).getClass();
        this.f41895c = context;
        this.f41896d = list;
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
        C12296x.m30571c(sb.toString(), new Object[0]);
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
        C12296x.m30571c(sb.toString(), new Object[0]);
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
        C12296x.m30571c(sb.toString(), new Object[0]);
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
        C12296x.m30571c(sb.toString(), new Object[0]);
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
        C12296x.m30571c(sb.toString(), new Object[0]);
        sQLiteDatabase.execSQL(sb.toString(), new String[0]);
        sb.setLength(0);
        sb.append("CREATE TABLE IF NOT EXISTS ge_1002");
        sb.append(" (_id");
        sb.append(" integer primary key autoincrement, _time");
        sb.append(" INTEGER, _datas");
        sb.append(" blob)");
        C12296x.m30571c(sb.toString(), new Object[0]);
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
        C12296x.m30571c(sb.toString(), new Object[0]);
        sQLiteDatabase.execSQL(sb.toString(), new String[0]);
        if (this.f41896d != null) {
            for (AbstractC12197a aVar : this.f41896d) {
                aVar.onDbCreate(sQLiteDatabase);
            }
        }
    }

    /* renamed from: a */
    private synchronized boolean m30629a(SQLiteDatabase sQLiteDatabase) {
        String[] strArr;
        try {
            for (String str : new String[]{"t_lr", "t_ui", "t_pf"}) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str, new String[0]);
            }
        } catch (Throwable th) {
            if (!C12296x.m30572b(th)) {
                th.printStackTrace();
            }
            return false;
        }
        return true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final synchronized void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        C12296x.m30570d("[Database] Upgrade %d to %d , drop tables!", Integer.valueOf(i), Integer.valueOf(i2));
        if (this.f41896d != null) {
            for (AbstractC12197a aVar : this.f41896d) {
                aVar.onDbUpgrade(sQLiteDatabase, i, i2);
            }
        }
        if (m30629a(sQLiteDatabase)) {
            onCreate(sQLiteDatabase);
            return;
        }
        C12296x.m30570d("[Database] Failed to drop, delete db.", new Object[0]);
        File databasePath = this.f41895c.getDatabasePath(f41893a);
        if (databasePath != null && databasePath.canWrite()) {
            databasePath.delete();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    @TargetApi(11)
    public final synchronized void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (C12214b.m30949c() >= 11) {
            C12296x.m30570d("[Database] Downgrade %d to %d drop tables.", Integer.valueOf(i), Integer.valueOf(i2));
            if (this.f41896d != null) {
                for (AbstractC12197a aVar : this.f41896d) {
                    aVar.onDbDowngrade(sQLiteDatabase, i, i2);
                }
            }
            if (m30629a(sQLiteDatabase)) {
                onCreate(sQLiteDatabase);
                return;
            }
            C12296x.m30570d("[Database] Failed to drop, delete db.", new Object[0]);
            File databasePath = this.f41895c.getDatabasePath(f41893a);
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
                C12296x.m30570d("[Database] Try to get db(count: %d).", Integer.valueOf(i));
                if (i == 5) {
                    C12296x.m30569e("[Database] Failed to get db.", new Object[0]);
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
            C12296x.m30570d("[Database] db error delay error record 1min.", new Object[0]);
        }
        return sQLiteDatabase;
    }
}
