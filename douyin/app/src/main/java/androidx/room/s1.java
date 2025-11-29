package androidx.room;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import b.k.a.c;
import b.k.a.d;
import java.util.List;

/* compiled from: RoomOpenHelper.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class s1 extends d.a {
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private b1 f1910c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final a f1911d;
    @NonNull
    private final String e;
    @NonNull
    private final String f;

    /* compiled from: RoomOpenHelper.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public static abstract class a {
        public final int version;

        public a(int i) {
            this.version = i;
        }

        protected abstract void createAllTables(c cVar);

        protected abstract void dropAllTables(c cVar);

        protected abstract void onCreate(c cVar);

        protected abstract void onOpen(c cVar);

        protected void onPostMigrate(c cVar) {
        }

        protected void onPreMigrate(c cVar) {
        }

        @NonNull
        protected b onValidateSchema(@NonNull c cVar) {
            validateMigration(cVar);
            return new b(true, null);
        }

        @Deprecated
        protected void validateMigration(c cVar) {
            throw new UnsupportedOperationException("validateMigration is deprecated");
        }
    }

    /* compiled from: RoomOpenHelper.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f1912a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        public final String f1913b;

        public b(boolean z, @Nullable String str) {
            this.f1912a = z;
            this.f1913b = str;
        }
    }

    public s1(@NonNull b1 b1Var, @NonNull a aVar, @NonNull String str, @NonNull String str2) {
        super(aVar.version);
        this.f1910c = b1Var;
        this.f1911d = aVar;
        this.e = str;
        this.f = str2;
    }

    /* JADX WARN: Finally extract failed */
    private void e(c cVar) {
        if (h(cVar)) {
            String str = null;
            Cursor a2 = cVar.a(new b.k.a.b(r1.g));
            try {
                if (a2.moveToFirst()) {
                    str = a2.getString(0);
                }
                a2.close();
                if (!this.e.equals(str) && !this.f.equals(str)) {
                    throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number.");
                }
            } catch (Throwable th) {
                a2.close();
                throw th;
            }
        } else {
            b onValidateSchema = this.f1911d.onValidateSchema(cVar);
            if (onValidateSchema.f1912a) {
                this.f1911d.onPostMigrate(cVar);
                i(cVar);
                return;
            }
            throw new IllegalStateException("Pre-packaged database has an invalid schema: " + onValidateSchema.f1913b);
        }
    }

    private void f(c cVar) {
        cVar.b(r1.f);
    }

    private static boolean g(c cVar) {
        Cursor d2 = cVar.d("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (d2.moveToFirst()) {
                if (d2.getInt(0) == 0) {
                    z = true;
                }
            }
            return z;
        } finally {
            d2.close();
        }
    }

    private static boolean h(c cVar) {
        Cursor d2 = cVar.d("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z = false;
            if (d2.moveToFirst()) {
                if (d2.getInt(0) != 0) {
                    z = true;
                }
            }
            return z;
        } finally {
            d2.close();
        }
    }

    private void i(c cVar) {
        f(cVar);
        cVar.b(r1.a(this.e));
    }

    @Override // b.k.a.d.a
    public void a(c cVar) {
        super.a(cVar);
    }

    @Override // b.k.a.d.a
    public void b(c cVar, int i, int i2) {
        boolean z;
        List<androidx.room.a2.c> a2;
        b1 b1Var = this.f1910c;
        if (b1Var == null || (a2 = b1Var.f1806d.a(i, i2)) == null) {
            z = false;
        } else {
            this.f1911d.onPreMigrate(cVar);
            for (androidx.room.a2.c cVar2 : a2) {
                cVar2.migrate(cVar);
            }
            b onValidateSchema = this.f1911d.onValidateSchema(cVar);
            if (onValidateSchema.f1912a) {
                this.f1911d.onPostMigrate(cVar);
                i(cVar);
                z = true;
            } else {
                throw new IllegalStateException("Migration didn't properly handle: " + onValidateSchema.f1913b);
            }
        }
        if (!z) {
            b1 b1Var2 = this.f1910c;
            if (b1Var2 == null || b1Var2.a(i, i2)) {
                throw new IllegalStateException("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
            }
            this.f1911d.dropAllTables(cVar);
            this.f1911d.createAllTables(cVar);
        }
    }

    @Override // b.k.a.d.a
    public void c(c cVar) {
        boolean g = g(cVar);
        this.f1911d.createAllTables(cVar);
        if (!g) {
            b onValidateSchema = this.f1911d.onValidateSchema(cVar);
            if (!onValidateSchema.f1912a) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + onValidateSchema.f1913b);
            }
        }
        i(cVar);
        this.f1911d.onCreate(cVar);
    }

    @Override // b.k.a.d.a
    public void d(c cVar) {
        super.d(cVar);
        e(cVar);
        this.f1911d.onOpen(cVar);
        this.f1910c = null;
    }

    @Override // b.k.a.d.a
    public void a(c cVar, int i, int i2) {
        b(cVar, i, i2);
    }

    public s1(@NonNull b1 b1Var, @NonNull a aVar, @NonNull String str) {
        this(b1Var, aVar, "", str);
    }
}
