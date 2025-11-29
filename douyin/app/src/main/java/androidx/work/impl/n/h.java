package androidx.work.impl.n;

import android.database.Cursor;
import androidx.lifecycle.LiveData;
import androidx.room.RoomDatabase;
import androidx.room.c2.b;
import androidx.room.c2.c;
import androidx.room.c2.g;
import androidx.room.t1;
import androidx.work.d;
import androidx.work.impl.n.r;
import b.k.a.f;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* compiled from: RawWorkInfoDao_Impl.java */
/* loaded from: classes.dex */
public final class h implements g {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f2284a;

    /* compiled from: RawWorkInfoDao_Impl.java */
    /* loaded from: classes.dex */
    class a implements Callable<List<r.c>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f2285a;

        a(f fVar) {
            this.f2285a = fVar;
        }

        @Override // java.util.concurrent.Callable
        public List<r.c> call() throws Exception {
            Cursor a2 = c.a(h.this.f2284a, this.f2285a, true, null);
            try {
                int b2 = b.b(a2, "id");
                int b3 = b.b(a2, "state");
                int b4 = b.b(a2, "output");
                int b5 = b.b(a2, "run_attempt_count");
                b.b.a aVar = new b.b.a();
                b.b.a aVar2 = new b.b.a();
                while (a2.moveToNext()) {
                    if (!a2.isNull(b2)) {
                        String string = a2.getString(b2);
                        if (((ArrayList) aVar.get(string)) == null) {
                            aVar.put(string, new ArrayList());
                        }
                    }
                    if (!a2.isNull(b2)) {
                        String string2 = a2.getString(b2);
                        if (((ArrayList) aVar2.get(string2)) == null) {
                            aVar2.put(string2, new ArrayList());
                        }
                    }
                }
                a2.moveToPosition(-1);
                h.this.b(aVar);
                h.this.a(aVar2);
                ArrayList arrayList = new ArrayList(a2.getCount());
                while (a2.moveToNext()) {
                    ArrayList arrayList2 = !a2.isNull(b2) ? (ArrayList) aVar.get(a2.getString(b2)) : null;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    ArrayList arrayList3 = !a2.isNull(b2) ? (ArrayList) aVar2.get(a2.getString(b2)) : null;
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    r.c cVar = new r.c();
                    if (b2 != -1) {
                        cVar.f2314a = a2.getString(b2);
                    }
                    if (b3 != -1) {
                        cVar.f2315b = x.c(a2.getInt(b3));
                    }
                    if (b4 != -1) {
                        cVar.f2316c = d.b(a2.getBlob(b4));
                    }
                    if (b5 != -1) {
                        cVar.f2317d = a2.getInt(b5);
                    }
                    cVar.e = arrayList2;
                    cVar.f = arrayList3;
                    arrayList.add(cVar);
                }
                return arrayList;
            } finally {
                a2.close();
            }
        }
    }

    public h(RoomDatabase roomDatabase) {
        this.f2284a = roomDatabase;
    }

    @Override // androidx.work.impl.n.g
    public LiveData<List<r.c>> b(f fVar) {
        return this.f2284a.getInvalidationTracker().a(new String[]{"WorkTag", "WorkProgress"}, false, (Callable) new a(fVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(b.b.a<String, ArrayList<String>> aVar) {
        ArrayList<String> arrayList;
        int i;
        Set<String> keySet = aVar.keySet();
        if (!keySet.isEmpty()) {
            if (aVar.size() > 999) {
                b.b.a<String, ArrayList<String>> aVar2 = new b.b.a<>((int) RoomDatabase.MAX_BIND_PARAMETER_CNT);
                int size = aVar.size();
                b.b.a<String, ArrayList<String>> aVar3 = aVar2;
                int i2 = 0;
                loop0: while (true) {
                    i = 0;
                    while (i2 < size) {
                        aVar3.put(aVar.b(i2), aVar.d(i2));
                        i2++;
                        i++;
                        if (i == 999) {
                            break;
                        }
                    }
                    b(aVar3);
                    aVar3 = new b.b.a<>((int) RoomDatabase.MAX_BIND_PARAMETER_CNT);
                }
                if (i > 0) {
                    b(aVar3);
                    return;
                }
                return;
            }
            StringBuilder a2 = g.a();
            a2.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
            int size2 = keySet.size();
            g.a(a2, size2);
            a2.append(")");
            t1 b2 = t1.b(a2.toString(), size2 + 0);
            int i3 = 1;
            for (String str : keySet) {
                if (str == null) {
                    b2.d(i3);
                } else {
                    b2.a(i3, str);
                }
                i3++;
            }
            Cursor a3 = c.a(this.f2284a, b2, false, null);
            try {
                int b3 = b.b(a3, "work_spec_id");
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

    @Override // androidx.work.impl.n.g
    public List<r.c> a(f fVar) {
        this.f2284a.assertNotSuspendingTransaction();
        Cursor a2 = c.a(this.f2284a, fVar, true, null);
        try {
            int b2 = b.b(a2, "id");
            int b3 = b.b(a2, "state");
            int b4 = b.b(a2, "output");
            int b5 = b.b(a2, "run_attempt_count");
            b.b.a<String, ArrayList<String>> aVar = new b.b.a<>();
            b.b.a<String, ArrayList<d>> aVar2 = new b.b.a<>();
            while (a2.moveToNext()) {
                if (!a2.isNull(b2)) {
                    String string = a2.getString(b2);
                    if (aVar.get(string) == null) {
                        aVar.put(string, new ArrayList<>());
                    }
                }
                if (!a2.isNull(b2)) {
                    String string2 = a2.getString(b2);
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
                ArrayList<String> arrayList2 = !a2.isNull(b2) ? aVar.get(a2.getString(b2)) : null;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                }
                ArrayList<d> arrayList3 = !a2.isNull(b2) ? aVar2.get(a2.getString(b2)) : null;
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList<>();
                }
                r.c cVar = new r.c();
                if (b2 != -1) {
                    cVar.f2314a = a2.getString(b2);
                }
                if (b3 != -1) {
                    cVar.f2315b = x.c(a2.getInt(b3));
                }
                if (b4 != -1) {
                    cVar.f2316c = d.b(a2.getBlob(b4));
                }
                if (b5 != -1) {
                    cVar.f2317d = a2.getInt(b5);
                }
                cVar.e = arrayList2;
                cVar.f = arrayList3;
                arrayList.add(cVar);
            }
            return arrayList;
        } finally {
            a2.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(b.b.a<String, ArrayList<d>> aVar) {
        ArrayList<d> arrayList;
        int i;
        Set<String> keySet = aVar.keySet();
        if (!keySet.isEmpty()) {
            if (aVar.size() > 999) {
                b.b.a<String, ArrayList<d>> aVar2 = new b.b.a<>((int) RoomDatabase.MAX_BIND_PARAMETER_CNT);
                int size = aVar.size();
                b.b.a<String, ArrayList<d>> aVar3 = aVar2;
                int i2 = 0;
                loop0: while (true) {
                    i = 0;
                    while (i2 < size) {
                        aVar3.put(aVar.b(i2), aVar.d(i2));
                        i2++;
                        i++;
                        if (i == 999) {
                            break;
                        }
                    }
                    a(aVar3);
                    aVar3 = new b.b.a<>((int) RoomDatabase.MAX_BIND_PARAMETER_CNT);
                }
                if (i > 0) {
                    a(aVar3);
                    return;
                }
                return;
            }
            StringBuilder a2 = g.a();
            a2.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
            int size2 = keySet.size();
            g.a(a2, size2);
            a2.append(")");
            t1 b2 = t1.b(a2.toString(), size2 + 0);
            int i3 = 1;
            for (String str : keySet) {
                if (str == null) {
                    b2.d(i3);
                } else {
                    b2.a(i3, str);
                }
                i3++;
            }
            Cursor a3 = c.a(this.f2284a, b2, false, null);
            try {
                int b3 = b.b(a3, "work_spec_id");
                if (b3 != -1) {
                    while (a3.moveToNext()) {
                        if (!a3.isNull(b3) && (arrayList = aVar.get(a3.getString(b3))) != null) {
                            arrayList.add(d.b(a3.getBlob(0)));
                        }
                    }
                }
            } finally {
                a3.close();
            }
        }
    }
}
