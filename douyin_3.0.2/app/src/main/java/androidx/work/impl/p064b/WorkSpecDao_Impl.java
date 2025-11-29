package androidx.work.impl.p064b;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.lifecycle.ComputableLiveData;
import androidx.lifecycle.LiveData;
import androidx.p013b.ArrayMap;
import androidx.p043h.p044a.SupportSQLiteStatement;
import androidx.room.EntityInsertionAdapter;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.p057c.StringUtil;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.WorkInfo;
import androidx.work.impl.p064b.WorkSpec;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* renamed from: androidx.work.impl.b.l */
/* loaded from: classes.dex */
public final class WorkSpecDao_Impl implements WorkSpecDao {

    /* renamed from: a */
    private final RoomDatabase f8194a;

    /* renamed from: b */
    private final EntityInsertionAdapter f8195b;

    /* renamed from: c */
    private final SharedSQLiteStatement f8196c;

    /* renamed from: d */
    private final SharedSQLiteStatement f8197d;

    /* renamed from: e */
    private final SharedSQLiteStatement f8198e;

    /* renamed from: f */
    private final SharedSQLiteStatement f8199f;

    /* renamed from: g */
    private final SharedSQLiteStatement f8200g;

    /* renamed from: h */
    private final SharedSQLiteStatement f8201h;

    /* renamed from: i */
    private final SharedSQLiteStatement f8202i;

    /* renamed from: j */
    private final SharedSQLiteStatement f8203j;

