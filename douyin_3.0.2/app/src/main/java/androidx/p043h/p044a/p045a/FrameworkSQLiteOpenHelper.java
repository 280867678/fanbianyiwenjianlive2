package androidx.p043h.p044a.p045a;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.RequiresApi;
import androidx.p043h.p044a.SupportSQLiteDatabase;
import androidx.p043h.p044a.SupportSQLiteOpenHelper;

/* renamed from: androidx.h.a.a.b */
/* loaded from: classes.dex */
class FrameworkSQLiteOpenHelper implements SupportSQLiteOpenHelper {

    /* renamed from: a */
    private final C0642a f5430a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FrameworkSQLiteOpenHelper(Context context, String str, SupportSQLiteOpenHelper.AbstractC0645a aVar) {
        this.f5430a = m33616a(context, str, aVar);
    }

    /* renamed from: a */
    private C0642a m33616a(Context context, String str, SupportSQLiteOpenHelper.AbstractC0645a aVar) {
        return new C0642a(context, str, new FrameworkSQLiteDatabase[1], aVar);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteOpenHelper
    /* renamed from: a */
    public String mo33572a() {
        return this.f5430a.getDatabaseName();
    }

    @Override // androidx.p043h.p044a.SupportSQLiteOpenHelper
    @RequiresApi(api = 16)
    /* renamed from: a */
    public void mo33571a(boolean z) {
        this.f5430a.setWriteAheadLoggingEnabled(z);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteOpenHelper
    /* renamed from: b */
    public SupportSQLiteDatabase mo33570b() {
        return this.f5430a.m33615a();
    }

    @Override // androidx.p043h.p044a.SupportSQLiteOpenHelper
    /* renamed from: c */
    public SupportSQLiteDatabase mo33569c() {
        return this.f5430a.m33613b();
    }

    @Override // androidx.p043h.p044a.SupportSQLiteOpenHelper
    /* renamed from: d */
    public void mo33568d() {
        this.f5430a.close();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FrameworkSQLiteOpenHelper.java */
    /* renamed from: androidx.h.a.a.b$a */
    /* loaded from: classes.dex */
    public static class C0642a extends SQLiteOpenHelper {

        /* renamed from: a */
        final FrameworkSQLiteDatabase[] f5431a;

        /* renamed from: b */
        final SupportSQLiteOpenHelper.AbstractC0645a f5432b;

        /* renamed from: c */
        private boolean f5433c;

        C0642a(Context context, String str, final FrameworkSQLiteDatabase[] aVarArr, final SupportSQLiteOpenHelper.AbstractC0645a aVar) {
            super(context, str, null, aVar.f5441a, new DatabaseErrorHandler() { // from class: androidx.h.a.a.b.a.1
                @Override // android.database.DatabaseErrorHandler
                public void onCorruption(SQLiteDatabase sQLiteDatabase) {
                    FrameworkSQLiteDatabase aVar2 = aVarArr[0];
                    if (aVar2 != null) {
                        aVar.m33566d(aVar2);
                    }
                }
            });
            this.f5432b = aVar;
            this.f5431a = aVarArr;
        }

        /* renamed from: a */
        synchronized SupportSQLiteDatabase m33615a() {
            this.f5433c = false;
            SQLiteDatabase writableDatabase = super.getWritableDatabase();
            if (this.f5433c) {
                close();
                return m33615a();
            }
            return m33614a(writableDatabase);
        }

        /* renamed from: b */
        synchronized SupportSQLiteDatabase m33613b() {
            this.f5433c = false;
            SQLiteDatabase readableDatabase = super.getReadableDatabase();
            if (this.f5433c) {
                close();
                return m33613b();
            }
            return m33614a(readableDatabase);
        }

        /* renamed from: a */
        FrameworkSQLiteDatabase m33614a(SQLiteDatabase sQLiteDatabase) {
            if (this.f5431a[0] == null) {
                this.f5431a[0] = new FrameworkSQLiteDatabase(sQLiteDatabase);
            }
            return this.f5431a[0];
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            this.f5432b.mo31893b(m33614a(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            this.f5433c = true;
            this.f5432b.mo31894a(m33614a(sQLiteDatabase), i, i2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase sQLiteDatabase) {
            this.f5432b.mo31895a(m33614a(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            this.f5433c = true;
            this.f5432b.mo31892b(m33614a(sQLiteDatabase), i, i2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            if (!this.f5433c) {
                this.f5432b.mo31891c(m33614a(sQLiteDatabase));
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public synchronized void close() {
            super.close();
            this.f5431a[0] = null;
        }
    }
}
