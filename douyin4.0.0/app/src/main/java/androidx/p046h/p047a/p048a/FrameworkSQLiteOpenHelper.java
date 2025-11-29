package androidx.p046h.p047a.p048a;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.p046h.p047a.SupportSQLiteDatabase;
import androidx.p046h.p047a.SupportSQLiteOpenHelper;
import java.io.File;

/* renamed from: androidx.h.a.a.b */
/* loaded from: classes.dex */
class FrameworkSQLiteOpenHelper implements SupportSQLiteOpenHelper {

    /* renamed from: a */
    private final Context f6877a;

    /* renamed from: b */
    private final String f6878b;

    /* renamed from: c */
    private final SupportSQLiteOpenHelper.AbstractC0780a f6879c;

    /* renamed from: d */
    private final boolean f6880d;

    /* renamed from: e */
    private final Object f6881e;

    /* renamed from: f */
    private C0777a f6882f;

    /* renamed from: g */
    private boolean f6883g;

    FrameworkSQLiteOpenHelper(Context context, String str, SupportSQLiteOpenHelper.AbstractC0780a aVar) {
        this(context, str, aVar, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FrameworkSQLiteOpenHelper(Context context, String str, SupportSQLiteOpenHelper.AbstractC0780a aVar, boolean z) {
        this.f6877a = context;
        this.f6878b = str;
        this.f6879c = aVar;
        this.f6880d = z;
        this.f6881e = new Object();
    }

    /* renamed from: d */
    private C0777a m37293d() {
        C0777a aVar;
        synchronized (this.f6881e) {
            if (this.f6882f == null) {
                FrameworkSQLiteDatabase[] aVarArr = new FrameworkSQLiteDatabase[1];
                if (Build.VERSION.SDK_INT < 23 || this.f6878b == null || !this.f6880d) {
                    this.f6882f = new C0777a(this.f6877a, this.f6878b, aVarArr, this.f6879c);
                } else {
                    this.f6882f = new C0777a(this.f6877a, new File(this.f6877a.getNoBackupFilesDir(), this.f6878b).getAbsolutePath(), aVarArr, this.f6879c);
                }
                if (Build.VERSION.SDK_INT >= 16) {
                    this.f6882f.setWriteAheadLoggingEnabled(this.f6883g);
                }
            }
            aVar = this.f6882f;
        }
        return aVar;
    }

    @Override // androidx.p046h.p047a.SupportSQLiteOpenHelper
    /* renamed from: a */
    public String mo35864a() {
        return this.f6878b;
    }

    @Override // androidx.p046h.p047a.SupportSQLiteOpenHelper
    @RequiresApi(api = 16)
    /* renamed from: a */
    public void mo35861a(boolean z) {
        synchronized (this.f6881e) {
            if (this.f6882f != null) {
                this.f6882f.setWriteAheadLoggingEnabled(z);
            }
            this.f6883g = z;
        }
    }

    @Override // androidx.p046h.p047a.SupportSQLiteOpenHelper
    /* renamed from: b */
    public SupportSQLiteDatabase mo35860b() {
        return m37293d().m37292a();
    }

    @Override // androidx.p046h.p047a.SupportSQLiteOpenHelper
    /* renamed from: c */
    public SupportSQLiteDatabase mo35859c() {
        return m37293d().m37289b();
    }

    @Override // androidx.p046h.p047a.SupportSQLiteOpenHelper, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m37293d().close();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FrameworkSQLiteOpenHelper.java */
    /* renamed from: androidx.h.a.a.b$a */
    /* loaded from: classes.dex */
    public static class C0777a extends SQLiteOpenHelper {

        /* renamed from: a */
        final FrameworkSQLiteDatabase[] f6884a;

        /* renamed from: b */
        final SupportSQLiteOpenHelper.AbstractC0780a f6885b;

        /* renamed from: c */
        private boolean f6886c;

        C0777a(Context context, String str, final FrameworkSQLiteDatabase[] aVarArr, final SupportSQLiteOpenHelper.AbstractC0780a aVar) {
            super(context, str, null, aVar.f6894a, new DatabaseErrorHandler() { // from class: androidx.h.a.a.b.a.1
                @Override // android.database.DatabaseErrorHandler
                public void onCorruption(SQLiteDatabase sQLiteDatabase) {
                    SupportSQLiteOpenHelper.AbstractC0780a.this.m37247d(C0777a.m37290a(aVarArr, sQLiteDatabase));
                }
            });
            this.f6885b = aVar;
            this.f6884a = aVarArr;
        }

        /* renamed from: a */
        synchronized SupportSQLiteDatabase m37292a() {
            this.f6886c = false;
            SQLiteDatabase writableDatabase = super.getWritableDatabase();
            if (this.f6886c) {
                close();
                return m37292a();
            }
            return m37291a(writableDatabase);
        }

        /* renamed from: b */
        synchronized SupportSQLiteDatabase m37289b() {
            this.f6886c = false;
            SQLiteDatabase readableDatabase = super.getReadableDatabase();
            if (this.f6886c) {
                close();
                return m37289b();
            }
            return m37291a(readableDatabase);
        }

        /* renamed from: a */
        FrameworkSQLiteDatabase m37291a(SQLiteDatabase sQLiteDatabase) {
            return m37290a(this.f6884a, sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            this.f6885b.mo35891b(m37291a(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            this.f6886c = true;
            this.f6885b.mo35892a(m37291a(sQLiteDatabase), i, i2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase sQLiteDatabase) {
            this.f6885b.mo35893a(m37291a(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            this.f6886c = true;
            this.f6885b.mo35890b(m37291a(sQLiteDatabase), i, i2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            if (!this.f6886c) {
                this.f6885b.mo35889c(m37291a(sQLiteDatabase));
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public synchronized void close() {
            super.close();
            this.f6884a[0] = null;
        }

        /* renamed from: a */
        static FrameworkSQLiteDatabase m37290a(FrameworkSQLiteDatabase[] aVarArr, SQLiteDatabase sQLiteDatabase) {
            FrameworkSQLiteDatabase aVar = aVarArr[0];
            if (aVar == null || !aVar.m37294a(sQLiteDatabase)) {
                aVarArr[0] = new FrameworkSQLiteDatabase(sQLiteDatabase);
            }
            return aVarArr[0];
        }
    }
}
