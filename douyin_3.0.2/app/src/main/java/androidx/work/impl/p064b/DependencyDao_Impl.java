package androidx.work.impl.p064b;

import android.database.Cursor;
import androidx.p043h.p044a.SupportSQLiteStatement;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.work.impl.b.c */
/* loaded from: classes.dex */
public final class DependencyDao_Impl implements DependencyDao {

    /* renamed from: a */
    private final RoomDatabase f8154a;

    /* renamed from: b */
    private final EntityInsertionAdapter f8155b;

    public DependencyDao_Impl(RoomDatabase roomDatabase) {
        this.f8154a = roomDatabase;
        this.f8155b = new EntityInsertionAdapter<Dependency>(roomDatabase) { // from class: androidx.work.impl.b.c.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR IGNORE INTO `Dependency`(`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            }

            /* renamed from: a */
            public void bind(SupportSQLiteStatement hVar, Dependency aVar) {
                if (aVar.f8152a == null) {
                    hVar.mo31877a(1);
                } else {
                    hVar.mo31874a(1, aVar.f8152a);
                }
                if (aVar.f8153b == null) {
                    hVar.mo31877a(2);
                } else {
                    hVar.mo31874a(2, aVar.f8153b);
                }
            }
        };
    }

    @Override // androidx.work.impl.p064b.DependencyDao
    /* renamed from: a */
    public void mo30815a(Dependency aVar) {
        this.f8154a.beginTransaction();
        try {
            this.f8155b.insert((EntityInsertionAdapter) aVar);
            this.f8154a.setTransactionSuccessful();
        } finally {
            this.f8154a.endTransaction();
        }
    }

    @Override // androidx.work.impl.p064b.DependencyDao
    /* renamed from: a */
    public boolean mo30814a(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m31882a("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        if (str == null) {
            a.mo31877a(1);
        } else {
            a.mo31874a(1, str);
        }
        Cursor query = this.f8154a.query(a);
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
            a.m31886a();
        }
    }

    @Override // androidx.work.impl.p064b.DependencyDao
    /* renamed from: b */
    public List<String> mo30813b(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m31882a("SELECT prerequisite_id FROM dependency WHERE work_spec_id=?", 1);
        if (str == null) {
            a.mo31877a(1);
        } else {
            a.mo31874a(1, str);
        }
        Cursor query = this.f8154a.query(a);
        try {
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                arrayList.add(query.getString(0));
            }
            return arrayList;
        } finally {
            query.close();
            a.m31886a();
        }
    }

    @Override // androidx.work.impl.p064b.DependencyDao
    /* renamed from: c */
    public List<String> mo30812c(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m31882a("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            a.mo31877a(1);
        } else {
            a.mo31874a(1, str);
        }
        Cursor query = this.f8154a.query(a);
        try {
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                arrayList.add(query.getString(0));
            }
            return arrayList;
        } finally {
            query.close();
            a.m31886a();
        }
    }

    @Override // androidx.work.impl.p064b.DependencyDao
    /* renamed from: d */
    public boolean mo30811d(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m31882a("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            a.mo31877a(1);
        } else {
            a.mo31874a(1, str);
        }
        Cursor query = this.f8154a.query(a);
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
            a.m31886a();
        }
    }
}
