package com.umeng.cconfig.p383a;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6521e;
import com.umeng.cconfig.p384b.C6606d;
import com.umeng.commonsdk.statistics.common.ULog;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.umeng.cconfig.a.b */
/* loaded from: classes.dex */
public final class C6600b {

    /* renamed from: c */
    private static SQLiteOpenHelper f24733c;

    /* renamed from: d */
    private static Context f24734d;

    /* renamed from: a */
    public SQLiteDatabase f24735a;

    /* renamed from: b */
    private AtomicInteger f24736b;

    /* renamed from: com.umeng.cconfig.a.b$a */
    /* loaded from: classes.dex */
    public static class C6601a {

        /* renamed from: a */
        private static final C6600b f24737a = new C6600b((byte) 0);
    }

    private C6600b() {
        this.f24736b = new AtomicInteger();
    }

    /* synthetic */ C6600b(byte b) {
        this();
    }

    /* renamed from: a */
    public static C6600b m28830a(Context context) {
        if (f24734d == null && context != null) {
            Context applicationContext = context.getApplicationContext();
            f24734d = applicationContext;
            f24733c = C6598a.m28828a(applicationContext);
        }
        return C6601a.f24737a;
    }

    /* renamed from: a */
    public final synchronized SQLiteDatabase mo23905a() {
        if (this.f24736b.incrementAndGet() == 1) {
            this.f24735a = f24733c.getWritableDatabase();
        }
        return this.f24735a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0041, code lost:
        if (r7 == null) goto L9;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo23906a(String str) {
        SQLiteDatabase sQLiteDatabase;
        try {
            try {
                mo23905a();
                this.f24735a.beginTransaction();
                String str2 = "update  __cc set __a=\"1\" where __ts=\"" + str + "\"";
                ULog.m29141i("jessie", "[DbManager] updateCloudConfigByTimestamp：".concat(String.valueOf(str2)));
                this.f24735a.execSQL(str2);
                this.f24735a.setTransactionSuccessful();
                sQLiteDatabase = this.f24735a;
            } catch (Throwable unused) {
            }
        } catch (SQLiteDatabaseCorruptException e) {
            try {
                e.printStackTrace();
                try {
                    SQLiteDatabase sQLiteDatabase2 = this.f24735a;
                    if (sQLiteDatabase2 != null) {
                        sQLiteDatabase2.endTransaction();
                    }
                } catch (Throwable unused2) {
                }
                mo23907b();
                return false;
            } catch (Throwable th) {
                try {
                    if (this.f24735a != null) {
                        this.f24735a.endTransaction();
                    }
                } catch (Throwable unused3) {
                }
                mo23907b();
                throw th;
            }
        } catch (Throwable unused4) {
            sQLiteDatabase = this.f24735a;
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.endTransaction();
        }
        mo23907b();
        return true;
    }

    /* renamed from: b */
    public final synchronized void mo23907b() {
        try {
            if (this.f24736b.decrementAndGet() == 0) {
                this.f24735a.close();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public final boolean mo23908b(String str) {
        StringBuilder sb;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                mo23905a();
                this.f24735a.beginTransaction();
                Cursor rawQuery = this.f24735a.rawQuery("select *  from __cc where __a=\"1\" group by __ts", null);
                if (rawQuery != null) {
                    while (rawQuery.moveToNext()) {
                        String string = rawQuery.getString(rawQuery.getColumnIndex("__ts"));
                        String string2 = rawQuery.getString(rawQuery.getColumnIndex(C6521e.C6531d.C6532a.f24415d));
                        String string3 = rawQuery.getString(rawQuery.getColumnIndex("__a"));
                        String string4 = rawQuery.getString(rawQuery.getColumnIndex("id"));
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(String.format("timeStamp = %s, content = %s, active = %s, id = %s", string, string2, string3, string4));
                        sb2.append("\n");
                        C6606d c6606d = new C6606d();
                        c6606d.f24782a = string;
                        c6606d.f24783b = string2;
                        c6606d.f24784c = string3;
                        if (!TextUtils.isEmpty(string) && !str.equals(string)) {
                            arrayList.add(c6606d);
                        }
                    }
                }
                int size = arrayList.size();
                String str2 = "";
                for (int i = 0; i < size; i++) {
                    C6606d c6606d2 = (C6606d) arrayList.get(i);
                    if (i != size - 1) {
                        sb = new StringBuilder();
                        sb.append(str2);
                        sb.append("__ts=\"");
                        sb.append(c6606d2.f24782a);
                        sb.append("\" or ");
                    } else {
                        sb = new StringBuilder();
                        sb.append(str2);
                        sb.append("__ts=\"");
                        sb.append(c6606d2.f24782a);
                        sb.append("\"");
                    }
                    str2 = sb.toString();
                    String str3 = "update  __cc set __a=\"0\" where " + str2;
                    ULog.m29141i("jessie", "[DbManager] updateOtherCloudConfigInfo : ".concat(String.valueOf(str3)));
                    this.f24735a.execSQL(str3);
                    this.f24735a.setTransactionSuccessful();
                }
                SQLiteDatabase sQLiteDatabase = this.f24735a;
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.endTransaction();
                }
            } catch (Throwable unused) {
            }
            mo23907b();
            return true;
        } catch (SQLiteDatabaseCorruptException e) {
            try {
                e.printStackTrace();
                try {
                    SQLiteDatabase sQLiteDatabase2 = this.f24735a;
                    if (sQLiteDatabase2 != null) {
                        sQLiteDatabase2.endTransaction();
                    }
                } catch (Throwable unused2) {
                }
                mo23907b();
                return false;
            } catch (Throwable th) {
                try {
                    if (this.f24735a != null) {
                        this.f24735a.endTransaction();
                    }
                } catch (Throwable unused3) {
                }
                mo23907b();
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00aa, code lost:
        if (r1 == null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a1, code lost:
        if (r1 == null) goto L22;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C6606d mo23909c() {
        SQLiteDatabase sQLiteDatabase;
        Cursor rawQuery;
        C6606d c6606d = new C6606d();
        try {
            try {
                mo23905a();
                this.f24735a.beginTransaction();
                rawQuery = this.f24735a.rawQuery("select *  from __cc where __a=\"1\" group by __ts", null);
            } catch (SQLiteDatabaseCorruptException e) {
                try {
                    e.printStackTrace();
                    sQLiteDatabase = this.f24735a;
                } catch (Throwable th) {
                    try {
                        if (this.f24735a != null) {
                            this.f24735a.endTransaction();
                        }
                    } catch (Throwable unused) {
                    }
                    mo23907b();
                    throw th;
                }
            } catch (Throwable unused2) {
                sQLiteDatabase = this.f24735a;
            }
        } catch (Throwable unused3) {
        }
        if (rawQuery == null || !rawQuery.moveToNext()) {
            this.f24735a.setTransactionSuccessful();
            sQLiteDatabase = this.f24735a;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.endTransaction();
            }
            mo23907b();
            return c6606d;
        }
        String string = rawQuery.getString(rawQuery.getColumnIndex("__ts"));
        String string2 = rawQuery.getString(rawQuery.getColumnIndex(C6521e.C6531d.C6532a.f24415d));
        String string3 = rawQuery.getString(rawQuery.getColumnIndex("__a"));
        String string4 = rawQuery.getString(rawQuery.getColumnIndex("id"));
        ULog.m29141i("jessie", "[DbManager] selectRecentActiveOne".concat(String.valueOf(String.format("timeStamp = %s, content = %s, active = %s, id = %s", string, string2, string3, string4) + "\n")));
        C6606d c6606d2 = new C6606d();
        c6606d2.f24782a = string;
        c6606d2.f24783b = string2;
        c6606d2.f24784c = string3;
        try {
            SQLiteDatabase sQLiteDatabase2 = this.f24735a;
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.endTransaction();
            }
        } catch (Throwable unused4) {
        }
        mo23907b();
        return c6606d2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ba, code lost:
        if (r0 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b1, code lost:
        if (r0 == null) goto L27;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo23910d() {
        SQLiteDatabase sQLiteDatabase;
        StringBuilder sb;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                mo23905a();
                this.f24735a.beginTransaction();
                Cursor rawQuery = this.f24735a.rawQuery("select *  from __cc where __a=\"0\" order by __ts asc", null);
                if (rawQuery != null) {
                    while (rawQuery.moveToNext()) {
                        arrayList.add(rawQuery.getString(rawQuery.getColumnIndex("__ts")));
                    }
                }
                int size = arrayList.size() - 5;
                String str = "";
                if (size > 0) {
                    for (int i = 0; i < size; i++) {
                        if (i != size - 1) {
                            sb = new StringBuilder();
                            sb.append(str);
                            sb.append("__ts=\"");
                            sb.append((String) arrayList.get(i));
                            sb.append("\" or ");
                        } else {
                            sb = new StringBuilder();
                            sb.append(str);
                            sb.append("__ts=\"");
                            sb.append((String) arrayList.get(i));
                            sb.append("\"");
                        }
                        str = sb.toString();
                    }
                    String str2 = "delete from __cc where " + str;
                    ULog.m29141i("jessie", "[DbManager] deleteExtraCloudConfigInfo: ".concat(String.valueOf(str2)));
                    this.f24735a.execSQL(str2);
                    this.f24735a.setTransactionSuccessful();
                }
                sQLiteDatabase = this.f24735a;
            } catch (SQLiteDatabaseCorruptException e) {
                try {
                    e.printStackTrace();
                    sQLiteDatabase = this.f24735a;
                } catch (Throwable th) {
                    try {
                        if (this.f24735a != null) {
                            this.f24735a.endTransaction();
                        }
                    } catch (Throwable unused) {
                    }
                    mo23907b();
                    throw th;
                }
            } catch (Throwable unused2) {
                sQLiteDatabase = this.f24735a;
            }
            if (sQLiteDatabase != null) {
                sQLiteDatabase.endTransaction();
            }
        } catch (Throwable unused3) {
        }
        mo23907b();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
        if (r1 == null) goto L25;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C6606d mo23911e() {
        SQLiteDatabase sQLiteDatabase;
        C6606d c6606d = new C6606d();
        try {
            try {
                mo23905a();
                this.f24735a.beginTransaction();
                Cursor rawQuery = this.f24735a.rawQuery("select *  from __cc order by __ts desc", null);
                if (rawQuery != null) {
                    while (rawQuery.moveToNext()) {
                        String string = rawQuery.getString(rawQuery.getColumnIndex("__ts"));
                        String string2 = rawQuery.getString(rawQuery.getColumnIndex(C6521e.C6531d.C6532a.f24415d));
                        String string3 = rawQuery.getString(rawQuery.getColumnIndex("__a"));
                        String string4 = rawQuery.getString(rawQuery.getColumnIndex("id"));
                        ULog.m29141i("jessie", "[DbManager] getLastestConfigInfo".concat(String.valueOf(String.format("timeStamp = %s, content = %s, active = %s, id = %s", string, string2, string3, string4) + "\n")));
                        c6606d.f24782a = string;
                        c6606d.f24783b = string2;
                        c6606d.f24784c = string3;
                        if (string != null) {
                            try {
                                SQLiteDatabase sQLiteDatabase2 = this.f24735a;
                                if (sQLiteDatabase2 != null) {
                                    sQLiteDatabase2.endTransaction();
                                }
                            } catch (Throwable unused) {
                            }
                            mo23907b();
                            return c6606d;
                        }
                    }
                }
                this.f24735a.setTransactionSuccessful();
                sQLiteDatabase = this.f24735a;
            } catch (Throwable unused2) {
            }
        } catch (SQLiteDatabaseCorruptException e) {
            try {
                e.printStackTrace();
                sQLiteDatabase = this.f24735a;
            } catch (Throwable th) {
                try {
                    if (this.f24735a != null) {
                        this.f24735a.endTransaction();
                    }
                } catch (Throwable unused3) {
                }
                mo23907b();
                throw th;
            }
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.endTransaction();
        }
        mo23907b();
        return c6606d;
    }
}
