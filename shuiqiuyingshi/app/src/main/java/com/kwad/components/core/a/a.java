package com.kwad.components.core.a;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import com.kwad.sdk.KsAdSDKImpl;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes6.dex */
public class a {

    /* renamed from: b */
    private static volatile a f2492b;

    /* renamed from: a */
    private final SQLiteDatabase f2493a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.kwad.components.core.a.a$a */
    /* loaded from: classes6.dex */
    public static class C0270a extends SQLiteOpenHelper {

        /* renamed from: a */
        private static int f2494a = 1;

        /* renamed from: b */
        private String f2495b = "CREATE TABLE IF NOT EXISTS ksad_ad_cache (creativeId VARCHAR PRIMARY KEY NOT NULL, posId TEXT, adJson TEXT, ecpm INTEGER, playAgainJson TEXT, adSenseJson TEXT, createTime INTEGER, expireTime INTEGER)";
        private String c = "CREATE TABLE IF NOT EXISTS ksad_ad_cache_strategy(posId VARCHAR PRIMARY KEY NOT NULL, cacheSize INTEGER, cacheSecond INTEGER, strategyCode INTEGER, enable INTEGER)";

        public C0270a(Context context) {
            super(context, "ksadcache.db", (SQLiteDatabase.CursorFactory) null, f2494a);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(this.f2495b);
            sQLiteDatabase.execSQL(this.c);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        }
    }

    private a(Context context) {
        this.f2493a = new C0270a(context).getWritableDatabase();
    }

    public static a a() {
        KsAdSDKImpl ksAdSDKImpl;
        if (f2492b == null) {
            synchronized (a.class) {
                if (f2492b == null && (ksAdSDKImpl = KsAdSDKImpl.get()) != null) {
                    try {
                        f2492b = new a(ksAdSDKImpl.getContext());
                    } catch (SQLiteException e) {
                        com.kwad.sdk.core.d.b.b(e);
                        f2492b = null;
                    }
                }
            }
        }
        return f2492b;
    }

    private <T extends g> void a(List<T> list, String str) {
        try {
            this.f2493a.beginTransaction();
            for (T t : list) {
                try {
                    long insertWithOnConflict = this.f2493a.insertWithOnConflict(str, null, t.f(), 5);
                    com.kwad.sdk.core.d.b.a("AdCacheDBManager", "insertData: " + str + ", rowId: " + insertWithOnConflict);
                } catch (Exception e) {
                    com.kwad.sdk.core.d.b.a(e);
                }
            }
            this.f2493a.setTransactionSuccessful();
            this.f2493a.endTransaction();
        } catch (Exception e2) {
            com.kwad.sdk.core.d.b.a(e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.io.Closeable] */
    public final e a(String str) {
        Throwable th;
        Cursor cursor;
        try {
            try {
                cursor = this.f2493a.rawQuery("select  * from ksad_ad_cache_strategy where posId=?", new String[]{str});
                try {
                    List<e> a2 = e.a(cursor);
                    if (a2 != null && a2.size() > 0) {
                        e eVar = a2.get(0);
                        com.kwad.sdk.crash.utils.b.a(cursor);
                        return eVar;
                    }
                } catch (Exception e) {
                    e = e;
                    com.kwad.sdk.core.d.b.b(e);
                    com.kwad.sdk.crash.utils.b.a(cursor);
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                com.kwad.sdk.crash.utils.b.a((Closeable) str);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            str = 0;
            com.kwad.sdk.crash.utils.b.a((Closeable) str);
            throw th;
        }
        com.kwad.sdk.crash.utils.b.a(cursor);
        return null;
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0093: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:42:0x0093 */
    public final List<f> a(String str, long j, int i) {
        Cursor cursor;
        Closeable closeable;
        Closeable closeable2 = null;
        try {
            try {
                cursor = this.f2493a.rawQuery("select  * from ksad_ad_cache where posId=? order by createTime desc", new String[]{str});
                try {
                    List<f> a2 = f.a(cursor);
                    if (a2 == null) {
                        com.kwad.sdk.crash.utils.b.a(cursor);
                        return null;
                    }
                    StringBuilder sb = new StringBuilder("(posId = " + str + ") AND (");
                    ArrayList arrayList = new ArrayList();
                    int i2 = 0;
                    for (f fVar : a2) {
                        i2++;
                        if (i2 > i) {
                            sb.append(" creativeId = ");
                            sb.append(fVar.b());
                            sb.append(i2 == a2.size() ? ")" : " OR");
                        } else if (fVar.a() >= j) {
                            arrayList.add(fVar);
                        }
                    }
                    if (i2 > i) {
                        this.f2493a.delete("ksad_ad_cache", sb.toString(), new String[0]);
                    }
                    com.kwad.sdk.crash.utils.b.a(cursor);
                    return arrayList;
                } catch (Exception e) {
                    e = e;
                    com.kwad.sdk.core.d.b.b(e);
                    com.kwad.sdk.crash.utils.b.a(cursor);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                closeable2 = closeable;
                com.kwad.sdk.crash.utils.b.a(closeable2);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            com.kwad.sdk.crash.utils.b.a(closeable2);
            throw th;
        }
    }

    public final void a(long j) {
        try {
            int delete = this.f2493a.delete("ksad_ad_cache", "creativeId=?", new String[]{String.valueOf(j)});
            com.kwad.sdk.core.d.b.a("AdCacheDBManager", "deleteCachedAdByCreativeId result: " + delete);
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.a(e);
        }
    }

    public final void a(e eVar) {
        a(Collections.singletonList(eVar), "ksad_ad_cache_strategy");
    }

    public final void a(List<f> list) {
        a(list, "ksad_ad_cache");
    }

    public final void b() {
        try {
            this.f2493a.delete("ksad_ad_cache", "expireTime<?", new String[]{String.valueOf(System.currentTimeMillis() / 1000)});
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.a(e);
        }
    }
}
