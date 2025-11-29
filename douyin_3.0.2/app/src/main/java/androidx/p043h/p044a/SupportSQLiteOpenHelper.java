package androidx.p043h.p044a;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.File;
import java.io.IOException;
import java.util.List;

/* renamed from: androidx.h.a.d */
/* loaded from: classes.dex */
public interface SupportSQLiteOpenHelper {

    /* compiled from: SupportSQLiteOpenHelper.java */
    /* renamed from: androidx.h.a.d$c */
    /* loaded from: classes.dex */
    public interface AbstractC0648c {
        /* renamed from: a */
        SupportSQLiteOpenHelper mo33561a(C0646b bVar);
    }

    /* renamed from: a */
    String mo33572a();

    @RequiresApi(api = 16)
    /* renamed from: a */
    void mo33571a(boolean z);

    /* renamed from: b */
    SupportSQLiteDatabase mo33570b();

    /* renamed from: c */
    SupportSQLiteDatabase mo33569c();

    /* renamed from: d */
    void mo33568d();

    /* compiled from: SupportSQLiteOpenHelper.java */
    /* renamed from: androidx.h.a.d$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0645a {

        /* renamed from: b */
        private static final String f5440b = "SupportSQLite";

        /* renamed from: a */
        public final int f5441a;

        /* renamed from: a */
        public void mo31895a(SupportSQLiteDatabase cVar) {
        }

        /* renamed from: a */
        public abstract void mo31894a(SupportSQLiteDatabase cVar, int i, int i2);

        /* renamed from: b */
        public abstract void mo31893b(SupportSQLiteDatabase cVar);

        /* renamed from: c */
        public void mo31891c(SupportSQLiteDatabase cVar) {
        }

        public AbstractC0645a(int i) {
            this.f5441a = i;
        }

        /* renamed from: b */
        public void mo31892b(SupportSQLiteDatabase cVar, int i, int i2) {
            throw new SQLiteException("Can't downgrade database from version " + i + " to " + i2);
        }

        /* renamed from: d */
        public void m33566d(SupportSQLiteDatabase cVar) {
            Log.e(f5440b, "Corruption reported by sqlite on database: " + cVar.mo33578m());
            if (!cVar.mo33579l()) {
                m33567a(cVar.mo33578m());
                return;
            }
            List<Pair<String, String>> list = null;
            try {
                try {
                    list = cVar.mo33574q();
                } catch (SQLiteException unused) {
                }
                try {
                    cVar.close();
                } catch (IOException unused2) {
                }
            } finally {
                if (list != null) {
                    for (Pair<String, String> next : list) {
                        m33567a((String) next.second);
                    }
                } else {
                    m33567a(cVar.mo33578m());
                }
            }
        }

        /* renamed from: a */
        private void m33567a(String str) {
            if (!str.equalsIgnoreCase(":memory:") && str.trim().length() != 0) {
                Log.w(f5440b, "deleting the database file: " + str);
                try {
                    if (Build.VERSION.SDK_INT >= 16) {
                        SQLiteDatabase.deleteDatabase(new File(str));
                    } else {
                        try {
                            if (!new File(str).delete()) {
                                Log.e(f5440b, "Could not delete the database file " + str);
                            }
                        } catch (Exception e) {
                            Log.e(f5440b, "error while deleting corrupted database file", e);
                        }
                    }
                } catch (Exception e2) {
                    Log.w(f5440b, "delete failed: ", e2);
                }
            }
        }
    }

    /* compiled from: SupportSQLiteOpenHelper.java */
    /* renamed from: androidx.h.a.d$b */
    /* loaded from: classes.dex */
    public static class C0646b {
        @NonNull

        /* renamed from: a */
        public final Context f5442a;
        @Nullable

        /* renamed from: b */
        public final String f5443b;
        @NonNull

        /* renamed from: c */
        public final AbstractC0645a f5444c;

        C0646b(@NonNull Context context, @Nullable String str, @NonNull AbstractC0645a aVar) {
            this.f5442a = context;
            this.f5443b = str;
            this.f5444c = aVar;
        }

        /* renamed from: a */
        public static C0647a m33565a(Context context) {
            return new C0647a(context);
        }

        /* compiled from: SupportSQLiteOpenHelper.java */
        /* renamed from: androidx.h.a.d$b$a */
        /* loaded from: classes.dex */
        public static class C0647a {

            /* renamed from: a */
            Context f5445a;

            /* renamed from: b */
            String f5446b;

            /* renamed from: c */
            AbstractC0645a f5447c;

            /* renamed from: a */
            public C0646b m33564a() {
                AbstractC0645a aVar = this.f5447c;
                if (aVar != null) {
                    Context context = this.f5445a;
                    if (context != null) {
                        return new C0646b(context, this.f5446b, aVar);
                    }
                    throw new IllegalArgumentException("Must set a non-null context to create the configuration.");
                }
                throw new IllegalArgumentException("Must set a callback to create the configuration.");
            }

            C0647a(@NonNull Context context) {
                this.f5445a = context;
            }

            /* renamed from: a */
            public C0647a m33562a(@Nullable String str) {
                this.f5446b = str;
                return this;
            }

            /* renamed from: a */
            public C0647a m33563a(@NonNull AbstractC0645a aVar) {
                this.f5447c = aVar;
                return this;
            }
        }
    }
}
