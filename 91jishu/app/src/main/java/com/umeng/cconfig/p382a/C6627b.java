package com.umeng.cconfig.p382a;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6548e;
import com.umeng.cconfig.p383b.C6633d;
import com.umeng.commonsdk.statistics.common.ULog;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.umeng.cconfig.a.b */
/* loaded from: classes.dex */
public final class C6627b {

    /* renamed from: c */
    private static SQLiteOpenHelper f27579c;

    /* renamed from: d */
    private static Context f27580d;

    /* renamed from: a */
    public SQLiteDatabase f27581a;

    /* renamed from: b */
    private AtomicInteger f27582b;

    /* renamed from: com.umeng.cconfig.a.b$a */
    /* loaded from: classes.dex */
    public static class C6628a {

        /* renamed from: a */
        private static final C6627b f27583a = new C6627b((byte) 0);
    }

    private C6627b() {
        this.f27582b = new AtomicInteger();
    }

    /* synthetic */ C6627b(byte b) {
        this();
    }

    /* renamed from: a */
    public static C6627b m3433a(Context context) {
        if (f27580d == null && context != null) {
            Context applicationContext = context.getApplicationContext();
            f27580d = applicationContext;
            f27579c = C6625a.m3436a(applicationContext);
        }
        return C6628a.f27583a;
    }

