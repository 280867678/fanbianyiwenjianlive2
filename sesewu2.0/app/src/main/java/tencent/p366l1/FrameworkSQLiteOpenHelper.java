package tencent.p366l1;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import tencent.p335k1.SupportSQLiteDatabase;
import tencent.p335k1.SupportSQLiteOpenHelper;

/* renamed from: tencent.l1.b */
/* loaded from: classes.dex */
public class FrameworkSQLiteOpenHelper implements SupportSQLiteOpenHelper {

    /* renamed from: a */
    public final Context f13034a;

    /* renamed from: b */
    public final String f13035b;

    /* renamed from: c */
    public final SupportSQLiteOpenHelper.AbstractC2812a f13036c;

    /* renamed from: d */
    public final boolean f13037d;

    /* renamed from: e */
    public final Object f13038e = new Object();

    /* renamed from: f */
    public C3018a f13039f;

    /* renamed from: g */
    public boolean f13040g;

    /* compiled from: FrameworkSQLiteOpenHelper.java */
    /* renamed from: tencent.l1.b$a */
    /* loaded from: classes.dex */
    public static class C3018a extends SQLiteOpenHelper {

        /* renamed from: a */
        public final FrameworkSQLiteDatabase[] f13041a;

        /* renamed from: b */
        public final SupportSQLiteOpenHelper.AbstractC2812a f13042b;

        /* renamed from: c */
        public boolean f13043c;

        /* compiled from: FrameworkSQLiteOpenHelper.java */
        /* renamed from: tencent.l1.b$a$a */
        /* loaded from: classes.dex */
        public class C3019a implements DatabaseErrorHandler {

            /* renamed from: a */
            public final /* synthetic */ SupportSQLiteOpenHelper.AbstractC2812a f13044a;

            /* renamed from: b */
            public final /* synthetic */ FrameworkSQLiteDatabase[] f13045b;

            public C3019a(SupportSQLiteOpenHelper.AbstractC2812a aVar, FrameworkSQLiteDatabase[] aVarArr) {
                this.f13044a = aVar;
                this.f13045b = aVarArr;
            }

            @Override // android.database.DatabaseErrorHandler
            public void onCorruption(SQLiteDatabase sQLiteDatabase) {
                SupportSQLiteOpenHelper.AbstractC2812a aVar = this.f13044a;
                FrameworkSQLiteDatabase q = C3018a.m7264q(this.f13045b, sQLiteDatabase);
                Objects.requireNonNull(aVar);
                Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + q.m7268q());
                if (!q.isOpen()) {
                    aVar.m7558a(q.m7268q());
                    return;
                }
                List<Pair<String, String>> list = null;
                try {
                    try {
                        list = q.m7273b();
                    } finally {
                        if (list != null) {
                            for (Pair<String, String> next : list) {
                                aVar.m7558a((String) next.second);
                            }
                        } else {
                            aVar.m7558a(q.m7268q());
                        }
                    }
                } catch (SQLiteException unused) {
                }
                try {
                    q.close();
                } catch (IOException unused2) {
                }
            }
        }

        public C3018a(Context context, String str, FrameworkSQLiteDatabase[] aVarArr, SupportSQLiteOpenHelper.AbstractC2812a aVar) {
            super(context, str, null, aVar.f12334a, new C3019a(aVar, aVarArr));
            this.f13042b = aVar;
            this.f13041a = aVarArr;
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x000c, code lost:
            if ((r1.f13031a == r3) == false) goto L9;
         */
        /* renamed from: q */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static tencent.p366l1.FrameworkSQLiteDatabase m7264q(tencent.p366l1.FrameworkSQLiteDatabase[] r2, android.database.sqlite.SQLiteDatabase r3) {
            /*
                r0 = 0
                r1 = r2[r0]
                if (r1 == 0) goto Le
                android.database.sqlite.SQLiteDatabase r1 = r1.f13031a
                if (r1 != r3) goto Lb
                r1 = 1
                goto Lc
            Lb:
                r1 = r0
            Lc:
                if (r1 != 0) goto L15
            Le:
                tencent.l1.a r1 = new tencent.l1.a
                r1.<init>(r3)
                r2[r0] = r1
            L15:
                r2 = r2[r0]
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p366l1.FrameworkSQLiteOpenHelper.C3018a.m7264q(tencent.l1.a[], android.database.sqlite.SQLiteDatabase):tencent.l1.a");
        }

        /* renamed from: b */
        public FrameworkSQLiteDatabase m7265b(SQLiteDatabase sQLiteDatabase) {
            return m7264q(this.f13041a, sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public synchronized void close() {
            super.close();
            this.f13041a[0] = null;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase sQLiteDatabase) {
            this.f13042b.mo7557b(m7264q(this.f13041a, sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            this.f13042b.mo7556c(m7264q(this.f13041a, sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            this.f13043c = true;
            this.f13042b.mo7555d(m7264q(this.f13041a, sQLiteDatabase), i, i2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            if (!this.f13043c) {
                this.f13042b.mo7554e(m7264q(this.f13041a, sQLiteDatabase));
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            this.f13043c = true;
            this.f13042b.mo7553f(m7264q(this.f13041a, sQLiteDatabase), i, i2);
        }

        /* renamed from: s */
        public synchronized SupportSQLiteDatabase m7263s() {
            this.f13043c = false;
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (this.f13043c) {
                close();
                return m7263s();
            }
            return m7265b(writableDatabase);
        }
    }

    public FrameworkSQLiteOpenHelper(Context context, String str, SupportSQLiteOpenHelper.AbstractC2812a aVar, boolean z) {
        this.f13034a = context;
        this.f13035b = str;
        this.f13036c = aVar;
        this.f13037d = z;
    }

    /* renamed from: b */
    public final C3018a m7266b() {
        C3018a aVar;
        synchronized (this.f13038e) {
            if (this.f13039f == null) {
                FrameworkSQLiteDatabase[] aVarArr = new FrameworkSQLiteDatabase[1];
                if (this.f13035b == null || !this.f13037d) {
                    this.f13039f = new C3018a(this.f13034a, this.f13035b, aVarArr, this.f13036c);
                } else {
                    this.f13039f = new C3018a(this.f13034a, new File(this.f13034a.getNoBackupFilesDir(), this.f13035b).getAbsolutePath(), aVarArr, this.f13036c);
                }
                this.f13039f.setWriteAheadLoggingEnabled(this.f13040g);
            }
            aVar = this.f13039f;
        }
        return aVar;
    }

    @Override // tencent.p335k1.SupportSQLiteOpenHelper, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m7266b().close();
    }

    @Override // tencent.p335k1.SupportSQLiteOpenHelper
    public String getDatabaseName() {
        return this.f13035b;
    }

    @Override // tencent.p335k1.SupportSQLiteOpenHelper
    public SupportSQLiteDatabase getWritableDatabase() {
        return m7266b().m7263s();
    }

    @Override // tencent.p335k1.SupportSQLiteOpenHelper
    public void setWriteAheadLoggingEnabled(boolean z) {
        synchronized (this.f13038e) {
            C3018a aVar = this.f13039f;
            if (aVar != null) {
                aVar.setWriteAheadLoggingEnabled(z);
            }
            this.f13040g = z;
        }
    }
}
