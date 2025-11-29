package androidx.work.impl.p066b;

import android.database.Cursor;
import androidx.lifecycle.LiveData;
import androidx.p046h.p047a.SupportSQLiteStatement;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.p059c.DBUtil;
import java.util.concurrent.Callable;

/* renamed from: androidx.work.impl.b.f */
/* loaded from: classes.dex */
public final class PreferenceDao_Impl implements PreferenceDao {

    /* renamed from: a */
    private final RoomDatabase f9555a;

    /* renamed from: b */
    private final EntityInsertionAdapter<Preference> f9556b;

    public PreferenceDao_Impl(RoomDatabase roomDatabase) {
        this.f9555a = roomDatabase;
        this.f9556b = new EntityInsertionAdapter<Preference>(roomDatabase) { // from class: androidx.work.impl.b.f.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
            }

            /* renamed from: a */
            public void bind(SupportSQLiteStatement hVar, Preference dVar) {
                if (dVar.f9553a == null) {
                    hVar.mo35874a(1);
                } else {
                    hVar.mo35871a(1, dVar.f9553a);
                }
                if (dVar.f9554b == null) {
                    hVar.mo35874a(2);
                } else {
                    hVar.mo35872a(2, dVar.f9554b.longValue());
                }
            }
        };
    }

    @Override // androidx.work.impl.p066b.PreferenceDao
    /* renamed from: a */
    public void mo34779a(Preference dVar) {
        this.f9555a.assertNotSuspendingTransaction();
        this.f9555a.beginTransaction();
        try {
            this.f9556b.insert((EntityInsertionAdapter<Preference>) dVar);
            this.f9555a.setTransactionSuccessful();
        } finally {
            this.f9555a.endTransaction();
        }
    }

    @Override // androidx.work.impl.p066b.PreferenceDao
    /* renamed from: a */
    public Long mo34777a(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT long_value FROM Preference where `key`=?", 1);
        if (str == null) {
            a.mo35874a(1);
        } else {
            a.mo35871a(1, str);
        }
        this.f9555a.assertNotSuspendingTransaction();
        Long l = null;
        Cursor a2 = DBUtil.m35958a(this.f9555a, a, false, null);
        try {
            if (a2.moveToFirst() && !a2.isNull(0)) {
                l = Long.valueOf(a2.getLong(0));
            }
            return l;
        } finally {
            a2.close();
            a.m35883a();
        }
    }

    @Override // androidx.work.impl.p066b.PreferenceDao
    /* renamed from: b */
    public LiveData<Long> mo34776b(String str) {
        final RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT long_value FROM Preference where `key`=?", 1);
        if (str == null) {
            a.mo35874a(1);
        } else {
            a.mo35871a(1, str);
        }
        return this.f9555a.getInvalidationTracker().m35917a(new String[]{"Preference"}, false, (Callable) new Callable<Long>() { // from class: androidx.work.impl.b.f.2
            /* renamed from: a */
            public Long call() throws Exception {
                Long l = null;
                Cursor a2 = DBUtil.m35958a(PreferenceDao_Impl.this.f9555a, a, false, null);
                try {
                    if (a2.moveToFirst() && !a2.isNull(0)) {
                        l = Long.valueOf(a2.getLong(0));
                    }
                    return l;
                } finally {
                    a2.close();
                }
            }

            protected void finalize() {
                a.m35883a();
            }
        });
    }
}
