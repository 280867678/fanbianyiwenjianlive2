package androidx.sqlite.p009db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.List;

/* renamed from: androidx.sqlite.db.SupportSQLiteOpenHelper */
/* loaded from: classes.dex */
public interface SupportSQLiteOpenHelper extends Closeable {

    /* renamed from: androidx.sqlite.db.SupportSQLiteOpenHelper$Callback */
    /* loaded from: classes.dex */
    public static abstract class Callback {

        /* renamed from: a */
        public final int f5803a;

        public Callback(int i) {
            this.f5803a = i;
        }

        /* renamed from: a */
        public void mo36764a(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
        }

        /* renamed from: a */
        public void mo36763a(@NonNull SupportSQLiteDatabase supportSQLiteDatabase, int i, int i2) {
            throw new SQLiteException("Can't downgrade database from version " + i + " to " + i2);
        }

        /* renamed from: b */
        public void m36761b(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
            Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + supportSQLiteDatabase.mo36751F());
            if (!supportSQLiteDatabase.isOpen()) {
                m36762a(supportSQLiteDatabase.mo36751F());
                return;
            }
            List<Pair<String, String>> list = null;
            try {
                try {
                    list = supportSQLiteDatabase.mo36749J();
                } catch (SQLiteException unused) {
                }
                try {
                    supportSQLiteDatabase.close();
                } catch (IOException unused2) {
                }
            } finally {
                if (list != null) {
                    for (Pair<String, String> next : list) {
                        m36762a((String) next.second);
                    }
                } else {
                    m36762a(supportSQLiteDatabase.mo36751F());
                }
            }
        }

        /* renamed from: b */
        public abstract void mo36760b(@NonNull SupportSQLiteDatabase supportSQLiteDatabase, int i, int i2);

        /* renamed from: c */
        public abstract void mo36759c(@NonNull SupportSQLiteDatabase supportSQLiteDatabase);

        /* renamed from: d */
        public void mo36758d(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
        }

        /* renamed from: a */
        public final void m36762a(String str) {
            if (!str.equalsIgnoreCase(":memory:") && str.trim().length() != 0) {
                Log.w("SupportSQLite", "deleting the database file: " + str);
                try {
                    if (Build.VERSION.SDK_INT >= 16) {
                        SQLiteDatabase.deleteDatabase(new File(str));
                    } else {
                        try {
                            if (!new File(str).delete()) {
                                Log.e("SupportSQLite", "Could not delete the database file " + str);
                            }
                        } catch (Exception e) {
                            Log.e("SupportSQLite", "error while deleting corrupted database file", e);
                        }
                    }
                } catch (Exception e2) {
                    Log.w("SupportSQLite", "delete failed: ", e2);
                }
            }
        }
    }

    /* renamed from: androidx.sqlite.db.SupportSQLiteOpenHelper$Factory */
    /* loaded from: classes.dex */
    public interface Factory {
        @NonNull
        /* renamed from: a */
        SupportSQLiteOpenHelper mo36733a(@NonNull Configuration configuration);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    @Nullable
    String getDatabaseName();

    SupportSQLiteDatabase getReadableDatabase();

    SupportSQLiteDatabase getWritableDatabase();

    void setWriteAheadLoggingEnabled(boolean z);

    /* renamed from: androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration */
    /* loaded from: classes.dex */
    public static class Configuration {
        @NonNull

        /* renamed from: a */
        public final Context f5804a;
        @Nullable

        /* renamed from: b */
        public final String f5805b;
        @NonNull

        /* renamed from: c */
        public final Callback f5806c;

        /* renamed from: d */
        public final boolean f5807d;

        public Configuration(@NonNull Context context, @Nullable String str, @NonNull Callback callback, boolean z) {
            this.f5804a = context;
            this.f5805b = str;
            this.f5806c = callback;
            this.f5807d = z;
        }

        @NonNull
        /* renamed from: a */
        public static Builder m36757a(@NonNull Context context) {
            return new Builder(context);
        }

        /* renamed from: androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration$Builder */
        /* loaded from: classes.dex */
        public static class Builder {

            /* renamed from: a */
            public Context f5808a;

            /* renamed from: b */
            public String f5809b;

            /* renamed from: c */
            public Callback f5810c;

            /* renamed from: d */
            public boolean f5811d;

            public Builder(@NonNull Context context) {
                this.f5808a = context;
            }

            @NonNull
            /* renamed from: a */
            public Configuration m36756a() {
                if (this.f5810c == null) {
                    throw new IllegalArgumentException("Must set a callback to create the configuration.");
                } else if (this.f5808a == null) {
                    throw new IllegalArgumentException("Must set a non-null context to create the configuration.");
                } else if (!this.f5811d || !TextUtils.isEmpty(this.f5809b)) {
                    return new Configuration(this.f5808a, this.f5809b, this.f5810c, this.f5811d);
                } else {
                    throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
                }
            }

            @NonNull
            /* renamed from: a */
            public Builder m36754a(@Nullable String str) {
                this.f5809b = str;
                return this;
            }

            @NonNull
            /* renamed from: a */
            public Builder m36755a(@NonNull Callback callback) {
                this.f5810c = callback;
                return this;
            }
        }
    }
}
