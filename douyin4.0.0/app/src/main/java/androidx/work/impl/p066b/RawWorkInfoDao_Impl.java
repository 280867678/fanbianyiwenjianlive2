package androidx.work.impl.p066b;

import android.database.Cursor;
import androidx.lifecycle.LiveData;
import androidx.p013b.ArrayMap;
import androidx.p046h.p047a.SupportSQLiteQuery;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.p059c.CursorUtil;
import androidx.room.p059c.DBUtil;
import androidx.room.p059c.StringUtil;
import androidx.work.Data;
import androidx.work.impl.p066b.WorkSpec;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* renamed from: androidx.work.impl.b.h */
/* loaded from: classes.dex */
public final class RawWorkInfoDao_Impl implements RawWorkInfoDao {

    /* renamed from: a */
    private final RoomDatabase f9560a;

    public RawWorkInfoDao_Impl(RoomDatabase roomDatabase) {
        this.f9560a = roomDatabase;
    }

    @Override // androidx.work.impl.p066b.RawWorkInfoDao
    /* renamed from: a */
    public List<WorkSpec.C1326b> mo34772a(SupportSQLiteQuery fVar) {
        this.f9560a.assertNotSuspendingTransaction();
        Cursor a = DBUtil.m35958a(this.f9560a, fVar, true, null);
        try {
            int a2 = CursorUtil.m35963a(a, "id");
            int a3 = CursorUtil.m35963a(a, "state");
            int a4 = CursorUtil.m35963a(a, "output");
            int a5 = CursorUtil.m35963a(a, "run_attempt_count");
            ArrayMap<String, ArrayList<String>> aVar = new ArrayMap<>();
            ArrayMap<String, ArrayList<Data>> aVar2 = new ArrayMap<>();
            while (a.moveToNext()) {
                if (!a.isNull(a2)) {
                    String string = a.getString(a2);
                    if (aVar.get(string) == null) {
                        aVar.put(string, new ArrayList<>());
                    }
                }
                if (!a.isNull(a2)) {
                    String string2 = a.getString(a2);
                    if (aVar2.get(string2) == null) {
                        aVar2.put(string2, new ArrayList<>());
                    }
                }
            }
            a.moveToPosition(-1);
            m34773a(aVar);
            m34769b(aVar2);
            ArrayList arrayList = new ArrayList(a.getCount());
            while (a.moveToNext()) {
                ArrayList<String> arrayList2 = !a.isNull(a2) ? aVar.get(a.getString(a2)) : null;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                }
                ArrayList<Data> arrayList3 = !a.isNull(a2) ? aVar2.get(a.getString(a2)) : null;
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList<>();
                }
                WorkSpec.C1326b bVar = new WorkSpec.C1326b();
                if (a2 != -1) {
                    bVar.f9606a = a.getString(a2);
                }
                if (a3 != -1) {
                    bVar.f9607b = WorkTypeConverters.m34698a(a.getInt(a3));
                }
                if (a4 != -1) {
                    bVar.f9608c = Data.m34901a(a.getBlob(a4));
                }
                if (a5 != -1) {
                    bVar.f9609d = a.getInt(a5);
                }
                bVar.f9610e = arrayList2;
                bVar.f9611f = arrayList3;
                arrayList.add(bVar);
            }
            return arrayList;
        } finally {
            a.close();
        }
    }

    @Override // androidx.work.impl.p066b.RawWorkInfoDao
    /* renamed from: b */
    public LiveData<List<WorkSpec.C1326b>> mo34768b(final SupportSQLiteQuery fVar) {
        return this.f9560a.getInvalidationTracker().m35917a(new String[]{"WorkTag", "WorkProgress"}, false, (Callable) new Callable<List<WorkSpec.C1326b>>() { // from class: androidx.work.impl.b.h.1
            /* renamed from: a */
            public List<WorkSpec.C1326b> call() throws Exception {
                Cursor a = DBUtil.m35958a(RawWorkInfoDao_Impl.this.f9560a, fVar, true, null);
                try {
                    int a2 = CursorUtil.m35963a(a, "id");
                    int a3 = CursorUtil.m35963a(a, "state");
                    int a4 = CursorUtil.m35963a(a, "output");
                    int a5 = CursorUtil.m35963a(a, "run_attempt_count");
                    ArrayMap aVar = new ArrayMap();
                    ArrayMap aVar2 = new ArrayMap();
                    while (a.moveToNext()) {
                        if (!a.isNull(a2)) {
                            String string = a.getString(a2);
                            if (((ArrayList) aVar.get(string)) == null) {
                                aVar.put(string, new ArrayList());
                            }
                        }
                        if (!a.isNull(a2)) {
                            String string2 = a.getString(a2);
                            if (((ArrayList) aVar2.get(string2)) == null) {
                                aVar2.put(string2, new ArrayList());
                            }
                        }
                    }
                    a.moveToPosition(-1);
                    RawWorkInfoDao_Impl.this.m34773a(aVar);
                    RawWorkInfoDao_Impl.this.m34769b(aVar2);
                    ArrayList arrayList = new ArrayList(a.getCount());
                    while (a.moveToNext()) {
                        ArrayList arrayList2 = !a.isNull(a2) ? (ArrayList) aVar.get(a.getString(a2)) : null;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        ArrayList arrayList3 = !a.isNull(a2) ? (ArrayList) aVar2.get(a.getString(a2)) : null;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        WorkSpec.C1326b bVar = new WorkSpec.C1326b();
                        if (a2 != -1) {
                            bVar.f9606a = a.getString(a2);
                        }
                        if (a3 != -1) {
                            bVar.f9607b = WorkTypeConverters.m34698a(a.getInt(a3));
                        }
                        if (a4 != -1) {
                            bVar.f9608c = Data.m34901a(a.getBlob(a4));
                        }
                        if (a5 != -1) {
                            bVar.f9609d = a.getInt(a5);
                        }
                        bVar.f9610e = arrayList2;
                        bVar.f9611f = arrayList3;
                        arrayList.add(bVar);
                    }
                    return arrayList;
                } finally {
                    a.close();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m34773a(ArrayMap<String, ArrayList<String>> aVar) {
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
                        m34773a(aVar3);
                        aVar3 = new ArrayMap<>((int) RoomDatabase.MAX_BIND_PARAMETER_CNT);
                        i2 = 0;
                    }
                }
                if (i2 > 0) {
                    m34773a(aVar3);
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
            Cursor a3 = DBUtil.m35958a(this.f9560a, a2, false, null);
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
    public void m34769b(ArrayMap<String, ArrayList<Data>> aVar) {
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
                        m34769b(aVar3);
                        aVar3 = new ArrayMap<>((int) RoomDatabase.MAX_BIND_PARAMETER_CNT);
                        i2 = 0;
                    }
                }
                if (i2 > 0) {
                    m34769b(aVar3);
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
            Cursor a3 = DBUtil.m35958a(this.f9560a, a2, false, null);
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
