package androidx.work.impl.p066b;

import android.database.Cursor;
import androidx.lifecycle.LiveData;
import androidx.p013b.ArrayMap;
import androidx.p046h.p047a.SupportSQLiteStatement;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.p059c.CursorUtil;
import androidx.room.p059c.DBUtil;
import androidx.room.p059c.StringUtil;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.WorkInfo;
import androidx.work.impl.p066b.WorkSpec;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* renamed from: androidx.work.impl.b.t */
/* loaded from: classes.dex */
public final class WorkSpecDao_Impl implements WorkSpecDao {

    /* renamed from: a */
    private final RoomDatabase f9612a;

    /* renamed from: b */
    private final EntityInsertionAdapter<WorkSpec> f9613b;

    /* renamed from: c */
    private final SharedSQLiteStatement f9614c;

    /* renamed from: d */
    private final SharedSQLiteStatement f9615d;

    /* renamed from: e */
    private final SharedSQLiteStatement f9616e;

    /* renamed from: f */
    private final SharedSQLiteStatement f9617f;

    /* renamed from: g */
    private final SharedSQLiteStatement f9618g;

    /* renamed from: h */
    private final SharedSQLiteStatement f9619h;

    /* renamed from: i */
    private final SharedSQLiteStatement f9620i;

    /* renamed from: j */
    private final SharedSQLiteStatement f9621j;

