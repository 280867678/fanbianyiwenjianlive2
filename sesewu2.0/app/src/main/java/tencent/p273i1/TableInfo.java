package tencent.p273i1;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import tencent.p195fg.KHUtil;
import tencent.p335k1.SupportSQLiteDatabase;
import tencent.p583s1.outline;

/* renamed from: tencent.i1.c */
/* loaded from: classes.dex */
public final class TableInfo {

    /* renamed from: a */
    public final String f10471a;

    /* renamed from: b */
    public final Map<String, C2349a> f10472b;

    /* renamed from: c */
    public final Set<C2350b> f10473c;

    /* renamed from: d */
    public final Set<C2352d> f10474d;

    /* compiled from: TableInfo.java */
    /* renamed from: tencent.i1.c$a */
    /* loaded from: classes.dex */
    public static final class C2349a {

        /* renamed from: a */
        public final String f10475a;

        /* renamed from: b */
        public final String f10476b;

        /* renamed from: c */
        public final int f10477c;

        /* renamed from: d */
        public final boolean f10478d;

        /* renamed from: e */
        public final int f10479e;

        /* renamed from: f */
        public final String f10480f;

        /* renamed from: g */
        public final int f10481g;

        public C2349a(String str, String str2, boolean z, int i, String str3, int i2) {
            this.f10475a = str;
            this.f10476b = str2;
            this.f10478d = z;
            this.f10479e = i;
            int i3 = 5;
            if (str2 != null) {
                String upperCase = str2.toUpperCase(Locale.US);
                if (upperCase.contains("INT")) {
                    i3 = 3;
                } else if (upperCase.contains("CHAR") || upperCase.contains("CLOB") || upperCase.contains("TEXT")) {
                    i3 = 2;
                } else if (!upperCase.contains("BLOB")) {
                    i3 = (upperCase.contains("REAL") || upperCase.contains("FLOA") || upperCase.contains("DOUB")) ? 4 : 1;
                }
            }
            this.f10477c = i3;
            this.f10480f = str3;
            this.f10481g = i2;
        }

