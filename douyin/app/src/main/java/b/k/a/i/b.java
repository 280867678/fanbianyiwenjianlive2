package b.k.a.i;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import androidx.annotation.RequiresApi;
import b.k.a.c;
import b.k.a.d;
import java.io.File;

/* compiled from: FrameworkSQLiteOpenHelper.java */
/* loaded from: classes.dex */
class b implements d {
    private final Context o0;
    private final String p0;
    private final d.a q0;
    private final boolean r0;
    private final Object s0;
    private a t0;
    private boolean u0;

    b(Context context, String str, d.a aVar) {
        this(context, str, aVar, false);
    }

    private a a() {
        a aVar;
        synchronized (this.s0) {
            if (this.t0 == null) {
                b.k.a.i.a[] aVarArr = new b.k.a.i.a[1];
                if (Build.VERSION.SDK_INT < 23 || this.p0 == null || !this.r0) {
                    this.t0 = new a(this.o0, this.p0, aVarArr, this.q0);
                } else {
                    this.t0 = new a(this.o0, new File(this.o0.getNoBackupFilesDir(), this.p0).getAbsolutePath(), aVarArr, this.q0);
                }
                if (Build.VERSION.SDK_INT >= 16) {
                    this.t0.setWriteAheadLoggingEnabled(this.u0);
                }
            }
            aVar = this.t0;
        }
        return aVar;
    }

    @Override // b.k.a.d
    public c A() {
        return a().b();
    }

    @Override // b.k.a.d
    public String B() {
        return this.p0;
    }

    @Override // b.k.a.d, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a().close();
    }

    @Override // b.k.a.d
    public c z() {
        return a().a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Context context, String str, d.a aVar, boolean z) {
        this.o0 = context;
        this.p0 = str;
        this.q0 = aVar;
        this.r0 = z;
        this.s0 = new Object();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FrameworkSQLiteOpenHelper.java */
    /* loaded from: classes.dex */
    public static class a extends SQLiteOpenHelper {

        /* renamed from: a  reason: collision with root package name */
        final b.k.a.i.a[] f2560a;

        /* renamed from: b  reason: collision with root package name */
        final d.a f2561b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f2562c;

        /* compiled from: FrameworkSQLiteOpenHelper.java */
        /* renamed from: b.k.a.i.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0087a implements DatabaseErrorHandler {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ d.a f2563a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ b.k.a.i.a[] f2564b;

            C0087a(d.a aVar, b.k.a.i.a[] aVarArr) {
                this.f2563a = aVar;
                this.f2564b = aVarArr;
            }

            @Override // android.database.DatabaseErrorHandler
            public void onCorruption(SQLiteDatabase sQLiteDatabase) {
                this.f2563a.b(a.a(this.f2564b, sQLiteDatabase));
            }
        }

        a(Context context, String str, b.k.a.i.a[] aVarArr, d.a aVar) {
            super(context, str, null, aVar.f2543a, new C0087a(aVar, aVarArr));
            this.f2561b = aVar;
            this.f2560a = aVarArr;
        }

        synchronized c a() {
            this.f2562c = false;
            SQLiteDatabase readableDatabase = super.getReadableDatabase();
            if (this.f2562c) {
                close();
                return a();
            }
            return a(readableDatabase);
        }

        synchronized c b() {
            this.f2562c = false;
            SQLiteDatabase writableDatabase = super.getWritableDatabase();
            if (this.f2562c) {
                close();
                return b();
            }
            return a(writableDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public synchronized void close() {
            super.close();
            this.f2560a[0] = null;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase sQLiteDatabase) {
            this.f2561b.a(a(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            this.f2561b.c(a(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            this.f2562c = true;
            this.f2561b.a(a(sQLiteDatabase), i, i2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            if (!this.f2562c) {
                this.f2561b.d(a(sQLiteDatabase));
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            this.f2562c = true;
            this.f2561b.b(a(sQLiteDatabase), i, i2);
        }

        b.k.a.i.a a(SQLiteDatabase sQLiteDatabase) {
            return a(this.f2560a, sQLiteDatabase);
        }

        static b.k.a.i.a a(b.k.a.i.a[] aVarArr, SQLiteDatabase sQLiteDatabase) {
            b.k.a.i.a aVar = aVarArr[0];
            if (aVar == null || !aVar.a(sQLiteDatabase)) {
                aVarArr[0] = new b.k.a.i.a(sQLiteDatabase);
            }
            return aVarArr[0];
        }
    }

    @Override // b.k.a.d
    @RequiresApi(api = 16)
    public void a(boolean z) {
        synchronized (this.s0) {
            if (this.t0 != null) {
                this.t0.setWriteAheadLoggingEnabled(z);
            }
            this.u0 = z;
        }
    }
}
