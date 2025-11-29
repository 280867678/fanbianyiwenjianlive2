package androidx.room;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.p043h.p044a.SimpleSQLiteQuery;
import androidx.p043h.p044a.SupportSQLiteDatabase;
import androidx.p043h.p044a.SupportSQLiteOpenHelper;
import androidx.room.p055a.Migration;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.room.g */
/* loaded from: classes.dex */
public class RoomOpenHelper extends SupportSQLiteOpenHelper.AbstractC0645a {
    @Nullable

    /* renamed from: b */
    private DatabaseConfiguration f6909b;
    @NonNull

    /* renamed from: c */
    private final AbstractC0927a f6910c;
    @NonNull

    /* renamed from: d */
    private final String f6911d;
    @NonNull

    /* renamed from: e */
    private final String f6912e;

    public RoomOpenHelper(@NonNull DatabaseConfiguration aVar, @NonNull AbstractC0927a aVar2, @NonNull String str, @NonNull String str2) {
        super(aVar2.version);
        this.f6909b = aVar;
        this.f6910c = aVar2;
        this.f6911d = str;
        this.f6912e = str2;
    }

    public RoomOpenHelper(@NonNull DatabaseConfiguration aVar, @NonNull AbstractC0927a aVar2, @NonNull String str) {
        this(aVar, aVar2, "", str);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteOpenHelper.AbstractC0645a
    /* renamed from: a */
    public void mo31895a(SupportSQLiteDatabase cVar) {
        super.mo31895a(cVar);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteOpenHelper.AbstractC0645a
    /* renamed from: b */
    public void mo31893b(SupportSQLiteDatabase cVar) {
        m31889f(cVar);
        this.f6910c.createAllTables(cVar);
        this.f6910c.onCreate(cVar);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteOpenHelper.AbstractC0645a
    /* renamed from: a */
    public void mo31894a(SupportSQLiteDatabase cVar, int i, int i2) {
        boolean z;
        List<Migration> a;
        DatabaseConfiguration aVar = this.f6909b;
        if (aVar == null || (a = aVar.f6827d.m31941a(i, i2)) == null) {
            z = false;
        } else {
            for (Migration aVar2 : a) {
                aVar2.migrate(cVar);
            }
            this.f6910c.validateMigration(cVar);
            m31889f(cVar);
            z = true;
        }
        if (!z) {
            DatabaseConfiguration aVar3 = this.f6909b;
            if (aVar3 == null || aVar3.m31937a(i)) {
                throw new IllegalStateException("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
            }
            this.f6910c.dropAllTables(cVar);
            this.f6910c.createAllTables(cVar);
        }
    }

    @Override // androidx.p043h.p044a.SupportSQLiteOpenHelper.AbstractC0645a
    /* renamed from: b */
    public void mo31892b(SupportSQLiteDatabase cVar, int i, int i2) {
        mo31894a(cVar, i, i2);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteOpenHelper.AbstractC0645a
    /* renamed from: c */
    public void mo31891c(SupportSQLiteDatabase cVar) {
        super.mo31891c(cVar);
        m31890e(cVar);
        this.f6910c.onOpen(cVar);
        this.f6909b = null;
    }

    /* renamed from: e */
    private void m31890e(SupportSQLiteDatabase cVar) {
        String str = null;
        if (m31887h(cVar)) {
            Cursor a = cVar.mo33606a(new SimpleSQLiteQuery(RoomMasterTable.f6906e));
            try {
                if (a.moveToFirst()) {
                    str = a.getString(0);
                }
            } finally {
                a.close();
            }
        }
        if (!this.f6911d.equals(str) && !this.f6912e.equals(str)) {
            throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number.");
        }
    }

    /* renamed from: f */
    private void m31889f(SupportSQLiteDatabase cVar) {
        m31888g(cVar);
        cVar.mo33588c(RoomMasterTable.m31896a(this.f6911d));
    }

    /* renamed from: g */
    private void m31888g(SupportSQLiteDatabase cVar) {
        cVar.mo33588c(RoomMasterTable.f6905d);
    }

    /* renamed from: h */
    private static boolean m31887h(SupportSQLiteDatabase cVar) {
        Cursor b = cVar.mo33593b("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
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

    /* compiled from: RoomOpenHelper.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: androidx.room.g$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0927a {
        public final int version;

        protected abstract void createAllTables(SupportSQLiteDatabase cVar);

        protected abstract void dropAllTables(SupportSQLiteDatabase cVar);

        protected abstract void onCreate(SupportSQLiteDatabase cVar);

        protected abstract void onOpen(SupportSQLiteDatabase cVar);

        protected abstract void validateMigration(SupportSQLiteDatabase cVar);

        public AbstractC0927a(int i) {
            this.version = i;
        }
    }
}