    public WorkSpecDao_Impl(RoomDatabase roomDatabase) {
        this.f9612a = roomDatabase;
        this.f9613b = new EntityInsertionAdapter<WorkSpec>(roomDatabase) { // from class: androidx.work.impl.b.t.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* renamed from: a */
            public void bind(SupportSQLiteStatement hVar, WorkSpec rVar) {
                if (rVar.f9587b == null) {
                    hVar.mo35874a(1);
                } else {
                    hVar.mo35871a(1, rVar.f9587b);
                }
                hVar.mo35872a(2, WorkTypeConverters.m34695a(rVar.f9588c));
                if (rVar.f9589d == null) {
                    hVar.mo35874a(3);
                } else {
                    hVar.mo35871a(3, rVar.f9589d);
                }
                if (rVar.f9590e == null) {
                    hVar.mo35874a(4);
                } else {
                    hVar.mo35871a(4, rVar.f9590e);
                }
                byte[] a = Data.m34910a(rVar.f9591f);
                if (a == null) {
                    hVar.mo35874a(5);
                } else {
                    hVar.mo35870a(5, a);
                }
                byte[] a2 = Data.m34910a(rVar.f9592g);
                if (a2 == null) {
                    hVar.mo35874a(6);
                } else {
                    hVar.mo35870a(6, a2);
                }
                hVar.mo35872a(7, rVar.f9593h);
                hVar.mo35872a(8, rVar.f9594i);
                hVar.mo35872a(9, rVar.f9595j);
                hVar.mo35872a(10, rVar.f9597l);
                hVar.mo35872a(11, WorkTypeConverters.m34697a(rVar.f9598m));
                hVar.mo35872a(12, rVar.f9599n);
                hVar.mo35872a(13, rVar.f9600o);
                hVar.mo35872a(14, rVar.f9601p);
                hVar.mo35872a(15, rVar.f9602q);
                hVar.mo35872a(16, rVar.f9603r ? 1L : 0L);
                Constraints bVar = rVar.f9596k;
                if (bVar != null) {
                    hVar.mo35872a(17, WorkTypeConverters.m34696a(bVar.m34944a()));
                    hVar.mo35872a(18, bVar.m34939b() ? 1L : 0L);
                    hVar.mo35872a(19, bVar.m34936c() ? 1L : 0L);
                    hVar.mo35872a(20, bVar.m34934d() ? 1L : 0L);
                    hVar.mo35872a(21, bVar.m34932e() ? 1L : 0L);
                    hVar.mo35872a(22, bVar.m34931f());
                    hVar.mo35872a(23, bVar.m34930g());
                    byte[] a3 = WorkTypeConverters.m34694a(bVar.m34929h());
                    if (a3 == null) {
                        hVar.mo35874a(24);
                    } else {
                        hVar.mo35870a(24, a3);
                    }
                } else {
                    hVar.mo35874a(17);
                    hVar.mo35874a(18);
                    hVar.mo35874a(19);
                    hVar.mo35874a(20);
                    hVar.mo35874a(21);
                    hVar.mo35874a(22);
                    hVar.mo35874a(23);
                    hVar.mo35874a(24);
                }
            }
        };
        this.f9614c = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.b.t.5
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM workspec WHERE id=?";
            }
        };
        this.f9615d = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.b.t.6
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET output=? WHERE id=?";
            }
        };
        this.f9616e = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.b.t.7
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET period_start_time=? WHERE id=?";
            }
        };
        this.f9617f = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.b.t.8
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
            }
        };
        this.f9618g = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.b.t.9
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
            }
        };
        this.f9619h = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.b.t.10
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
            }
        };
        this.f9620i = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.b.t.11
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
            }
        };
        this.f9621j = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.b.t.12
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
            }
        };
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: a */
    public void mo34737a(WorkSpec rVar) {
        this.f9612a.assertNotSuspendingTransaction();
        this.f9612a.beginTransaction();
        try {
            this.f9613b.insert((EntityInsertionAdapter<WorkSpec>) rVar);
            this.f9612a.setTransactionSuccessful();
        } finally {
            this.f9612a.endTransaction();
        }
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: a */
    public void mo34734a(String str) {
        this.f9612a.assertNotSuspendingTransaction();
        SupportSQLiteStatement acquire = this.f9614c.acquire();
        if (str == null) {
            acquire.mo35874a(1);
        } else {
            acquire.mo35871a(1, str);
        }
        this.f9612a.beginTransaction();
        try {
            acquire.mo37228b();
            this.f9612a.setTransactionSuccessful();
        } finally {
            this.f9612a.endTransaction();
            this.f9614c.release(acquire);
        }
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: a */
    public void mo34732a(String str, Data dVar) {
        this.f9612a.assertNotSuspendingTransaction();
        SupportSQLiteStatement acquire = this.f9615d.acquire();
        byte[] a = Data.m34910a(dVar);
        if (a == null) {
            acquire.mo35874a(1);
        } else {
            acquire.mo35870a(1, a);
        }
        if (str == null) {
            acquire.mo35874a(2);
        } else {
            acquire.mo35871a(2, str);
        }
        this.f9612a.beginTransaction();
        try {
            acquire.mo37228b();
            this.f9612a.setTransactionSuccessful();
        } finally {
            this.f9612a.endTransaction();
            this.f9615d.release(acquire);
        }
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: a */
    public void mo34733a(String str, long j) {
        this.f9612a.assertNotSuspendingTransaction();
        SupportSQLiteStatement acquire = this.f9616e.acquire();
        acquire.mo35872a(1, j);
        if (str == null) {
            acquire.mo35874a(2);
        } else {
            acquire.mo35871a(2, str);
        }
        this.f9612a.beginTransaction();
        try {
            acquire.mo37228b();
            this.f9612a.setTransactionSuccessful();
        } finally {
            this.f9612a.endTransaction();
            this.f9616e.release(acquire);
        }
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: d */
    public int mo34720d(String str) {
        this.f9612a.assertNotSuspendingTransaction();
        SupportSQLiteStatement acquire = this.f9617f.acquire();
        if (str == null) {
            acquire.mo35874a(1);
        } else {
            acquire.mo35871a(1, str);
        }
        this.f9612a.beginTransaction();
        try {
            int b = acquire.mo37228b();
            this.f9612a.setTransactionSuccessful();
            return b;
        } finally {
            this.f9612a.endTransaction();
            this.f9617f.release(acquire);
        }
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: e */
    public int mo34718e(String str) {
        this.f9612a.assertNotSuspendingTransaction();
        SupportSQLiteStatement acquire = this.f9618g.acquire();
        if (str == null) {
            acquire.mo35874a(1);
        } else {
            acquire.mo35871a(1, str);
        }
        this.f9612a.beginTransaction();
        try {
            int b = acquire.mo37228b();
            this.f9612a.setTransactionSuccessful();
            return b;
        } finally {
            this.f9612a.endTransaction();
            this.f9618g.release(acquire);
        }
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: b */
    public int mo34726b(String str, long j) {
        this.f9612a.assertNotSuspendingTransaction();
        SupportSQLiteStatement acquire = this.f9619h.acquire();
        acquire.mo35872a(1, j);
        if (str == null) {
            acquire.mo35874a(2);
        } else {
            acquire.mo35871a(2, str);
        }
        this.f9612a.beginTransaction();
        try {
            int b = acquire.mo37228b();
            this.f9612a.setTransactionSuccessful();
            return b;
        } finally {
            this.f9612a.endTransaction();
            this.f9619h.release(acquire);
        }
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: c */
    public int mo34724c() {
        this.f9612a.assertNotSuspendingTransaction();
        SupportSQLiteStatement acquire = this.f9620i.acquire();
        this.f9612a.beginTransaction();
        try {
            int b = acquire.mo37228b();
            this.f9612a.setTransactionSuccessful();
            return b;
        } finally {
            this.f9612a.endTransaction();
            this.f9620i.release(acquire);
        }
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: g */
    public void mo34715g() {
        this.f9612a.assertNotSuspendingTransaction();
        SupportSQLiteStatement acquire = this.f9621j.acquire();
        this.f9612a.beginTransaction();
        try {
            acquire.mo37228b();
            this.f9612a.setTransactionSuccessful();
        } finally {
            this.f9612a.endTransaction();
            this.f9621j.release(acquire);
        }
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: b */
    public WorkSpec mo34727b(String str) {
        RoomSQLiteQuery mVar;
        Throwable th;
        WorkSpec rVar;
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground` FROM workspec WHERE id=?", 1);
        if (str == null) {
            a.mo35874a(1);
        } else {
            a.mo35871a(1, str);
        }
        this.f9612a.assertNotSuspendingTransaction();
        Cursor a2 = DBUtil.m35958a(this.f9612a, a, false, null);
        try {
            int b = CursorUtil.m35962b(a2, "required_network_type");
            int b2 = CursorUtil.m35962b(a2, "requires_charging");
            int b3 = CursorUtil.m35962b(a2, "requires_device_idle");
            int b4 = CursorUtil.m35962b(a2, "requires_battery_not_low");
            int b5 = CursorUtil.m35962b(a2, "requires_storage_not_low");
            int b6 = CursorUtil.m35962b(a2, "trigger_content_update_delay");
            int b7 = CursorUtil.m35962b(a2, "trigger_max_content_delay");
            int b8 = CursorUtil.m35962b(a2, "content_uri_triggers");
            int b9 = CursorUtil.m35962b(a2, "id");
            int b10 = CursorUtil.m35962b(a2, "state");
            int b11 = CursorUtil.m35962b(a2, "worker_class_name");
            int b12 = CursorUtil.m35962b(a2, "input_merger_class_name");
            int b13 = CursorUtil.m35962b(a2, "input");
            int b14 = CursorUtil.m35962b(a2, "output");
            mVar = a;
            try {
                int b15 = CursorUtil.m35962b(a2, "initial_delay");
                int b16 = CursorUtil.m35962b(a2, "interval_duration");
                int b17 = CursorUtil.m35962b(a2, "flex_duration");
                int b18 = CursorUtil.m35962b(a2, "run_attempt_count");
                int b19 = CursorUtil.m35962b(a2, "backoff_policy");
                int b20 = CursorUtil.m35962b(a2, "backoff_delay_duration");
                int b21 = CursorUtil.m35962b(a2, "period_start_time");
                int b22 = CursorUtil.m35962b(a2, "minimum_retention_duration");
                int b23 = CursorUtil.m35962b(a2, "schedule_requested_at");
                int b24 = CursorUtil.m35962b(a2, "run_in_foreground");
                if (a2.moveToFirst()) {
                    String string = a2.getString(b9);
                    String string2 = a2.getString(b11);
                    Constraints bVar = new Constraints();
                    bVar.m34942a(WorkTypeConverters.m34691c(a2.getInt(b)));
                    bVar.m34940a(a2.getInt(b2) != 0);
                    bVar.m34937b(a2.getInt(b3) != 0);
                    bVar.m34935c(a2.getInt(b4) != 0);
                    bVar.m34933d(a2.getInt(b5) != 0);
                    bVar.m34943a(a2.getLong(b6));
                    bVar.m34938b(a2.getLong(b7));
                    bVar.m34941a(WorkTypeConverters.m34693a(a2.getBlob(b8)));
                    rVar = new WorkSpec(string, string2);
                    rVar.f9588c = WorkTypeConverters.m34698a(a2.getInt(b10));
                    rVar.f9590e = a2.getString(b12);
                    rVar.f9591f = Data.m34901a(a2.getBlob(b13));
                    rVar.f9592g = Data.m34901a(a2.getBlob(b14));
                    rVar.f9593h = a2.getLong(b15);
                    rVar.f9594i = a2.getLong(b16);
                    rVar.f9595j = a2.getLong(b17);
                    rVar.f9597l = a2.getInt(b18);
                    rVar.f9598m = WorkTypeConverters.m34692b(a2.getInt(b19));
                    rVar.f9599n = a2.getLong(b20);
                    rVar.f9600o = a2.getLong(b21);
                    rVar.f9601p = a2.getLong(b22);
                    rVar.f9602q = a2.getLong(b23);
                    rVar.f9603r = a2.getInt(b24) != 0;
                    rVar.f9596k = bVar;
                } else {
                    rVar = null;
                }
                a2.close();
                mVar.m35883a();
                return rVar;
            } catch (Throwable th2) {
                th = th2;
                a2.close();
                mVar.m35883a();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            mVar = a;
        }
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: a */
    public WorkSpec[] mo34731a(List<String> list) {
        RoomSQLiteQuery mVar;
        Throwable th;
        StringBuilder a = StringUtil.m35949a();
        a.append("SELECT ");
        a.append("*");
        a.append(" FROM workspec WHERE id IN (");
        int size = list.size();
        StringUtil.m35947a(a, size);
        a.append(")");
        RoomSQLiteQuery a2 = RoomSQLiteQuery.m35879a(a.toString(), size + 0);
        int i = 1;
        for (String str : list) {
            if (str == null) {
                a2.mo35874a(i);
            } else {
                a2.mo35871a(i, str);
            }
            i++;
        }
        this.f9612a.assertNotSuspendingTransaction();
        Cursor a3 = DBUtil.m35958a(this.f9612a, a2, false, null);
        try {
            int b = CursorUtil.m35962b(a3, "required_network_type");
            int b2 = CursorUtil.m35962b(a3, "requires_charging");
            int b3 = CursorUtil.m35962b(a3, "requires_device_idle");
            int b4 = CursorUtil.m35962b(a3, "requires_battery_not_low");
            int b5 = CursorUtil.m35962b(a3, "requires_storage_not_low");
            int b6 = CursorUtil.m35962b(a3, "trigger_content_update_delay");
            int b7 = CursorUtil.m35962b(a3, "trigger_max_content_delay");
            int b8 = CursorUtil.m35962b(a3, "content_uri_triggers");
            int b9 = CursorUtil.m35962b(a3, "id");
            int b10 = CursorUtil.m35962b(a3, "state");
            int b11 = CursorUtil.m35962b(a3, "worker_class_name");
            int b12 = CursorUtil.m35962b(a3, "input_merger_class_name");
            int b13 = CursorUtil.m35962b(a3, "input");
            int b14 = CursorUtil.m35962b(a3, "output");
            mVar = a2;
            try {
                int b15 = CursorUtil.m35962b(a3, "initial_delay");
                int b16 = CursorUtil.m35962b(a3, "interval_duration");
                int b17 = CursorUtil.m35962b(a3, "flex_duration");
                int b18 = CursorUtil.m35962b(a3, "run_attempt_count");
                int b19 = CursorUtil.m35962b(a3, "backoff_policy");
                int b20 = CursorUtil.m35962b(a3, "backoff_delay_duration");
                int b21 = CursorUtil.m35962b(a3, "period_start_time");
                int b22 = CursorUtil.m35962b(a3, "minimum_retention_duration");
                int b23 = CursorUtil.m35962b(a3, "schedule_requested_at");
                int b24 = CursorUtil.m35962b(a3, "run_in_foreground");
                WorkSpec[] rVarArr = new WorkSpec[a3.getCount()];
                int i2 = 0;
                while (a3.moveToNext()) {
                    String string = a3.getString(b9);
                    String string2 = a3.getString(b11);
                    Constraints bVar = new Constraints();
                    bVar.m34942a(WorkTypeConverters.m34691c(a3.getInt(b)));
                    bVar.m34940a(a3.getInt(b2) != 0);
                    bVar.m34937b(a3.getInt(b3) != 0);
                    bVar.m34935c(a3.getInt(b4) != 0);
                    bVar.m34933d(a3.getInt(b5) != 0);
                    bVar.m34943a(a3.getLong(b6));
                    bVar.m34938b(a3.getLong(b7));
                    bVar.m34941a(WorkTypeConverters.m34693a(a3.getBlob(b8)));
                    WorkSpec rVar = new WorkSpec(string, string2);
                    rVar.f9588c = WorkTypeConverters.m34698a(a3.getInt(b10));
                    rVar.f9590e = a3.getString(b12);
                    rVar.f9591f = Data.m34901a(a3.getBlob(b13));
                    rVar.f9592g = Data.m34901a(a3.getBlob(b14));
                    rVar.f9593h = a3.getLong(b15);
                    b15 = b15;
                    rVar.f9594i = a3.getLong(b16);
                    rVar.f9595j = a3.getLong(b17);
                    rVar.f9597l = a3.getInt(b18);
                    rVar.f9598m = WorkTypeConverters.m34692b(a3.getInt(b19));
                    b17 = b17;
                    rVar.f9599n = a3.getLong(b20);
                    rVar.f9600o = a3.getLong(b21);
                    b21 = b21;
                    rVar.f9601p = a3.getLong(b22);
                    b22 = b22;
                    rVar.f9602q = a3.getLong(b23);
                    rVar.f9603r = a3.getInt(b24) != 0;
                    rVar.f9596k = bVar;
                    rVarArr[i2] = rVar;
                    i2++;
                    b23 = b23;
                    b24 = b24;
                    b14 = b14;
                    b2 = b2;
                    rVarArr = rVarArr;
                    b9 = b9;
                    b11 = b11;
                    b3 = b3;
                    b = b;
                    b20 = b20;
                    b12 = b12;
                    b16 = b16;
                    b18 = b18;
                    b19 = b19;
                }
                a3.close();
                mVar.m35883a();
                return rVarArr;
            } catch (Throwable th2) {
                th = th2;
                a3.close();
                mVar.m35883a();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            mVar = a2;
        }
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: c */
    public List<WorkSpec.C1325a> mo34723c(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            a.mo35874a(1);
        } else {
            a.mo35871a(1, str);
        }
        this.f9612a.assertNotSuspendingTransaction();
        Cursor a2 = DBUtil.m35958a(this.f9612a, a, false, null);
        try {
            int b = CursorUtil.m35962b(a2, "id");
            int b2 = CursorUtil.m35962b(a2, "state");
            ArrayList arrayList = new ArrayList(a2.getCount());
            while (a2.moveToNext()) {
                WorkSpec.C1325a aVar = new WorkSpec.C1325a();
                aVar.f9604a = a2.getString(b);
                aVar.f9605b = WorkTypeConverters.m34698a(a2.getInt(b2));
                arrayList.add(aVar);
            }
            return arrayList;
        } finally {
            a2.close();
            a.m35883a();
        }
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: a */
    public List<String> mo34742a() {
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT id FROM workspec", 0);
        this.f9612a.assertNotSuspendingTransaction();
        Cursor a2 = DBUtil.m35958a(this.f9612a, a, false, null);
        try {
            ArrayList arrayList = new ArrayList(a2.getCount());
            while (a2.moveToNext()) {
                arrayList.add(a2.getString(0));
            }
            return arrayList;
        } finally {
            a2.close();
            a.m35883a();
        }
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: f */
    public WorkInfo.State mo34716f(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT state FROM workspec WHERE id=?", 1);
        if (str == null) {
            a.mo35874a(1);
        } else {
            a.mo35871a(1, str);
        }
        this.f9612a.assertNotSuspendingTransaction();
        WorkInfo.State state = null;
        Cursor a2 = DBUtil.m35958a(this.f9612a, a, false, null);
        try {
            if (a2.moveToFirst()) {
                state = WorkTypeConverters.m34698a(a2.getInt(0));
            }
            return state;
        } finally {
            a2.close();
            a.m35883a();
        }
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: g */
    public WorkSpec.C1326b mo34714g(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT id, state, output, run_attempt_count FROM workspec WHERE id=?", 1);
        if (str == null) {
            a.mo35874a(1);
        } else {
            a.mo35871a(1, str);
        }
        this.f9612a.assertNotSuspendingTransaction();
        this.f9612a.beginTransaction();
        try {
            WorkSpec.C1326b bVar = null;
            ArrayList<Data> arrayList = null;
            Cursor a2 = DBUtil.m35958a(this.f9612a, a, true, null);
            int b = CursorUtil.m35962b(a2, "id");
            int b2 = CursorUtil.m35962b(a2, "state");
            int b3 = CursorUtil.m35962b(a2, "output");
            int b4 = CursorUtil.m35962b(a2, "run_attempt_count");
            ArrayMap<String, ArrayList<String>> aVar = new ArrayMap<>();
            ArrayMap<String, ArrayList<Data>> aVar2 = new ArrayMap<>();
            while (a2.moveToNext()) {
                if (!a2.isNull(b)) {
                    String string = a2.getString(b);
                    if (aVar.get(string) == null) {
                        aVar.put(string, new ArrayList<>());
                    }
                }
                if (!a2.isNull(b)) {
                    String string2 = a2.getString(b);
                    if (aVar2.get(string2) == null) {
                        aVar2.put(string2, new ArrayList<>());
                    }
                }
            }
            a2.moveToPosition(-1);
            m34739a(aVar);
            m34729b(aVar2);
            if (a2.moveToFirst()) {
                ArrayList<String> arrayList2 = !a2.isNull(b) ? aVar.get(a2.getString(b)) : null;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                }
                if (!a2.isNull(b)) {
                    arrayList = aVar2.get(a2.getString(b));
                }
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                WorkSpec.C1326b bVar2 = new WorkSpec.C1326b();
                bVar2.f9606a = a2.getString(b);
                bVar2.f9607b = WorkTypeConverters.m34698a(a2.getInt(b2));
                bVar2.f9608c = Data.m34901a(a2.getBlob(b3));
                bVar2.f9609d = a2.getInt(b4);
                bVar2.f9610e = arrayList2;
                bVar2.f9611f = arrayList;
                bVar = bVar2;
            }
            this.f9612a.setTransactionSuccessful();
            a2.close();
            a.m35883a();
            return bVar;
        } finally {
            this.f9612a.endTransaction();
        }
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: b */
    public List<WorkSpec.C1326b> mo34725b(List<String> list) {
        StringBuilder a = StringUtil.m35949a();
        a.append("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (");
        int size = list.size();
        StringUtil.m35947a(a, size);
        a.append(")");
        RoomSQLiteQuery a2 = RoomSQLiteQuery.m35879a(a.toString(), size + 0);
        int i = 1;
        for (String str : list) {
            if (str == null) {
                a2.mo35874a(i);
            } else {
                a2.mo35871a(i, str);
            }
            i++;
        }
        this.f9612a.assertNotSuspendingTransaction();
        this.f9612a.beginTransaction();
        try {
            Cursor a3 = DBUtil.m35958a(this.f9612a, a2, true, null);
            int b = CursorUtil.m35962b(a3, "id");
            int b2 = CursorUtil.m35962b(a3, "state");
            int b3 = CursorUtil.m35962b(a3, "output");
            int b4 = CursorUtil.m35962b(a3, "run_attempt_count");
            ArrayMap<String, ArrayList<String>> aVar = new ArrayMap<>();
            ArrayMap<String, ArrayList<Data>> aVar2 = new ArrayMap<>();
            while (a3.moveToNext()) {
                if (!a3.isNull(b)) {
                    String string = a3.getString(b);
                    if (aVar.get(string) == null) {
                        aVar.put(string, new ArrayList<>());
                    }
                }
                if (!a3.isNull(b)) {
                    String string2 = a3.getString(b);
                    if (aVar2.get(string2) == null) {
                        aVar2.put(string2, new ArrayList<>());
                    }
                }
            }
            a3.moveToPosition(-1);
            m34739a(aVar);
            m34729b(aVar2);
            ArrayList arrayList = new ArrayList(a3.getCount());
            while (a3.moveToNext()) {
                ArrayList<String> arrayList2 = !a3.isNull(b) ? aVar.get(a3.getString(b)) : null;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                }
                ArrayList<Data> arrayList3 = !a3.isNull(b) ? aVar2.get(a3.getString(b)) : null;
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList<>();
                }
                WorkSpec.C1326b bVar = new WorkSpec.C1326b();
                bVar.f9606a = a3.getString(b);
                bVar.f9607b = WorkTypeConverters.m34698a(a3.getInt(b2));
                bVar.f9608c = Data.m34901a(a3.getBlob(b3));
                bVar.f9609d = a3.getInt(b4);
                bVar.f9610e = arrayList2;
                bVar.f9611f = arrayList3;
                arrayList.add(bVar);
            }
            this.f9612a.setTransactionSuccessful();
            a3.close();
            a2.m35883a();
            return arrayList;
        } finally {
            this.f9612a.endTransaction();
        }
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: c */
    public LiveData<List<WorkSpec.C1326b>> mo34722c(List<String> list) {
        StringBuilder a = StringUtil.m35949a();
        a.append("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (");
        int size = list.size();
        StringUtil.m35947a(a, size);
        a.append(")");
        final RoomSQLiteQuery a2 = RoomSQLiteQuery.m35879a(a.toString(), size + 0);
        int i = 1;
        for (String str : list) {
            if (str == null) {
                a2.mo35874a(i);
            } else {
                a2.mo35871a(i, str);
            }
            i++;
        }
        return this.f9612a.getInvalidationTracker().m35917a(new String[]{"WorkTag", "WorkProgress", "workspec"}, true, (Callable) new Callable<List<WorkSpec.C1326b>>() { // from class: androidx.work.impl.b.t.2
            /* renamed from: a */
            public List<WorkSpec.C1326b> call() throws Exception {
                WorkSpecDao_Impl.this.f9612a.beginTransaction();
                try {
                    Cursor a3 = DBUtil.m35958a(WorkSpecDao_Impl.this.f9612a, a2, true, null);
                    int b = CursorUtil.m35962b(a3, "id");
                    int b2 = CursorUtil.m35962b(a3, "state");
                    int b3 = CursorUtil.m35962b(a3, "output");
                    int b4 = CursorUtil.m35962b(a3, "run_attempt_count");
                    ArrayMap aVar = new ArrayMap();
                    ArrayMap aVar2 = new ArrayMap();
                    while (a3.moveToNext()) {
                        if (!a3.isNull(b)) {
                            String string = a3.getString(b);
                            if (((ArrayList) aVar.get(string)) == null) {
                                aVar.put(string, new ArrayList());
                            }
                        }
                        if (!a3.isNull(b)) {
                            String string2 = a3.getString(b);
                            if (((ArrayList) aVar2.get(string2)) == null) {
                                aVar2.put(string2, new ArrayList());
                            }
                        }
                    }
                    a3.moveToPosition(-1);
                    WorkSpecDao_Impl.this.m34739a(aVar);
                    WorkSpecDao_Impl.this.m34729b(aVar2);
                    ArrayList arrayList = new ArrayList(a3.getCount());
                    while (a3.moveToNext()) {
                        ArrayList arrayList2 = !a3.isNull(b) ? (ArrayList) aVar.get(a3.getString(b)) : null;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        ArrayList arrayList3 = !a3.isNull(b) ? (ArrayList) aVar2.get(a3.getString(b)) : null;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        WorkSpec.C1326b bVar = new WorkSpec.C1326b();
                        bVar.f9606a = a3.getString(b);
                        bVar.f9607b = WorkTypeConverters.m34698a(a3.getInt(b2));
                        bVar.f9608c = Data.m34901a(a3.getBlob(b3));
                        bVar.f9609d = a3.getInt(b4);
                        bVar.f9610e = arrayList2;
                        bVar.f9611f = arrayList3;
                        arrayList.add(bVar);
                    }
                    WorkSpecDao_Impl.this.f9612a.setTransactionSuccessful();
                    a3.close();
                    return arrayList;
                } finally {
                    WorkSpecDao_Impl.this.f9612a.endTransaction();
                }
            }

            protected void finalize() {
                a2.m35883a();
            }
        });
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: h */
    public List<WorkSpec.C1326b> mo34713h(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            a.mo35874a(1);
        } else {
            a.mo35871a(1, str);
        }
        this.f9612a.assertNotSuspendingTransaction();
        this.f9612a.beginTransaction();
        try {
            Cursor a2 = DBUtil.m35958a(this.f9612a, a, true, null);
            int b = CursorUtil.m35962b(a2, "id");
            int b2 = CursorUtil.m35962b(a2, "state");
            int b3 = CursorUtil.m35962b(a2, "output");
            int b4 = CursorUtil.m35962b(a2, "run_attempt_count");
            ArrayMap<String, ArrayList<String>> aVar = new ArrayMap<>();
            ArrayMap<String, ArrayList<Data>> aVar2 = new ArrayMap<>();
            while (a2.moveToNext()) {
                if (!a2.isNull(b)) {
                    String string = a2.getString(b);
                    if (aVar.get(string) == null) {
                        aVar.put(string, new ArrayList<>());
                    }
                }
                if (!a2.isNull(b)) {
                    String string2 = a2.getString(b);
                    if (aVar2.get(string2) == null) {
                        aVar2.put(string2, new ArrayList<>());
                    }
                }
            }
            a2.moveToPosition(-1);
            m34739a(aVar);
            m34729b(aVar2);
            ArrayList arrayList = new ArrayList(a2.getCount());
            while (a2.moveToNext()) {
                ArrayList<String> arrayList2 = !a2.isNull(b) ? aVar.get(a2.getString(b)) : null;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                }
                ArrayList<Data> arrayList3 = !a2.isNull(b) ? aVar2.get(a2.getString(b)) : null;
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList<>();
                }
                WorkSpec.C1326b bVar = new WorkSpec.C1326b();
                bVar.f9606a = a2.getString(b);
                bVar.f9607b = WorkTypeConverters.m34698a(a2.getInt(b2));
                bVar.f9608c = Data.m34901a(a2.getBlob(b3));
                bVar.f9609d = a2.getInt(b4);
                bVar.f9610e = arrayList2;
                bVar.f9611f = arrayList3;
                arrayList.add(bVar);
            }
            this.f9612a.setTransactionSuccessful();
            a2.close();
            a.m35883a();
            return arrayList;
        } finally {
            this.f9612a.endTransaction();
        }
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: i */
    public LiveData<List<WorkSpec.C1326b>> mo34712i(String str) {
        final RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            a.mo35874a(1);
        } else {
            a.mo35871a(1, str);
        }
        return this.f9612a.getInvalidationTracker().m35917a(new String[]{"WorkTag", "WorkProgress", "workspec", "worktag"}, true, (Callable) new Callable<List<WorkSpec.C1326b>>() { // from class: androidx.work.impl.b.t.3
            /* renamed from: a */
            public List<WorkSpec.C1326b> call() throws Exception {
                WorkSpecDao_Impl.this.f9612a.beginTransaction();
                try {
                    Cursor a2 = DBUtil.m35958a(WorkSpecDao_Impl.this.f9612a, a, true, null);
                    int b = CursorUtil.m35962b(a2, "id");
                    int b2 = CursorUtil.m35962b(a2, "state");
                    int b3 = CursorUtil.m35962b(a2, "output");
                    int b4 = CursorUtil.m35962b(a2, "run_attempt_count");
                    ArrayMap aVar = new ArrayMap();
                    ArrayMap aVar2 = new ArrayMap();
                    while (a2.moveToNext()) {
                        if (!a2.isNull(b)) {
                            String string = a2.getString(b);
                            if (((ArrayList) aVar.get(string)) == null) {
                                aVar.put(string, new ArrayList());
                            }
                        }
                        if (!a2.isNull(b)) {
                            String string2 = a2.getString(b);
                            if (((ArrayList) aVar2.get(string2)) == null) {
                                aVar2.put(string2, new ArrayList());
                            }
                        }
                    }
                    a2.moveToPosition(-1);
                    WorkSpecDao_Impl.this.m34739a(aVar);
                    WorkSpecDao_Impl.this.m34729b(aVar2);
                    ArrayList arrayList = new ArrayList(a2.getCount());
                    while (a2.moveToNext()) {
                        ArrayList arrayList2 = !a2.isNull(b) ? (ArrayList) aVar.get(a2.getString(b)) : null;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        ArrayList arrayList3 = !a2.isNull(b) ? (ArrayList) aVar2.get(a2.getString(b)) : null;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        WorkSpec.C1326b bVar = new WorkSpec.C1326b();
                        bVar.f9606a = a2.getString(b);
                        bVar.f9607b = WorkTypeConverters.m34698a(a2.getInt(b2));
                        bVar.f9608c = Data.m34901a(a2.getBlob(b3));
                        bVar.f9609d = a2.getInt(b4);
                        bVar.f9610e = arrayList2;
                        bVar.f9611f = arrayList3;
                        arrayList.add(bVar);
                    }
                    WorkSpecDao_Impl.this.f9612a.setTransactionSuccessful();
                    a2.close();
                    return arrayList;
                } finally {
                    WorkSpecDao_Impl.this.f9612a.endTransaction();
                }
            }

            protected void finalize() {
                a.m35883a();
            }
        });
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: j */
    public List<WorkSpec.C1326b> mo34711j(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            a.mo35874a(1);
        } else {
            a.mo35871a(1, str);
        }
        this.f9612a.assertNotSuspendingTransaction();
        this.f9612a.beginTransaction();
        try {
            Cursor a2 = DBUtil.m35958a(this.f9612a, a, true, null);
            int b = CursorUtil.m35962b(a2, "id");
            int b2 = CursorUtil.m35962b(a2, "state");
            int b3 = CursorUtil.m35962b(a2, "output");
            int b4 = CursorUtil.m35962b(a2, "run_attempt_count");
            ArrayMap<String, ArrayList<String>> aVar = new ArrayMap<>();
            ArrayMap<String, ArrayList<Data>> aVar2 = new ArrayMap<>();
            while (a2.moveToNext()) {
                if (!a2.isNull(b)) {
                    String string = a2.getString(b);
                    if (aVar.get(string) == null) {
                        aVar.put(string, new ArrayList<>());
                    }
                }
                if (!a2.isNull(b)) {
                    String string2 = a2.getString(b);
                    if (aVar2.get(string2) == null) {
                        aVar2.put(string2, new ArrayList<>());
                    }
                }
            }
            a2.moveToPosition(-1);
            m34739a(aVar);
            m34729b(aVar2);
            ArrayList arrayList = new ArrayList(a2.getCount());
            while (a2.moveToNext()) {
                ArrayList<String> arrayList2 = !a2.isNull(b) ? aVar.get(a2.getString(b)) : null;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                }
                ArrayList<Data> arrayList3 = !a2.isNull(b) ? aVar2.get(a2.getString(b)) : null;
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList<>();
                }
                WorkSpec.C1326b bVar = new WorkSpec.C1326b();
                bVar.f9606a = a2.getString(b);
                bVar.f9607b = WorkTypeConverters.m34698a(a2.getInt(b2));
                bVar.f9608c = Data.m34901a(a2.getBlob(b3));
                bVar.f9609d = a2.getInt(b4);
                bVar.f9610e = arrayList2;
                bVar.f9611f = arrayList3;
                arrayList.add(bVar);
            }
            this.f9612a.setTransactionSuccessful();
            a2.close();
            a.m35883a();
            return arrayList;
        } finally {
            this.f9612a.endTransaction();
        }
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: k */
    public LiveData<List<WorkSpec.C1326b>> mo34710k(String str) {
        final RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            a.mo35874a(1);
        } else {
            a.mo35871a(1, str);
        }
        return this.f9612a.getInvalidationTracker().m35917a(new String[]{"WorkTag", "WorkProgress", "workspec", "workname"}, true, (Callable) new Callable<List<WorkSpec.C1326b>>() { // from class: androidx.work.impl.b.t.4
            /* renamed from: a */
            public List<WorkSpec.C1326b> call() throws Exception {
                WorkSpecDao_Impl.this.f9612a.beginTransaction();
                try {
                    Cursor a2 = DBUtil.m35958a(WorkSpecDao_Impl.this.f9612a, a, true, null);
                    int b = CursorUtil.m35962b(a2, "id");
                    int b2 = CursorUtil.m35962b(a2, "state");
                    int b3 = CursorUtil.m35962b(a2, "output");
                    int b4 = CursorUtil.m35962b(a2, "run_attempt_count");
                    ArrayMap aVar = new ArrayMap();
                    ArrayMap aVar2 = new ArrayMap();
                    while (a2.moveToNext()) {
                        if (!a2.isNull(b)) {
                            String string = a2.getString(b);
                            if (((ArrayList) aVar.get(string)) == null) {
                                aVar.put(string, new ArrayList());
                            }
                        }
                        if (!a2.isNull(b)) {
                            String string2 = a2.getString(b);
                            if (((ArrayList) aVar2.get(string2)) == null) {
                                aVar2.put(string2, new ArrayList());
                            }
                        }
                    }
                    a2.moveToPosition(-1);
                    WorkSpecDao_Impl.this.m34739a(aVar);
                    WorkSpecDao_Impl.this.m34729b(aVar2);
                    ArrayList arrayList = new ArrayList(a2.getCount());
                    while (a2.moveToNext()) {
                        ArrayList arrayList2 = !a2.isNull(b) ? (ArrayList) aVar.get(a2.getString(b)) : null;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        ArrayList arrayList3 = !a2.isNull(b) ? (ArrayList) aVar2.get(a2.getString(b)) : null;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        WorkSpec.C1326b bVar = new WorkSpec.C1326b();
                        bVar.f9606a = a2.getString(b);
                        bVar.f9607b = WorkTypeConverters.m34698a(a2.getInt(b2));
                        bVar.f9608c = Data.m34901a(a2.getBlob(b3));
                        bVar.f9609d = a2.getInt(b4);
                        bVar.f9610e = arrayList2;
                        bVar.f9611f = arrayList3;
                        arrayList.add(bVar);
                    }
                    WorkSpecDao_Impl.this.f9612a.setTransactionSuccessful();
                    a2.close();
                    return arrayList;
                } finally {
                    WorkSpecDao_Impl.this.f9612a.endTransaction();
                }
            }

            protected void finalize() {
                a.m35883a();
            }
        });
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: l */
    public List<Data> mo34709l(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        if (str == null) {
            a.mo35874a(1);
        } else {
            a.mo35871a(1, str);
        }
        this.f9612a.assertNotSuspendingTransaction();
        Cursor a2 = DBUtil.m35958a(this.f9612a, a, false, null);
        try {
            ArrayList arrayList = new ArrayList(a2.getCount());
            while (a2.moveToNext()) {
                arrayList.add(Data.m34901a(a2.getBlob(0)));
            }
            return arrayList;
        } finally {
            a2.close();
            a.m35883a();
        }
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: m */
    public List<String> mo34708m(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            a.mo35874a(1);
        } else {
            a.mo35871a(1, str);
        }
        this.f9612a.assertNotSuspendingTransaction();
        Cursor a2 = DBUtil.m35958a(this.f9612a, a, false, null);
        try {
            ArrayList arrayList = new ArrayList(a2.getCount());
            while (a2.moveToNext()) {
                arrayList.add(a2.getString(0));
            }
            return arrayList;
        } finally {
            a2.close();
            a.m35883a();
        }
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: n */
    public List<String> mo34707n(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            a.mo35874a(1);
        } else {
            a.mo35871a(1, str);
        }
        this.f9612a.assertNotSuspendingTransaction();
        Cursor a2 = DBUtil.m35958a(this.f9612a, a, false, null);
        try {
            ArrayList arrayList = new ArrayList(a2.getCount());
            while (a2.moveToNext()) {
                arrayList.add(a2.getString(0));
            }
            return arrayList;
        } finally {
            a2.close();
            a.m35883a();
        }
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: b */
    public List<String> mo34730b() {
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5)", 0);
        this.f9612a.assertNotSuspendingTransaction();
        Cursor a2 = DBUtil.m35958a(this.f9612a, a, false, null);
        try {
            ArrayList arrayList = new ArrayList(a2.getCount());
            while (a2.moveToNext()) {
                arrayList.add(a2.getString(0));
            }
            return arrayList;
        } finally {
            a2.close();
            a.m35883a();
        }
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: a */
    public List<WorkSpec> mo34741a(int i) {
        RoomSQLiteQuery mVar;
        Throwable th;
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground` FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY period_start_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))", 1);
        a.mo35872a(1, i);
        this.f9612a.assertNotSuspendingTransaction();
        Cursor a2 = DBUtil.m35958a(this.f9612a, a, false, null);
        try {
            int b = CursorUtil.m35962b(a2, "required_network_type");
            int b2 = CursorUtil.m35962b(a2, "requires_charging");
            int b3 = CursorUtil.m35962b(a2, "requires_device_idle");
            int b4 = CursorUtil.m35962b(a2, "requires_battery_not_low");
            int b5 = CursorUtil.m35962b(a2, "requires_storage_not_low");
            int b6 = CursorUtil.m35962b(a2, "trigger_content_update_delay");
            int b7 = CursorUtil.m35962b(a2, "trigger_max_content_delay");
            int b8 = CursorUtil.m35962b(a2, "content_uri_triggers");
            int b9 = CursorUtil.m35962b(a2, "id");
            int b10 = CursorUtil.m35962b(a2, "state");
            int b11 = CursorUtil.m35962b(a2, "worker_class_name");
            int b12 = CursorUtil.m35962b(a2, "input_merger_class_name");
            int b13 = CursorUtil.m35962b(a2, "input");
            int b14 = CursorUtil.m35962b(a2, "output");
            mVar = a;
            try {
                int b15 = CursorUtil.m35962b(a2, "initial_delay");
                int b16 = CursorUtil.m35962b(a2, "interval_duration");
                int b17 = CursorUtil.m35962b(a2, "flex_duration");
                int b18 = CursorUtil.m35962b(a2, "run_attempt_count");
                int b19 = CursorUtil.m35962b(a2, "backoff_policy");
                int b20 = CursorUtil.m35962b(a2, "backoff_delay_duration");
                int b21 = CursorUtil.m35962b(a2, "period_start_time");
                int b22 = CursorUtil.m35962b(a2, "minimum_retention_duration");
                int b23 = CursorUtil.m35962b(a2, "schedule_requested_at");
                int b24 = CursorUtil.m35962b(a2, "run_in_foreground");
                int i2 = b14;
                ArrayList arrayList = new ArrayList(a2.getCount());
                while (a2.moveToNext()) {
                    String string = a2.getString(b9);
                    String string2 = a2.getString(b11);
                    Constraints bVar = new Constraints();
                    bVar.m34942a(WorkTypeConverters.m34691c(a2.getInt(b)));
                    bVar.m34940a(a2.getInt(b2) != 0);
                    bVar.m34937b(a2.getInt(b3) != 0);
                    bVar.m34935c(a2.getInt(b4) != 0);
                    bVar.m34933d(a2.getInt(b5) != 0);
                    bVar.m34943a(a2.getLong(b6));
                    bVar.m34938b(a2.getLong(b7));
                    bVar.m34941a(WorkTypeConverters.m34693a(a2.getBlob(b8)));
                    WorkSpec rVar = new WorkSpec(string, string2);
                    rVar.f9588c = WorkTypeConverters.m34698a(a2.getInt(b10));
                    rVar.f9590e = a2.getString(b12);
                    rVar.f9591f = Data.m34901a(a2.getBlob(b13));
                    rVar.f9592g = Data.m34901a(a2.getBlob(i2));
                    i2 = i2;
                    rVar.f9593h = a2.getLong(b15);
                    rVar.f9594i = a2.getLong(b16);
                    rVar.f9595j = a2.getLong(b17);
                    rVar.f9597l = a2.getInt(b18);
                    rVar.f9598m = WorkTypeConverters.m34692b(a2.getInt(b19));
                    b17 = b17;
                    rVar.f9599n = a2.getLong(b20);
                    rVar.f9600o = a2.getLong(b21);
                    b21 = b21;
                    rVar.f9601p = a2.getLong(b22);
                    rVar.f9602q = a2.getLong(b23);
                    rVar.f9603r = a2.getInt(b24) != 0;
                    rVar.f9596k = bVar;
                    arrayList.add(rVar);
                    b23 = b23;
                    b24 = b24;
                    b2 = b2;
                    b12 = b12;
                    b15 = b15;
                    b16 = b16;
                    b18 = b18;
                    b9 = b9;
                    b11 = b11;
                    b = b;
                    b22 = b22;
                    b3 = b3;
                    b20 = b20;
                    b4 = b4;
                    b19 = b19;
                }
                a2.close();
                mVar.m35883a();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                a2.close();
                mVar.m35883a();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            mVar = a;
        }
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: d */
    public List<WorkSpec> mo34721d() {
        RoomSQLiteQuery mVar;
        Throwable th;
        int b;
        int b2;
        int b3;
        int b4;
        int b5;
        int b6;
        int b7;
        int b8;
        int b9;
        int b10;
        int b11;
        int b12;
        int b13;
        int b14;
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground` FROM workspec WHERE state=0 ORDER BY period_start_time", 0);
        this.f9612a.assertNotSuspendingTransaction();
        Cursor a2 = DBUtil.m35958a(this.f9612a, a, false, null);
        try {
            b = CursorUtil.m35962b(a2, "required_network_type");
            b2 = CursorUtil.m35962b(a2, "requires_charging");
            b3 = CursorUtil.m35962b(a2, "requires_device_idle");
            b4 = CursorUtil.m35962b(a2, "requires_battery_not_low");
            b5 = CursorUtil.m35962b(a2, "requires_storage_not_low");
            b6 = CursorUtil.m35962b(a2, "trigger_content_update_delay");
            b7 = CursorUtil.m35962b(a2, "trigger_max_content_delay");
            b8 = CursorUtil.m35962b(a2, "content_uri_triggers");
            b9 = CursorUtil.m35962b(a2, "id");
            b10 = CursorUtil.m35962b(a2, "state");
            b11 = CursorUtil.m35962b(a2, "worker_class_name");
            b12 = CursorUtil.m35962b(a2, "input_merger_class_name");
            b13 = CursorUtil.m35962b(a2, "input");
            b14 = CursorUtil.m35962b(a2, "output");
            mVar = a;
        } catch (Throwable th2) {
            th = th2;
            mVar = a;
        }
        try {
            int b15 = CursorUtil.m35962b(a2, "initial_delay");
            int b16 = CursorUtil.m35962b(a2, "interval_duration");
            int b17 = CursorUtil.m35962b(a2, "flex_duration");
            int b18 = CursorUtil.m35962b(a2, "run_attempt_count");
            int b19 = CursorUtil.m35962b(a2, "backoff_policy");
            int b20 = CursorUtil.m35962b(a2, "backoff_delay_duration");
            int b21 = CursorUtil.m35962b(a2, "period_start_time");
            int b22 = CursorUtil.m35962b(a2, "minimum_retention_duration");
            int b23 = CursorUtil.m35962b(a2, "schedule_requested_at");
            int b24 = CursorUtil.m35962b(a2, "run_in_foreground");
            int i = b14;
            ArrayList arrayList = new ArrayList(a2.getCount());
            while (a2.moveToNext()) {
                String string = a2.getString(b9);
                String string2 = a2.getString(b11);
                Constraints bVar = new Constraints();
                bVar.m34942a(WorkTypeConverters.m34691c(a2.getInt(b)));
                bVar.m34940a(a2.getInt(b2) != 0);
                bVar.m34937b(a2.getInt(b3) != 0);
                bVar.m34935c(a2.getInt(b4) != 0);
                bVar.m34933d(a2.getInt(b5) != 0);
                bVar.m34943a(a2.getLong(b6));
                bVar.m34938b(a2.getLong(b7));
                bVar.m34941a(WorkTypeConverters.m34693a(a2.getBlob(b8)));
                WorkSpec rVar = new WorkSpec(string, string2);
                rVar.f9588c = WorkTypeConverters.m34698a(a2.getInt(b10));
                rVar.f9590e = a2.getString(b12);
                rVar.f9591f = Data.m34901a(a2.getBlob(b13));
                rVar.f9592g = Data.m34901a(a2.getBlob(i));
                i = i;
                rVar.f9593h = a2.getLong(b15);
                rVar.f9594i = a2.getLong(b16);
                rVar.f9595j = a2.getLong(b17);
                rVar.f9597l = a2.getInt(b18);
                rVar.f9598m = WorkTypeConverters.m34692b(a2.getInt(b19));
                b17 = b17;
                rVar.f9599n = a2.getLong(b20);
                rVar.f9600o = a2.getLong(b21);
                b21 = b21;
                rVar.f9601p = a2.getLong(b22);
                rVar.f9602q = a2.getLong(b23);
                rVar.f9603r = a2.getInt(b24) != 0;
                rVar.f9596k = bVar;
                arrayList.add(rVar);
                b23 = b23;
                b24 = b24;
                b2 = b2;
                b13 = b13;
                b15 = b15;
                b16 = b16;
                b18 = b18;
                b9 = b9;
                b11 = b11;
                b = b;
                b22 = b22;
                b3 = b3;
                b20 = b20;
                b4 = b4;
                b19 = b19;
            }
            a2.close();
            mVar.m35883a();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            a2.close();
            mVar.m35883a();
            throw th;
        }
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: e */
    public List<WorkSpec> mo34719e() {
        RoomSQLiteQuery mVar;
        Throwable th;
        int b;
        int b2;
        int b3;
        int b4;
        int b5;
        int b6;
        int b7;
        int b8;
        int b9;
        int b10;
        int b11;
        int b12;
        int b13;
        int b14;
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground` FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.f9612a.assertNotSuspendingTransaction();
        Cursor a2 = DBUtil.m35958a(this.f9612a, a, false, null);
        try {
            b = CursorUtil.m35962b(a2, "required_network_type");
            b2 = CursorUtil.m35962b(a2, "requires_charging");
            b3 = CursorUtil.m35962b(a2, "requires_device_idle");
            b4 = CursorUtil.m35962b(a2, "requires_battery_not_low");
            b5 = CursorUtil.m35962b(a2, "requires_storage_not_low");
            b6 = CursorUtil.m35962b(a2, "trigger_content_update_delay");
            b7 = CursorUtil.m35962b(a2, "trigger_max_content_delay");
            b8 = CursorUtil.m35962b(a2, "content_uri_triggers");
            b9 = CursorUtil.m35962b(a2, "id");
            b10 = CursorUtil.m35962b(a2, "state");
            b11 = CursorUtil.m35962b(a2, "worker_class_name");
            b12 = CursorUtil.m35962b(a2, "input_merger_class_name");
            b13 = CursorUtil.m35962b(a2, "input");
            b14 = CursorUtil.m35962b(a2, "output");
            mVar = a;
        } catch (Throwable th2) {
            th = th2;
            mVar = a;
        }
        try {
            int b15 = CursorUtil.m35962b(a2, "initial_delay");
            int b16 = CursorUtil.m35962b(a2, "interval_duration");
            int b17 = CursorUtil.m35962b(a2, "flex_duration");
            int b18 = CursorUtil.m35962b(a2, "run_attempt_count");
            int b19 = CursorUtil.m35962b(a2, "backoff_policy");
            int b20 = CursorUtil.m35962b(a2, "backoff_delay_duration");
            int b21 = CursorUtil.m35962b(a2, "period_start_time");
            int b22 = CursorUtil.m35962b(a2, "minimum_retention_duration");
            int b23 = CursorUtil.m35962b(a2, "schedule_requested_at");
            int b24 = CursorUtil.m35962b(a2, "run_in_foreground");
            int i = b14;
            ArrayList arrayList = new ArrayList(a2.getCount());
            while (a2.moveToNext()) {
                String string = a2.getString(b9);
                String string2 = a2.getString(b11);
                Constraints bVar = new Constraints();
                bVar.m34942a(WorkTypeConverters.m34691c(a2.getInt(b)));
                bVar.m34940a(a2.getInt(b2) != 0);
                bVar.m34937b(a2.getInt(b3) != 0);
                bVar.m34935c(a2.getInt(b4) != 0);
                bVar.m34933d(a2.getInt(b5) != 0);
                bVar.m34943a(a2.getLong(b6));
                bVar.m34938b(a2.getLong(b7));
                bVar.m34941a(WorkTypeConverters.m34693a(a2.getBlob(b8)));
                WorkSpec rVar = new WorkSpec(string, string2);
                rVar.f9588c = WorkTypeConverters.m34698a(a2.getInt(b10));
                rVar.f9590e = a2.getString(b12);
                rVar.f9591f = Data.m34901a(a2.getBlob(b13));
                rVar.f9592g = Data.m34901a(a2.getBlob(i));
                i = i;
                rVar.f9593h = a2.getLong(b15);
                rVar.f9594i = a2.getLong(b16);
                rVar.f9595j = a2.getLong(b17);
                rVar.f9597l = a2.getInt(b18);
                rVar.f9598m = WorkTypeConverters.m34692b(a2.getInt(b19));
                b17 = b17;
                rVar.f9599n = a2.getLong(b20);
                rVar.f9600o = a2.getLong(b21);
                b21 = b21;
                rVar.f9601p = a2.getLong(b22);
                rVar.f9602q = a2.getLong(b23);
                rVar.f9603r = a2.getInt(b24) != 0;
                rVar.f9596k = bVar;
                arrayList.add(rVar);
                b23 = b23;
                b24 = b24;
                b2 = b2;
                b13 = b13;
                b15 = b15;
                b16 = b16;
                b18 = b18;
                b9 = b9;
                b11 = b11;
                b = b;
                b22 = b22;
                b3 = b3;
                b20 = b20;
                b4 = b4;
                b19 = b19;
            }
            a2.close();
            mVar.m35883a();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            a2.close();
            mVar.m35883a();
            throw th;
        }
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: f */
    public List<WorkSpec> mo34717f() {
        RoomSQLiteQuery mVar;
        Throwable th;
        int b;
        int b2;
        int b3;
        int b4;
        int b5;
        int b6;
        int b7;
        int b8;
        int b9;
        int b10;
        int b11;
        int b12;
        int b13;
        int b14;
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground` FROM workspec WHERE state=1", 0);
        this.f9612a.assertNotSuspendingTransaction();
        Cursor a2 = DBUtil.m35958a(this.f9612a, a, false, null);
        try {
            b = CursorUtil.m35962b(a2, "required_network_type");
            b2 = CursorUtil.m35962b(a2, "requires_charging");
            b3 = CursorUtil.m35962b(a2, "requires_device_idle");
            b4 = CursorUtil.m35962b(a2, "requires_battery_not_low");
            b5 = CursorUtil.m35962b(a2, "requires_storage_not_low");
            b6 = CursorUtil.m35962b(a2, "trigger_content_update_delay");
            b7 = CursorUtil.m35962b(a2, "trigger_max_content_delay");
            b8 = CursorUtil.m35962b(a2, "content_uri_triggers");
            b9 = CursorUtil.m35962b(a2, "id");
            b10 = CursorUtil.m35962b(a2, "state");
            b11 = CursorUtil.m35962b(a2, "worker_class_name");
            b12 = CursorUtil.m35962b(a2, "input_merger_class_name");
            b13 = CursorUtil.m35962b(a2, "input");
            b14 = CursorUtil.m35962b(a2, "output");
            mVar = a;
        } catch (Throwable th2) {
            th = th2;
            mVar = a;
        }
        try {
            int b15 = CursorUtil.m35962b(a2, "initial_delay");
            int b16 = CursorUtil.m35962b(a2, "interval_duration");
            int b17 = CursorUtil.m35962b(a2, "flex_duration");
            int b18 = CursorUtil.m35962b(a2, "run_attempt_count");
            int b19 = CursorUtil.m35962b(a2, "backoff_policy");
            int b20 = CursorUtil.m35962b(a2, "backoff_delay_duration");
            int b21 = CursorUtil.m35962b(a2, "period_start_time");
            int b22 = CursorUtil.m35962b(a2, "minimum_retention_duration");
            int b23 = CursorUtil.m35962b(a2, "schedule_requested_at");
            int b24 = CursorUtil.m35962b(a2, "run_in_foreground");
            int i = b14;
            ArrayList arrayList = new ArrayList(a2.getCount());
            while (a2.moveToNext()) {
                String string = a2.getString(b9);
                String string2 = a2.getString(b11);
                Constraints bVar = new Constraints();
                bVar.m34942a(WorkTypeConverters.m34691c(a2.getInt(b)));
                bVar.m34940a(a2.getInt(b2) != 0);
                bVar.m34937b(a2.getInt(b3) != 0);
                bVar.m34935c(a2.getInt(b4) != 0);
                bVar.m34933d(a2.getInt(b5) != 0);
                bVar.m34943a(a2.getLong(b6));
                bVar.m34938b(a2.getLong(b7));
                bVar.m34941a(WorkTypeConverters.m34693a(a2.getBlob(b8)));
                WorkSpec rVar = new WorkSpec(string, string2);
                rVar.f9588c = WorkTypeConverters.m34698a(a2.getInt(b10));
                rVar.f9590e = a2.getString(b12);
                rVar.f9591f = Data.m34901a(a2.getBlob(b13));
                rVar.f9592g = Data.m34901a(a2.getBlob(i));
                i = i;
                rVar.f9593h = a2.getLong(b15);
                rVar.f9594i = a2.getLong(b16);
                rVar.f9595j = a2.getLong(b17);
                rVar.f9597l = a2.getInt(b18);
                rVar.f9598m = WorkTypeConverters.m34692b(a2.getInt(b19));
                b17 = b17;
                rVar.f9599n = a2.getLong(b20);
                rVar.f9600o = a2.getLong(b21);
                b21 = b21;
                rVar.f9601p = a2.getLong(b22);
                rVar.f9602q = a2.getLong(b23);
                rVar.f9603r = a2.getInt(b24) != 0;
                rVar.f9596k = bVar;
                arrayList.add(rVar);
                b23 = b23;
                b24 = b24;
                b2 = b2;
                b13 = b13;
                b15 = b15;
                b16 = b16;
                b18 = b18;
                b9 = b9;
                b11 = b11;
                b = b;
                b22 = b22;
                b3 = b3;
                b20 = b20;
                b4 = b4;
                b19 = b19;
            }
            a2.close();
            mVar.m35883a();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            a2.close();
            mVar.m35883a();
            throw th;
        }
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: a */
    public List<WorkSpec> mo34740a(long j) {
        RoomSQLiteQuery mVar;
        Throwable th;
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground` FROM workspec WHERE period_start_time >= ? AND state IN (2, 3, 5) ORDER BY period_start_time DESC", 1);
        a.mo35872a(1, j);
        this.f9612a.assertNotSuspendingTransaction();
        Cursor a2 = DBUtil.m35958a(this.f9612a, a, false, null);
        try {
            int b = CursorUtil.m35962b(a2, "required_network_type");
            int b2 = CursorUtil.m35962b(a2, "requires_charging");
            int b3 = CursorUtil.m35962b(a2, "requires_device_idle");
            int b4 = CursorUtil.m35962b(a2, "requires_battery_not_low");
            int b5 = CursorUtil.m35962b(a2, "requires_storage_not_low");
            int b6 = CursorUtil.m35962b(a2, "trigger_content_update_delay");
            int b7 = CursorUtil.m35962b(a2, "trigger_max_content_delay");
            int b8 = CursorUtil.m35962b(a2, "content_uri_triggers");
            int b9 = CursorUtil.m35962b(a2, "id");
            int b10 = CursorUtil.m35962b(a2, "state");
            int b11 = CursorUtil.m35962b(a2, "worker_class_name");
            int b12 = CursorUtil.m35962b(a2, "input_merger_class_name");
            int b13 = CursorUtil.m35962b(a2, "input");
            int b14 = CursorUtil.m35962b(a2, "output");
            mVar = a;
            try {
                int b15 = CursorUtil.m35962b(a2, "initial_delay");
                int b16 = CursorUtil.m35962b(a2, "interval_duration");
                int b17 = CursorUtil.m35962b(a2, "flex_duration");
                int b18 = CursorUtil.m35962b(a2, "run_attempt_count");
                int b19 = CursorUtil.m35962b(a2, "backoff_policy");
                int b20 = CursorUtil.m35962b(a2, "backoff_delay_duration");
                int b21 = CursorUtil.m35962b(a2, "period_start_time");
                int b22 = CursorUtil.m35962b(a2, "minimum_retention_duration");
                int b23 = CursorUtil.m35962b(a2, "schedule_requested_at");
                int b24 = CursorUtil.m35962b(a2, "run_in_foreground");
                int i = b14;
                ArrayList arrayList = new ArrayList(a2.getCount());
                while (a2.moveToNext()) {
                    String string = a2.getString(b9);
                    String string2 = a2.getString(b11);
                    Constraints bVar = new Constraints();
                    bVar.m34942a(WorkTypeConverters.m34691c(a2.getInt(b)));
                    bVar.m34940a(a2.getInt(b2) != 0);
                    bVar.m34937b(a2.getInt(b3) != 0);
                    bVar.m34935c(a2.getInt(b4) != 0);
                    bVar.m34933d(a2.getInt(b5) != 0);
                    bVar.m34943a(a2.getLong(b6));
                    bVar.m34938b(a2.getLong(b7));
                    bVar.m34941a(WorkTypeConverters.m34693a(a2.getBlob(b8)));
                    WorkSpec rVar = new WorkSpec(string, string2);
                    rVar.f9588c = WorkTypeConverters.m34698a(a2.getInt(b10));
                    rVar.f9590e = a2.getString(b12);
                    rVar.f9591f = Data.m34901a(a2.getBlob(b13));
                    rVar.f9592g = Data.m34901a(a2.getBlob(i));
                    i = i;
                    rVar.f9593h = a2.getLong(b15);
                    rVar.f9594i = a2.getLong(b16);
                    rVar.f9595j = a2.getLong(b17);
                    rVar.f9597l = a2.getInt(b18);
                    rVar.f9598m = WorkTypeConverters.m34692b(a2.getInt(b19));
                    b17 = b17;
                    rVar.f9599n = a2.getLong(b20);
                    rVar.f9600o = a2.getLong(b21);
                    b21 = b21;
                    rVar.f9601p = a2.getLong(b22);
                    rVar.f9602q = a2.getLong(b23);
                    rVar.f9603r = a2.getInt(b24) != 0;
                    rVar.f9596k = bVar;
                    arrayList.add(rVar);
                    b2 = b2;
                    b23 = b23;
                    b24 = b24;
                    b12 = b12;
                    b15 = b15;
                    b16 = b16;
                    b18 = b18;
                    b9 = b9;
                    b11 = b11;
                    b = b;
                    b22 = b22;
                    b3 = b3;
                    b20 = b20;
                    b4 = b4;
                    b19 = b19;
                }
                a2.close();
                mVar.m35883a();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                a2.close();
                mVar.m35883a();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            mVar = a;
        }
    }

    @Override // androidx.work.impl.p066b.WorkSpecDao
    /* renamed from: a */
    public int mo34738a(WorkInfo.State state, String... strArr) {
        this.f9612a.assertNotSuspendingTransaction();
        StringBuilder a = StringUtil.m35949a();
        a.append("UPDATE workspec SET state=");
        a.append("?");
        a.append(" WHERE id IN (");
        StringUtil.m35947a(a, strArr.length);
        a.append(")");
        SupportSQLiteStatement compileStatement = this.f9612a.compileStatement(a.toString());
        compileStatement.mo35872a(1, WorkTypeConverters.m34695a(state));
        int i = 2;
        for (String str : strArr) {
            if (str == null) {
                compileStatement.mo35874a(i);
            } else {
                compileStatement.mo35871a(i, str);
            }
            i++;
        }
        this.f9612a.beginTransaction();
        try {
            int b = compileStatement.mo37228b();
            this.f9612a.setTransactionSuccessful();
            return b;
        } finally {
            this.f9612a.endTransaction();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m34739a(ArrayMap<String, ArrayList<String>> aVar) {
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
                    aVar3.put(aVar.m42201b(i), aVar.m42199c(i));
                    i++;
                    i2++;
                    if (i2 == 999) {
                        m34739a(aVar3);
                        aVar3 = new ArrayMap<>((int) RoomDatabase.MAX_BIND_PARAMETER_CNT);
                        i2 = 0;
                    }
                }
                if (i2 > 0) {
                    m34739a(aVar3);
                    return;
                }
                return;
            }
            StringBuilder a = StringUtil.m35949a();
            a.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
            int size2 = keySet.size();
            StringUtil.m35947a(a, size2);
            a.append(")");
            RoomSQLiteQuery a2 = RoomSQLiteQuery.m35879a(a.toString(), size2 + 0);
            int i3 = 1;
            for (String str : keySet) {
                if (str == null) {
                    a2.mo35874a(i3);
                } else {
                    a2.mo35871a(i3, str);
                }
                i3++;
            }
            Cursor a3 = DBUtil.m35958a(this.f9612a, a2, false, null);
            try {
                int a4 = CursorUtil.m35963a(a3, "work_spec_id");
                if (a4 != -1) {
                    while (a3.moveToNext()) {
                        if (!a3.isNull(a4) && (arrayList = aVar.get(a3.getString(a4))) != null) {
                            arrayList.add(a3.getString(0));
                        }
                    }
                }
            } finally {
                a3.close();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m34729b(ArrayMap<String, ArrayList<Data>> aVar) {
        ArrayList<Data> arrayList;
        Set<String> keySet = aVar.keySet();
        if (!keySet.isEmpty()) {
            if (aVar.size() > 999) {
                ArrayMap<String, ArrayList<Data>> aVar2 = new ArrayMap<>((int) RoomDatabase.MAX_BIND_PARAMETER_CNT);
                int size = aVar.size();
                ArrayMap<String, ArrayList<Data>> aVar3 = aVar2;
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    aVar3.put(aVar.m42201b(i), aVar.m42199c(i));
                    i++;
                    i2++;
                    if (i2 == 999) {
                        m34729b(aVar3);
                        aVar3 = new ArrayMap<>((int) RoomDatabase.MAX_BIND_PARAMETER_CNT);
                        i2 = 0;
                    }
                }
                if (i2 > 0) {
                    m34729b(aVar3);
                    return;
                }
                return;
            }
            StringBuilder a = StringUtil.m35949a();
            a.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
            int size2 = keySet.size();
            StringUtil.m35947a(a, size2);
            a.append(")");
            RoomSQLiteQuery a2 = RoomSQLiteQuery.m35879a(a.toString(), size2 + 0);
            int i3 = 1;
            for (String str : keySet) {
                if (str == null) {
                    a2.mo35874a(i3);
                } else {
                    a2.mo35871a(i3, str);
                }
                i3++;
            }
            Cursor a3 = DBUtil.m35958a(this.f9612a, a2, false, null);
            try {
                int a4 = CursorUtil.m35963a(a3, "work_spec_id");
                if (a4 != -1) {
                    while (a3.moveToNext()) {
                        if (!a3.isNull(a4) && (arrayList = aVar.get(a3.getString(a4))) != null) {
                            arrayList.add(Data.m34901a(a3.getBlob(0)));
                        }
                    }
                }
            } finally {
                a3.close();
            }
        }
    }
}
