package androidx.room;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.migration.Migration;
import androidx.sqlite.p009db.SimpleSQLiteQuery;
import androidx.sqlite.p009db.SupportSQLiteDatabase;
import androidx.sqlite.p009db.SupportSQLiteOpenHelper;
import java.util.List;

/* loaded from: classes.dex */
public class RoomOpenHelper extends SupportSQLiteOpenHelper.Callback {
    @Nullable

    /* renamed from: b */
    public DatabaseConfiguration f5671b;
    @NonNull

    /* renamed from: c */
    public final Delegate f5672c;
    @NonNull

    /* renamed from: d */
    public final String f5673d;
    @NonNull

    /* renamed from: e */
    public final String f5674e;

    /* loaded from: classes.dex */
    public static abstract class Delegate {

        /* renamed from: a */
        public final int f5675a;

        public Delegate(int i) {
            this.f5675a = i;
        }

        /* renamed from: a */
        public abstract void mo11324a(SupportSQLiteDatabase supportSQLiteDatabase);

        /* renamed from: b */
        public abstract void mo11323b(SupportSQLiteDatabase supportSQLiteDatabase);

        /* renamed from: c */
        public abstract void mo11322c(SupportSQLiteDatabase supportSQLiteDatabase);

        /* renamed from: d */
        public abstract void mo11321d(SupportSQLiteDatabase supportSQLiteDatabase);

        /* renamed from: e */
        public void mo11320e(SupportSQLiteDatabase supportSQLiteDatabase) {
        }

        /* renamed from: f */
        public void mo11319f(SupportSQLiteDatabase supportSQLiteDatabase) {
        }

        @NonNull
        /* renamed from: g */
        public ValidationResult mo11318g(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
            m36848h(supportSQLiteDatabase);
            return new ValidationResult(true, null);
        }

        @Deprecated
        /* renamed from: h */
        public void m36848h(SupportSQLiteDatabase supportSQLiteDatabase) {
            throw new UnsupportedOperationException("validateMigration is deprecated");
        }
    }

    /* loaded from: classes.dex */
    public static class ValidationResult {

        /* renamed from: a */
        public final boolean f5676a;
        @Nullable

        /* renamed from: b */
        public final String f5677b;

        public ValidationResult(boolean z, @Nullable String str) {
            this.f5676a = z;
            this.f5677b = str;
        }
    }

    public RoomOpenHelper(@NonNull DatabaseConfiguration databaseConfiguration, @NonNull Delegate delegate, @NonNull String str, @NonNull String str2) {
        super(delegate.f5675a);
        this.f5671b = databaseConfiguration;
        this.f5672c = delegate;
        this.f5673d = str;
        this.f5674e = str2;
    }

    /* renamed from: g */
    public static boolean m36851g(SupportSQLiteDatabase supportSQLiteDatabase) {
        Cursor query = supportSQLiteDatabase.query("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (query.moveToFirst()) {
                if (query.getInt(0) == 0) {
                    z = true;
                }
            }
            return z;
        } finally {
            query.close();
        }
    }

    /* renamed from: h */
    public static boolean m36850h(SupportSQLiteDatabase supportSQLiteDatabase) {
        Cursor query = supportSQLiteDatabase.query("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z = false;
            if (query.moveToFirst()) {
                if (query.getInt(0) != 0) {
                    z = true;
                }
            }
            return z;
        } finally {
            query.close();
        }
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper.Callback
    /* renamed from: a */
    public void mo36764a(SupportSQLiteDatabase supportSQLiteDatabase) {
        super.mo36764a(supportSQLiteDatabase);
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper.Callback
    /* renamed from: b */
    public void mo36760b(SupportSQLiteDatabase supportSQLiteDatabase, int i, int i2) {
        boolean z;
        List<Migration> a;
        DatabaseConfiguration databaseConfiguration = this.f5671b;
        if (databaseConfiguration == null || (a = databaseConfiguration.f5544d.m36858a(i, i2)) == null) {
            z = false;
        } else {
            this.f5672c.mo11319f(supportSQLiteDatabase);
            for (Migration migration : a) {
                migration.m36831a(supportSQLiteDatabase);
            }
            ValidationResult g = this.f5672c.mo11318g(supportSQLiteDatabase);
            if (g.f5676a) {
                this.f5672c.mo11320e(supportSQLiteDatabase);
                m36849i(supportSQLiteDatabase);
                z = true;
            } else {
                throw new IllegalStateException("Migration didn't properly handle: " + g.f5677b);
            }
        }
        if (!z) {
            DatabaseConfiguration databaseConfiguration2 = this.f5671b;
            if (databaseConfiguration2 == null || databaseConfiguration2.m36932a(i, i2)) {
                throw new IllegalStateException("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
            }
            this.f5672c.mo11323b(supportSQLiteDatabase);
            this.f5672c.mo11324a(supportSQLiteDatabase);
        }
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper.Callback
    /* renamed from: c */
    public void mo36759c(SupportSQLiteDatabase supportSQLiteDatabase) {
        boolean g = m36851g(supportSQLiteDatabase);
        this.f5672c.mo11324a(supportSQLiteDatabase);
        if (!g) {
            ValidationResult g2 = this.f5672c.mo11318g(supportSQLiteDatabase);
            if (!g2.f5676a) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + g2.f5677b);
            }
        }
        m36849i(supportSQLiteDatabase);
        this.f5672c.mo11322c(supportSQLiteDatabase);
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper.Callback
    /* renamed from: d */
    public void mo36758d(SupportSQLiteDatabase supportSQLiteDatabase) {
        super.mo36758d(supportSQLiteDatabase);
        m36853e(supportSQLiteDatabase);
        this.f5672c.mo11321d(supportSQLiteDatabase);
        this.f5671b = null;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: e */
    public final void m36853e(SupportSQLiteDatabase supportSQLiteDatabase) {
        if (m36850h(supportSQLiteDatabase)) {
            String str = null;
            Cursor a = supportSQLiteDatabase.mo36742a(new SimpleSQLiteQuery("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
            try {
                if (a.moveToFirst()) {
                    str = a.getString(0);
                }
                a.close();
                if (!this.f5673d.equals(str) && !this.f5674e.equals(str)) {
                    throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number.");
                }
            } catch (Throwable th) {
                a.close();
                throw th;
            }
        } else {
            ValidationResult g = this.f5672c.mo11318g(supportSQLiteDatabase);
            if (g.f5676a) {
                this.f5672c.mo11320e(supportSQLiteDatabase);
                m36849i(supportSQLiteDatabase);
                return;
            }
            throw new IllegalStateException("Pre-packaged database has an invalid schema: " + g.f5677b);
        }
    }

    /* renamed from: f */
    public final void m36852f(SupportSQLiteDatabase supportSQLiteDatabase) {
        supportSQLiteDatabase.mo36740c("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    /* renamed from: i */
    public final void m36849i(SupportSQLiteDatabase supportSQLiteDatabase) {
        m36852f(supportSQLiteDatabase);
        supportSQLiteDatabase.mo36740c(RoomMasterTable.m36854a(this.f5673d));
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper.Callback
    /* renamed from: a */
    public void mo36763a(SupportSQLiteDatabase supportSQLiteDatabase, int i, int i2) {
        mo36760b(supportSQLiteDatabase, i, i2);
    }
}
