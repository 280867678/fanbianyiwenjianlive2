package com.tencent.beacon.c;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.tencent.beacon.a.b.d;
import com.tencent.beacon.a.e.b;
import com.tencent.beacon.a.e.c;
import com.tencent.beacon.module.ModuleName;
import com.tencent.beacon.module.StrategyModule;
import java.util.Locale;

/* compiled from: StrategyUtils.java */
/* loaded from: classes2.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public static String f6120a;

    /* compiled from: StrategyUtils.java */
    /* loaded from: classes2.dex */
    public static class a extends SQLiteOpenHelper {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public a(@android.support.annotation.Nullable android.content.Context r3, @android.support.annotation.Nullable java.lang.String r4) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.beacon.c.j.a.<init>(android.content.Context, java.lang.String):void");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(String.format(Locale.US, "CREATE TABLE %s ( %s INTEGER PRIMARY KEY AUTOINCREMENT, %s int unique , %s int , %s blob)", "t_strategy", "_id", "_key", "_ut", "_datas"));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
            c.a("[db] Upgrade a db  [%s] from v %d to v %d , deleted all tables!", "beacon_db", Integer.valueOf(i2), Integer.valueOf(i3));
        }
    }

    public static String a() {
        if (!TextUtils.isEmpty(f6120a)) {
            return f6120a;
        }
        com.tencent.beacon.a.d.a a2 = com.tencent.beacon.a.d.a.a();
        f6120a = a2.getString("initsdkdate", "");
        if (!b.c().equals(f6120a)) {
            a2.edit().putString("initsdkdate", b.c());
        }
        return f6120a;
    }

    public static boolean b() {
        com.tencent.beacon.a.d.a a2 = com.tencent.beacon.a.d.a.a();
        int i2 = b.c().equals(a()) ? a2.getInt("QUERY_TIMES_KEY", 0) : 0;
        if (i2 <= com.tencent.beacon.c.a.a().c()) {
            a2.edit().putInt("QUERY_TIMES_KEY", i2 + 1);
            return false;
        }
        c.d("[strategy] sdk init max times", new Object[0]);
        return true;
    }

    public static boolean c() {
        b b2 = ((StrategyModule) com.tencent.beacon.a.c.c.d().a(ModuleName.STRATEGY)).b();
        if (b2.i()) {
            com.tencent.beacon.a.d.a a2 = com.tencent.beacon.a.d.a.a();
            long currentTimeMillis = System.currentTimeMillis();
            long j = ((currentTimeMillis / 60000) + 480) % 1440;
            if (j >= 0 && j <= 30 && currentTimeMillis - a2.getLong("last_success_strategy_query_time", 0L) <= 90000000) {
                return true;
            }
            if (b.c().equals(a())) {
                return a2.getInt("today_success_strategy_query_times", 0) >= b2.c();
            }
            a2.edit().putInt("today_success_strategy_query_times", 0);
        }
        return false;
    }

    public static void d() {
        b b2 = ((StrategyModule) com.tencent.beacon.a.c.c.d().a(ModuleName.STRATEGY)).b();
        if (b2 != null && b2.i()) {
            com.tencent.beacon.a.d.a a2 = com.tencent.beacon.a.d.a.a();
            a2.edit().putInt("today_success_strategy_query_times", a2.getInt("today_success_strategy_query_times", 0) + 1).putLong("last_success_strategy_query_time", System.currentTimeMillis());
        }
    }

    public static synchronized i a(Context context, int i2) {
        SQLiteDatabase sQLiteDatabase;
        Throwable th;
        Exception e2;
        synchronized (j.class) {
            Cursor cursor = null;
            r3 = null;
            i iVar = null;
            r3 = null;
            cursor = null;
            Cursor cursor2 = null;
            if (context == null) {
                c.e("[db] context is null", new Object[0]);
                return null;
            }
            try {
                try {
                    sQLiteDatabase = new a(context, com.tencent.beacon.a.c.c.d().f()).getWritableDatabase();
                    try {
                    } catch (Exception e3) {
                        e2 = e3;
                        iVar = null;
                    }
                } catch (Exception e4) {
                    e2 = e4;
                    iVar = null;
                    sQLiteDatabase = null;
                } catch (Throwable th2) {
                    th = th2;
                    sQLiteDatabase = null;
                }
                if (sQLiteDatabase == null) {
                    c.e("[db] getWritableDatabase fail!", new Object[0]);
                    if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                        sQLiteDatabase.close();
                    }
                    return null;
                }
                Locale locale = Locale.US;
                Object[] objArr = new Object[2];
                objArr[0] = "_key";
                objArr[1] = Integer.valueOf(i2);
                Cursor query = sQLiteDatabase.query("t_strategy", null, String.format(locale, " %s = %d ", objArr), null, null, null, null);
                if (query != null) {
                    try {
                        if (query.moveToNext() && (iVar = a(query)) != null) {
                            c.a("[db] read strategy key: %d", Integer.valueOf(iVar.f6118b));
                        }
                    } catch (Exception e5) {
                        e2 = e5;
                        iVar = null;
                        cursor2 = query;
                        d.b().a("605", "[db] TB: t_strategy query fail!");
                        c.a(e2);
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

    public static i a(Cursor cursor) {
        if (cursor == null || cursor.isBeforeFirst() || cursor.isAfterLast()) {
            return null;
        }
        c.a("[db] parse bean.", new Object[0]);
        i iVar = new i();
        iVar.f6117a = cursor.getLong(cursor.getColumnIndex("_id"));
        iVar.f6118b = cursor.getInt(cursor.getColumnIndex("_key"));
        iVar.f6119c = cursor.getBlob(cursor.getColumnIndex("_datas"));
        return iVar;
    }
}