    /* renamed from: a */
    public final synchronized SQLiteDatabase m3434a() {
        if (this.f27582b.incrementAndGet() == 1) {
            this.f27581a = f27579c.getWritableDatabase();
        }
        return this.f27581a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0041, code lost:
        if (r7 == null) goto L9;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m3432a(String str) {
        SQLiteDatabase sQLiteDatabase;
        try {
            try {
                m3434a();
                this.f27581a.beginTransaction();
                String str2 = "update  __cc set __a=\"1\" where __ts=\"" + str + "\"";
                ULog.m3125i("jessie", "[DbManager] updateCloudConfigByTimestamp：".concat(String.valueOf(str2)));
                this.f27581a.execSQL(str2);
                this.f27581a.setTransactionSuccessful();
                sQLiteDatabase = this.f27581a;
            } catch (Throwable unused) {
            }
        } catch (SQLiteDatabaseCorruptException e) {
            try {
                e.printStackTrace();
                try {
                    SQLiteDatabase sQLiteDatabase2 = this.f27581a;
                    if (sQLiteDatabase2 != null) {
                        sQLiteDatabase2.endTransaction();
                    }
                } catch (Throwable unused2) {
                }
                m3431b();
                return false;
            } catch (Throwable th) {
                try {
                    if (this.f27581a != null) {
                        this.f27581a.endTransaction();
                    }
                } catch (Throwable unused3) {
                }
                m3431b();
                throw th;
            }
        } catch (Throwable unused4) {
            sQLiteDatabase = this.f27581a;
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.endTransaction();
        }
        m3431b();
        return true;
    }

    /* renamed from: b */
    public final synchronized void m3431b() {
        try {
            if (this.f27582b.decrementAndGet() == 0) {
                this.f27581a.close();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public final boolean m3430b(String str) {
        StringBuilder sb;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                m3434a();
                this.f27581a.beginTransaction();
                Cursor rawQuery = this.f27581a.rawQuery("select *  from __cc where __a=\"1\" group by __ts", null);
                if (rawQuery != null) {
                    while (rawQuery.moveToNext()) {
                        String string = rawQuery.getString(rawQuery.getColumnIndex("__ts"));
                        String string2 = rawQuery.getString(rawQuery.getColumnIndex(C6548e.C6558d.C6559a.f26576d));
                        String string3 = rawQuery.getString(rawQuery.getColumnIndex("__a"));
                        String string4 = rawQuery.getString(rawQuery.getColumnIndex("id"));
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(String.format("timeStamp = %s, content = %s, active = %s, id = %s", string, string2, string3, string4));
                        sb2.append("\n");
                        C6633d c6633d = new C6633d();
                        c6633d.f27628a = string;
                        c6633d.f27629b = string2;
                        c6633d.f27630c = string3;
                        if (!TextUtils.isEmpty(string) && !str.equals(string)) {
                            arrayList.add(c6633d);
                        }
                    }
                }
                int size = arrayList.size();
                String str2 = "";
                for (int i = 0; i < size; i++) {
                    C6633d c6633d2 = (C6633d) arrayList.get(i);
                    if (i != size - 1) {
                        sb = new StringBuilder();
                        sb.append(str2);
                        sb.append("__ts=\"");
                        sb.append(c6633d2.f27628a);
                        sb.append("\" or ");
                    } else {
                        sb = new StringBuilder();
                        sb.append(str2);
                        sb.append("__ts=\"");
                        sb.append(c6633d2.f27628a);
                        sb.append("\"");
                    }
                    str2 = sb.toString();
                    String str3 = "update  __cc set __a=\"0\" where " + str2;
                    ULog.m3125i("jessie", "[DbManager] updateOtherCloudConfigInfo : ".concat(String.valueOf(str3)));
                    this.f27581a.execSQL(str3);
                    this.f27581a.setTransactionSuccessful();
                }
                SQLiteDatabase sQLiteDatabase = this.f27581a;
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.endTransaction();
                }
            } catch (Throwable unused) {
            }
            m3431b();
            return true;
        } catch (SQLiteDatabaseCorruptException e) {
            try {
                e.printStackTrace();
                try {
                    SQLiteDatabase sQLiteDatabase2 = this.f27581a;
                    if (sQLiteDatabase2 != null) {
                        sQLiteDatabase2.endTransaction();
                    }
                } catch (Throwable unused2) {
                }
                m3431b();
                return false;
            } catch (Throwable th) {
                try {
                    if (this.f27581a != null) {
                        this.f27581a.endTransaction();
                    }
                } catch (Throwable unused3) {
                }
                m3431b();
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
    public final C6633d m3429c() {
        SQLiteDatabase sQLiteDatabase;
        Cursor rawQuery;
        C6633d c6633d = new C6633d();
        try {
            try {
                m3434a();
                this.f27581a.beginTransaction();
                rawQuery = this.f27581a.rawQuery("select *  from __cc where __a=\"1\" group by __ts", null);
            } catch (SQLiteDatabaseCorruptException e) {
                try {
                    e.printStackTrace();
                    sQLiteDatabase = this.f27581a;
                } catch (Throwable th) {
                    try {
                        if (this.f27581a != null) {
                            this.f27581a.endTransaction();
                        }
                    } catch (Throwable unused) {
                    }
                    m3431b();
                    throw th;
                }
            } catch (Throwable unused2) {
                sQLiteDatabase = this.f27581a;
            }
        } catch (Throwable unused3) {
        }
        if (rawQuery == null || !rawQuery.moveToNext()) {
            this.f27581a.setTransactionSuccessful();
            sQLiteDatabase = this.f27581a;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.endTransaction();
            }
            m3431b();
            return c6633d;
        }
        String string = rawQuery.getString(rawQuery.getColumnIndex("__ts"));
        String string2 = rawQuery.getString(rawQuery.getColumnIndex(C6548e.C6558d.C6559a.f26576d));
        String string3 = rawQuery.getString(rawQuery.getColumnIndex("__a"));
        String string4 = rawQuery.getString(rawQuery.getColumnIndex("id"));
        ULog.m3125i("jessie", "[DbManager] selectRecentActiveOne".concat(String.valueOf(String.format("timeStamp = %s, content = %s, active = %s, id = %s", string, string2, string3, string4) + "\n")));
        C6633d c6633d2 = new C6633d();
        c6633d2.f27628a = string;
        c6633d2.f27629b = string2;
        c6633d2.f27630c = string3;
        try {
            SQLiteDatabase sQLiteDatabase2 = this.f27581a;
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.endTransaction();
            }
        } catch (Throwable unused4) {
        }
        m3431b();
        return c6633d2;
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
    public final boolean m3428d() {
        SQLiteDatabase sQLiteDatabase;
        StringBuilder sb;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                m3434a();
                this.f27581a.beginTransaction();
                Cursor rawQuery = this.f27581a.rawQuery("select *  from __cc where __a=\"0\" order by __ts asc", null);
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
                    ULog.m3125i("jessie", "[DbManager] deleteExtraCloudConfigInfo: ".concat(String.valueOf(str2)));
                    this.f27581a.execSQL(str2);
                    this.f27581a.setTransactionSuccessful();
                }
                sQLiteDatabase = this.f27581a;
            } catch (SQLiteDatabaseCorruptException e) {
                try {
                    e.printStackTrace();
                    sQLiteDatabase = this.f27581a;
                } catch (Throwable th) {
                    try {
                        if (this.f27581a != null) {
                            this.f27581a.endTransaction();
                        }
                    } catch (Throwable unused) {
                    }
                    m3431b();
                    throw th;
                }
            } catch (Throwable unused2) {
                sQLiteDatabase = this.f27581a;
            }
            if (sQLiteDatabase != null) {
                sQLiteDatabase.endTransaction();
            }
        } catch (Throwable unused3) {
        }
        m3431b();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
        if (r1 == null) goto L25;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C6633d m3427e() {
        SQLiteDatabase sQLiteDatabase;
        C6633d c6633d = new C6633d();
        try {
            try {
                m3434a();
                this.f27581a.beginTransaction();
                Cursor rawQuery = this.f27581a.rawQuery("select *  from __cc order by __ts desc", null);
                if (rawQuery != null) {
                    while (rawQuery.moveToNext()) {
                        String string = rawQuery.getString(rawQuery.getColumnIndex("__ts"));
                        String string2 = rawQuery.getString(rawQuery.getColumnIndex(C6548e.C6558d.C6559a.f26576d));
                        String string3 = rawQuery.getString(rawQuery.getColumnIndex("__a"));
                        String string4 = rawQuery.getString(rawQuery.getColumnIndex("id"));
                        ULog.m3125i("jessie", "[DbManager] getLastestConfigInfo".concat(String.valueOf(String.format("timeStamp = %s, content = %s, active = %s, id = %s", string, string2, string3, string4) + "\n")));
                        c6633d.f27628a = string;
                        c6633d.f27629b = string2;
                        c6633d.f27630c = string3;
                        if (string != null) {
                            try {
                                SQLiteDatabase sQLiteDatabase2 = this.f27581a;
                                if (sQLiteDatabase2 != null) {
                                    sQLiteDatabase2.endTransaction();
                                }
                            } catch (Throwable unused) {
                            }
                            m3431b();
                            return c6633d;
                        }
                    }
                }
                this.f27581a.setTransactionSuccessful();
                sQLiteDatabase = this.f27581a;
            } catch (Throwable unused2) {
            }
        } catch (SQLiteDatabaseCorruptException e) {
            try {
                e.printStackTrace();
                sQLiteDatabase = this.f27581a;
            } catch (Throwable th) {
                try {
                    if (this.f27581a != null) {
                        this.f27581a.endTransaction();
                    }
                } catch (Throwable unused3) {
                }
                m3431b();
                throw th;
            }
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.endTransaction();
        }
        m3431b();
        return c6633d;
    }
}
