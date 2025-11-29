package androidx.sqlite.p009db.framework;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import androidx.sqlite.p009db.SupportSQLiteDatabase;
import androidx.sqlite.p009db.SupportSQLiteOpenHelper;
import java.io.File;

/* renamed from: androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper */
/* loaded from: classes.dex */
public class FrameworkSQLiteOpenHelper implements SupportSQLiteOpenHelper {

    /* renamed from: a */
    public final Context f5818a;

    /* renamed from: b */
    public final String f5819b;

    /* renamed from: c */
    public final SupportSQLiteOpenHelper.Callback f5820c;

    /* renamed from: d */
    public final boolean f5821d;

    /* renamed from: e */
    public final Object f5822e = new Object();

    /* renamed from: f */
    public OpenHelper f5823f;

    /* renamed from: g */
    public boolean f5824g;

    public FrameworkSQLiteOpenHelper(Context context, String str, SupportSQLiteOpenHelper.Callback callback, boolean z) {
        this.f5818a = context;
        this.f5819b = str;
        this.f5820c = callback;
        this.f5821d = z;
    }

    /* renamed from: a */
    public final OpenHelper m36738a() {
        OpenHelper openHelper;
        synchronized (this.f5822e) {
            if (this.f5823f == null) {
                FrameworkSQLiteDatabase[] frameworkSQLiteDatabaseArr = new FrameworkSQLiteDatabase[1];
                if (Build.VERSION.SDK_INT < 23 || this.f5819b == null || !this.f5821d) {
                    this.f5823f = new OpenHelper(this.f5818a, this.f5819b, frameworkSQLiteDatabaseArr, this.f5820c);
                } else {
                    this.f5823f = new OpenHelper(this.f5818a, new File(this.f5818a.getNoBackupFilesDir(), this.f5819b).getAbsolutePath(), frameworkSQLiteDatabaseArr, this.f5820c);
                }
                if (Build.VERSION.SDK_INT >= 16) {
                    this.f5823f.setWriteAheadLoggingEnabled(this.f5824g);
                }
            }
            openHelper = this.f5823f;
        }
        return openHelper;
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m36738a().close();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper
    public String getDatabaseName() {
        return this.f5819b;
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper
    public SupportSQLiteDatabase getReadableDatabase() {
        return m36738a().m36737a();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper
    public SupportSQLiteDatabase getWritableDatabase() {
        return m36738a().m36734b();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper
    public void setWriteAheadLoggingEnabled(boolean z) {
        synchronized (this.f5822e) {
            if (this.f5823f != null) {
                this.f5823f.setWriteAheadLoggingEnabled(z);
            }
            this.f5824g = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper */
    /* loaded from: classes.dex */
    public static class OpenHelper extends SQLiteOpenHelper {

        /* renamed from: a */
        public final FrameworkSQLiteDatabase[] f5825a;

        /* renamed from: b */
        public final SupportSQLiteOpenHelper.Callback f5826b;

        /* renamed from: c */
        public boolean f5827c;

        public OpenHelper(Context context, String str, final FrameworkSQLiteDatabase[] frameworkSQLiteDatabaseArr, final SupportSQLiteOpenHelper.Callback callback) {
            super(context, str, null, callback.f5803a, new DatabaseErrorHandler() { // from class: androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.OpenHelper.1
                @Override // android.database.DatabaseErrorHandler
                public void onCorruption(SQLiteDatabase sQLiteDatabase) {
                    SupportSQLiteOpenHelper.Callback.this.m36761b(OpenHelper.m36735a(frameworkSQLiteDatabaseArr, sQLiteDatabase));
                }
            });
            this.f5826b = callback;
            this.f5825a = frameworkSQLiteDatabaseArr;
        }

        /* renamed from: a */
        public synchronized SupportSQLiteDatabase m36737a() {
            this.f5827c = false;
            SQLiteDatabase readableDatabase = super.getReadableDatabase();
            if (this.f5827c) {
                close();
                return m36737a();
            }
            return m36736a(readableDatabase);
        }

        /* renamed from: b */
        public synchronized SupportSQLiteDatabase m36734b() {
            this.f5827c = false;
            SQLiteDatabase writableDatabase = super.getWritableDatabase();
            if (this.f5827c) {
                close();
                return m36734b();
            }
            return m36736a(writableDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public synchronized void close() {
            super.close();
            this.f5825a[0] = null;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase sQLiteDatabase) {
            this.f5826b.mo36764a(m36736a(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            this.f5826b.mo36759c(m36736a(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            this.f5827c = true;
            this.f5826b.mo36763a(m36736a(sQLiteDatabase), i, i2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            if (!this.f5827c) {
                this.f5826b.mo36758d(m36736a(sQLiteDatabase));
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            this.f5827c = true;
            this.f5826b.mo36760b(m36736a(sQLiteDatabase), i, i2);
        }

        /* renamed from: a */
        public FrameworkSQLiteDatabase m36736a(SQLiteDatabase sQLiteDatabase) {
            return m36735a(this.f5825a, sQLiteDatabase);
        }

        /* renamed from: a */
        public static FrameworkSQLiteDatabase m36735a(FrameworkSQLiteDatabase[] frameworkSQLiteDatabaseArr, SQLiteDatabase sQLiteDatabase) {
            FrameworkSQLiteDatabase frameworkSQLiteDatabase = frameworkSQLiteDatabaseArr[0];
            if (frameworkSQLiteDatabase == null || !frameworkSQLiteDatabase.m36743a(sQLiteDatabase)) {
                frameworkSQLiteDatabaseArr[0] = new FrameworkSQLiteDatabase(sQLiteDatabase);
            }
            return frameworkSQLiteDatabaseArr[0];
        }
    }
}
