package com.umeng.cconfig.p387a;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6890e;
import com.umeng.cconfig.p388b.C6975d;
import com.umeng.commonsdk.statistics.common.ULog;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.umeng.cconfig.a.b */
/* loaded from: classes2.dex */
public final class C6969b {

    /* renamed from: c */
    private static SQLiteOpenHelper f28337c;

    /* renamed from: d */
    private static Context f28338d;

    /* renamed from: a */
    public SQLiteDatabase f28339a;

    /* renamed from: b */
    private AtomicInteger f28340b;

    /* renamed from: com.umeng.cconfig.a.b$a */
    /* loaded from: classes2.dex */
    public static class C6970a {

        /* renamed from: a */
        private static final C6969b f28341a = new C6969b((byte) 0);
    }

    private C6969b() {
        this.f28340b = new AtomicInteger();
    }

    /* synthetic */ C6969b(byte b) {
        this();
    }

    /* renamed from: a */
    public static C6969b m3562a(Context context) {
        if (f28338d == null && context != null) {
            Context applicationContext = context.getApplicationContext();
            f28338d = applicationContext;
            f28337c = C6967a.m3565a(applicationContext);
        }
        return C6970a.f28341a;
    }

    /* renamed from: a */
    public final synchronized SQLiteDatabase m3563a() {
        if (this.f28340b.incrementAndGet() == 1) {
            this.f28339a = f28337c.getWritableDatabase();
        }
        return this.f28339a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0041, code lost:
        if (r7 == null) goto L9;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m3561a(String str) {
        SQLiteDatabase sQLiteDatabase;
        try {
            try {
                m3563a();
                this.f28339a.beginTransaction();
                String str2 = "update  __cc set __a=\"1\" where __ts=\"" + str + "\"";
                ULog.m3254i("jessie", "[DbManager] updateCloudConfigByTimestamp：".concat(String.valueOf(str2)));
                this.f28339a.execSQL(str2);
                this.f28339a.setTransactionSuccessful();
                sQLiteDatabase = this.f28339a;
            } catch (Throwable unused) {
            }
        } catch (SQLiteDatabaseCorruptException e) {
            try {
                e.printStackTrace();
                try {
                    SQLiteDatabase sQLiteDatabase2 = this.f28339a;
                    if (sQLiteDatabase2 != null) {
                        sQLiteDatabase2.endTransaction();
                    }
                } catch (Throwable unused2) {
                }
                m3560b();
                return false;
            } catch (Throwable th) {
                try {
                    if (this.f28339a != null) {
                        this.f28339a.endTransaction();
                    }
                } catch (Throwable unused3) {
                }
                m3560b();
                throw th;
            }
        } catch (Throwable unused4) {
            sQLiteDatabase = this.f28339a;
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.endTransaction();
        }
        m3560b();
        return true;
    }

    /* renamed from: b */
    public final synchronized void m3560b() {
        try {
            if (this.f28340b.decrementAndGet() == 0) {
                this.f28339a.close();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public final boolean m3559b(String str) {
        StringBuilder sb;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                m3563a();
                this.f28339a.beginTransaction();
                Cursor rawQuery = this.f28339a.rawQuery("select *  from __cc where __a=\"1\" group by __ts", null);
                if (rawQuery != null) {
                    while (rawQuery.moveToNext()) {
                        String string = rawQuery.getString(rawQuery.getColumnIndex("__ts"));
                        String string2 = rawQuery.getString(rawQuery.getColumnIndex(C6890e.C6900d.C6901a.f27334d));
                        String string3 = rawQuery.getString(rawQuery.getColumnIndex("__a"));
                        String string4 = rawQuery.getString(rawQuery.getColumnIndex("id"));
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(String.format("timeStamp = %s, content = %s, active = %s, id = %s", string, string2, string3, string4));
                        sb2.append("\n");
                        C6975d c6975d = new C6975d();
                        c6975d.f28386a = string;
                        c6975d.f28387b = string2;
                        c6975d.f28388c = string3;
                        if (!TextUtils.isEmpty(string) && !str.equals(string)) {
                            arrayList.add(c6975d);
                        }
                    }
                }
                int size = arrayList.size();
                String str2 = "";
                for (int i = 0; i < size; i++) {
                    C6975d c6975d2 = (C6975d) arrayList.get(i);
                    if (i != size - 1) {
                        sb = new StringBuilder();
                        sb.append(str2);
                        sb.append("__ts=\"");
                        sb.append(c6975d2.f28386a);
                        sb.append("\" or ");
                    } else {
                        sb = new StringBuilder();
                        sb.append(str2);
                        sb.append("__ts=\"");
                        sb.append(c6975d2.f28386a);
                        sb.append("\"");
                    }
                    str2 = sb.toString();
                    String str3 = "update  __cc set __a=\"0\" where " + str2;
                    ULog.m3254i("jessie", "[DbManager] updateOtherCloudConfigInfo : ".concat(String.valueOf(str3)));
                    this.f28339a.execSQL(str3);
                    this.f28339a.setTransactionSuccessful();
                }
                SQLiteDatabase sQLiteDatabase = this.f28339a;
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.endTransaction();
                }
            } catch (Throwable unused) {
            }
            m3560b();
            return true;
        } catch (SQLiteDatabaseCorruptException e) {
            try {
                e.printStackTrace();
                try {
                    SQLiteDatabase sQLiteDatabase2 = this.f28339a;
                    if (sQLiteDatabase2 != null) {
                        sQLiteDatabase2.endTransaction();
                    }
                } catch (Throwable unused2) {
                }
                m3560b();
                return false;
            } catch (Throwable th) {
                try {
                    if (this.f28339a != null) {
                        this.f28339a.endTransaction();
                    }
                } catch (Throwable unused3) {
                }
                m3560b();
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
    public final C6975d m3558c() {
        SQLiteDatabase sQLiteDatabase;
        Cursor rawQuery;
        C6975d c6975d = new C6975d();
        try {
            try {
                m3563a();
                this.f28339a.beginTransaction();
                rawQuery = this.f28339a.rawQuery("select *  from __cc where __a=\"1\" group by __ts", null);
            } catch (SQLiteDatabaseCorruptException e) {
                try {
                    e.printStackTrace();
                    sQLiteDatabase = this.f28339a;
                } catch (Throwable th) {
                    try {
                        if (this.f28339a != null) {
                            this.f28339a.endTransaction();
                        }
                    } catch (Throwable unused) {
                    }
                    m3560b();
                    throw th;
                }
            } catch (Throwable unused2) {
                sQLiteDatabase = this.f28339a;
            }
        } catch (Throwable unused3) {
        }
        if (rawQuery == null || !rawQuery.moveToNext()) {
            this.f28339a.setTransactionSuccessful();
            sQLiteDatabase = this.f28339a;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.endTransaction();
            }
            m3560b();
            return c6975d;
        }
        String string = rawQuery.getString(rawQuery.getColumnIndex("__ts"));
        String string2 = rawQuery.getString(rawQuery.getColumnIndex(C6890e.C6900d.C6901a.f27334d));
        String string3 = rawQuery.getString(rawQuery.getColumnIndex("__a"));
        String string4 = rawQuery.getString(rawQuery.getColumnIndex("id"));
        ULog.m3254i("jessie", "[DbManager] selectRecentActiveOne".concat(String.valueOf(String.format("timeStamp = %s, content = %s, active = %s, id = %s", string, string2, string3, string4) + "\n")));
        C6975d c6975d2 = new C6975d();
        c6975d2.f28386a = string;
        c6975d2.f28387b = string2;
        c6975d2.f28388c = string3;
        try {
            SQLiteDatabase sQLiteDatabase2 = this.f28339a;
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.endTransaction();
            }
        } catch (Throwable unused4) {
        }
        m3560b();
        return c6975d2;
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
    public final boolean m3557d() {
        SQLiteDatabase sQLiteDatabase;
        StringBuilder sb;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                m3563a();
                this.f28339a.beginTransaction();
                Cursor rawQuery = this.f28339a.rawQuery("select *  from __cc where __a=\"0\" order by __ts asc", null);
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
                    ULog.m3254i("jessie", "[DbManager] deleteExtraCloudConfigInfo: ".concat(String.valueOf(str2)));
                    this.f28339a.execSQL(str2);
                    this.f28339a.setTransactionSuccessful();
                }
                sQLiteDatabase = this.f28339a;
            } catch (SQLiteDatabaseCorruptException e) {
                try {
                    e.printStackTrace();
                    sQLiteDatabase = this.f28339a;
                } catch (Throwable th) {
                    try {
                        if (this.f28339a != null) {
                            this.f28339a.endTransaction();
                        }
                    } catch (Throwable unused) {
                    }
                    m3560b();
                    throw th;
                }
            } catch (Throwable unused2) {
                sQLiteDatabase = this.f28339a;
            }
            if (sQLiteDatabase != null) {
                sQLiteDatabase.endTransaction();
            }
        } catch (Throwable unused3) {
        }
        m3560b();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
        if (r1 == null) goto L25;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C6975d m3556e() {
        SQLiteDatabase sQLiteDatabase;
        C6975d c6975d = new C6975d();
        try {
            try {
                m3563a();
                this.f28339a.beginTransaction();
                Cursor rawQuery = this.f28339a.rawQuery("select *  from __cc order by __ts desc", null);
                if (rawQuery != null) {
                    while (rawQuery.moveToNext()) {
                        String string = rawQuery.getString(rawQuery.getColumnIndex("__ts"));
                        String string2 = rawQuery.getString(rawQuery.getColumnIndex(C6890e.C6900d.C6901a.f27334d));
                        String string3 = rawQuery.getString(rawQuery.getColumnIndex("__a"));
                        String string4 = rawQuery.getString(rawQuery.getColumnIndex("id"));
                        ULog.m3254i("jessie", "[DbManager] getLastestConfigInfo".concat(String.valueOf(String.format("timeStamp = %s, content = %s, active = %s, id = %s", string, string2, string3, string4) + "\n")));
                        c6975d.f28386a = string;
                        c6975d.f28387b = string2;
                        c6975d.f28388c = string3;
                        if (string != null) {
                            try {
                                SQLiteDatabase sQLiteDatabase2 = this.f28339a;
                                if (sQLiteDatabase2 != null) {
                                    sQLiteDatabase2.endTransaction();
                                }
                            } catch (Throwable unused) {
                            }
                            m3560b();
                            return c6975d;
                        }
                    }
                }
                this.f28339a.setTransactionSuccessful();
                sQLiteDatabase = this.f28339a;
            } catch (Throwable unused2) {
            }
        } catch (SQLiteDatabaseCorruptException e) {
            try {
                e.printStackTrace();
                sQLiteDatabase = this.f28339a;
            } catch (Throwable th) {
                try {
                    if (this.f28339a != null) {
                        this.f28339a.endTransaction();
                    }
                } catch (Throwable unused3) {
                }
                m3560b();
                throw th;
            }
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.endTransaction();
        }
        m3560b();
        return c6975d;
    }
}
