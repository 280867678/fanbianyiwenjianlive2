package androidx.work.impl.n;

import android.database.Cursor;
import androidx.lifecycle.LiveData;
import androidx.room.RoomDatabase;
import androidx.room.e1;
import androidx.room.t1;
import androidx.room.y1;
import androidx.work.WorkInfo;
import androidx.work.impl.n.r;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* compiled from: WorkSpecDao_Impl.java */
/* loaded from: classes.dex */
public final class t implements s {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f2318a;

    /* renamed from: b  reason: collision with root package name */
    private final e1<r> f2319b;

    /* renamed from: c  reason: collision with root package name */
    private final y1 f2320c;

    /* renamed from: d  reason: collision with root package name */
    private final y1 f2321d;
    private final y1 e;
    private final y1 f;
    private final y1 g;
    private final y1 h;
    private final y1 i;
    private final y1 j;

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class a implements Callable<List<r.c>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ t1 f2322a;

        a(t1 t1Var) {
            this.f2322a = t1Var;
        }

        protected void finalize() {
            this.f2322a.d();
        }

        @Override // java.util.concurrent.Callable
        public List<r.c> call() throws Exception {
            t.this.f2318a.beginTransaction();
            try {
                Cursor a2 = androidx.room.c2.c.a(t.this.f2318a, this.f2322a, true, null);
                int c2 = androidx.room.c2.b.c(a2, "id");
                int c3 = androidx.room.c2.b.c(a2, "state");
                int c4 = androidx.room.c2.b.c(a2, "output");
                int c5 = androidx.room.c2.b.c(a2, "run_attempt_count");
                b.b.a aVar = new b.b.a();
                b.b.a aVar2 = new b.b.a();
                while (a2.moveToNext()) {
                    if (!a2.isNull(c2)) {
                        String string = a2.getString(c2);
                        if (((ArrayList) aVar.get(string)) == null) {
                            aVar.put(string, new ArrayList());
                        }
                    }
                    if (!a2.isNull(c2)) {
                        String string2 = a2.getString(c2);
                        if (((ArrayList) aVar2.get(string2)) == null) {
                            aVar2.put(string2, new ArrayList());
                        }
                    }
                }
                a2.moveToPosition(-1);
                t.this.b(aVar);
                t.this.a(aVar2);
                ArrayList arrayList = new ArrayList(a2.getCount());
                while (a2.moveToNext()) {
                    ArrayList arrayList2 = !a2.isNull(c2) ? (ArrayList) aVar.get(a2.getString(c2)) : null;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    ArrayList arrayList3 = !a2.isNull(c2) ? (ArrayList) aVar2.get(a2.getString(c2)) : null;
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    r.c cVar = new r.c();
                    cVar.f2314a = a2.getString(c2);
                    cVar.f2315b = x.c(a2.getInt(c3));
                    cVar.f2316c = androidx.work.d.b(a2.getBlob(c4));
                    cVar.f2317d = a2.getInt(c5);
                    cVar.e = arrayList2;
                    cVar.f = arrayList3;
                    arrayList.add(cVar);
                }
                t.this.f2318a.setTransactionSuccessful();
                a2.close();
                return arrayList;
            } finally {
                t.this.f2318a.endTransaction();
            }
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class b implements Callable<List<r.c>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ t1 f2324a;

        b(t1 t1Var) {
            this.f2324a = t1Var;
        }

        protected void finalize() {
            this.f2324a.d();
        }

        @Override // java.util.concurrent.Callable
        public List<r.c> call() throws Exception {
            t.this.f2318a.beginTransaction();
            try {
                Cursor a2 = androidx.room.c2.c.a(t.this.f2318a, this.f2324a, true, null);
                int c2 = androidx.room.c2.b.c(a2, "id");
                int c3 = androidx.room.c2.b.c(a2, "state");
                int c4 = androidx.room.c2.b.c(a2, "output");
                int c5 = androidx.room.c2.b.c(a2, "run_attempt_count");
                b.b.a aVar = new b.b.a();
                b.b.a aVar2 = new b.b.a();
                while (a2.moveToNext()) {
                    if (!a2.isNull(c2)) {
                        String string = a2.getString(c2);
                        if (((ArrayList) aVar.get(string)) == null) {
                            aVar.put(string, new ArrayList());
                        }
                    }
                    if (!a2.isNull(c2)) {
                        String string2 = a2.getString(c2);
                        if (((ArrayList) aVar2.get(string2)) == null) {
                            aVar2.put(string2, new ArrayList());
                        }
                    }
                }
                a2.moveToPosition(-1);
                t.this.b(aVar);
                t.this.a(aVar2);
                ArrayList arrayList = new ArrayList(a2.getCount());
                while (a2.moveToNext()) {
                    ArrayList arrayList2 = !a2.isNull(c2) ? (ArrayList) aVar.get(a2.getString(c2)) : null;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    ArrayList arrayList3 = !a2.isNull(c2) ? (ArrayList) aVar2.get(a2.getString(c2)) : null;
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    r.c cVar = new r.c();
                    cVar.f2314a = a2.getString(c2);
                    cVar.f2315b = x.c(a2.getInt(c3));
                    cVar.f2316c = androidx.work.d.b(a2.getBlob(c4));
                    cVar.f2317d = a2.getInt(c5);
                    cVar.e = arrayList2;
                    cVar.f = arrayList3;
                    arrayList.add(cVar);
                }
                t.this.f2318a.setTransactionSuccessful();
                a2.close();
                return arrayList;
            } finally {
                t.this.f2318a.endTransaction();
            }
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class c implements Callable<List<r.c>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ t1 f2326a;

        c(t1 t1Var) {
            this.f2326a = t1Var;
        }

        protected void finalize() {
            this.f2326a.d();
        }

        @Override // java.util.concurrent.Callable
        public List<r.c> call() throws Exception {
            t.this.f2318a.beginTransaction();
            try {
                Cursor a2 = androidx.room.c2.c.a(t.this.f2318a, this.f2326a, true, null);
                int c2 = androidx.room.c2.b.c(a2, "id");
                int c3 = androidx.room.c2.b.c(a2, "state");
                int c4 = androidx.room.c2.b.c(a2, "output");
                int c5 = androidx.room.c2.b.c(a2, "run_attempt_count");
                b.b.a aVar = new b.b.a();
                b.b.a aVar2 = new b.b.a();
                while (a2.moveToNext()) {
                    if (!a2.isNull(c2)) {
                        String string = a2.getString(c2);
                        if (((ArrayList) aVar.get(string)) == null) {
                            aVar.put(string, new ArrayList());
                        }
                    }
                    if (!a2.isNull(c2)) {
                        String string2 = a2.getString(c2);
                        if (((ArrayList) aVar2.get(string2)) == null) {
                            aVar2.put(string2, new ArrayList());
                        }
                    }
                }
                a2.moveToPosition(-1);
                t.this.b(aVar);
                t.this.a(aVar2);
                ArrayList arrayList = new ArrayList(a2.getCount());
                while (a2.moveToNext()) {
                    ArrayList arrayList2 = !a2.isNull(c2) ? (ArrayList) aVar.get(a2.getString(c2)) : null;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    ArrayList arrayList3 = !a2.isNull(c2) ? (ArrayList) aVar2.get(a2.getString(c2)) : null;
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    r.c cVar = new r.c();
                    cVar.f2314a = a2.getString(c2);
                    cVar.f2315b = x.c(a2.getInt(c3));
                    cVar.f2316c = androidx.work.d.b(a2.getBlob(c4));
                    cVar.f2317d = a2.getInt(c5);
                    cVar.e = arrayList2;
                    cVar.f = arrayList3;
                    arrayList.add(cVar);
                }
                t.this.f2318a.setTransactionSuccessful();
                a2.close();
                return arrayList;
            } finally {
                t.this.f2318a.endTransaction();
            }
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class d extends e1<r> {
        d(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        /* renamed from: a */
        public void bind(b.k.a.h hVar, r rVar) {
            String str = rVar.f2308a;
            if (str == null) {
                hVar.d(1);
            } else {
                hVar.a(1, str);
            }
            hVar.a(2, x.a(rVar.f2309b));
            String str2 = rVar.f2310c;
            if (str2 == null) {
                hVar.d(3);
            } else {
                hVar.a(3, str2);
            }
            String str3 = rVar.f2311d;
            if (str3 == null) {
                hVar.d(4);
            } else {
                hVar.a(4, str3);
            }
            byte[] a2 = androidx.work.d.a(rVar.e);
            if (a2 == null) {
                hVar.d(5);
            } else {
                hVar.a(5, a2);
            }
            byte[] a3 = androidx.work.d.a(rVar.f);
            if (a3 == null) {
                hVar.d(6);
            } else {
                hVar.a(6, a3);
            }
            hVar.a(7, rVar.g);
            hVar.a(8, rVar.h);
            hVar.a(9, rVar.i);
            hVar.a(10, rVar.k);
            hVar.a(11, x.a(rVar.l));
            hVar.a(12, rVar.m);
            hVar.a(13, rVar.n);
            hVar.a(14, rVar.o);
            hVar.a(15, rVar.p);
            hVar.a(16, rVar.q ? 1L : 0L);
            androidx.work.b bVar = rVar.j;
            if (bVar != null) {
                hVar.a(17, x.a(bVar.b()));
                hVar.a(18, bVar.g() ? 1L : 0L);
                hVar.a(19, bVar.h() ? 1L : 0L);
                hVar.a(20, bVar.f() ? 1L : 0L);
                hVar.a(21, bVar.i() ? 1L : 0L);
                hVar.a(22, bVar.c());
                hVar.a(23, bVar.d());
                byte[] a4 = x.a(bVar.a());
                if (a4 == null) {
                    hVar.d(24);
                } else {
                    hVar.a(24, a4);
                }
            } else {
                hVar.d(17);
                hVar.d(18);
                hVar.d(19);
                hVar.d(20);
                hVar.d(21);
                hVar.d(22);
                hVar.d(23);
                hVar.d(24);
            }
        }

        @Override // androidx.room.y1
        public String createQuery() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class e extends y1 {
        e(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.y1
        public String createQuery() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class f extends y1 {
        f(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.y1
        public String createQuery() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class g extends y1 {
        g(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.y1
        public String createQuery() {
            return "UPDATE workspec SET period_start_time=? WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class h extends y1 {
        h(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.y1
        public String createQuery() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class i extends y1 {
        i(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.y1
        public String createQuery() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class j extends y1 {
        j(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.y1
        public String createQuery() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class k extends y1 {
        k(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.y1
        public String createQuery() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class l extends y1 {
        l(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.y1
        public String createQuery() {
            return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
        }
    }

    public t(RoomDatabase roomDatabase) {
        this.f2318a = roomDatabase;
        this.f2319b = new d(roomDatabase);
        this.f2320c = new e(roomDatabase);
        this.f2321d = new f(roomDatabase);
        this.e = new g(roomDatabase);
        this.f = new h(roomDatabase);
        this.g = new i(roomDatabase);
        this.h = new j(roomDatabase);
        this.i = new k(roomDatabase);
        this.j = new l(roomDatabase);
    }

    @Override // androidx.work.impl.n.s
    public List<r.c> c(List<String> list) {
        StringBuilder a2 = androidx.room.c2.g.a();
        a2.append("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (");
        int size = list.size();
        androidx.room.c2.g.a(a2, size);
        a2.append(")");
        t1 b2 = t1.b(a2.toString(), size + 0);
        int i2 = 1;
        for (String str : list) {
            if (str == null) {
                b2.d(i2);
            } else {
                b2.a(i2, str);
            }
            i2++;
        }
        this.f2318a.assertNotSuspendingTransaction();
        this.f2318a.beginTransaction();
        try {
            Cursor a3 = androidx.room.c2.c.a(this.f2318a, b2, true, null);
            int c2 = androidx.room.c2.b.c(a3, "id");
            int c3 = androidx.room.c2.b.c(a3, "state");
            int c4 = androidx.room.c2.b.c(a3, "output");
            int c5 = androidx.room.c2.b.c(a3, "run_attempt_count");
            b.b.a<String, ArrayList<String>> aVar = new b.b.a<>();
            b.b.a<String, ArrayList<androidx.work.d>> aVar2 = new b.b.a<>();
            while (a3.moveToNext()) {
                if (!a3.isNull(c2)) {
                    String string = a3.getString(c2);
                    if (aVar.get(string) == null) {
                        aVar.put(string, new ArrayList<>());
                    }
                }
                if (!a3.isNull(c2)) {
                    String string2 = a3.getString(c2);
                    if (aVar2.get(string2) == null) {
                        aVar2.put(string2, new ArrayList<>());
                    }
                }
            }
            a3.moveToPosition(-1);
            b(aVar);
            a(aVar2);
            ArrayList arrayList = new ArrayList(a3.getCount());
            while (a3.moveToNext()) {
                ArrayList<String> arrayList2 = !a3.isNull(c2) ? aVar.get(a3.getString(c2)) : null;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                }
                ArrayList<androidx.work.d> arrayList3 = !a3.isNull(c2) ? aVar2.get(a3.getString(c2)) : null;
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList<>();
                }
                r.c cVar = new r.c();
                cVar.f2314a = a3.getString(c2);
                cVar.f2315b = x.c(a3.getInt(c3));
                cVar.f2316c = androidx.work.d.b(a3.getBlob(c4));
                cVar.f2317d = a3.getInt(c5);
                cVar.e = arrayList2;
                cVar.f = arrayList3;
                arrayList.add(cVar);
            }
            this.f2318a.setTransactionSuccessful();
            a3.close();
            b2.d();
            return arrayList;
        } finally {
            this.f2318a.endTransaction();
        }
    }

    @Override // androidx.work.impl.n.s
    public List<String> d(String str) {
        t1 b2 = t1.b("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            b2.d(1);
        } else {
            b2.a(1, str);
        }
        this.f2318a.assertNotSuspendingTransaction();
        Cursor a2 = androidx.room.c2.c.a(this.f2318a, b2, false, null);
        try {
            ArrayList arrayList = new ArrayList(a2.getCount());
            while (a2.moveToNext()) {
                arrayList.add(a2.getString(0));
            }
            return arrayList;
        } finally {
            a2.close();
            b2.d();
        }
    }

    @Override // androidx.work.impl.n.s
    public void delete(String str) {
        this.f2318a.assertNotSuspendingTransaction();
        b.k.a.h acquire = this.f2320c.acquire();
        if (str == null) {
            acquire.d(1);
        } else {
            acquire.a(1, str);
        }
        this.f2318a.beginTransaction();
        try {
            acquire.v();
            this.f2318a.setTransactionSuccessful();
        } finally {
            this.f2318a.endTransaction();
            this.f2320c.release(acquire);
        }
    }

    @Override // androidx.work.impl.n.s
    public r.c e(String str) {
        t1 b2 = t1.b("SELECT id, state, output, run_attempt_count FROM workspec WHERE id=?", 1);
        if (str == null) {
            b2.d(1);
        } else {
            b2.a(1, str);
        }
        this.f2318a.assertNotSuspendingTransaction();
        this.f2318a.beginTransaction();
        try {
            r.c cVar = null;
            ArrayList<androidx.work.d> arrayList = null;
            Cursor a2 = androidx.room.c2.c.a(this.f2318a, b2, true, null);
            int c2 = androidx.room.c2.b.c(a2, "id");
            int c3 = androidx.room.c2.b.c(a2, "state");
            int c4 = androidx.room.c2.b.c(a2, "output");
            int c5 = androidx.room.c2.b.c(a2, "run_attempt_count");
            b.b.a<String, ArrayList<String>> aVar = new b.b.a<>();
            b.b.a<String, ArrayList<androidx.work.d>> aVar2 = new b.b.a<>();
            while (a2.moveToNext()) {
                if (!a2.isNull(c2)) {
                    String string = a2.getString(c2);
                    if (aVar.get(string) == null) {
                        aVar.put(string, new ArrayList<>());
                    }
                }
                if (!a2.isNull(c2)) {
                    String string2 = a2.getString(c2);
                    if (aVar2.get(string2) == null) {
                        aVar2.put(string2, new ArrayList<>());
                    }
                }
            }
            a2.moveToPosition(-1);
            b(aVar);
            a(aVar2);
            if (a2.moveToFirst()) {
                ArrayList<String> arrayList2 = !a2.isNull(c2) ? aVar.get(a2.getString(c2)) : null;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                }
                if (!a2.isNull(c2)) {
                    arrayList = aVar2.get(a2.getString(c2));
                }
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                r.c cVar2 = new r.c();
                cVar2.f2314a = a2.getString(c2);
                cVar2.f2315b = x.c(a2.getInt(c3));
                cVar2.f2316c = androidx.work.d.b(a2.getBlob(c4));
                cVar2.f2317d = a2.getInt(c5);
                cVar2.e = arrayList2;
                cVar2.f = arrayList;
                cVar = cVar2;
            }
            this.f2318a.setTransactionSuccessful();
            a2.close();
            b2.d();
            return cVar;
        } finally {
            this.f2318a.endTransaction();
        }
    }

    @Override // androidx.work.impl.n.s
    public List<String> f() {
        t1 b2 = t1.b("SELECT id FROM workspec", 0);
        this.f2318a.assertNotSuspendingTransaction();
        Cursor a2 = androidx.room.c2.c.a(this.f2318a, b2, false, null);
        try {
            ArrayList arrayList = new ArrayList(a2.getCount());
            while (a2.moveToNext()) {
                arrayList.add(a2.getString(0));
            }
            return arrayList;
        } finally {
            a2.close();
            b2.d();
        }
    }

    @Override // androidx.work.impl.n.s
    public int g() {
        this.f2318a.assertNotSuspendingTransaction();
        b.k.a.h acquire = this.i.acquire();
        this.f2318a.beginTransaction();
        try {
            int v = acquire.v();
            this.f2318a.setTransactionSuccessful();
            return v;
        } finally {
            this.f2318a.endTransaction();
            this.i.release(acquire);
        }
    }

    @Override // androidx.work.impl.n.s
    public int h(String str) {
        this.f2318a.assertNotSuspendingTransaction();
        b.k.a.h acquire = this.g.acquire();
        if (str == null) {
            acquire.d(1);
        } else {
            acquire.a(1, str);
        }
        this.f2318a.beginTransaction();
        try {
            int v = acquire.v();
            this.f2318a.setTransactionSuccessful();
            return v;
        } finally {
            this.f2318a.endTransaction();
            this.g.release(acquire);
        }
    }

    @Override // androidx.work.impl.n.s
    public List<r.c> i(String str) {
        t1 b2 = t1.b("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            b2.d(1);
        } else {
            b2.a(1, str);
        }
        this.f2318a.assertNotSuspendingTransaction();
        this.f2318a.beginTransaction();
        try {
            Cursor a2 = androidx.room.c2.c.a(this.f2318a, b2, true, null);
            int c2 = androidx.room.c2.b.c(a2, "id");
            int c3 = androidx.room.c2.b.c(a2, "state");
            int c4 = androidx.room.c2.b.c(a2, "output");
            int c5 = androidx.room.c2.b.c(a2, "run_attempt_count");
            b.b.a<String, ArrayList<String>> aVar = new b.b.a<>();
            b.b.a<String, ArrayList<androidx.work.d>> aVar2 = new b.b.a<>();
            while (a2.moveToNext()) {
                if (!a2.isNull(c2)) {
                    String string = a2.getString(c2);
                    if (aVar.get(string) == null) {
                        aVar.put(string, new ArrayList<>());
                    }
                }
                if (!a2.isNull(c2)) {
                    String string2 = a2.getString(c2);
                    if (aVar2.get(string2) == null) {
                        aVar2.put(string2, new ArrayList<>());
                    }
                }
            }
            a2.moveToPosition(-1);
            b(aVar);
            a(aVar2);
            ArrayList arrayList = new ArrayList(a2.getCount());
            while (a2.moveToNext()) {
                ArrayList<String> arrayList2 = !a2.isNull(c2) ? aVar.get(a2.getString(c2)) : null;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                }
                ArrayList<androidx.work.d> arrayList3 = !a2.isNull(c2) ? aVar2.get(a2.getString(c2)) : null;
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList<>();
                }
                r.c cVar = new r.c();
                cVar.f2314a = a2.getString(c2);
                cVar.f2315b = x.c(a2.getInt(c3));
                cVar.f2316c = androidx.work.d.b(a2.getBlob(c4));
                cVar.f2317d = a2.getInt(c5);
                cVar.e = arrayList2;
                cVar.f = arrayList3;
                arrayList.add(cVar);
            }
            this.f2318a.setTransactionSuccessful();
            a2.close();
            b2.d();
            return arrayList;
        } finally {
            this.f2318a.endTransaction();
        }
    }

    @Override // androidx.work.impl.n.s
    public List<String> j(String str) {
        t1 b2 = t1.b("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            b2.d(1);
        } else {
            b2.a(1, str);
        }
        this.f2318a.assertNotSuspendingTransaction();
        Cursor a2 = androidx.room.c2.c.a(this.f2318a, b2, false, null);
        try {
            ArrayList arrayList = new ArrayList(a2.getCount());
            while (a2.moveToNext()) {
                arrayList.add(a2.getString(0));
            }
            return arrayList;
        } finally {
            a2.close();
            b2.d();
        }
    }

    @Override // androidx.work.impl.n.s
    public List<androidx.work.d> k(String str) {
        t1 b2 = t1.b("SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        if (str == null) {
            b2.d(1);
        } else {
            b2.a(1, str);
        }
        this.f2318a.assertNotSuspendingTransaction();
        Cursor a2 = androidx.room.c2.c.a(this.f2318a, b2, false, null);
        try {
            ArrayList arrayList = new ArrayList(a2.getCount());
            while (a2.moveToNext()) {
                arrayList.add(androidx.work.d.b(a2.getBlob(0)));
            }
            return arrayList;
        } finally {
            a2.close();
            b2.d();
        }
    }

    @Override // androidx.work.impl.n.s
    public int l(String str) {
        this.f2318a.assertNotSuspendingTransaction();
        b.k.a.h acquire = this.f.acquire();
        if (str == null) {
            acquire.d(1);
        } else {
            acquire.a(1, str);
        }
        this.f2318a.beginTransaction();
        try {
            int v = acquire.v();
            this.f2318a.setTransactionSuccessful();
            return v;
        } finally {
            this.f2318a.endTransaction();
            this.f.release(acquire);
        }
    }

    @Override // androidx.work.impl.n.s
    public List<r.c> m(String str) {
        t1 b2 = t1.b("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            b2.d(1);
        } else {
            b2.a(1, str);
        }
        this.f2318a.assertNotSuspendingTransaction();
        this.f2318a.beginTransaction();
        try {
            Cursor a2 = androidx.room.c2.c.a(this.f2318a, b2, true, null);
            int c2 = androidx.room.c2.b.c(a2, "id");
            int c3 = androidx.room.c2.b.c(a2, "state");
            int c4 = androidx.room.c2.b.c(a2, "output");
            int c5 = androidx.room.c2.b.c(a2, "run_attempt_count");
            b.b.a<String, ArrayList<String>> aVar = new b.b.a<>();
            b.b.a<String, ArrayList<androidx.work.d>> aVar2 = new b.b.a<>();
            while (a2.moveToNext()) {
                if (!a2.isNull(c2)) {
                    String string = a2.getString(c2);
                    if (aVar.get(string) == null) {
                        aVar.put(string, new ArrayList<>());
                    }
                }
                if (!a2.isNull(c2)) {
                    String string2 = a2.getString(c2);
                    if (aVar2.get(string2) == null) {
                        aVar2.put(string2, new ArrayList<>());
                    }
                }
            }
            a2.moveToPosition(-1);
            b(aVar);
            a(aVar2);
            ArrayList arrayList = new ArrayList(a2.getCount());
            while (a2.moveToNext()) {
                ArrayList<String> arrayList2 = !a2.isNull(c2) ? aVar.get(a2.getString(c2)) : null;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                }
                ArrayList<androidx.work.d> arrayList3 = !a2.isNull(c2) ? aVar2.get(a2.getString(c2)) : null;
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList<>();
                }
                r.c cVar = new r.c();
                cVar.f2314a = a2.getString(c2);
                cVar.f2315b = x.c(a2.getInt(c3));
                cVar.f2316c = androidx.work.d.b(a2.getBlob(c4));
                cVar.f2317d = a2.getInt(c5);
                cVar.e = arrayList2;
                cVar.f = arrayList3;
                arrayList.add(cVar);
            }
            this.f2318a.setTransactionSuccessful();
            a2.close();
            b2.d();
            return arrayList;
        } finally {
            this.f2318a.endTransaction();
        }
    }

    @Override // androidx.work.impl.n.s
    public void b(String str, long j2) {
        this.f2318a.assertNotSuspendingTransaction();
        b.k.a.h acquire = this.e.acquire();
        acquire.a(1, j2);
        if (str == null) {
            acquire.d(2);
        } else {
            acquire.a(2, str);
        }
        this.f2318a.beginTransaction();
        try {
            acquire.v();
            this.f2318a.setTransactionSuccessful();
        } finally {
            this.f2318a.endTransaction();
            this.e.release(acquire);
        }
    }

    @Override // androidx.work.impl.n.s
    public void a(r rVar) {
        this.f2318a.assertNotSuspendingTransaction();
        this.f2318a.beginTransaction();
        try {
            this.f2319b.insert((e1<r>) rVar);
            this.f2318a.setTransactionSuccessful();
        } finally {
            this.f2318a.endTransaction();
        }
    }

    @Override // androidx.work.impl.n.s
    public void a(String str, androidx.work.d dVar) {
        this.f2318a.assertNotSuspendingTransaction();
        b.k.a.h acquire = this.f2321d.acquire();
        byte[] a2 = androidx.work.d.a(dVar);
        if (a2 == null) {
            acquire.d(1);
        } else {
            acquire.a(1, a2);
        }
        if (str == null) {
            acquire.d(2);
        } else {
            acquire.a(2, str);
        }
        this.f2318a.beginTransaction();
        try {
            acquire.v();
            this.f2318a.setTransactionSuccessful();
        } finally {
            this.f2318a.endTransaction();
            this.f2321d.release(acquire);
        }
    }

    @Override // androidx.work.impl.n.s
    public r g(String str) {
        t1 t1Var;
        Throwable th;
        r rVar;
        t1 b2 = t1.b("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground` FROM workspec WHERE id=?", 1);
        if (str == null) {
            b2.d(1);
        } else {
            b2.a(1, str);
        }
        this.f2318a.assertNotSuspendingTransaction();
        Cursor a2 = androidx.room.c2.c.a(this.f2318a, b2, false, null);
        try {
            int c2 = androidx.room.c2.b.c(a2, "required_network_type");
            int c3 = androidx.room.c2.b.c(a2, "requires_charging");
            int c4 = androidx.room.c2.b.c(a2, "requires_device_idle");
            int c5 = androidx.room.c2.b.c(a2, "requires_battery_not_low");
            int c6 = androidx.room.c2.b.c(a2, "requires_storage_not_low");
            int c7 = androidx.room.c2.b.c(a2, "trigger_content_update_delay");
            int c8 = androidx.room.c2.b.c(a2, "trigger_max_content_delay");
            int c9 = androidx.room.c2.b.c(a2, "content_uri_triggers");
            int c10 = androidx.room.c2.b.c(a2, "id");
            int c11 = androidx.room.c2.b.c(a2, "state");
            int c12 = androidx.room.c2.b.c(a2, "worker_class_name");
            int c13 = androidx.room.c2.b.c(a2, "input_merger_class_name");
            int c14 = androidx.room.c2.b.c(a2, "input");
            int c15 = androidx.room.c2.b.c(a2, "output");
            t1Var = b2;
            try {
                int c16 = androidx.room.c2.b.c(a2, "initial_delay");
                int c17 = androidx.room.c2.b.c(a2, "interval_duration");
                int c18 = androidx.room.c2.b.c(a2, "flex_duration");
                int c19 = androidx.room.c2.b.c(a2, "run_attempt_count");
                int c20 = androidx.room.c2.b.c(a2, "backoff_policy");
                int c21 = androidx.room.c2.b.c(a2, "backoff_delay_duration");
                int c22 = androidx.room.c2.b.c(a2, "period_start_time");
                int c23 = androidx.room.c2.b.c(a2, "minimum_retention_duration");
                int c24 = androidx.room.c2.b.c(a2, "schedule_requested_at");
                int c25 = androidx.room.c2.b.c(a2, "run_in_foreground");
                if (a2.moveToFirst()) {
                    String string = a2.getString(c10);
                    String string2 = a2.getString(c12);
                    androidx.work.b bVar = new androidx.work.b();
                    bVar.a(x.b(a2.getInt(c2)));
                    bVar.b(a2.getInt(c3) != 0);
                    bVar.c(a2.getInt(c4) != 0);
                    bVar.a(a2.getInt(c5) != 0);
                    bVar.d(a2.getInt(c6) != 0);
                    bVar.a(a2.getLong(c7));
                    bVar.b(a2.getLong(c8));
                    bVar.a(x.a(a2.getBlob(c9)));
                    rVar = new r(string, string2);
                    rVar.f2309b = x.c(a2.getInt(c11));
                    rVar.f2311d = a2.getString(c13);
                    rVar.e = androidx.work.d.b(a2.getBlob(c14));
                    rVar.f = androidx.work.d.b(a2.getBlob(c15));
                    rVar.g = a2.getLong(c16);
                    rVar.h = a2.getLong(c17);
                    rVar.i = a2.getLong(c18);
                    rVar.k = a2.getInt(c19);
                    rVar.l = x.a(a2.getInt(c20));
                    rVar.m = a2.getLong(c21);
                    rVar.n = a2.getLong(c22);
                    rVar.o = a2.getLong(c23);
                    rVar.p = a2.getLong(c24);
                    rVar.q = a2.getInt(c25) != 0;
                    rVar.j = bVar;
                } else {
                    rVar = null;
                }
                a2.close();
                t1Var.d();
                return rVar;
            } catch (Throwable th2) {
                th = th2;
                a2.close();
                t1Var.d();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            t1Var = b2;
        }
    }

    @Override // androidx.work.impl.n.s
    public WorkInfo.State f(String str) {
        t1 b2 = t1.b("SELECT state FROM workspec WHERE id=?", 1);
        if (str == null) {
            b2.d(1);
        } else {
            b2.a(1, str);
        }
        this.f2318a.assertNotSuspendingTransaction();
        WorkInfo.State state = null;
        Cursor a2 = androidx.room.c2.c.a(this.f2318a, b2, false, null);
        try {
            if (a2.moveToFirst()) {
                state = x.c(a2.getInt(0));
            }
            return state;
        } finally {
            a2.close();
            b2.d();
        }
    }

    @Override // androidx.work.impl.n.s
    public void b() {
        this.f2318a.assertNotSuspendingTransaction();
        b.k.a.h acquire = this.j.acquire();
        this.f2318a.beginTransaction();
        try {
            acquire.v();
            this.f2318a.setTransactionSuccessful();
        } finally {
            this.f2318a.endTransaction();
            this.j.release(acquire);
        }
    }

    @Override // androidx.work.impl.n.s
    public List<r> d() {
        t1 t1Var;
        Throwable th;
        t1 b2 = t1.b("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground` FROM workspec WHERE state=1", 0);
        this.f2318a.assertNotSuspendingTransaction();
        Cursor a2 = androidx.room.c2.c.a(this.f2318a, b2, false, null);
        try {
            int c2 = androidx.room.c2.b.c(a2, "required_network_type");
            int c3 = androidx.room.c2.b.c(a2, "requires_charging");
            int c4 = androidx.room.c2.b.c(a2, "requires_device_idle");
            int c5 = androidx.room.c2.b.c(a2, "requires_battery_not_low");
            int c6 = androidx.room.c2.b.c(a2, "requires_storage_not_low");
            int c7 = androidx.room.c2.b.c(a2, "trigger_content_update_delay");
            int c8 = androidx.room.c2.b.c(a2, "trigger_max_content_delay");
            int c9 = androidx.room.c2.b.c(a2, "content_uri_triggers");
            int c10 = androidx.room.c2.b.c(a2, "id");
            int c11 = androidx.room.c2.b.c(a2, "state");
            int c12 = androidx.room.c2.b.c(a2, "worker_class_name");
            int c13 = androidx.room.c2.b.c(a2, "input_merger_class_name");
            int c14 = androidx.room.c2.b.c(a2, "input");
            int c15 = androidx.room.c2.b.c(a2, "output");
            t1Var = b2;
            try {
                int c16 = androidx.room.c2.b.c(a2, "initial_delay");
                int c17 = androidx.room.c2.b.c(a2, "interval_duration");
                int c18 = androidx.room.c2.b.c(a2, "flex_duration");
                int c19 = androidx.room.c2.b.c(a2, "run_attempt_count");
                int c20 = androidx.room.c2.b.c(a2, "backoff_policy");
                int c21 = androidx.room.c2.b.c(a2, "backoff_delay_duration");
                int c22 = androidx.room.c2.b.c(a2, "period_start_time");
                int c23 = androidx.room.c2.b.c(a2, "minimum_retention_duration");
                int c24 = androidx.room.c2.b.c(a2, "schedule_requested_at");
                int c25 = androidx.room.c2.b.c(a2, "run_in_foreground");
                int i2 = c15;
                ArrayList arrayList = new ArrayList(a2.getCount());
                while (a2.moveToNext()) {
                    String string = a2.getString(c10);
                    String string2 = a2.getString(c12);
                    androidx.work.b bVar = new androidx.work.b();
                    bVar.a(x.b(a2.getInt(c2)));
                    bVar.b(a2.getInt(c3) != 0);
                    bVar.c(a2.getInt(c4) != 0);
                    bVar.a(a2.getInt(c5) != 0);
                    bVar.d(a2.getInt(c6) != 0);
                    bVar.a(a2.getLong(c7));
                    bVar.b(a2.getLong(c8));
                    bVar.a(x.a(a2.getBlob(c9)));
                    r rVar = new r(string, string2);
                    rVar.f2309b = x.c(a2.getInt(c11));
                    rVar.f2311d = a2.getString(c13);
                    rVar.e = androidx.work.d.b(a2.getBlob(c14));
                    rVar.f = androidx.work.d.b(a2.getBlob(i2));
                    i2 = i2;
                    rVar.g = a2.getLong(c16);
                    c16 = c16;
                    rVar.h = a2.getLong(c17);
                    c17 = c17;
                    rVar.i = a2.getLong(c18);
                    rVar.k = a2.getInt(c19);
                    c19 = c19;
                    rVar.l = x.a(a2.getInt(c20));
                    c18 = c18;
                    rVar.m = a2.getLong(c21);
                    c21 = c21;
                    rVar.n = a2.getLong(c22);
                    c22 = c22;
                    rVar.o = a2.getLong(c23);
                    c23 = c23;
                    rVar.p = a2.getLong(c24);
                    rVar.q = a2.getInt(c25) != 0;
                    rVar.j = bVar;
                    arrayList.add(rVar);
                    c25 = c25;
                    c24 = c24;
                    c14 = c14;
                    c10 = c10;
                    c12 = c12;
                    c2 = c2;
                    c3 = c3;
                    c20 = c20;
                    c4 = c4;
                }
                a2.close();
                t1Var.d();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                a2.close();
                t1Var.d();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            t1Var = b2;
        }
    }

    @Override // androidx.work.impl.n.s
    public int a(String str, long j2) {
        this.f2318a.assertNotSuspendingTransaction();
        b.k.a.h acquire = this.h.acquire();
        acquire.a(1, j2);
        if (str == null) {
            acquire.d(2);
        } else {
            acquire.a(2, str);
        }
        this.f2318a.beginTransaction();
        try {
            int v = acquire.v();
            this.f2318a.setTransactionSuccessful();
            return v;
        } finally {
            this.f2318a.endTransaction();
            this.h.release(acquire);
        }
    }

    @Override // androidx.work.impl.n.s
    public LiveData<List<r.c>> b(List<String> list) {
        StringBuilder a2 = androidx.room.c2.g.a();
        a2.append("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (");
        int size = list.size();
        androidx.room.c2.g.a(a2, size);
        a2.append(")");
        t1 b2 = t1.b(a2.toString(), size + 0);
        int i2 = 1;
        for (String str : list) {
            if (str == null) {
                b2.d(i2);
            } else {
                b2.a(i2, str);
            }
            i2++;
        }
        return this.f2318a.getInvalidationTracker().a(new String[]{"WorkTag", "WorkProgress", "workspec"}, true, (Callable) new a(b2));
    }

    @Override // androidx.work.impl.n.s
    public LiveData<List<r.c>> b(String str) {
        t1 b2 = t1.b("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            b2.d(1);
        } else {
            b2.a(1, str);
        }
        return this.f2318a.getInvalidationTracker().a(new String[]{"WorkTag", "WorkProgress", "workspec", "workname"}, true, (Callable) new c(b2));
    }

    @Override // androidx.work.impl.n.s
    public r[] a(List<String> list) {
        t1 t1Var;
        Throwable th;
        StringBuilder a2 = androidx.room.c2.g.a();
        a2.append("SELECT ");
        a2.append("*");
        a2.append(" FROM workspec WHERE id IN (");
        int size = list.size();
        androidx.room.c2.g.a(a2, size);
        a2.append(")");
        t1 b2 = t1.b(a2.toString(), size + 0);
        int i2 = 1;
        for (String str : list) {
            if (str == null) {
                b2.d(i2);
            } else {
                b2.a(i2, str);
            }
            i2++;
        }
        this.f2318a.assertNotSuspendingTransaction();
        Cursor a3 = androidx.room.c2.c.a(this.f2318a, b2, false, null);
        try {
            int c2 = androidx.room.c2.b.c(a3, "required_network_type");
            int c3 = androidx.room.c2.b.c(a3, "requires_charging");
            int c4 = androidx.room.c2.b.c(a3, "requires_device_idle");
            int c5 = androidx.room.c2.b.c(a3, "requires_battery_not_low");
            int c6 = androidx.room.c2.b.c(a3, "requires_storage_not_low");
            int c7 = androidx.room.c2.b.c(a3, "trigger_content_update_delay");
            int c8 = androidx.room.c2.b.c(a3, "trigger_max_content_delay");
            int c9 = androidx.room.c2.b.c(a3, "content_uri_triggers");
            int c10 = androidx.room.c2.b.c(a3, "id");
            int c11 = androidx.room.c2.b.c(a3, "state");
            int c12 = androidx.room.c2.b.c(a3, "worker_class_name");
            int c13 = androidx.room.c2.b.c(a3, "input_merger_class_name");
            int c14 = androidx.room.c2.b.c(a3, "input");
            int c15 = androidx.room.c2.b.c(a3, "output");
            t1Var = b2;
            try {
                int c16 = androidx.room.c2.b.c(a3, "initial_delay");
                int c17 = androidx.room.c2.b.c(a3, "interval_duration");
                int c18 = androidx.room.c2.b.c(a3, "flex_duration");
                int c19 = androidx.room.c2.b.c(a3, "run_attempt_count");
                int c20 = androidx.room.c2.b.c(a3, "backoff_policy");
                int c21 = androidx.room.c2.b.c(a3, "backoff_delay_duration");
                int c22 = androidx.room.c2.b.c(a3, "period_start_time");
                int c23 = androidx.room.c2.b.c(a3, "minimum_retention_duration");
                int c24 = androidx.room.c2.b.c(a3, "schedule_requested_at");
                int c25 = androidx.room.c2.b.c(a3, "run_in_foreground");
                r[] rVarArr = new r[a3.getCount()];
                int i3 = 0;
                while (a3.moveToNext()) {
                    String string = a3.getString(c10);
                    String string2 = a3.getString(c12);
                    androidx.work.b bVar = new androidx.work.b();
                    bVar.a(x.b(a3.getInt(c2)));
                    bVar.b(a3.getInt(c3) != 0);
                    bVar.c(a3.getInt(c4) != 0);
                    bVar.a(a3.getInt(c5) != 0);
                    bVar.d(a3.getInt(c6) != 0);
                    bVar.a(a3.getLong(c7));
                    bVar.b(a3.getLong(c8));
                    bVar.a(x.a(a3.getBlob(c9)));
                    r rVar = new r(string, string2);
                    rVar.f2309b = x.c(a3.getInt(c11));
                    rVar.f2311d = a3.getString(c13);
                    rVar.e = androidx.work.d.b(a3.getBlob(c14));
                    rVar.f = androidx.work.d.b(a3.getBlob(c15));
                    rVar.g = a3.getLong(c16);
                    c16 = c16;
                    rVar.h = a3.getLong(c17);
                    rVar.i = a3.getLong(c18);
                    rVar.k = a3.getInt(c19);
                    rVar.l = x.a(a3.getInt(c20));
                    c18 = c18;
                    rVar.m = a3.getLong(c21);
                    rVar.n = a3.getLong(c22);
                    c22 = c22;
                    rVar.o = a3.getLong(c23);
                    c23 = c23;
                    rVar.p = a3.getLong(c24);
                    rVar.q = a3.getInt(c25) != 0;
                    rVar.j = bVar;
                    rVarArr[i3] = rVar;
                    i3++;
                    c24 = c24;
                    c25 = c25;
                    c15 = c15;
                    c3 = c3;
                    rVarArr = rVarArr;
                    c10 = c10;
                    c12 = c12;
                    c4 = c4;
                    c2 = c2;
                    c21 = c21;
                    c13 = c13;
                    c17 = c17;
                    c19 = c19;
                    c20 = c20;
                }
                a3.close();
                t1Var.d();
                return rVarArr;
            } catch (Throwable th2) {
                th = th2;
                a3.close();
                t1Var.d();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            t1Var = b2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(b.b.a<String, ArrayList<String>> aVar) {
        ArrayList<String> arrayList;
        int i2;
        Set<String> keySet = aVar.keySet();
        if (!keySet.isEmpty()) {
            if (aVar.size() > 999) {
                b.b.a<String, ArrayList<String>> aVar2 = new b.b.a<>((int) RoomDatabase.MAX_BIND_PARAMETER_CNT);
                int size = aVar.size();
                b.b.a<String, ArrayList<String>> aVar3 = aVar2;
                int i3 = 0;
                loop0: while (true) {
                    i2 = 0;
                    while (i3 < size) {
                        aVar3.put(aVar.b(i3), aVar.d(i3));
                        i3++;
                        i2++;
                        if (i2 == 999) {
                            break;
                        }
                    }
                    b(aVar3);
                    aVar3 = new b.b.a<>((int) RoomDatabase.MAX_BIND_PARAMETER_CNT);
                }
                if (i2 > 0) {
                    b(aVar3);
                    return;
                }
                return;
            }
            StringBuilder a2 = androidx.room.c2.g.a();
            a2.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
            int size2 = keySet.size();
            androidx.room.c2.g.a(a2, size2);
            a2.append(")");
            t1 b2 = t1.b(a2.toString(), size2 + 0);
            int i4 = 1;
            for (String str : keySet) {
                if (str == null) {
                    b2.d(i4);
                } else {
                    b2.a(i4, str);
                }
                i4++;
            }
            Cursor a3 = androidx.room.c2.c.a(this.f2318a, b2, false, null);
            try {
                int b3 = androidx.room.c2.b.b(a3, "work_spec_id");
                if (b3 != -1) {
                    while (a3.moveToNext()) {
                        if (!a3.isNull(b3) && (arrayList = aVar.get(a3.getString(b3))) != null) {
                            arrayList.add(a3.getString(0));
                        }
                    }
                }
            } finally {
                a3.close();
            }
        }
    }

    @Override // androidx.work.impl.n.s
    public List<String> e() {
        t1 b2 = t1.b("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5)", 0);
        this.f2318a.assertNotSuspendingTransaction();
        Cursor a2 = androidx.room.c2.c.a(this.f2318a, b2, false, null);
        try {
            ArrayList arrayList = new ArrayList(a2.getCount());
            while (a2.moveToNext()) {
                arrayList.add(a2.getString(0));
            }
            return arrayList;
        } finally {
            a2.close();
            b2.d();
        }
    }

    @Override // androidx.work.impl.n.s
    public LiveData<List<r.c>> c(String str) {
        t1 b2 = t1.b("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            b2.d(1);
        } else {
            b2.a(1, str);
        }
        return this.f2318a.getInvalidationTracker().a(new String[]{"WorkTag", "WorkProgress", "workspec", "worktag"}, true, (Callable) new b(b2));
    }

    @Override // androidx.work.impl.n.s
    public List<r> c() {
        t1 t1Var;
        Throwable th;
        t1 b2 = t1.b("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground` FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.f2318a.assertNotSuspendingTransaction();
        Cursor a2 = androidx.room.c2.c.a(this.f2318a, b2, false, null);
        try {
            int c2 = androidx.room.c2.b.c(a2, "required_network_type");
            int c3 = androidx.room.c2.b.c(a2, "requires_charging");
            int c4 = androidx.room.c2.b.c(a2, "requires_device_idle");
            int c5 = androidx.room.c2.b.c(a2, "requires_battery_not_low");
            int c6 = androidx.room.c2.b.c(a2, "requires_storage_not_low");
            int c7 = androidx.room.c2.b.c(a2, "trigger_content_update_delay");
            int c8 = androidx.room.c2.b.c(a2, "trigger_max_content_delay");
            int c9 = androidx.room.c2.b.c(a2, "content_uri_triggers");
            int c10 = androidx.room.c2.b.c(a2, "id");
            int c11 = androidx.room.c2.b.c(a2, "state");
            int c12 = androidx.room.c2.b.c(a2, "worker_class_name");
            int c13 = androidx.room.c2.b.c(a2, "input_merger_class_name");
            int c14 = androidx.room.c2.b.c(a2, "input");
            int c15 = androidx.room.c2.b.c(a2, "output");
            t1Var = b2;
            try {
                int c16 = androidx.room.c2.b.c(a2, "initial_delay");
                int c17 = androidx.room.c2.b.c(a2, "interval_duration");
                int c18 = androidx.room.c2.b.c(a2, "flex_duration");
                int c19 = androidx.room.c2.b.c(a2, "run_attempt_count");
                int c20 = androidx.room.c2.b.c(a2, "backoff_policy");
                int c21 = androidx.room.c2.b.c(a2, "backoff_delay_duration");
                int c22 = androidx.room.c2.b.c(a2, "period_start_time");
                int c23 = androidx.room.c2.b.c(a2, "minimum_retention_duration");
                int c24 = androidx.room.c2.b.c(a2, "schedule_requested_at");
                int c25 = androidx.room.c2.b.c(a2, "run_in_foreground");
                int i2 = c15;
                ArrayList arrayList = new ArrayList(a2.getCount());
                while (a2.moveToNext()) {
                    String string = a2.getString(c10);
                    String string2 = a2.getString(c12);
                    androidx.work.b bVar = new androidx.work.b();
                    bVar.a(x.b(a2.getInt(c2)));
                    bVar.b(a2.getInt(c3) != 0);
                    bVar.c(a2.getInt(c4) != 0);
                    bVar.a(a2.getInt(c5) != 0);
                    bVar.d(a2.getInt(c6) != 0);
                    bVar.a(a2.getLong(c7));
                    bVar.b(a2.getLong(c8));
                    bVar.a(x.a(a2.getBlob(c9)));
                    r rVar = new r(string, string2);
                    rVar.f2309b = x.c(a2.getInt(c11));
                    rVar.f2311d = a2.getString(c13);
                    rVar.e = androidx.work.d.b(a2.getBlob(c14));
                    rVar.f = androidx.work.d.b(a2.getBlob(i2));
                    i2 = i2;
                    rVar.g = a2.getLong(c16);
                    c16 = c16;
                    rVar.h = a2.getLong(c17);
                    c17 = c17;
                    rVar.i = a2.getLong(c18);
                    rVar.k = a2.getInt(c19);
                    c19 = c19;
                    rVar.l = x.a(a2.getInt(c20));
                    c18 = c18;
                    rVar.m = a2.getLong(c21);
                    c21 = c21;
                    rVar.n = a2.getLong(c22);
                    c22 = c22;
                    rVar.o = a2.getLong(c23);
                    c23 = c23;
                    rVar.p = a2.getLong(c24);
                    rVar.q = a2.getInt(c25) != 0;
                    rVar.j = bVar;
                    arrayList.add(rVar);
                    c25 = c25;
                    c24 = c24;
                    c14 = c14;
                    c10 = c10;
                    c12 = c12;
                    c2 = c2;
                    c3 = c3;
                    c20 = c20;
                    c4 = c4;
                }
                a2.close();
                t1Var.d();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                a2.close();
                t1Var.d();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            t1Var = b2;
        }
    }

    @Override // androidx.work.impl.n.s
    public List<r.b> a(String str) {
        t1 b2 = t1.b("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            b2.d(1);
        } else {
            b2.a(1, str);
        }
        this.f2318a.assertNotSuspendingTransaction();
        Cursor a2 = androidx.room.c2.c.a(this.f2318a, b2, false, null);
        try {
            int c2 = androidx.room.c2.b.c(a2, "id");
            int c3 = androidx.room.c2.b.c(a2, "state");
            ArrayList arrayList = new ArrayList(a2.getCount());
            while (a2.moveToNext()) {
                r.b bVar = new r.b();
                bVar.f2312a = a2.getString(c2);
                bVar.f2313b = x.c(a2.getInt(c3));
                arrayList.add(bVar);
            }
            return arrayList;
        } finally {
            a2.close();
            b2.d();
        }
    }

    @Override // androidx.work.impl.n.s
    public List<r> a(int i2) {
        t1 t1Var;
        Throwable th;
        t1 b2 = t1.b("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground` FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY period_start_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))", 1);
        b2.a(1, i2);
        this.f2318a.assertNotSuspendingTransaction();
        Cursor a2 = androidx.room.c2.c.a(this.f2318a, b2, false, null);
        try {
            int c2 = androidx.room.c2.b.c(a2, "required_network_type");
            int c3 = androidx.room.c2.b.c(a2, "requires_charging");
            int c4 = androidx.room.c2.b.c(a2, "requires_device_idle");
            int c5 = androidx.room.c2.b.c(a2, "requires_battery_not_low");
            int c6 = androidx.room.c2.b.c(a2, "requires_storage_not_low");
            int c7 = androidx.room.c2.b.c(a2, "trigger_content_update_delay");
            int c8 = androidx.room.c2.b.c(a2, "trigger_max_content_delay");
            int c9 = androidx.room.c2.b.c(a2, "content_uri_triggers");
            int c10 = androidx.room.c2.b.c(a2, "id");
            int c11 = androidx.room.c2.b.c(a2, "state");
            int c12 = androidx.room.c2.b.c(a2, "worker_class_name");
            int c13 = androidx.room.c2.b.c(a2, "input_merger_class_name");
            int c14 = androidx.room.c2.b.c(a2, "input");
            int c15 = androidx.room.c2.b.c(a2, "output");
            t1Var = b2;
            try {
                int c16 = androidx.room.c2.b.c(a2, "initial_delay");
                int c17 = androidx.room.c2.b.c(a2, "interval_duration");
                int c18 = androidx.room.c2.b.c(a2, "flex_duration");
                int c19 = androidx.room.c2.b.c(a2, "run_attempt_count");
                int c20 = androidx.room.c2.b.c(a2, "backoff_policy");
                int c21 = androidx.room.c2.b.c(a2, "backoff_delay_duration");
                int c22 = androidx.room.c2.b.c(a2, "period_start_time");
                int c23 = androidx.room.c2.b.c(a2, "minimum_retention_duration");
                int c24 = androidx.room.c2.b.c(a2, "schedule_requested_at");
                int c25 = androidx.room.c2.b.c(a2, "run_in_foreground");
                int i3 = c15;
                ArrayList arrayList = new ArrayList(a2.getCount());
                while (a2.moveToNext()) {
                    String string = a2.getString(c10);
                    String string2 = a2.getString(c12);
                    androidx.work.b bVar = new androidx.work.b();
                    bVar.a(x.b(a2.getInt(c2)));
                    bVar.b(a2.getInt(c3) != 0);
                    bVar.c(a2.getInt(c4) != 0);
                    bVar.a(a2.getInt(c5) != 0);
                    bVar.d(a2.getInt(c6) != 0);
                    bVar.a(a2.getLong(c7));
                    bVar.b(a2.getLong(c8));
                    bVar.a(x.a(a2.getBlob(c9)));
                    r rVar = new r(string, string2);
                    rVar.f2309b = x.c(a2.getInt(c11));
                    rVar.f2311d = a2.getString(c13);
                    rVar.e = androidx.work.d.b(a2.getBlob(c14));
                    rVar.f = androidx.work.d.b(a2.getBlob(i3));
                    i3 = i3;
                    rVar.g = a2.getLong(c16);
                    c16 = c16;
                    rVar.h = a2.getLong(c17);
                    c17 = c17;
                    rVar.i = a2.getLong(c18);
                    rVar.k = a2.getInt(c19);
                    c19 = c19;
                    rVar.l = x.a(a2.getInt(c20));
                    c18 = c18;
                    rVar.m = a2.getLong(c21);
                    c21 = c21;
                    rVar.n = a2.getLong(c22);
                    c22 = c22;
                    rVar.o = a2.getLong(c23);
                    c23 = c23;
                    rVar.p = a2.getLong(c24);
                    rVar.q = a2.getInt(c25) != 0;
                    rVar.j = bVar;
                    arrayList.add(rVar);
                    c25 = c25;
                    c24 = c24;
                    c13 = c13;
                    c10 = c10;
                    c12 = c12;
                    c3 = c3;
                    c2 = c2;
                    c20 = c20;
                    c4 = c4;
                }
                a2.close();
                t1Var.d();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                a2.close();
                t1Var.d();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            t1Var = b2;
        }
    }

    @Override // androidx.work.impl.n.s
    public List<r> a() {
        t1 t1Var;
        Throwable th;
        t1 b2 = t1.b("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground` FROM workspec WHERE state=0 ORDER BY period_start_time", 0);
        this.f2318a.assertNotSuspendingTransaction();
        Cursor a2 = androidx.room.c2.c.a(this.f2318a, b2, false, null);
        try {
            int c2 = androidx.room.c2.b.c(a2, "required_network_type");
            int c3 = androidx.room.c2.b.c(a2, "requires_charging");
            int c4 = androidx.room.c2.b.c(a2, "requires_device_idle");
            int c5 = androidx.room.c2.b.c(a2, "requires_battery_not_low");
            int c6 = androidx.room.c2.b.c(a2, "requires_storage_not_low");
            int c7 = androidx.room.c2.b.c(a2, "trigger_content_update_delay");
            int c8 = androidx.room.c2.b.c(a2, "trigger_max_content_delay");
            int c9 = androidx.room.c2.b.c(a2, "content_uri_triggers");
            int c10 = androidx.room.c2.b.c(a2, "id");
            int c11 = androidx.room.c2.b.c(a2, "state");
            int c12 = androidx.room.c2.b.c(a2, "worker_class_name");
            int c13 = androidx.room.c2.b.c(a2, "input_merger_class_name");
            int c14 = androidx.room.c2.b.c(a2, "input");
            int c15 = androidx.room.c2.b.c(a2, "output");
            t1Var = b2;
            try {
                int c16 = androidx.room.c2.b.c(a2, "initial_delay");
                int c17 = androidx.room.c2.b.c(a2, "interval_duration");
                int c18 = androidx.room.c2.b.c(a2, "flex_duration");
                int c19 = androidx.room.c2.b.c(a2, "run_attempt_count");
                int c20 = androidx.room.c2.b.c(a2, "backoff_policy");
                int c21 = androidx.room.c2.b.c(a2, "backoff_delay_duration");
                int c22 = androidx.room.c2.b.c(a2, "period_start_time");
                int c23 = androidx.room.c2.b.c(a2, "minimum_retention_duration");
                int c24 = androidx.room.c2.b.c(a2, "schedule_requested_at");
                int c25 = androidx.room.c2.b.c(a2, "run_in_foreground");
                int i2 = c15;
                ArrayList arrayList = new ArrayList(a2.getCount());
                while (a2.moveToNext()) {
                    String string = a2.getString(c10);
                    String string2 = a2.getString(c12);
                    androidx.work.b bVar = new androidx.work.b();
                    bVar.a(x.b(a2.getInt(c2)));
                    bVar.b(a2.getInt(c3) != 0);
                    bVar.c(a2.getInt(c4) != 0);
                    bVar.a(a2.getInt(c5) != 0);
                    bVar.d(a2.getInt(c6) != 0);
                    bVar.a(a2.getLong(c7));
                    bVar.b(a2.getLong(c8));
                    bVar.a(x.a(a2.getBlob(c9)));
                    r rVar = new r(string, string2);
                    rVar.f2309b = x.c(a2.getInt(c11));
                    rVar.f2311d = a2.getString(c13);
                    rVar.e = androidx.work.d.b(a2.getBlob(c14));
                    rVar.f = androidx.work.d.b(a2.getBlob(i2));
                    i2 = i2;
                    rVar.g = a2.getLong(c16);
                    c16 = c16;
                    rVar.h = a2.getLong(c17);
                    c17 = c17;
                    rVar.i = a2.getLong(c18);
                    rVar.k = a2.getInt(c19);
                    c19 = c19;
                    rVar.l = x.a(a2.getInt(c20));
                    c18 = c18;
                    rVar.m = a2.getLong(c21);
                    c21 = c21;
                    rVar.n = a2.getLong(c22);
                    c22 = c22;
                    rVar.o = a2.getLong(c23);
                    c23 = c23;
                    rVar.p = a2.getLong(c24);
                    rVar.q = a2.getInt(c25) != 0;
                    rVar.j = bVar;
                    arrayList.add(rVar);
                    c25 = c25;
                    c24 = c24;
                    c14 = c14;
                    c10 = c10;
                    c12 = c12;
                    c2 = c2;
                    c3 = c3;
                    c20 = c20;
                    c4 = c4;
                }
                a2.close();
                t1Var.d();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                a2.close();
                t1Var.d();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            t1Var = b2;
        }
    }

    @Override // androidx.work.impl.n.s
    public List<r> a(long j2) {
        t1 t1Var;
        Throwable th;
        t1 b2 = t1.b("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground` FROM workspec WHERE period_start_time >= ? AND state IN (2, 3, 5) ORDER BY period_start_time DESC", 1);
        b2.a(1, j2);
        this.f2318a.assertNotSuspendingTransaction();
        Cursor a2 = androidx.room.c2.c.a(this.f2318a, b2, false, null);
        try {
            int c2 = androidx.room.c2.b.c(a2, "required_network_type");
            int c3 = androidx.room.c2.b.c(a2, "requires_charging");
            int c4 = androidx.room.c2.b.c(a2, "requires_device_idle");
            int c5 = androidx.room.c2.b.c(a2, "requires_battery_not_low");
            int c6 = androidx.room.c2.b.c(a2, "requires_storage_not_low");
            int c7 = androidx.room.c2.b.c(a2, "trigger_content_update_delay");
            int c8 = androidx.room.c2.b.c(a2, "trigger_max_content_delay");
            int c9 = androidx.room.c2.b.c(a2, "content_uri_triggers");
            int c10 = androidx.room.c2.b.c(a2, "id");
            int c11 = androidx.room.c2.b.c(a2, "state");
            int c12 = androidx.room.c2.b.c(a2, "worker_class_name");
            int c13 = androidx.room.c2.b.c(a2, "input_merger_class_name");
            int c14 = androidx.room.c2.b.c(a2, "input");
            int c15 = androidx.room.c2.b.c(a2, "output");
            t1Var = b2;
            try {
                int c16 = androidx.room.c2.b.c(a2, "initial_delay");
                int c17 = androidx.room.c2.b.c(a2, "interval_duration");
                int c18 = androidx.room.c2.b.c(a2, "flex_duration");
                int c19 = androidx.room.c2.b.c(a2, "run_attempt_count");
                int c20 = androidx.room.c2.b.c(a2, "backoff_policy");
                int c21 = androidx.room.c2.b.c(a2, "backoff_delay_duration");
                int c22 = androidx.room.c2.b.c(a2, "period_start_time");
                int c23 = androidx.room.c2.b.c(a2, "minimum_retention_duration");
                int c24 = androidx.room.c2.b.c(a2, "schedule_requested_at");
                int c25 = androidx.room.c2.b.c(a2, "run_in_foreground");
                int i2 = c15;
                ArrayList arrayList = new ArrayList(a2.getCount());
                while (a2.moveToNext()) {
                    String string = a2.getString(c10);
                    String string2 = a2.getString(c12);
                    androidx.work.b bVar = new androidx.work.b();
                    bVar.a(x.b(a2.getInt(c2)));
                    bVar.b(a2.getInt(c3) != 0);
                    bVar.c(a2.getInt(c4) != 0);
                    bVar.a(a2.getInt(c5) != 0);
                    bVar.d(a2.getInt(c6) != 0);
                    bVar.a(a2.getLong(c7));
                    bVar.b(a2.getLong(c8));
                    bVar.a(x.a(a2.getBlob(c9)));
                    r rVar = new r(string, string2);
                    rVar.f2309b = x.c(a2.getInt(c11));
                    rVar.f2311d = a2.getString(c13);
                    rVar.e = androidx.work.d.b(a2.getBlob(c14));
                    rVar.f = androidx.work.d.b(a2.getBlob(i2));
                    i2 = i2;
                    rVar.g = a2.getLong(c16);
                    rVar.h = a2.getLong(c17);
                    c17 = c17;
                    rVar.i = a2.getLong(c18);
                    rVar.k = a2.getInt(c19);
                    c19 = c19;
                    rVar.l = x.a(a2.getInt(c20));
                    c18 = c18;
                    rVar.m = a2.getLong(c21);
                    c21 = c21;
                    rVar.n = a2.getLong(c22);
                    c22 = c22;
                    rVar.o = a2.getLong(c23);
                    c23 = c23;
                    rVar.p = a2.getLong(c24);
                    rVar.q = a2.getInt(c25) != 0;
                    rVar.j = bVar;
                    arrayList.add(rVar);
                    c25 = c25;
                    c24 = c24;
                    c12 = c12;
                    c3 = c3;
                    c2 = c2;
                    c13 = c13;
                    c16 = c16;
                    c10 = c10;
                    c20 = c20;
                    c4 = c4;
                }
                a2.close();
                t1Var.d();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                a2.close();
                t1Var.d();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            t1Var = b2;
        }
    }

    @Override // androidx.work.impl.n.s
    public int a(WorkInfo.State state, String... strArr) {
        this.f2318a.assertNotSuspendingTransaction();
        StringBuilder a2 = androidx.room.c2.g.a();
        a2.append("UPDATE workspec SET state=");
        a2.append("?");
        a2.append(" WHERE id IN (");
        androidx.room.c2.g.a(a2, strArr.length);
        a2.append(")");
        b.k.a.h compileStatement = this.f2318a.compileStatement(a2.toString());
        compileStatement.a(1, x.a(state));
        int i2 = 2;
        for (String str : strArr) {
            if (str == null) {
                compileStatement.d(i2);
            } else {
                compileStatement.a(i2, str);
            }
            i2++;
        }
        this.f2318a.beginTransaction();
        try {
            int v = compileStatement.v();
            this.f2318a.setTransactionSuccessful();
            return v;
        } finally {
            this.f2318a.endTransaction();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(b.b.a<String, ArrayList<androidx.work.d>> aVar) {
        ArrayList<androidx.work.d> arrayList;
        int i2;
        Set<String> keySet = aVar.keySet();
        if (!keySet.isEmpty()) {
            if (aVar.size() > 999) {
                b.b.a<String, ArrayList<androidx.work.d>> aVar2 = new b.b.a<>((int) RoomDatabase.MAX_BIND_PARAMETER_CNT);
                int size = aVar.size();
                b.b.a<String, ArrayList<androidx.work.d>> aVar3 = aVar2;
                int i3 = 0;
                loop0: while (true) {
                    i2 = 0;
                    while (i3 < size) {
                        aVar3.put(aVar.b(i3), aVar.d(i3));
                        i3++;
                        i2++;
                        if (i2 == 999) {
                            break;
                        }
                    }
                    a(aVar3);
                    aVar3 = new b.b.a<>((int) RoomDatabase.MAX_BIND_PARAMETER_CNT);
                }
                if (i2 > 0) {
                    a(aVar3);
                    return;
                }
                return;
            }
            StringBuilder a2 = androidx.room.c2.g.a();
            a2.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
            int size2 = keySet.size();
            androidx.room.c2.g.a(a2, size2);
            a2.append(")");
            t1 b2 = t1.b(a2.toString(), size2 + 0);
            int i4 = 1;
            for (String str : keySet) {
                if (str == null) {
                    b2.d(i4);
                } else {
                    b2.a(i4, str);
                }
                i4++;
            }
            Cursor a3 = androidx.room.c2.c.a(this.f2318a, b2, false, null);
            try {
                int b3 = androidx.room.c2.b.b(a3, "work_spec_id");
                if (b3 != -1) {
                    while (a3.moveToNext()) {
                        if (!a3.isNull(b3) && (arrayList = aVar.get(a3.getString(b3))) != null) {
                            arrayList.add(androidx.work.d.b(a3.getBlob(0)));
                        }
                    }
                }
            } finally {
                a3.close();
            }
        }
    }
}
