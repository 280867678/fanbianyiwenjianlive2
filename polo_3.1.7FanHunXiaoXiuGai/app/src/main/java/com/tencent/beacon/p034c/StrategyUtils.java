package com.tencent.beacon.p034c;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.tencent.beacon.module.ModuleName;
import com.tencent.beacon.module.StrategyModule;
import com.tencent.beacon.p023a.p025b.AttaReport;
import com.tencent.beacon.p023a.p026c.BeaconInfo;
import com.tencent.beacon.p023a.p027d.BeaconProperties;
import com.tencent.beacon.p023a.p028e.CoreUtils;
import com.tencent.beacon.p023a.p028e.ELog;
import java.util.Locale;

/* renamed from: com.tencent.beacon.c.j */
/* loaded from: classes2.dex */
public final class StrategyUtils {

    /* renamed from: a */
    public static String f10051a;

    /* compiled from: StrategyUtils.java */
    /* renamed from: com.tencent.beacon.c.j$a */
    /* loaded from: classes2.dex */
    public static class C3296a extends SQLiteOpenHelper {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public C3296a(@android.support.annotation.Nullable android.content.Context r3, @android.support.annotation.Nullable java.lang.String r4) {
            /*
                r2 = this;
                boolean r0 = android.text.TextUtils.isEmpty(r4)
                if (r0 == 0) goto L_0x0009
                java.lang.String r4 = "beacon_db"
                goto L_0x001a
            L_0x0009:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "beacon_db_"
                r0.append(r1)
                r0.append(r4)
                java.lang.String r4 = r0.toString()
            L_0x001a:
                r0 = 0
                r1 = 30
                r2.<init>(r3, r4, r0, r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.beacon.p034c.StrategyUtils.C3296a.<init>(android.content.Context, java.lang.String):void");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(String.format(Locale.US, "CREATE TABLE %s ( %s INTEGER PRIMARY KEY AUTOINCREMENT, %s int unique , %s int , %s blob)", "t_strategy", "_id", "_key", "_ut", "_datas"));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            ELog.m12909a("[db] Upgrade a db  [%s] from v %d to v %d , deleted all tables!", "beacon_db", Integer.valueOf(i), Integer.valueOf(i2));
        }
    }

    /* renamed from: a */
    public static String m12694a() {
        if (!TextUtils.isEmpty(f10051a)) {
            return f10051a;
        }
        BeaconProperties a = BeaconProperties.m12967a();
        f10051a = a.getString("initsdkdate", "");
        if (!CoreUtils.m12916c().equals(f10051a)) {
            a.edit().putString("initsdkdate", CoreUtils.m12916c());
        }
        return f10051a;
    }

    /* renamed from: b */
    public static boolean m12691b() {
        BeaconProperties a = BeaconProperties.m12967a();
        int i = CoreUtils.m12916c().equals(m12694a()) ? a.getInt("QUERY_TIMES_KEY", 0) : 0;
        if (i <= BeaconStrategy.m12751a().m12747c()) {
            a.edit().putInt("QUERY_TIMES_KEY", i + 1);
            return false;
        }
        ELog.m12899d("[strategy] sdk init max times", new Object[0]);
        return true;
    }

    /* renamed from: c */
    public static boolean m12690c() {
        DefaultStrategy b = ((StrategyModule) BeaconInfo.m13006d().m13013a(ModuleName.STRATEGY)).m12608b();
        if (b.m12730i()) {
            BeaconProperties a = BeaconProperties.m12967a();
            long currentTimeMillis = System.currentTimeMillis();
            long j = ((currentTimeMillis / 60000) + 480) % 1440;
            if (j >= 0 && j <= 30 && currentTimeMillis - a.getLong("last_success_strategy_query_time", 0L) <= 90000000) {
                return true;
            }
            if (CoreUtils.m12916c().equals(m12694a())) {
                return a.getInt("today_success_strategy_query_times", 0) >= b.m12736c();
            }
            a.edit().putInt("today_success_strategy_query_times", 0);
        }
        return false;
    }

    /* renamed from: d */
    public static void m12689d() {
        DefaultStrategy b = ((StrategyModule) BeaconInfo.m13006d().m13013a(ModuleName.STRATEGY)).m12608b();
        if (b != null && b.m12730i()) {
            BeaconProperties a = BeaconProperties.m12967a();
            a.edit().putInt("today_success_strategy_query_times", a.getInt("today_success_strategy_query_times", 0) + 1).putLong("last_success_strategy_query_time", System.currentTimeMillis());
        }
    }

    /* renamed from: a */
    public static synchronized StrategyStoreBean m12693a(Context context, int i) {
        SQLiteDatabase sQLiteDatabase;
        Throwable th;
        Exception e;
        synchronized (StrategyUtils.class) {
            Cursor cursor = null;
            r3 = null;
            StrategyStoreBean iVar = null;
            r3 = null;
            cursor = null;
            Cursor cursor2 = null;
            if (context == null) {
                ELog.m12897e("[db] context is null", new Object[0]);
                return null;
            }
            try {
                try {
                    sQLiteDatabase = new C3296a(context, BeaconInfo.m13006d().m13004f()).getWritableDatabase();
                    try {
                    } catch (Exception e2) {
                        e = e2;
                        iVar = null;
                    }
                } catch (Exception e3) {
                    e = e3;
                    iVar = null;
                    sQLiteDatabase = null;
                } catch (Throwable th2) {
                    th = th2;
                    sQLiteDatabase = null;
                }
                if (sQLiteDatabase == null) {
                    ELog.m12897e("[db] getWritableDatabase fail!", new Object[0]);
                    if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                        sQLiteDatabase.close();
                    }
                    return null;
                }
                Locale locale = Locale.US;
                Object[] objArr = new Object[2];
                objArr[0] = "_key";
                objArr[1] = Integer.valueOf(i);
                Cursor query = sQLiteDatabase.query("t_strategy", null, String.format(locale, " %s = %d ", objArr), null, null, null, null);
                if (query != null) {
                    try {
                        if (query.moveToNext() && (iVar = m12692a(query)) != null) {
                            ELog.m12909a("[db] read strategy key: %d", Integer.valueOf(iVar.f10049b));
                        }
                    } catch (Exception e4) {
                        e = e4;
                        iVar = null;
                        cursor2 = query;
                        AttaReport.m13056b().m13060a("605", "[db] TB: t_strategy query fail!");
                        ELog.m12908a(e);
                        if (cursor2 != null && !cursor2.isClosed()) {
                            cursor2.close();
                        }
                        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                            sQLiteDatabase.close();
                        }
                        return iVar;
                    } catch (Throwable th3) {
                        th = th3;
                        cursor = query;
                        if (cursor != null && !cursor.isClosed()) {
                            cursor.close();
                        }
                        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                            sQLiteDatabase.close();
                        }
                        throw th;
                    }
                }
                if (query != null && !query.isClosed()) {
                    query.close();
                }
                if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                    sQLiteDatabase.close();
                }
                return iVar;
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    /* renamed from: a */
    public static StrategyStoreBean m12692a(Cursor cursor) {
        if (cursor == null || cursor.isBeforeFirst() || cursor.isAfterLast()) {
            return null;
        }
        ELog.m12909a("[db] parse bean.", new Object[0]);
        StrategyStoreBean iVar = new StrategyStoreBean();
        iVar.f10048a = cursor.getLong(cursor.getColumnIndex("_id"));
        iVar.f10049b = cursor.getInt(cursor.getColumnIndex("_key"));
        iVar.f10050c = cursor.getBlob(cursor.getColumnIndex("_datas"));
        return iVar;
    }
}
