package tencent.p335k1;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.Closeable;
import java.io.File;

/* renamed from: tencent.k1.c */
/* loaded from: classes.dex */
public interface SupportSQLiteOpenHelper extends Closeable {

    /* compiled from: SupportSQLiteOpenHelper.java */
    /* renamed from: tencent.k1.c$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2812a {

        /* renamed from: a */
        public final int f12334a;

        public AbstractC2812a(int i) {
            this.f12334a = i;
        }

        /* renamed from: a */
        public final void m7558a(String str) {
            if (!str.equalsIgnoreCase(":memory:") && str.trim().length() != 0) {
                Log.w("SupportSQLite", "deleting the database file: " + str);
                try {
                    SQLiteDatabase.deleteDatabase(new File(str));
                } catch (Exception e) {
                    Log.w("SupportSQLite", "delete failed: ", e);
                }
            }
        }

        /* renamed from: b */
        public abstract void mo7557b(SupportSQLiteDatabase bVar);

        /* renamed from: c */
        public abstract void mo7556c(SupportSQLiteDatabase bVar);

        /* renamed from: d */
        public abstract void mo7555d(SupportSQLiteDatabase bVar, int i, int i2);

        /* renamed from: e */
        public abstract void mo7554e(SupportSQLiteDatabase bVar);

        /* renamed from: f */
        public abstract void mo7553f(SupportSQLiteDatabase bVar, int i, int i2);
    }

    /* compiled from: SupportSQLiteOpenHelper.java */
    /* renamed from: tencent.k1.c$b */
    /* loaded from: classes.dex */
    public static class C2813b {

        /* renamed from: a */
        public final Context f12335a;

        /* renamed from: b */
        public final String f12336b;

        /* renamed from: c */
        public final AbstractC2812a f12337c;

        public C2813b(Context context, String str, AbstractC2812a aVar, boolean z) {
            this.f12335a = context;
            this.f12336b = str;
            this.f12337c = aVar;
        }
    }

    /* compiled from: SupportSQLiteOpenHelper.java */
    /* renamed from: tencent.k1.c$c */
    /* loaded from: classes.dex */
    public interface AbstractC2814c {
        /* renamed from: a */
        SupportSQLiteOpenHelper mo7262a(C2813b bVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    String getDatabaseName();

    SupportSQLiteDatabase getWritableDatabase();

    void setWriteAheadLoggingEnabled(boolean z);
}