    public WorkSpecDao_Impl(RoomDatabase roomDatabase) {
        this.f8194a = roomDatabase;
        this.f8195b = new EntityInsertionAdapter<WorkSpec>(roomDatabase) { // from class: androidx.work.impl.b.l.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR IGNORE INTO `WorkSpec`(`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* renamed from: a */
            public void bind(SupportSQLiteStatement hVar, WorkSpec jVar) {
                if (jVar.f8172b == null) {
                    hVar.mo31877a(1);
                } else {
                    hVar.mo31874a(1, jVar.f8172b);
                }
                hVar.mo31875a(2, WorkTypeConverters.m30750a(jVar.f8173c));
                if (jVar.f8174d == null) {
                    hVar.mo31877a(3);
                } else {
                    hVar.mo31874a(3, jVar.f8174d);
                }
                if (jVar.f8175e == null) {
                    hVar.mo31877a(4);
                } else {
                    hVar.mo31874a(4, jVar.f8175e);
                }
                byte[] a = Data.m30938a(jVar.f8176f);
                if (a == null) {
                    hVar.mo31877a(5);
                } else {
                    hVar.mo31873a(5, a);
                }
                byte[] a2 = Data.m30938a(jVar.f8177g);
                if (a2 == null) {
                    hVar.mo31877a(6);
                } else {
                    hVar.mo31873a(6, a2);
                }
                hVar.mo31875a(7, jVar.f8178h);
                hVar.mo31875a(8, jVar.f8179i);
                hVar.mo31875a(9, jVar.f8180j);
                hVar.mo31875a(10, jVar.f8182l);
                hVar.mo31875a(11, WorkTypeConverters.m30752a(jVar.f8183m));
                hVar.mo31875a(12, jVar.f8184n);
                hVar.mo31875a(13, jVar.f8185o);
                hVar.mo31875a(14, jVar.f8186p);
                hVar.mo31875a(15, jVar.f8187q);
                Constraints bVar = jVar.f8181k;
                if (bVar != null) {
                    hVar.mo31875a(16, WorkTypeConverters.m30751a(bVar.m30972a()));
                    hVar.mo31875a(17, bVar.m30967b() ? 1L : 0L);
                    hVar.mo31875a(18, bVar.m30964c() ? 1L : 0L);
                    hVar.mo31875a(19, bVar.m30962d() ? 1L : 0L);
                    hVar.mo31875a(20, bVar.m30960e() ? 1L : 0L);
                    hVar.mo31875a(21, bVar.m30959f());
                    hVar.mo31875a(22, bVar.m30958g());
                    byte[] a3 = WorkTypeConverters.m30749a(bVar.m30957h());
                    if (a3 == null) {
                        hVar.mo31877a(23);
                    } else {
                        hVar.mo31873a(23, a3);
                    }
                } else {
                    hVar.mo31877a(16);
                    hVar.mo31877a(17);
                    hVar.mo31877a(18);
                    hVar.mo31877a(19);
                    hVar.mo31877a(20);
                    hVar.mo31877a(21);
                    hVar.mo31877a(22);
                    hVar.mo31877a(23);
                }
            }
        };
        this.f8196c = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.b.l.5
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM workspec WHERE id=?";
            }
        };
        this.f8197d = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.b.l.6
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET output=? WHERE id=?";
            }
        };
        this.f8198e = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.b.l.7
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET period_start_time=? WHERE id=?";
            }
        };
        this.f8199f = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.b.l.8
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
            }
        };
        this.f8200g = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.b.l.9
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
            }
        };
        this.f8201h = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.b.l.10
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
            }
        };
        this.f8202i = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.b.l.11
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
            }
        };
        this.f8203j = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.b.l.12
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
            }
        };
    }

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: a */
    public void mo30789a(WorkSpec jVar) {
        this.f8194a.beginTransaction();
        try {
            this.f8195b.insert((EntityInsertionAdapter) jVar);
            this.f8194a.setTransactionSuccessful();
        } finally {
            this.f8194a.endTransaction();
        }
    }

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: a */
    public void mo30786a(String str) {
        SupportSQLiteStatement acquire = this.f8196c.acquire();
        this.f8194a.beginTransaction();
        try {
            if (str == null) {
                acquire.mo31877a(1);
            } else {
                acquire.mo31874a(1, str);
            }
            acquire.mo33547b();
            this.f8194a.setTransactionSuccessful();
        } finally {
            this.f8194a.endTransaction();
            this.f8196c.release(acquire);
        }
    }

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: a */
    public void mo30784a(String str, Data dVar) {
        SupportSQLiteStatement acquire = this.f8197d.acquire();
        this.f8194a.beginTransaction();
        try {
            byte[] a = Data.m30938a(dVar);
            if (a == null) {
                acquire.mo31877a(1);
            } else {
                acquire.mo31873a(1, a);
            }
            if (str == null) {
                acquire.mo31877a(2);
            } else {
                acquire.mo31874a(2, str);
            }
            acquire.mo33547b();
            this.f8194a.setTransactionSuccessful();
        } finally {
            this.f8194a.endTransaction();
            this.f8197d.release(acquire);
        }
    }

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: a */
    public void mo30785a(String str, long j) {
        SupportSQLiteStatement acquire = this.f8198e.acquire();
        this.f8194a.beginTransaction();
        try {
            acquire.mo31875a(1, j);
            if (str == null) {
                acquire.mo31877a(2);
            } else {
                acquire.mo31874a(2, str);
            }
            acquire.mo33547b();
            this.f8194a.setTransactionSuccessful();
        } finally {
            this.f8194a.endTransaction();
            this.f8198e.release(acquire);
        }
    }

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: d */
    public int mo30774d(String str) {
        SupportSQLiteStatement acquire = this.f8199f.acquire();
        this.f8194a.beginTransaction();
        try {
            if (str == null) {
                acquire.mo31877a(1);
            } else {
                acquire.mo31874a(1, str);
            }
            int b = acquire.mo33547b();
            this.f8194a.setTransactionSuccessful();
            return b;
        } finally {
            this.f8194a.endTransaction();
            this.f8199f.release(acquire);
        }
    }

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: e */
    public int mo30772e(String str) {
        SupportSQLiteStatement acquire = this.f8200g.acquire();
        this.f8194a.beginTransaction();
        try {
            if (str == null) {
                acquire.mo31877a(1);
            } else {
                acquire.mo31874a(1, str);
            }
            int b = acquire.mo33547b();
            this.f8194a.setTransactionSuccessful();
            return b;
        } finally {
            this.f8194a.endTransaction();
            this.f8200g.release(acquire);
        }
    }

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: b */
    public int mo30780b(String str, long j) {
        SupportSQLiteStatement acquire = this.f8201h.acquire();
        this.f8194a.beginTransaction();
        try {
            acquire.mo31875a(1, j);
            if (str == null) {
                acquire.mo31877a(2);
            } else {
                acquire.mo31874a(2, str);
            }
            int b = acquire.mo33547b();
            this.f8194a.setTransactionSuccessful();
            return b;
        } finally {
            this.f8194a.endTransaction();
            this.f8201h.release(acquire);
        }
    }

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: c */
    public int mo30778c() {
        SupportSQLiteStatement acquire = this.f8202i.acquire();
        this.f8194a.beginTransaction();
        try {
            int b = acquire.mo33547b();
            this.f8194a.setTransactionSuccessful();
            return b;
        } finally {
            this.f8194a.endTransaction();
            this.f8202i.release(acquire);
        }
    }

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: f */
    public void mo30771f() {
        SupportSQLiteStatement acquire = this.f8203j.acquire();
        this.f8194a.beginTransaction();
        try {
            acquire.mo33547b();
            this.f8194a.setTransactionSuccessful();
        } finally {
            this.f8194a.endTransaction();
            this.f8203j.release(acquire);
        }
    }

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: b */
    public WorkSpec mo30781b(String str) {
        WorkSpecDao_Impl lVar;
        RoomSQLiteQuery hVar;
        Throwable th;
        WorkSpec jVar;
        RoomSQLiteQuery a = RoomSQLiteQuery.m31882a("SELECT * FROM workspec WHERE id=?", 1);
        if (str == null) {
            a.mo31877a(1);
            lVar = this;
        } else {
            a.mo31874a(1, str);
            lVar = this;
        }
        Cursor query = lVar.f8194a.query(a);
        try {
            int columnIndexOrThrow = query.getColumnIndexOrThrow("id");
            int columnIndexOrThrow2 = query.getColumnIndexOrThrow("state");
            int columnIndexOrThrow3 = query.getColumnIndexOrThrow("worker_class_name");
            int columnIndexOrThrow4 = query.getColumnIndexOrThrow("input_merger_class_name");
            int columnIndexOrThrow5 = query.getColumnIndexOrThrow("input");
            int columnIndexOrThrow6 = query.getColumnIndexOrThrow("output");
            int columnIndexOrThrow7 = query.getColumnIndexOrThrow("initial_delay");
            int columnIndexOrThrow8 = query.getColumnIndexOrThrow("interval_duration");
            int columnIndexOrThrow9 = query.getColumnIndexOrThrow("flex_duration");
            int columnIndexOrThrow10 = query.getColumnIndexOrThrow("run_attempt_count");
            int columnIndexOrThrow11 = query.getColumnIndexOrThrow("backoff_policy");
            int columnIndexOrThrow12 = query.getColumnIndexOrThrow("backoff_delay_duration");
            int columnIndexOrThrow13 = query.getColumnIndexOrThrow("period_start_time");
            int columnIndexOrThrow14 = query.getColumnIndexOrThrow("minimum_retention_duration");
            hVar = a;
            try {
                int columnIndexOrThrow15 = query.getColumnIndexOrThrow("schedule_requested_at");
                int columnIndexOrThrow16 = query.getColumnIndexOrThrow("required_network_type");
                int columnIndexOrThrow17 = query.getColumnIndexOrThrow("requires_charging");
                int columnIndexOrThrow18 = query.getColumnIndexOrThrow("requires_device_idle");
                int columnIndexOrThrow19 = query.getColumnIndexOrThrow("requires_battery_not_low");
                int columnIndexOrThrow20 = query.getColumnIndexOrThrow("requires_storage_not_low");
                int columnIndexOrThrow21 = query.getColumnIndexOrThrow("trigger_content_update_delay");
                int columnIndexOrThrow22 = query.getColumnIndexOrThrow("trigger_max_content_delay");
                int columnIndexOrThrow23 = query.getColumnIndexOrThrow("content_uri_triggers");
                if (query.moveToFirst()) {
                    String string = query.getString(columnIndexOrThrow);
                    String string2 = query.getString(columnIndexOrThrow3);
                    Constraints bVar = new Constraints();
                    bVar.m30970a(WorkTypeConverters.m30746c(query.getInt(columnIndexOrThrow16)));
                    int i = query.getInt(columnIndexOrThrow17);
                    boolean z = false;
                    bVar.m30968a(i != 0);
                    bVar.m30965b(query.getInt(columnIndexOrThrow18) != 0);
                    bVar.m30963c(query.getInt(columnIndexOrThrow19) != 0);
                    if (query.getInt(columnIndexOrThrow20) != 0) {
                        z = true;
                    }
                    bVar.m30961d(z);
                    bVar.m30971a(query.getLong(columnIndexOrThrow21));
                    bVar.m30966b(query.getLong(columnIndexOrThrow22));
                    bVar.m30969a(WorkTypeConverters.m30748a(query.getBlob(columnIndexOrThrow23)));
                    jVar = new WorkSpec(string, string2);
                    jVar.f8173c = WorkTypeConverters.m30753a(query.getInt(columnIndexOrThrow2));
                    jVar.f8175e = query.getString(columnIndexOrThrow4);
                    jVar.f8176f = Data.m30931a(query.getBlob(columnIndexOrThrow5));
                    jVar.f8177g = Data.m30931a(query.getBlob(columnIndexOrThrow6));
                    jVar.f8178h = query.getLong(columnIndexOrThrow7);
                    jVar.f8179i = query.getLong(columnIndexOrThrow8);
                    jVar.f8180j = query.getLong(columnIndexOrThrow9);
                    jVar.f8182l = query.getInt(columnIndexOrThrow10);
                    jVar.f8183m = WorkTypeConverters.m30747b(query.getInt(columnIndexOrThrow11));
                    jVar.f8184n = query.getLong(columnIndexOrThrow12);
                    jVar.f8185o = query.getLong(columnIndexOrThrow13);
                    jVar.f8186p = query.getLong(columnIndexOrThrow14);
                    jVar.f8187q = query.getLong(columnIndexOrThrow15);
                    jVar.f8181k = bVar;
                } else {
                    jVar = null;
                }
                query.close();
                hVar.m31886a();
                return jVar;
            } catch (Throwable th2) {
                th = th2;
                query.close();
                hVar.m31886a();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            hVar = a;
        }
    }

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: a */
    public WorkSpec[] mo30783a(List<String> list) {
        RoomSQLiteQuery hVar;
        Throwable th;
        StringBuilder a = StringUtil.m31930a();
        a.append("SELECT * FROM workspec WHERE id IN (");
        int size = list.size();
        StringUtil.m31928a(a, size);
        a.append(")");
        RoomSQLiteQuery a2 = RoomSQLiteQuery.m31882a(a.toString(), size + 0);
        int i = 1;
        for (String str : list) {
            if (str == null) {
                a2.mo31877a(i);
            } else {
                a2.mo31874a(i, str);
            }
            i++;
        }
        Cursor query = this.f8194a.query(a2);
        try {
            int columnIndexOrThrow = query.getColumnIndexOrThrow("id");
            int columnIndexOrThrow2 = query.getColumnIndexOrThrow("state");
            int columnIndexOrThrow3 = query.getColumnIndexOrThrow("worker_class_name");
            int columnIndexOrThrow4 = query.getColumnIndexOrThrow("input_merger_class_name");
            int columnIndexOrThrow5 = query.getColumnIndexOrThrow("input");
            int columnIndexOrThrow6 = query.getColumnIndexOrThrow("output");
            int columnIndexOrThrow7 = query.getColumnIndexOrThrow("initial_delay");
            int columnIndexOrThrow8 = query.getColumnIndexOrThrow("interval_duration");
            int columnIndexOrThrow9 = query.getColumnIndexOrThrow("flex_duration");
            int columnIndexOrThrow10 = query.getColumnIndexOrThrow("run_attempt_count");
            int columnIndexOrThrow11 = query.getColumnIndexOrThrow("backoff_policy");
            int columnIndexOrThrow12 = query.getColumnIndexOrThrow("backoff_delay_duration");
            int columnIndexOrThrow13 = query.getColumnIndexOrThrow("period_start_time");
            int columnIndexOrThrow14 = query.getColumnIndexOrThrow("minimum_retention_duration");
            hVar = a2;
            try {
                int columnIndexOrThrow15 = query.getColumnIndexOrThrow("schedule_requested_at");
                int columnIndexOrThrow16 = query.getColumnIndexOrThrow("required_network_type");
                int i2 = columnIndexOrThrow14;
                int columnIndexOrThrow17 = query.getColumnIndexOrThrow("requires_charging");
                int i3 = columnIndexOrThrow13;
                int columnIndexOrThrow18 = query.getColumnIndexOrThrow("requires_device_idle");
                int i4 = columnIndexOrThrow12;
                int columnIndexOrThrow19 = query.getColumnIndexOrThrow("requires_battery_not_low");
                int i5 = columnIndexOrThrow11;
                int columnIndexOrThrow20 = query.getColumnIndexOrThrow("requires_storage_not_low");
                int i6 = columnIndexOrThrow10;
                int columnIndexOrThrow21 = query.getColumnIndexOrThrow("trigger_content_update_delay");
                int i7 = columnIndexOrThrow9;
                int columnIndexOrThrow22 = query.getColumnIndexOrThrow("trigger_max_content_delay");
                int i8 = columnIndexOrThrow8;
                int columnIndexOrThrow23 = query.getColumnIndexOrThrow("content_uri_triggers");
                int i9 = columnIndexOrThrow7;
                WorkSpec[] jVarArr = new WorkSpec[query.getCount()];
                int i10 = 0;
                while (query.moveToNext()) {
                    String string = query.getString(columnIndexOrThrow);
                    String string2 = query.getString(columnIndexOrThrow3);
                    Constraints bVar = new Constraints();
                    bVar.m30970a(WorkTypeConverters.m30746c(query.getInt(columnIndexOrThrow16)));
                    bVar.m30968a(query.getInt(columnIndexOrThrow17) != 0);
                    bVar.m30965b(query.getInt(columnIndexOrThrow18) != 0);
                    bVar.m30963c(query.getInt(columnIndexOrThrow19) != 0);
                    bVar.m30961d(query.getInt(columnIndexOrThrow20) != 0);
                    bVar.m30971a(query.getLong(columnIndexOrThrow21));
                    bVar.m30966b(query.getLong(columnIndexOrThrow22));
                    bVar.m30969a(WorkTypeConverters.m30748a(query.getBlob(columnIndexOrThrow23)));
                    WorkSpec jVar = new WorkSpec(string, string2);
                    jVar.f8173c = WorkTypeConverters.m30753a(query.getInt(columnIndexOrThrow2));
                    jVar.f8175e = query.getString(columnIndexOrThrow4);
                    jVar.f8176f = Data.m30931a(query.getBlob(columnIndexOrThrow5));
                    jVar.f8177g = Data.m30931a(query.getBlob(columnIndexOrThrow6));
                    jVar.f8178h = query.getLong(i9);
                    jVar.f8179i = query.getLong(i8);
                    jVar.f8180j = query.getLong(i7);
                    jVar.f8182l = query.getInt(i6);
                    i9 = i9;
                    jVar.f8183m = WorkTypeConverters.m30747b(query.getInt(i5));
                    jVar.f8184n = query.getLong(i4);
                    jVar.f8185o = query.getLong(i3);
                    i6 = i6;
                    jVar.f8186p = query.getLong(i2);
                    i2 = i2;
                    jVar.f8187q = query.getLong(columnIndexOrThrow15);
                    jVar.f8181k = bVar;
                    jVarArr[i10] = jVar;
                    i10++;
                    columnIndexOrThrow15 = columnIndexOrThrow15;
                    columnIndexOrThrow18 = columnIndexOrThrow18;
                    columnIndexOrThrow4 = columnIndexOrThrow4;
                    jVarArr = jVarArr;
                    columnIndexOrThrow3 = columnIndexOrThrow3;
                    columnIndexOrThrow19 = columnIndexOrThrow19;
                    columnIndexOrThrow16 = columnIndexOrThrow16;
                    i3 = i3;
                    columnIndexOrThrow5 = columnIndexOrThrow5;
                    i7 = i7;
                    i5 = i5;
                    columnIndexOrThrow17 = columnIndexOrThrow17;
                    i8 = i8;
                    i4 = i4;
                    columnIndexOrThrow = columnIndexOrThrow;
                }
                query.close();
                hVar.m31886a();
                return jVarArr;
            } catch (Throwable th2) {
                th = th2;
                query.close();
                hVar.m31886a();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            hVar = a2;
        }
    }

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: c */
    public List<WorkSpec.C1139a> mo30777c(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m31882a("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            a.mo31877a(1);
        } else {
            a.mo31874a(1, str);
        }
        Cursor query = this.f8194a.query(a);
        try {
            int columnIndexOrThrow = query.getColumnIndexOrThrow("id");
            int columnIndexOrThrow2 = query.getColumnIndexOrThrow("state");
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                WorkSpec.C1139a aVar = new WorkSpec.C1139a();
                aVar.f8188a = query.getString(columnIndexOrThrow);
                aVar.f8189b = WorkTypeConverters.m30753a(query.getInt(columnIndexOrThrow2));
                arrayList.add(aVar);
            }
            return arrayList;
        } finally {
            query.close();
            a.m31886a();
        }
    }

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: a */
    public List<String> mo30793a() {
        RoomSQLiteQuery a = RoomSQLiteQuery.m31882a("SELECT id FROM workspec", 0);
        Cursor query = this.f8194a.query(a);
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

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: f */
    public WorkInfo.State mo30770f(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m31882a("SELECT state FROM workspec WHERE id=?", 1);
        if (str == null) {
            a.mo31877a(1);
        } else {
            a.mo31874a(1, str);
        }
        Cursor query = this.f8194a.query(a);
        try {
            return query.moveToFirst() ? WorkTypeConverters.m30753a(query.getInt(0)) : null;
        } finally {
            query.close();
            a.m31886a();
        }
    }

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: g */
    public WorkSpec.C1140b mo30769g(String str) {
        WorkSpec.C1140b bVar;
        RoomSQLiteQuery a = RoomSQLiteQuery.m31882a("SELECT id, state, output FROM workspec WHERE id=?", 1);
        if (str == null) {
            a.mo31877a(1);
        } else {
            a.mo31874a(1, str);
        }
        this.f8194a.beginTransaction();
        try {
            Cursor query = this.f8194a.query(a);
            ArrayMap<String, ArrayList<String>> aVar = new ArrayMap<>();
            int columnIndexOrThrow = query.getColumnIndexOrThrow("id");
            int columnIndexOrThrow2 = query.getColumnIndexOrThrow("state");
            int columnIndexOrThrow3 = query.getColumnIndexOrThrow("output");
            if (query.moveToFirst()) {
                bVar = new WorkSpec.C1140b();
                bVar.f8190a = query.getString(columnIndexOrThrow);
                bVar.f8191b = WorkTypeConverters.m30753a(query.getInt(columnIndexOrThrow2));
                bVar.f8192c = Data.m30931a(query.getBlob(columnIndexOrThrow3));
                if (!query.isNull(columnIndexOrThrow)) {
                    String string = query.getString(columnIndexOrThrow);
                    ArrayList<String> arrayList = aVar.get(string);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        aVar.put(string, arrayList);
                    }
                    bVar.f8193d = arrayList;
                }
            } else {
                bVar = null;
            }
            m30791a(aVar);
            this.f8194a.setTransactionSuccessful();
            query.close();
            a.m31886a();
            return bVar;
        } finally {
            this.f8194a.endTransaction();
        }
    }

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: b */
    public List<WorkSpec.C1140b> mo30779b(List<String> list) {
        StringBuilder a = StringUtil.m31930a();
        a.append("SELECT id, state, output FROM workspec WHERE id IN (");
        int size = list.size();
        StringUtil.m31928a(a, size);
        a.append(")");
        RoomSQLiteQuery a2 = RoomSQLiteQuery.m31882a(a.toString(), size + 0);
        int i = 1;
        for (String str : list) {
            if (str == null) {
                a2.mo31877a(i);
            } else {
                a2.mo31874a(i, str);
            }
            i++;
        }
        this.f8194a.beginTransaction();
        try {
            Cursor query = this.f8194a.query(a2);
            ArrayMap<String, ArrayList<String>> aVar = new ArrayMap<>();
            int columnIndexOrThrow = query.getColumnIndexOrThrow("id");
            int columnIndexOrThrow2 = query.getColumnIndexOrThrow("state");
            int columnIndexOrThrow3 = query.getColumnIndexOrThrow("output");
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                WorkSpec.C1140b bVar = new WorkSpec.C1140b();
                bVar.f8190a = query.getString(columnIndexOrThrow);
                bVar.f8191b = WorkTypeConverters.m30753a(query.getInt(columnIndexOrThrow2));
                bVar.f8192c = Data.m30931a(query.getBlob(columnIndexOrThrow3));
                if (!query.isNull(columnIndexOrThrow)) {
                    String string = query.getString(columnIndexOrThrow);
                    ArrayList<String> arrayList2 = aVar.get(string);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                        aVar.put(string, arrayList2);
                    }
                    bVar.f8193d = arrayList2;
                }
                arrayList.add(bVar);
            }
            m30791a(aVar);
            this.f8194a.setTransactionSuccessful();
            query.close();
            a2.m31886a();
            return arrayList;
        } finally {
            this.f8194a.endTransaction();
        }
    }

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: c */
    public LiveData<List<WorkSpec.C1140b>> mo30776c(List<String> list) {
        StringBuilder a = StringUtil.m31930a();
        a.append("SELECT id, state, output FROM workspec WHERE id IN (");
        int size = list.size();
        StringUtil.m31928a(a, size);
        a.append(")");
        final RoomSQLiteQuery a2 = RoomSQLiteQuery.m31882a(a.toString(), size + 0);
        int i = 1;
        for (String str : list) {
            if (str == null) {
                a2.mo31877a(i);
            } else {
                a2.mo31874a(i, str);
            }
            i++;
        }
        return new ComputableLiveData<List<WorkSpec.C1140b>>(this.f8194a.getQueryExecutor()) { // from class: androidx.work.impl.b.l.2

            /* renamed from: c */
            private InvalidationTracker.AbstractC0924b f8210c;

            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public List<WorkSpec.C1140b> compute() {
                if (this.f8210c == null) {
                    this.f8210c = new InvalidationTracker.AbstractC0924b("WorkTag", "workspec") { // from class: androidx.work.impl.b.l.2.1
                        @Override // androidx.room.InvalidationTracker.AbstractC0924b
                        public void onInvalidated(@NonNull Set<String> set) {
                            invalidate();
                        }
                    };
                    WorkSpecDao_Impl.this.f8194a.getInvalidationTracker().m31909b(this.f8210c);
                }
                WorkSpecDao_Impl.this.f8194a.beginTransaction();
                try {
                    Cursor query = WorkSpecDao_Impl.this.f8194a.query(a2);
                    ArrayMap aVar = new ArrayMap();
                    int columnIndexOrThrow = query.getColumnIndexOrThrow("id");
                    int columnIndexOrThrow2 = query.getColumnIndexOrThrow("state");
                    int columnIndexOrThrow3 = query.getColumnIndexOrThrow("output");
                    ArrayList arrayList = new ArrayList(query.getCount());
                    while (query.moveToNext()) {
                        WorkSpec.C1140b bVar = new WorkSpec.C1140b();
                        bVar.f8190a = query.getString(columnIndexOrThrow);
                        bVar.f8191b = WorkTypeConverters.m30753a(query.getInt(columnIndexOrThrow2));
                        bVar.f8192c = Data.m30931a(query.getBlob(columnIndexOrThrow3));
                        if (!query.isNull(columnIndexOrThrow)) {
                            String string = query.getString(columnIndexOrThrow);
                            ArrayList arrayList2 = (ArrayList) aVar.get(string);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                aVar.put(string, arrayList2);
                            }
                            bVar.f8193d = arrayList2;
                        }
                        arrayList.add(bVar);
                    }
                    WorkSpecDao_Impl.this.m30791a(aVar);
                    WorkSpecDao_Impl.this.f8194a.setTransactionSuccessful();
                    query.close();
                    return arrayList;
                } finally {
                    WorkSpecDao_Impl.this.f8194a.endTransaction();
                }
            }

            protected void finalize() {
                a2.m31886a();
            }
        }.getLiveData();
    }

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: h */
    public List<WorkSpec.C1140b> mo30768h(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m31882a("SELECT id, state, output FROM workspec WHERE id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            a.mo31877a(1);
        } else {
            a.mo31874a(1, str);
        }
        this.f8194a.beginTransaction();
        try {
            Cursor query = this.f8194a.query(a);
            ArrayMap<String, ArrayList<String>> aVar = new ArrayMap<>();
            int columnIndexOrThrow = query.getColumnIndexOrThrow("id");
            int columnIndexOrThrow2 = query.getColumnIndexOrThrow("state");
            int columnIndexOrThrow3 = query.getColumnIndexOrThrow("output");
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                WorkSpec.C1140b bVar = new WorkSpec.C1140b();
                bVar.f8190a = query.getString(columnIndexOrThrow);
                bVar.f8191b = WorkTypeConverters.m30753a(query.getInt(columnIndexOrThrow2));
                bVar.f8192c = Data.m30931a(query.getBlob(columnIndexOrThrow3));
                if (!query.isNull(columnIndexOrThrow)) {
                    String string = query.getString(columnIndexOrThrow);
                    ArrayList<String> arrayList2 = aVar.get(string);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                        aVar.put(string, arrayList2);
                    }
                    bVar.f8193d = arrayList2;
                }
                arrayList.add(bVar);
            }
            m30791a(aVar);
            this.f8194a.setTransactionSuccessful();
            query.close();
            a.m31886a();
            return arrayList;
        } finally {
            this.f8194a.endTransaction();
        }
    }

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: i */
    public LiveData<List<WorkSpec.C1140b>> mo30767i(String str) {
        final RoomSQLiteQuery a = RoomSQLiteQuery.m31882a("SELECT id, state, output FROM workspec WHERE id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            a.mo31877a(1);
        } else {
            a.mo31874a(1, str);
        }
        return new ComputableLiveData<List<WorkSpec.C1140b>>(this.f8194a.getQueryExecutor()) { // from class: androidx.work.impl.b.l.3

            /* renamed from: c */
            private InvalidationTracker.AbstractC0924b f8214c;

            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public List<WorkSpec.C1140b> compute() {
                if (this.f8214c == null) {
                    this.f8214c = new InvalidationTracker.AbstractC0924b("WorkTag", "workspec", "worktag") { // from class: androidx.work.impl.b.l.3.1
                        @Override // androidx.room.InvalidationTracker.AbstractC0924b
                        public void onInvalidated(@NonNull Set<String> set) {
                            invalidate();
                        }
                    };
                    WorkSpecDao_Impl.this.f8194a.getInvalidationTracker().m31909b(this.f8214c);
                }
                WorkSpecDao_Impl.this.f8194a.beginTransaction();
                try {
                    Cursor query = WorkSpecDao_Impl.this.f8194a.query(a);
                    ArrayMap aVar = new ArrayMap();
                    int columnIndexOrThrow = query.getColumnIndexOrThrow("id");
                    int columnIndexOrThrow2 = query.getColumnIndexOrThrow("state");
                    int columnIndexOrThrow3 = query.getColumnIndexOrThrow("output");
                    ArrayList arrayList = new ArrayList(query.getCount());
                    while (query.moveToNext()) {
                        WorkSpec.C1140b bVar = new WorkSpec.C1140b();
                        bVar.f8190a = query.getString(columnIndexOrThrow);
                        bVar.f8191b = WorkTypeConverters.m30753a(query.getInt(columnIndexOrThrow2));
                        bVar.f8192c = Data.m30931a(query.getBlob(columnIndexOrThrow3));
                        if (!query.isNull(columnIndexOrThrow)) {
                            String string = query.getString(columnIndexOrThrow);
                            ArrayList arrayList2 = (ArrayList) aVar.get(string);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                aVar.put(string, arrayList2);
                            }
                            bVar.f8193d = arrayList2;
                        }
                        arrayList.add(bVar);
                    }
                    WorkSpecDao_Impl.this.m30791a(aVar);
                    WorkSpecDao_Impl.this.f8194a.setTransactionSuccessful();
                    query.close();
                    return arrayList;
                } finally {
                    WorkSpecDao_Impl.this.f8194a.endTransaction();
                }
            }

            protected void finalize() {
                a.m31886a();
            }
        }.getLiveData();
    }

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: j */
    public List<WorkSpec.C1140b> mo30766j(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m31882a("SELECT id, state, output FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            a.mo31877a(1);
        } else {
            a.mo31874a(1, str);
        }
        this.f8194a.beginTransaction();
        try {
            Cursor query = this.f8194a.query(a);
            ArrayMap<String, ArrayList<String>> aVar = new ArrayMap<>();
            int columnIndexOrThrow = query.getColumnIndexOrThrow("id");
            int columnIndexOrThrow2 = query.getColumnIndexOrThrow("state");
            int columnIndexOrThrow3 = query.getColumnIndexOrThrow("output");
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                WorkSpec.C1140b bVar = new WorkSpec.C1140b();
                bVar.f8190a = query.getString(columnIndexOrThrow);
                bVar.f8191b = WorkTypeConverters.m30753a(query.getInt(columnIndexOrThrow2));
                bVar.f8192c = Data.m30931a(query.getBlob(columnIndexOrThrow3));
                if (!query.isNull(columnIndexOrThrow)) {
                    String string = query.getString(columnIndexOrThrow);
                    ArrayList<String> arrayList2 = aVar.get(string);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                        aVar.put(string, arrayList2);
                    }
                    bVar.f8193d = arrayList2;
                }
                arrayList.add(bVar);
            }
            m30791a(aVar);
            this.f8194a.setTransactionSuccessful();
            query.close();
            a.m31886a();
            return arrayList;
        } finally {
            this.f8194a.endTransaction();
        }
    }

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: k */
    public LiveData<List<WorkSpec.C1140b>> mo30765k(String str) {
        final RoomSQLiteQuery a = RoomSQLiteQuery.m31882a("SELECT id, state, output FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            a.mo31877a(1);
        } else {
            a.mo31874a(1, str);
        }
        return new ComputableLiveData<List<WorkSpec.C1140b>>(this.f8194a.getQueryExecutor()) { // from class: androidx.work.impl.b.l.4

            /* renamed from: c */
            private InvalidationTracker.AbstractC0924b f8218c;

            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public List<WorkSpec.C1140b> compute() {
                if (this.f8218c == null) {
                    this.f8218c = new InvalidationTracker.AbstractC0924b("WorkTag", "workspec", "workname") { // from class: androidx.work.impl.b.l.4.1
                        @Override // androidx.room.InvalidationTracker.AbstractC0924b
                        public void onInvalidated(@NonNull Set<String> set) {
                            invalidate();
                        }
                    };
                    WorkSpecDao_Impl.this.f8194a.getInvalidationTracker().m31909b(this.f8218c);
                }
                WorkSpecDao_Impl.this.f8194a.beginTransaction();
                try {
                    Cursor query = WorkSpecDao_Impl.this.f8194a.query(a);
                    ArrayMap aVar = new ArrayMap();
                    int columnIndexOrThrow = query.getColumnIndexOrThrow("id");
                    int columnIndexOrThrow2 = query.getColumnIndexOrThrow("state");
                    int columnIndexOrThrow3 = query.getColumnIndexOrThrow("output");
                    ArrayList arrayList = new ArrayList(query.getCount());
                    while (query.moveToNext()) {
                        WorkSpec.C1140b bVar = new WorkSpec.C1140b();
                        bVar.f8190a = query.getString(columnIndexOrThrow);
                        bVar.f8191b = WorkTypeConverters.m30753a(query.getInt(columnIndexOrThrow2));
                        bVar.f8192c = Data.m30931a(query.getBlob(columnIndexOrThrow3));
                        if (!query.isNull(columnIndexOrThrow)) {
                            String string = query.getString(columnIndexOrThrow);
                            ArrayList arrayList2 = (ArrayList) aVar.get(string);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                aVar.put(string, arrayList2);
                            }
                            bVar.f8193d = arrayList2;
                        }
                        arrayList.add(bVar);
                    }
                    WorkSpecDao_Impl.this.m30791a(aVar);
                    WorkSpecDao_Impl.this.f8194a.setTransactionSuccessful();
                    query.close();
                    return arrayList;
                } finally {
                    WorkSpecDao_Impl.this.f8194a.endTransaction();
                }
            }

            protected void finalize() {
                a.m31886a();
            }
        }.getLiveData();
    }

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: l */
    public List<Data> mo30764l(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m31882a("SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        if (str == null) {
            a.mo31877a(1);
        } else {
            a.mo31874a(1, str);
        }
        Cursor query = this.f8194a.query(a);
        try {
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                arrayList.add(Data.m30931a(query.getBlob(0)));
            }
            return arrayList;
        } finally {
            query.close();
            a.m31886a();
        }
    }

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: m */
    public List<String> mo30763m(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m31882a("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            a.mo31877a(1);
        } else {
            a.mo31874a(1, str);
        }
        Cursor query = this.f8194a.query(a);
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

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: n */
    public List<String> mo30762n(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m31882a("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            a.mo31877a(1);
        } else {
            a.mo31874a(1, str);
        }
        Cursor query = this.f8194a.query(a);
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

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: b */
    public List<String> mo30782b() {
        RoomSQLiteQuery a = RoomSQLiteQuery.m31882a("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5)", 0);
        Cursor query = this.f8194a.query(a);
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

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: a */
    public List<WorkSpec> mo30792a(int i) {
        RoomSQLiteQuery hVar;
        Throwable th;
        RoomSQLiteQuery a = RoomSQLiteQuery.m31882a("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))", 1);
        a.mo31875a(1, i);
        Cursor query = this.f8194a.query(a);
        try {
            int columnIndexOrThrow = query.getColumnIndexOrThrow("id");
            int columnIndexOrThrow2 = query.getColumnIndexOrThrow("state");
            int columnIndexOrThrow3 = query.getColumnIndexOrThrow("worker_class_name");
            int columnIndexOrThrow4 = query.getColumnIndexOrThrow("input_merger_class_name");
            int columnIndexOrThrow5 = query.getColumnIndexOrThrow("input");
            int columnIndexOrThrow6 = query.getColumnIndexOrThrow("output");
            int columnIndexOrThrow7 = query.getColumnIndexOrThrow("initial_delay");
            int columnIndexOrThrow8 = query.getColumnIndexOrThrow("interval_duration");
            int columnIndexOrThrow9 = query.getColumnIndexOrThrow("flex_duration");
            int columnIndexOrThrow10 = query.getColumnIndexOrThrow("run_attempt_count");
            int columnIndexOrThrow11 = query.getColumnIndexOrThrow("backoff_policy");
            int columnIndexOrThrow12 = query.getColumnIndexOrThrow("backoff_delay_duration");
            int columnIndexOrThrow13 = query.getColumnIndexOrThrow("period_start_time");
            int columnIndexOrThrow14 = query.getColumnIndexOrThrow("minimum_retention_duration");
            hVar = a;
            try {
                int columnIndexOrThrow15 = query.getColumnIndexOrThrow("schedule_requested_at");
                int columnIndexOrThrow16 = query.getColumnIndexOrThrow("required_network_type");
                int i2 = columnIndexOrThrow14;
                int columnIndexOrThrow17 = query.getColumnIndexOrThrow("requires_charging");
                int i3 = columnIndexOrThrow13;
                int columnIndexOrThrow18 = query.getColumnIndexOrThrow("requires_device_idle");
                int i4 = columnIndexOrThrow12;
                int columnIndexOrThrow19 = query.getColumnIndexOrThrow("requires_battery_not_low");
                int i5 = columnIndexOrThrow11;
                int columnIndexOrThrow20 = query.getColumnIndexOrThrow("requires_storage_not_low");
                int i6 = columnIndexOrThrow10;
                int columnIndexOrThrow21 = query.getColumnIndexOrThrow("trigger_content_update_delay");
                int i7 = columnIndexOrThrow9;
                int columnIndexOrThrow22 = query.getColumnIndexOrThrow("trigger_max_content_delay");
                int i8 = columnIndexOrThrow8;
                int columnIndexOrThrow23 = query.getColumnIndexOrThrow("content_uri_triggers");
                int i9 = columnIndexOrThrow7;
                int i10 = columnIndexOrThrow6;
                ArrayList arrayList = new ArrayList(query.getCount());
                while (query.moveToNext()) {
                    String string = query.getString(columnIndexOrThrow);
                    String string2 = query.getString(columnIndexOrThrow3);
                    Constraints bVar = new Constraints();
                    bVar.m30970a(WorkTypeConverters.m30746c(query.getInt(columnIndexOrThrow16)));
                    bVar.m30968a(query.getInt(columnIndexOrThrow17) != 0);
                    bVar.m30965b(query.getInt(columnIndexOrThrow18) != 0);
                    bVar.m30963c(query.getInt(columnIndexOrThrow19) != 0);
                    bVar.m30961d(query.getInt(columnIndexOrThrow20) != 0);
                    bVar.m30971a(query.getLong(columnIndexOrThrow21));
                    bVar.m30966b(query.getLong(columnIndexOrThrow22));
                    bVar.m30969a(WorkTypeConverters.m30748a(query.getBlob(columnIndexOrThrow23)));
                    WorkSpec jVar = new WorkSpec(string, string2);
                    jVar.f8173c = WorkTypeConverters.m30753a(query.getInt(columnIndexOrThrow2));
                    jVar.f8175e = query.getString(columnIndexOrThrow4);
                    jVar.f8176f = Data.m30931a(query.getBlob(columnIndexOrThrow5));
                    jVar.f8177g = Data.m30931a(query.getBlob(i10));
                    jVar.f8178h = query.getLong(i9);
                    jVar.f8179i = query.getLong(i8);
                    jVar.f8180j = query.getLong(i7);
                    jVar.f8182l = query.getInt(i6);
                    i10 = i10;
                    jVar.f8183m = WorkTypeConverters.m30747b(query.getInt(i5));
                    jVar.f8184n = query.getLong(i4);
                    i6 = i6;
                    jVar.f8185o = query.getLong(i3);
                    i3 = i3;
                    jVar.f8186p = query.getLong(i2);
                    i2 = i2;
                    jVar.f8187q = query.getLong(columnIndexOrThrow15);
                    jVar.f8181k = bVar;
                    arrayList.add(jVar);
                    columnIndexOrThrow15 = columnIndexOrThrow15;
                    columnIndexOrThrow4 = columnIndexOrThrow4;
                    columnIndexOrThrow5 = columnIndexOrThrow5;
                    columnIndexOrThrow3 = columnIndexOrThrow3;
                    columnIndexOrThrow18 = columnIndexOrThrow18;
                    columnIndexOrThrow16 = columnIndexOrThrow16;
                    i9 = i9;
                    i8 = i8;
                    i5 = i5;
                    columnIndexOrThrow17 = columnIndexOrThrow17;
                    i7 = i7;
                    i4 = i4;
                    columnIndexOrThrow = columnIndexOrThrow;
                }
                query.close();
                hVar.m31886a();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                query.close();
                hVar.m31886a();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            hVar = a;
        }
    }

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: d */
    public List<WorkSpec> mo30775d() {
        RoomSQLiteQuery hVar;
        Throwable th;
        int columnIndexOrThrow;
        int columnIndexOrThrow2;
        int columnIndexOrThrow3;
        int columnIndexOrThrow4;
        int columnIndexOrThrow5;
        int columnIndexOrThrow6;
        int columnIndexOrThrow7;
        int columnIndexOrThrow8;
        int columnIndexOrThrow9;
        int columnIndexOrThrow10;
        int columnIndexOrThrow11;
        int columnIndexOrThrow12;
        int columnIndexOrThrow13;
        int columnIndexOrThrow14;
        RoomSQLiteQuery a = RoomSQLiteQuery.m31882a("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        Cursor query = this.f8194a.query(a);
        try {
            columnIndexOrThrow = query.getColumnIndexOrThrow("id");
            columnIndexOrThrow2 = query.getColumnIndexOrThrow("state");
            columnIndexOrThrow3 = query.getColumnIndexOrThrow("worker_class_name");
            columnIndexOrThrow4 = query.getColumnIndexOrThrow("input_merger_class_name");
            columnIndexOrThrow5 = query.getColumnIndexOrThrow("input");
            columnIndexOrThrow6 = query.getColumnIndexOrThrow("output");
            columnIndexOrThrow7 = query.getColumnIndexOrThrow("initial_delay");
            columnIndexOrThrow8 = query.getColumnIndexOrThrow("interval_duration");
            columnIndexOrThrow9 = query.getColumnIndexOrThrow("flex_duration");
            columnIndexOrThrow10 = query.getColumnIndexOrThrow("run_attempt_count");
            columnIndexOrThrow11 = query.getColumnIndexOrThrow("backoff_policy");
            columnIndexOrThrow12 = query.getColumnIndexOrThrow("backoff_delay_duration");
            columnIndexOrThrow13 = query.getColumnIndexOrThrow("period_start_time");
            columnIndexOrThrow14 = query.getColumnIndexOrThrow("minimum_retention_duration");
            hVar = a;
        } catch (Throwable th2) {
            th = th2;
            hVar = a;
        }
        try {
            int columnIndexOrThrow15 = query.getColumnIndexOrThrow("schedule_requested_at");
            int columnIndexOrThrow16 = query.getColumnIndexOrThrow("required_network_type");
            int i = columnIndexOrThrow14;
            int columnIndexOrThrow17 = query.getColumnIndexOrThrow("requires_charging");
            int i2 = columnIndexOrThrow13;
            int columnIndexOrThrow18 = query.getColumnIndexOrThrow("requires_device_idle");
            int i3 = columnIndexOrThrow12;
            int columnIndexOrThrow19 = query.getColumnIndexOrThrow("requires_battery_not_low");
            int i4 = columnIndexOrThrow11;
            int columnIndexOrThrow20 = query.getColumnIndexOrThrow("requires_storage_not_low");
            int i5 = columnIndexOrThrow10;
            int columnIndexOrThrow21 = query.getColumnIndexOrThrow("trigger_content_update_delay");
            int i6 = columnIndexOrThrow9;
            int columnIndexOrThrow22 = query.getColumnIndexOrThrow("trigger_max_content_delay");
            int i7 = columnIndexOrThrow8;
            int columnIndexOrThrow23 = query.getColumnIndexOrThrow("content_uri_triggers");
            int i8 = columnIndexOrThrow7;
            int i9 = columnIndexOrThrow6;
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                String string = query.getString(columnIndexOrThrow);
                String string2 = query.getString(columnIndexOrThrow3);
                Constraints bVar = new Constraints();
                bVar.m30970a(WorkTypeConverters.m30746c(query.getInt(columnIndexOrThrow16)));
                bVar.m30968a(query.getInt(columnIndexOrThrow17) != 0);
                bVar.m30965b(query.getInt(columnIndexOrThrow18) != 0);
                bVar.m30963c(query.getInt(columnIndexOrThrow19) != 0);
                bVar.m30961d(query.getInt(columnIndexOrThrow20) != 0);
                bVar.m30971a(query.getLong(columnIndexOrThrow21));
                bVar.m30966b(query.getLong(columnIndexOrThrow22));
                bVar.m30969a(WorkTypeConverters.m30748a(query.getBlob(columnIndexOrThrow23)));
                WorkSpec jVar = new WorkSpec(string, string2);
                jVar.f8173c = WorkTypeConverters.m30753a(query.getInt(columnIndexOrThrow2));
                jVar.f8175e = query.getString(columnIndexOrThrow4);
                jVar.f8176f = Data.m30931a(query.getBlob(columnIndexOrThrow5));
                jVar.f8177g = Data.m30931a(query.getBlob(i9));
                jVar.f8178h = query.getLong(i8);
                jVar.f8179i = query.getLong(i7);
                jVar.f8180j = query.getLong(i6);
                jVar.f8182l = query.getInt(i5);
                i9 = i9;
                jVar.f8183m = WorkTypeConverters.m30747b(query.getInt(i4));
                jVar.f8184n = query.getLong(i3);
                i5 = i5;
                jVar.f8185o = query.getLong(i2);
                i2 = i2;
                jVar.f8186p = query.getLong(i);
                i = i;
                jVar.f8187q = query.getLong(columnIndexOrThrow15);
                jVar.f8181k = bVar;
                arrayList.add(jVar);
                columnIndexOrThrow15 = columnIndexOrThrow15;
                columnIndexOrThrow4 = columnIndexOrThrow4;
                columnIndexOrThrow5 = columnIndexOrThrow5;
                columnIndexOrThrow3 = columnIndexOrThrow3;
                columnIndexOrThrow18 = columnIndexOrThrow18;
                columnIndexOrThrow16 = columnIndexOrThrow16;
                i8 = i8;
                i7 = i7;
                i4 = i4;
                columnIndexOrThrow17 = columnIndexOrThrow17;
                i6 = i6;
                i3 = i3;
                columnIndexOrThrow = columnIndexOrThrow;
            }
            query.close();
            hVar.m31886a();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            query.close();
            hVar.m31886a();
            throw th;
        }
    }

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: e */
    public List<WorkSpec> mo30773e() {
        RoomSQLiteQuery hVar;
        Throwable th;
        int columnIndexOrThrow;
        int columnIndexOrThrow2;
        int columnIndexOrThrow3;
        int columnIndexOrThrow4;
        int columnIndexOrThrow5;
        int columnIndexOrThrow6;
        int columnIndexOrThrow7;
        int columnIndexOrThrow8;
        int columnIndexOrThrow9;
        int columnIndexOrThrow10;
        int columnIndexOrThrow11;
        int columnIndexOrThrow12;
        int columnIndexOrThrow13;
        int columnIndexOrThrow14;
        RoomSQLiteQuery a = RoomSQLiteQuery.m31882a("SELECT * FROM workspec WHERE state=0", 0);
        Cursor query = this.f8194a.query(a);
        try {
            columnIndexOrThrow = query.getColumnIndexOrThrow("id");
            columnIndexOrThrow2 = query.getColumnIndexOrThrow("state");
            columnIndexOrThrow3 = query.getColumnIndexOrThrow("worker_class_name");
            columnIndexOrThrow4 = query.getColumnIndexOrThrow("input_merger_class_name");
            columnIndexOrThrow5 = query.getColumnIndexOrThrow("input");
            columnIndexOrThrow6 = query.getColumnIndexOrThrow("output");
            columnIndexOrThrow7 = query.getColumnIndexOrThrow("initial_delay");
            columnIndexOrThrow8 = query.getColumnIndexOrThrow("interval_duration");
            columnIndexOrThrow9 = query.getColumnIndexOrThrow("flex_duration");
            columnIndexOrThrow10 = query.getColumnIndexOrThrow("run_attempt_count");
            columnIndexOrThrow11 = query.getColumnIndexOrThrow("backoff_policy");
            columnIndexOrThrow12 = query.getColumnIndexOrThrow("backoff_delay_duration");
            columnIndexOrThrow13 = query.getColumnIndexOrThrow("period_start_time");
            columnIndexOrThrow14 = query.getColumnIndexOrThrow("minimum_retention_duration");
            hVar = a;
        } catch (Throwable th2) {
            th = th2;
            hVar = a;
        }
        try {
            int columnIndexOrThrow15 = query.getColumnIndexOrThrow("schedule_requested_at");
            int columnIndexOrThrow16 = query.getColumnIndexOrThrow("required_network_type");
            int i = columnIndexOrThrow14;
            int columnIndexOrThrow17 = query.getColumnIndexOrThrow("requires_charging");
            int i2 = columnIndexOrThrow13;
            int columnIndexOrThrow18 = query.getColumnIndexOrThrow("requires_device_idle");
            int i3 = columnIndexOrThrow12;
            int columnIndexOrThrow19 = query.getColumnIndexOrThrow("requires_battery_not_low");
            int i4 = columnIndexOrThrow11;
            int columnIndexOrThrow20 = query.getColumnIndexOrThrow("requires_storage_not_low");
            int i5 = columnIndexOrThrow10;
            int columnIndexOrThrow21 = query.getColumnIndexOrThrow("trigger_content_update_delay");
            int i6 = columnIndexOrThrow9;
            int columnIndexOrThrow22 = query.getColumnIndexOrThrow("trigger_max_content_delay");
            int i7 = columnIndexOrThrow8;
            int columnIndexOrThrow23 = query.getColumnIndexOrThrow("content_uri_triggers");
            int i8 = columnIndexOrThrow7;
            int i9 = columnIndexOrThrow6;
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                String string = query.getString(columnIndexOrThrow);
                String string2 = query.getString(columnIndexOrThrow3);
                Constraints bVar = new Constraints();
                bVar.m30970a(WorkTypeConverters.m30746c(query.getInt(columnIndexOrThrow16)));
                bVar.m30968a(query.getInt(columnIndexOrThrow17) != 0);
                bVar.m30965b(query.getInt(columnIndexOrThrow18) != 0);
                bVar.m30963c(query.getInt(columnIndexOrThrow19) != 0);
                bVar.m30961d(query.getInt(columnIndexOrThrow20) != 0);
                bVar.m30971a(query.getLong(columnIndexOrThrow21));
                bVar.m30966b(query.getLong(columnIndexOrThrow22));
                bVar.m30969a(WorkTypeConverters.m30748a(query.getBlob(columnIndexOrThrow23)));
                WorkSpec jVar = new WorkSpec(string, string2);
                jVar.f8173c = WorkTypeConverters.m30753a(query.getInt(columnIndexOrThrow2));
                jVar.f8175e = query.getString(columnIndexOrThrow4);
                jVar.f8176f = Data.m30931a(query.getBlob(columnIndexOrThrow5));
                jVar.f8177g = Data.m30931a(query.getBlob(i9));
                jVar.f8178h = query.getLong(i8);
                jVar.f8179i = query.getLong(i7);
                jVar.f8180j = query.getLong(i6);
                jVar.f8182l = query.getInt(i5);
                i9 = i9;
                jVar.f8183m = WorkTypeConverters.m30747b(query.getInt(i4));
                jVar.f8184n = query.getLong(i3);
                i5 = i5;
                jVar.f8185o = query.getLong(i2);
                i2 = i2;
                jVar.f8186p = query.getLong(i);
                i = i;
                jVar.f8187q = query.getLong(columnIndexOrThrow15);
                jVar.f8181k = bVar;
                arrayList.add(jVar);
                columnIndexOrThrow15 = columnIndexOrThrow15;
                columnIndexOrThrow4 = columnIndexOrThrow4;
                columnIndexOrThrow5 = columnIndexOrThrow5;
                columnIndexOrThrow3 = columnIndexOrThrow3;
                columnIndexOrThrow18 = columnIndexOrThrow18;
                columnIndexOrThrow16 = columnIndexOrThrow16;
                i8 = i8;
                i7 = i7;
                i4 = i4;
                columnIndexOrThrow17 = columnIndexOrThrow17;
                i6 = i6;
                i3 = i3;
                columnIndexOrThrow = columnIndexOrThrow;
            }
            query.close();
            hVar.m31886a();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            query.close();
            hVar.m31886a();
            throw th;
        }
    }

    @Override // androidx.work.impl.p064b.WorkSpecDao
    /* renamed from: a */
    public int mo30790a(WorkInfo.State state, String... strArr) {
        StringBuilder a = StringUtil.m31930a();
        a.append("UPDATE workspec SET state=");
        a.append("?");
        a.append(" WHERE id IN (");
        StringUtil.m31928a(a, strArr.length);
        a.append(")");
        SupportSQLiteStatement compileStatement = this.f8194a.compileStatement(a.toString());
        compileStatement.mo31875a(1, WorkTypeConverters.m30750a(state));
        int i = 2;
        for (String str : strArr) {
            if (str == null) {
                compileStatement.mo31877a(i);
            } else {
                compileStatement.mo31874a(i, str);
            }
            i++;
        }
        this.f8194a.beginTransaction();
        try {
            int b = compileStatement.mo33547b();
            this.f8194a.setTransactionSuccessful();
            return b;
        } finally {
            this.f8194a.endTransaction();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m30791a(ArrayMap<String, ArrayList<String>> aVar) {
        ArrayList<String> arrayList;
        Set<String> keySet = aVar.keySet();
        if (!keySet.isEmpty()) {
            if (aVar.size() > 999) {
                ArrayMap<String, ArrayList<String>> aVar2 = new ArrayMap<>((int) RoomDatabase.MAX_BIND_PARAMETER_CNT);
                int size = aVar.size();
                ArrayMap<String, ArrayList<String>> aVar3 = aVar2;
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    aVar3.put(aVar.m37279b(i), aVar.m37277c(i));
                    i++;
                    i2++;
                    if (i2 == 999) {
                        m30791a(aVar3);
                        aVar3 = new ArrayMap<>((int) RoomDatabase.MAX_BIND_PARAMETER_CNT);
                        i2 = 0;
                    }
                }
                if (i2 > 0) {
                    m30791a(aVar3);
                    return;
                }
                return;
            }
            StringBuilder a = StringUtil.m31930a();
            a.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
            int size2 = keySet.size();
            StringUtil.m31928a(a, size2);
            a.append(")");
            RoomSQLiteQuery a2 = RoomSQLiteQuery.m31882a(a.toString(), size2 + 0);
            int i3 = 1;
            for (String str : keySet) {
                if (str == null) {
                    a2.mo31877a(i3);
                } else {
                    a2.mo31874a(i3, str);
                }
                i3++;
            }
            Cursor query = this.f8194a.query(a2);
            try {
                int columnIndex = query.getColumnIndex("work_spec_id");
                if (columnIndex != -1) {
                    while (query.moveToNext()) {
                        if (!query.isNull(columnIndex) && (arrayList = aVar.get(query.getString(columnIndex))) != null) {
                            arrayList.add(query.getString(0));
                        }
                    }
                }
            } finally {
                query.close();
            }
        }
    }
}
