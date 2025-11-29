package androidx.p046h.p047a;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.List;

/* renamed from: androidx.h.a.d */
/* loaded from: classes.dex */
public interface SupportSQLiteOpenHelper extends Closeable {

    /* compiled from: SupportSQLiteOpenHelper.java */
    /* renamed from: androidx.h.a.d$c */
    /* loaded from: classes.dex */
    public interface AbstractC0783c {
        @NonNull
        /* renamed from: a */
        SupportSQLiteOpenHelper mo34853a(@NonNull C0781b bVar);
    }

    @Nullable
    /* renamed from: a */
    String mo35864a();

    @RequiresApi(api = 16)
    /* renamed from: a */
    void mo35861a(boolean z);

    /* renamed from: b */
    SupportSQLiteDatabase mo35860b();

    /* renamed from: c */
    SupportSQLiteDatabase mo35859c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    /* compiled from: SupportSQLiteOpenHelper.java */
    /* renamed from: androidx.h.a.d$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0780a {

        /* renamed from: b */
        private static final String f6893b = "SupportSQLite";

        /* renamed from: a */
        public final int f6894a;

        /* renamed from: a */
        public void mo35893a(@NonNull SupportSQLiteDatabase cVar) {
        }

        /* renamed from: a */
        public abstract void mo35892a(@NonNull SupportSQLiteDatabase cVar, int i, int i2);

        /* renamed from: b */
        public abstract void mo35891b(@NonNull SupportSQLiteDatabase cVar);

        /* renamed from: c */
        public void mo35889c(@NonNull SupportSQLiteDatabase cVar) {
        }

        public AbstractC0780a(int i) {
            this.f6894a = i;
        }

        /* renamed from: b */
        public void mo35890b(@NonNull SupportSQLiteDatabase cVar, int i, int i2) {
            throw new SQLiteException("Can't downgrade database from version " + i + " to " + i2);
        }

        /* renamed from: d */
        public void m37247d(@NonNull SupportSQLiteDatabase cVar) {
            Log.e(f6893b, "Corruption reported by sqlite on database: " + cVar.mo37254m());
            if (!cVar.mo37255l()) {
                m37248a(cVar.mo37254m());
                return;
            }
            List<Pair<String, String>> list = null;
            try {
                try {
                    list = cVar.mo37250q();
                } catch (SQLiteException unused) {
                }
                try {
                    cVar.close();
                } catch (IOException unused2) {
                }
            } finally {
                if (list != null) {
                    for (Pair<String, String> next : list) {
                        m37248a((String) next.second);
                    }
                } else {
                    m37248a(cVar.mo37254m());
                }
            }
        }

        /* renamed from: a */
        private void m37248a(String str) {
            if (!str.equalsIgnoreCase(":memory:") && str.trim().length() != 0) {
                Log.w(f6893b, "deleting the database file: " + str);
                try {
                    if (Build.VERSION.SDK_INT >= 16) {
                        SQLiteDatabase.deleteDatabase(new File(str));
                    } else {
                        try {
                            if (!new File(str).delete()) {
                                Log.e(f6893b, "Could not delete the database file " + str);
                            }
                        } catch (Exception e) {
                            Log.e(f6893b, "error while deleting corrupted database file", e);
                        }
                    }
                } catch (Exception e2) {
                    Log.w(f6893b, "delete failed: ", e2);
                }
            }
        }
    }

    /* compiled from: SupportSQLiteOpenHelper.java */
    /* renamed from: androidx.h.a.d$b */
    /* loaded from: classes.dex */
    public static class C0781b {
        @NonNull

        /* renamed from: a */
        public final Context f6895a;
        @Nullable

        /* renamed from: b */
        public final String f6896b;
        @NonNull

        /* renamed from: c */
        public final AbstractC0780a f6897c;

        /* renamed from: d */
        public final boolean f6898d;

        C0781b(@NonNull Context context, @Nullable String str, @NonNull AbstractC0780a aVar) {
            this(context, str, aVar, false);
        }

        C0781b(@NonNull Context context, @Nullable String str, @NonNull AbstractC0780a aVar, boolean z) {
            this.f6895a = context;
            this.f6896b = str;
            this.f6897c = aVar;
            this.f6898d = z;
        }

        @NonNull
        /* renamed from: a */
        public static C0782a m37246a(@NonNull Context context) {
            return new C0782a(context);
        }

        /* compiled from: SupportSQLiteOpenHelper.java */
        /* renamed from: androidx.h.a.d$b$a */
        /* loaded from: classes.dex */
        public static class C0782a {

            /* renamed from: a */
            Context f6899a;

            /* renamed from: b */
            String f6900b;

            /* renamed from: c */
            AbstractC0780a f6901c;

            /* renamed from: d */
            boolean f6902d;

            @NonNull
            /* renamed from: a */
            public C0781b m37245a() {
                if (this.f6901c == null) {
                    throw new IllegalArgumentException("Must set a callback to create the configuration.");
                } else if (this.f6899a == null) {
                    throw new IllegalArgumentException("Must set a non-null context to create the configuration.");
                } else if (!this.f6902d || !TextUtils.isEmpty(this.f6900b)) {
                    return new C0781b(this.f6899a, this.f6900b, this.f6901c, this.f6902d);
                } else {
                    throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
                }
            }

            C0782a(@NonNull Context context) {
                this.f6899a = context;
            }

            @NonNull
            /* renamed from: a */
            public C0782a m37243a(@Nullable String str) {
                this.f6900b = str;
                return this;
            }

            @NonNull
            /* renamed from: a */
            public C0782a m37244a(@NonNull AbstractC0780a aVar) {
                this.f6901c = aVar;
                return this;
            }

            @NonNull
            /* renamed from: a */
            public C0782a m37242a(boolean z) {
                this.f6902d = z;
                return this;
            }
        }
    }
}