        public boolean equals(Object obj) {
            String str;
            String str2;
            String str3;
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C2349a)) {
                return false;
            }
            C2349a aVar = (C2349a) obj;
            if (this.f10479e != aVar.f10479e || !this.f10475a.equals(aVar.f10475a) || this.f10478d != aVar.f10478d) {
                return false;
            }
            if (this.f10481g == 1 && aVar.f10481g == 2 && (str3 = this.f10480f) != null && !str3.equals(aVar.f10480f)) {
                return false;
            }
            if (this.f10481g == 2 && aVar.f10481g == 1 && (str2 = aVar.f10480f) != null && !str2.equals(this.f10480f)) {
                return false;
            }
            int i = this.f10481g;
            return (i == 0 || i != aVar.f10481g || ((str = this.f10480f) == null ? aVar.f10480f == null : str.equals(aVar.f10480f))) && this.f10477c == aVar.f10477c;
        }

        public int hashCode() {
            return (((((this.f10475a.hashCode() * 31) + this.f10477c) * 31) + (this.f10478d ? 1231 : 1237)) * 31) + this.f10479e;
        }

        public String toString() {
            StringBuilder T = outline.m3646T("Column{name='");
            outline.m3604r0(T, this.f10475a, '\'', ", type='");
            outline.m3604r0(T, this.f10476b, '\'', ", affinity='");
            T.append(this.f10477c);
            T.append('\'');
            T.append(", notNull=");
            T.append(this.f10478d);
            T.append(", primaryKeyPosition=");
            T.append(this.f10479e);
            T.append(", defaultValue='");
            T.append(this.f10480f);
            T.append('\'');
            T.append('}');
            return T.toString();
        }
    }

    /* compiled from: TableInfo.java */
    /* renamed from: tencent.i1.c$b */
    /* loaded from: classes.dex */
    public static final class C2350b {

        /* renamed from: a */
        public final String f10482a;

        /* renamed from: b */
        public final String f10483b;

        /* renamed from: c */
        public final String f10484c;

        /* renamed from: d */
        public final List<String> f10485d;

        /* renamed from: e */
        public final List<String> f10486e;

        public C2350b(String str, String str2, String str3, List<String> list, List<String> list2) {
            this.f10482a = str;
            this.f10483b = str2;
            this.f10484c = str3;
            this.f10485d = Collections.unmodifiableList(list);
            this.f10486e = Collections.unmodifiableList(list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C2350b)) {
                return false;
            }
            C2350b bVar = (C2350b) obj;
            if (this.f10482a.equals(bVar.f10482a) && this.f10483b.equals(bVar.f10483b) && this.f10484c.equals(bVar.f10484c) && this.f10485d.equals(bVar.f10485d)) {
                return this.f10486e.equals(bVar.f10486e);
            }
            return false;
        }

        public int hashCode() {
            int S = outline.m3647S(this.f10484c, outline.m3647S(this.f10483b, this.f10482a.hashCode() * 31, 31), 31);
            return this.f10486e.hashCode() + ((this.f10485d.hashCode() + S) * 31);
        }

        public String toString() {
            StringBuilder T = outline.m3646T("ForeignKey{referenceTable='");
            outline.m3604r0(T, this.f10482a, '\'', ", onDelete='");
            outline.m3604r0(T, this.f10483b, '\'', ", onUpdate='");
            outline.m3604r0(T, this.f10484c, '\'', ", columnNames=");
            T.append(this.f10485d);
            T.append(", referenceColumnNames=");
            return outline.m3651O(T, this.f10486e, '}');
        }
    }

    /* compiled from: TableInfo.java */
    /* renamed from: tencent.i1.c$c */
    /* loaded from: classes.dex */
    public static class C2351c implements Comparable<C2351c> {

        /* renamed from: a */
        public final int f10487a;

        /* renamed from: b */
        public final int f10488b;

        /* renamed from: c */
        public final String f10489c;

        /* renamed from: d */
        public final String f10490d;

        public C2351c(int i, int i2, String str, String str2) {
            this.f10487a = i;
            this.f10488b = i2;
            this.f10489c = str;
            this.f10490d = str2;
        }

        @Override // java.lang.Comparable
        public int compareTo(C2351c cVar) {
            C2351c cVar2 = cVar;
            int i = this.f10487a - cVar2.f10487a;
            return i == 0 ? this.f10488b - cVar2.f10488b : i;
        }
    }

    /* compiled from: TableInfo.java */
    /* renamed from: tencent.i1.c$d */
    /* loaded from: classes.dex */
    public static final class C2352d {

        /* renamed from: a */
        public final String f10491a;

        /* renamed from: b */
        public final boolean f10492b;

        /* renamed from: c */
        public final List<String> f10493c;

        public C2352d(String str, boolean z, List<String> list) {
            this.f10491a = str;
            this.f10492b = z;
            this.f10493c = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C2352d)) {
                return false;
            }
            C2352d dVar = (C2352d) obj;
            if (this.f10492b != dVar.f10492b || !this.f10493c.equals(dVar.f10493c)) {
                return false;
            }
            if (this.f10491a.startsWith("index_")) {
                return dVar.f10491a.startsWith("index_");
            }
            return this.f10491a.equals(dVar.f10491a);
        }

        public int hashCode() {
            return this.f10493c.hashCode() + ((((this.f10491a.startsWith("index_") ? -1184239155 : this.f10491a.hashCode()) * 31) + (this.f10492b ? 1 : 0)) * 31);
        }

        public String toString() {
            StringBuilder T = outline.m3646T("Index{name='");
            outline.m3604r0(T, this.f10491a, '\'', ", unique=");
            T.append(this.f10492b);
            T.append(", columns=");
            return outline.m3651O(T, this.f10493c, '}');
        }
    }

    public TableInfo(String str, Map<String, C2349a> map, Set<C2350b> set, Set<C2352d> set2) {
        this.f10471a = str;
        this.f10472b = Collections.unmodifiableMap(map);
        this.f10473c = Collections.unmodifiableSet(set);
        this.f10474d = set2 == null ? null : Collections.unmodifiableSet(set2);
    }

    /* renamed from: a */
    public static TableInfo m8212a(SupportSQLiteDatabase bVar, String str) {
        List<C2351c> list;
        int i;
        int i2;
        int i3;
        Cursor e0 = bVar.mo7271e0("PRAGMA table_info(`" + str + "`)");
        HashMap hashMap = new HashMap();
        try {
            if (e0.getColumnCount() > 0) {
                int columnIndex = e0.getColumnIndex("name");
                int columnIndex2 = e0.getColumnIndex("type");
                int columnIndex3 = e0.getColumnIndex("notnull");
                int columnIndex4 = e0.getColumnIndex("pk");
                int columnIndex5 = e0.getColumnIndex("dflt_value");
                while (e0.moveToNext()) {
                    String string = e0.getString(columnIndex);
                    hashMap.put(string, new C2349a(string, e0.getString(columnIndex2), e0.getInt(columnIndex3) != 0, e0.getInt(columnIndex4), e0.getString(columnIndex5), 2));
                }
            }
            e0.close();
            HashSet hashSet = new HashSet();
            e0 = bVar.mo7271e0("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                int columnIndex6 = e0.getColumnIndex("id");
                int columnIndex7 = e0.getColumnIndex("seq");
                int columnIndex8 = e0.getColumnIndex("table");
                int columnIndex9 = e0.getColumnIndex("on_delete");
                int columnIndex10 = e0.getColumnIndex("on_update");
                List<C2351c> b = m8211b(e0);
                int count = e0.getCount();
                int i4 = 0;
                while (i4 < count) {
                    e0.moveToPosition(i4);
                    if (e0.getInt(columnIndex7) != 0) {
                        i3 = columnIndex6;
                        i2 = columnIndex7;
                        list = b;
                        i = count;
                    } else {
                        int i5 = e0.getInt(columnIndex6);
                        i3 = columnIndex6;
                        ArrayList arrayList = new ArrayList();
                        i2 = columnIndex7;
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = ((ArrayList) b).iterator();
                        while (it.hasNext()) {
                            b = b;
                            C2351c cVar = (C2351c) it.next();
                            count = count;
                            if (cVar.f10487a == i5) {
                                arrayList.add(cVar.f10489c);
                                arrayList2.add(cVar.f10490d);
                            }
                        }
                        list = b;
                        i = count;
                        hashSet.add(new C2350b(e0.getString(columnIndex8), e0.getString(columnIndex9), e0.getString(columnIndex10), arrayList, arrayList2));
                    }
                    i4++;
                    columnIndex6 = i3;
                    columnIndex7 = i2;
                    count = i;
                    b = list;
                }
                e0.close();
                e0 = bVar.mo7271e0("PRAGMA index_list(`" + str + "`)");
                try {
                    int columnIndex11 = e0.getColumnIndex("name");
                    int columnIndex12 = e0.getColumnIndex("origin");
                    int columnIndex13 = e0.getColumnIndex("unique");
                    HashSet hashSet2 = null;
                    if (columnIndex11 != -1 && columnIndex12 != -1 && columnIndex13 != -1) {
                        HashSet hashSet3 = new HashSet();
                        while (e0.moveToNext()) {
                            if (KHUtil.f9281a.equals(e0.getString(columnIndex12))) {
                                C2352d c = m8210c(bVar, e0.getString(columnIndex11), e0.getInt(columnIndex13) == 1);
                                if (c != null) {
                                    hashSet3.add(c);
                                }
                            }
                        }
                        e0.close();
                        hashSet2 = hashSet3;
                        return new TableInfo(str, hashMap, hashSet, hashSet2);
                    }
                    return new TableInfo(str, hashMap, hashSet, hashSet2);
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: b */
    public static List<C2351c> m8211b(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        int count = cursor.getCount();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < count; i++) {
            cursor.moveToPosition(i);
            arrayList.add(new C2351c(cursor.getInt(columnIndex), cursor.getInt(columnIndex2), cursor.getString(columnIndex3), cursor.getString(columnIndex4)));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* renamed from: c */
    public static C2352d m8210c(SupportSQLiteDatabase bVar, String str, boolean z) {
        Cursor e0 = bVar.mo7271e0("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = e0.getColumnIndex("seqno");
            int columnIndex2 = e0.getColumnIndex("cid");
            int columnIndex3 = e0.getColumnIndex("name");
            if (!(columnIndex == -1 || columnIndex2 == -1 || columnIndex3 == -1)) {
                TreeMap treeMap = new TreeMap();
                while (e0.moveToNext()) {
                    if (e0.getInt(columnIndex2) >= 0) {
                        int i = e0.getInt(columnIndex);
                        treeMap.put(Integer.valueOf(i), e0.getString(columnIndex3));
                    }
                }
                ArrayList arrayList = new ArrayList(treeMap.size());
                arrayList.addAll(treeMap.values());
                return new C2352d(str, z, arrayList);
            }
            return null;
        } finally {
            e0.close();
        }
    }

    public boolean equals(Object obj) {
        Set<C2352d> set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TableInfo)) {
            return false;
        }
        TableInfo cVar = (TableInfo) obj;
        String str = this.f10471a;
        if (str == null ? cVar.f10471a != null : !str.equals(cVar.f10471a)) {
            return false;
        }
        Map<String, C2349a> map = this.f10472b;
        if (map == null ? cVar.f10472b != null : !map.equals(cVar.f10472b)) {
            return false;
        }
        Set<C2350b> set2 = this.f10473c;
        if (set2 == null ? cVar.f10473c != null : !set2.equals(cVar.f10473c)) {
            return false;
        }
        Set<C2352d> set3 = this.f10474d;
        if (set3 == null || (set = cVar.f10474d) == null) {
            return true;
        }
        return set3.equals(set);
    }

    public int hashCode() {
        String str = this.f10471a;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        Map<String, C2349a> map = this.f10472b;
        int hashCode2 = (hashCode + (map != null ? map.hashCode() : 0)) * 31;
        Set<C2350b> set = this.f10473c;
        if (set != null) {
            i = set.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("TableInfo{name='");
        outline.m3604r0(T, this.f10471a, '\'', ", columns=");
        T.append(this.f10472b);
        T.append(", foreignKeys=");
        T.append(this.f10473c);
        T.append(", indices=");
        T.append(this.f10474d);
        T.append('}');
        return T.toString();
    }
}
