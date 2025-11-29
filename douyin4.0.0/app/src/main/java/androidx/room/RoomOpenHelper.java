package androidx.room;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.p046h.p047a.SimpleSQLiteQuery;
import androidx.p046h.p047a.SupportSQLiteDatabase;
import androidx.p046h.p047a.SupportSQLiteOpenHelper;
import androidx.room.p057a.Migration;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.room.l */
/* loaded from: classes.dex */
public class RoomOpenHelper extends SupportSQLiteOpenHelper.AbstractC0780a {
    @Nullable

    /* renamed from: b */
    private DatabaseConfiguration f8265b;
    @NonNull

    /* renamed from: c */
    private final AbstractC1083a f8266c;
    @NonNull

    /* renamed from: d */
    private final String f8267d;
    @NonNull

    /* renamed from: e */
    private final String f8268e;

    public RoomOpenHelper(@NonNull DatabaseConfiguration aVar, @NonNull AbstractC1083a aVar2, @NonNull String str, @NonNull String str2) {
        super(aVar2.version);
        this.f8265b = aVar;
        this.f8266c = aVar2;
        this.f8267d = str;
        this.f8268e = str2;
    }

    public RoomOpenHelper(@NonNull DatabaseConfiguration aVar, @NonNull AbstractC1083a aVar2, @NonNull String str) {
        this(aVar, aVar2, "", str);
    }

    @Override // androidx.p046h.p047a.SupportSQLiteOpenHelper.AbstractC0780a
    /* renamed from: a */
    public void mo35893a(SupportSQLiteDatabase cVar) {
        super.mo35893a(cVar);
    }

    @Override // androidx.p046h.p047a.SupportSQLiteOpenHelper.AbstractC0780a
    /* renamed from: b */
    public void mo35891b(SupportSQLiteDatabase cVar) {
        boolean i = m35884i(cVar);
        this.f8266c.createAllTables(cVar);
        if (!i) {
            C1084b onValidateSchema = this.f8266c.onValidateSchema(cVar);
            if (!onValidateSchema.f8269a) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + onValidateSchema.f8270b);
            }
        }
        m35887f(cVar);
        this.f8266c.onCreate(cVar);
    }

    @Override // androidx.p046h.p047a.SupportSQLiteOpenHelper.AbstractC0780a
    /* renamed from: a */
    public void mo35892a(SupportSQLiteDatabase cVar, int i, int i2) {
        boolean z;
        List<Migration> a;
        DatabaseConfiguration aVar = this.f8265b;
        if (aVar == null || (a = aVar.f8132d.m35980a(i, i2)) == null) {
            z = false;
        } else {
            this.f8266c.onPreMigrate(cVar);
            for (Migration aVar2 : a) {
                aVar2.migrate(cVar);
            }
            C1084b onValidateSchema = this.f8266c.onValidateSchema(cVar);
            if (onValidateSchema.f8269a) {
                this.f8266c.onPostMigrate(cVar);
                m35887f(cVar);
                z = true;
            } else {
                throw new IllegalStateException("Migration didn't properly handle: " + onValidateSchema.f8270b);
            }
        }
        if (!z) {
            DatabaseConfiguration aVar3 = this.f8265b;
            if (aVar3 == null || aVar3.m35975a(i, i2)) {
                throw new IllegalStateException("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
            }
            this.f8266c.dropAllTables(cVar);
            this.f8266c.createAllTables(cVar);
        }
    }

    @Override // androidx.p046h.p047a.SupportSQLiteOpenHelper.AbstractC0780a
    /* renamed from: b */
    public void mo35890b(SupportSQLiteDatabase cVar, int i, int i2) {
        mo35892a(cVar, i, i2);
    }

    @Override // androidx.p046h.p047a.SupportSQLiteOpenHelper.AbstractC0780a
    /* renamed from: c */
    public void mo35889c(SupportSQLiteDatabase cVar) {
        super.mo35889c(cVar);
        m35888e(cVar);
        this.f8266c.onOpen(cVar);
        this.f8265b = null;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: e */
    private void m35888e(SupportSQLiteDatabase cVar) {
        if (m35885h(cVar)) {
            String str = null;
            Cursor a = cVar.mo37282a(new SimpleSQLiteQuery(RoomMasterTable.f8262e));
            try {
                if (a.moveToFirst()) {
                    str = a.getString(0);
                }
                a.close();
                if (!this.f8267d.equals(str) && !this.f8268e.equals(str)) {
                    throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number.");
                }
            } catch (Throwable th) {
                a.close();
                throw th;
            }
        } else {
            C1084b onValidateSchema = this.f8266c.onValidateSchema(cVar);
            if (onValidateSchema.f8269a) {
                this.f8266c.onPostMigrate(cVar);
                m35887f(cVar);
                return;
            }
            throw new IllegalStateException("Pre-packaged database has an invalid schema: " + onValidateSchema.f8270b);
        }
    }

    /* renamed from: f */
    private void m35887f(SupportSQLiteDatabase cVar) {
        m35886g(cVar);
        cVar.mo37264c(RoomMasterTable.m35894a(this.f8267d));
    }

    /* renamed from: g */
    private void m35886g(SupportSQLiteDatabase cVar) {
        cVar.mo37264c(RoomMasterTable.f8261d);
    }

    /* renamed from: h */
    private static boolean m35885h(SupportSQLiteDatabase cVar) {
        Cursor b = cVar.mo37269b("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z = false;
            if (b.moveToFirst()) {
                if (b.getInt(0) != 0) {
                    z = true;
                }
            }
            return z;
        } finally {
            b.close();
        }
    }

    /* renamed from: i */
    private static boolean m35884i(SupportSQLiteDatabase cVar) {
        Cursor b = cVar.mo37269b("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (b.moveToFirst()) {
                if (b.getInt(0) == 0) {
                    z = true;
                }
            }
            return z;
        } finally {
            b.close();
        }
    }

    /* compiled from: RoomOpenHelper.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: androidx.room.l$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1083a {
        public final int version;

        protected abstract void createAllTables(SupportSQLiteDatabase cVar);

        protected abstract void dropAllTables(SupportSQLiteDatabase cVar);

        protected abstract void onCreate(SupportSQLiteDatabase cVar);

        protected abstract void onOpen(SupportSQLiteDatabase cVar);

        protected void onPostMigrate(SupportSQLiteDatabase cVar) {
        }

        protected void onPreMigrate(SupportSQLiteDatabase cVar) {
        }

        public AbstractC1083a(int i) {
            this.version = i;
        }

        @Deprecated
        protected void validateMigration(SupportSQLiteDatabase cVar) {
            throw new UnsupportedOperationException("validateMigration is deprecated");
        }

        @NonNull
        protected C1084b onValidateSchema(@NonNull SupportSQLiteDatabase cVar) {
            validateMigration(cVar);
            return new C1084b(true, null);
        }
    }

    /* compiled from: RoomOpenHelper.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: androidx.room.l$b */
    /* loaded from: classes.dex */
    public static class C1084b {

        /* renamed from: a */
        public final boolean f8269a;
        @Nullable

        /* renamed from: b */
        public final String f8270b;

        public C1084b(boolean z, @Nullable String str) {
            this.f8269a = z;
            this.f8270b = str;
        }
    }
}
