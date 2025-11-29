package b.k.a;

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

/* compiled from: SupportSQLiteOpenHelper.java */
/* loaded from: classes.dex */
public interface d extends Closeable {

    /* compiled from: SupportSQLiteOpenHelper.java */
    /* loaded from: classes.dex */
    public static abstract class a {

        /* renamed from: b  reason: collision with root package name */
        private static final String f2542b = "SupportSQLite";

        /* renamed from: a  reason: collision with root package name */
        public final int f2543a;

        public a(int i) {
            this.f2543a = i;
        }

        public void a(@NonNull b.k.a.c cVar) {
        }

        public void a(@NonNull b.k.a.c cVar, int i, int i2) {
            throw new SQLiteException("Can't downgrade database from version " + i + " to " + i2);
        }

        public void b(@NonNull b.k.a.c cVar) {
            Log.e(f2542b, "Corruption reported by sqlite on database: " + cVar.t());
            if (!cVar.isOpen()) {
                a(cVar.t());
                return;
            }
            List<Pair<String, String>> list = null;
            try {
                try {
                    list = cVar.D();
                } catch (SQLiteException unused) {
                }
                try {
                    cVar.close();
                } catch (IOException unused2) {
                }
            } finally {
                if (list != null) {
                    for (Pair<String, String> next : list) {
                        a((String) next.second);
                    }
                } else {
                    a(cVar.t());
                }
            }
        }

        public abstract void b(@NonNull b.k.a.c cVar, int i, int i2);

        public abstract void c(@NonNull b.k.a.c cVar);

        public void d(@NonNull b.k.a.c cVar) {
        }

        private void a(String str) {
            if (!str.equalsIgnoreCase(":memory:") && str.trim().length() != 0) {
                Log.w(f2542b, "deleting the database file: " + str);
                try {
                    if (Build.VERSION.SDK_INT >= 16) {
                        SQLiteDatabase.deleteDatabase(new File(str));
                    } else {
                        try {
                            if (!new File(str).delete()) {
                                Log.e(f2542b, "Could not delete the database file " + str);
                            }
                        } catch (Exception e) {
                            Log.e(f2542b, "error while deleting corrupted database file", e);
                        }
                    }
                } catch (Exception e2) {
                    Log.w(f2542b, "delete failed: ", e2);
                }
            }
        }
    }

    /* compiled from: SupportSQLiteOpenHelper.java */
    /* loaded from: classes.dex */
    public static class b {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        public final Context f2544a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        public final String f2545b;
        @NonNull

        /* renamed from: c  reason: collision with root package name */
        public final a f2546c;

        /* renamed from: d  reason: collision with root package name */
        public final boolean f2547d;

        b(@NonNull Context context, @Nullable String str, @NonNull a aVar) {
            this(context, str, aVar, false);
        }

        @NonNull
        public static a a(@NonNull Context context) {
            return new a(context);
        }

        b(@NonNull Context context, @Nullable String str, @NonNull a aVar, boolean z) {
            this.f2544a = context;
            this.f2545b = str;
            this.f2546c = aVar;
            this.f2547d = z;
        }

        /* compiled from: SupportSQLiteOpenHelper.java */
        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            Context f2548a;

            /* renamed from: b  reason: collision with root package name */
            String f2549b;

            /* renamed from: c  reason: collision with root package name */
            a f2550c;

            /* renamed from: d  reason: collision with root package name */
            boolean f2551d;

            a(@NonNull Context context) {
                this.f2548a = context;
            }

            @NonNull
            public b a() {
                if (this.f2550c == null) {
                    throw new IllegalArgumentException("Must set a callback to create the configuration.");
                } else if (this.f2548a == null) {
                    throw new IllegalArgumentException("Must set a non-null context to create the configuration.");
                } else if (!this.f2551d || !TextUtils.isEmpty(this.f2549b)) {
                    return new b(this.f2548a, this.f2549b, this.f2550c, this.f2551d);
                } else {
                    throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
                }
            }

            @NonNull
            public a a(@Nullable String str) {
                this.f2549b = str;
                return this;
            }

            @NonNull
            public a a(@NonNull a aVar) {
                this.f2550c = aVar;
                return this;
            }

            @NonNull
            public a a(boolean z) {
                this.f2551d = z;
                return this;
            }
        }
    }

    /* compiled from: SupportSQLiteOpenHelper.java */
    /* loaded from: classes.dex */
    public interface c {
        @NonNull
        d a(@NonNull b bVar);
    }

    b.k.a.c A();

    @Nullable
    String B();

    @RequiresApi(api = 16)
    void a(boolean z);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    b.k.a.c z();
}
