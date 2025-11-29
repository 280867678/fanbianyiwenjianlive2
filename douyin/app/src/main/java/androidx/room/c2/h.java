package androidx.room.c2;

import android.database.Cursor;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.room.ColumnInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* compiled from: TableInfo.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public final class h {
    public static final int e = 0;
    public static final int f = 1;
    public static final int g = 2;

    /* renamed from: a  reason: collision with root package name */
    public final String f1822a;

    /* renamed from: b  reason: collision with root package name */
    public final Map<String, a> f1823b;

    /* renamed from: c  reason: collision with root package name */
    public final Set<b> f1824c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public final Set<d> f1825d;

    /* compiled from: TableInfo.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f1826a;

        /* renamed from: b  reason: collision with root package name */
        public final String f1827b;
        @ColumnInfo.SQLiteTypeAffinity

        /* renamed from: c  reason: collision with root package name */
        public final int f1828c;

        /* renamed from: d  reason: collision with root package name */
        public final boolean f1829d;
        public final int e;
        public final String f;
        private final int g;

        @Deprecated
        public a(String str, String str2, boolean z, int i) {
            this(str, str2, z, i, null, 0);
        }

        @ColumnInfo.SQLiteTypeAffinity
        private static int a(@Nullable String str) {
            if (str == null) {
                return 5;
            }
            String upperCase = str.toUpperCase(Locale.US);
            if (upperCase.contains("INT")) {
                return 3;
            }
            if (upperCase.contains("CHAR") || upperCase.contains("CLOB") || upperCase.contains("TEXT")) {
                return 2;
            }
            if (upperCase.contains("BLOB")) {
                return 5;
            }
            return (upperCase.contains("REAL") || upperCase.contains("FLOA") || upperCase.contains("DOUB")) ? 4 : 1;
        }

        public boolean equals(Object obj) {
            String str;
            String str2;
            String str3;
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Build.VERSION.SDK_INT >= 20) {
                if (this.e != aVar.e) {
                    return false;
                }
            } else if (a() != aVar.a()) {
                return false;
            }
            if (!this.f1826a.equals(aVar.f1826a) || this.f1829d != aVar.f1829d) {
                return false;
            }
            if (this.g == 1 && aVar.g == 2 && (str3 = this.f) != null && !str3.equals(aVar.f)) {
                return false;
            }
            if (this.g == 2 && aVar.g == 1 && (str2 = aVar.f) != null && !str2.equals(this.f)) {
                return false;
            }
            int i = this.g;
            return (i == 0 || i != aVar.g || ((str = this.f) == null ? aVar.f == null : str.equals(aVar.f))) && this.f1828c == aVar.f1828c;
        }

        public int hashCode() {
            return (((((this.f1826a.hashCode() * 31) + this.f1828c) * 31) + (this.f1829d ? 1231 : 1237)) * 31) + this.e;
        }

        public String toString() {
            return "Column{name='" + this.f1826a + "', type='" + this.f1827b + "', affinity='" + this.f1828c + "', notNull=" + this.f1829d + ", primaryKeyPosition=" + this.e + ", defaultValue='" + this.f + "'}";
        }

        public a(String str, String str2, boolean z, int i, String str3, int i2) {
            this.f1826a = str;
            this.f1827b = str2;
            this.f1829d = z;
            this.e = i;
            this.f1828c = a(str2);
            this.f = str3;
            this.g = i2;
        }

        public boolean a() {
            return this.e > 0;
        }
    }

    /* compiled from: TableInfo.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public static final class b {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        public final String f1830a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        public final String f1831b;
        @NonNull

        /* renamed from: c  reason: collision with root package name */
        public final String f1832c;
        @NonNull

        /* renamed from: d  reason: collision with root package name */
        public final List<String> f1833d;
        @NonNull
        public final List<String> e;

        public b(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull List<String> list, @NonNull List<String> list2) {
            this.f1830a = str;
            this.f1831b = str2;
            this.f1832c = str3;
            this.f1833d = Collections.unmodifiableList(list);
            this.e = Collections.unmodifiableList(list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f1830a.equals(bVar.f1830a) && this.f1831b.equals(bVar.f1831b) && this.f1832c.equals(bVar.f1832c) && this.f1833d.equals(bVar.f1833d)) {
                return this.e.equals(bVar.e);
            }
            return false;
        }

        public int hashCode() {
            return (((((((this.f1830a.hashCode() * 31) + this.f1831b.hashCode()) * 31) + this.f1832c.hashCode()) * 31) + this.f1833d.hashCode()) * 31) + this.e.hashCode();
        }

        public String toString() {
            return "ForeignKey{referenceTable='" + this.f1830a + "', onDelete='" + this.f1831b + "', onUpdate='" + this.f1832c + "', columnNames=" + this.f1833d + ", referenceColumnNames=" + this.e + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TableInfo.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public static class c implements Comparable<c> {
        final int o0;
        final int p0;
        final String q0;
        final String r0;

        c(int i, int i2, String str, String str2) {
            this.o0 = i;
            this.p0 = i2;
            this.q0 = str;
            this.r0 = str2;
        }

        /* renamed from: a */
        public int compareTo(@NonNull c cVar) {
            int i = this.o0 - cVar.o0;
            return i == 0 ? this.p0 - cVar.p0 : i;
        }
    }

    /* compiled from: TableInfo.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: d  reason: collision with root package name */
        public static final String f1834d = "index_";

        /* renamed from: a  reason: collision with root package name */
        public final String f1835a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f1836b;

        /* renamed from: c  reason: collision with root package name */
        public final List<String> f1837c;

        public d(String str, boolean z, List<String> list) {
            this.f1835a = str;
            this.f1836b = z;
            this.f1837c = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f1836b != dVar.f1836b || !this.f1837c.equals(dVar.f1837c)) {
                return false;
            }
            if (this.f1835a.startsWith(f1834d)) {
                return dVar.f1835a.startsWith(f1834d);
            }
            return this.f1835a.equals(dVar.f1835a);
        }

        public int hashCode() {
            int i;
            if (this.f1835a.startsWith(f1834d)) {
                i = f1834d.hashCode();
            } else {
                i = this.f1835a.hashCode();
            }
            return (((i * 31) + (this.f1836b ? 1 : 0)) * 31) + this.f1837c.hashCode();
        }

        public String toString() {
            return "Index{name='" + this.f1835a + "', unique=" + this.f1836b + ", columns=" + this.f1837c + '}';
        }
    }

    public h(String str, Map<String, a> map, Set<b> set, Set<d> set2) {
        this.f1822a = str;
        this.f1823b = Collections.unmodifiableMap(map);
        this.f1824c = Collections.unmodifiableSet(set);
        this.f1825d = set2 == null ? null : Collections.unmodifiableSet(set2);
    }

    public static h a(b.k.a.c cVar, String str) {
        return new h(str, b(cVar, str), c(cVar, str), d(cVar, str));
    }

    private static Map<String, a> b(b.k.a.c cVar, String str) {
        Cursor d2 = cVar.d("PRAGMA table_info(`" + str + "`)");
        HashMap hashMap = new HashMap();
        try {
            if (d2.getColumnCount() > 0) {
                int columnIndex = d2.getColumnIndex("name");
                int columnIndex2 = d2.getColumnIndex("type");
                int columnIndex3 = d2.getColumnIndex("notnull");
                int columnIndex4 = d2.getColumnIndex("pk");
                int columnIndex5 = d2.getColumnIndex("dflt_value");
                while (d2.moveToNext()) {
                    String string = d2.getString(columnIndex);
                    hashMap.put(string, new a(string, d2.getString(columnIndex2), d2.getInt(columnIndex3) != 0, d2.getInt(columnIndex4), d2.getString(columnIndex5), 2));
                }
            }
            return hashMap;
        } finally {
            d2.close();
        }
    }

    private static Set<b> c(b.k.a.c cVar, String str) {
        HashSet hashSet = new HashSet();
        Cursor d2 = cVar.d("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int columnIndex = d2.getColumnIndex("id");
            int columnIndex2 = d2.getColumnIndex("seq");
            int columnIndex3 = d2.getColumnIndex("table");
            int columnIndex4 = d2.getColumnIndex("on_delete");
            int columnIndex5 = d2.getColumnIndex("on_update");
            List<c> a2 = a(d2);
            int count = d2.getCount();
            for (int i = 0; i < count; i++) {
                d2.moveToPosition(i);
                if (d2.getInt(columnIndex2) == 0) {
                    int i2 = d2.getInt(columnIndex);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (c cVar2 : a2) {
                        if (cVar2.o0 == i2) {
                            arrayList.add(cVar2.q0);
                            arrayList2.add(cVar2.r0);
                        }
                    }
                    hashSet.add(new b(d2.getString(columnIndex3), d2.getString(columnIndex4), d2.getString(columnIndex5), arrayList, arrayList2));
                }
            }
            return hashSet;
        } finally {
            d2.close();
        }
    }

    @Nullable
    private static Set<d> d(b.k.a.c cVar, String str) {
        Cursor d2 = cVar.d("PRAGMA index_list(`" + str + "`)");
        try {
            int columnIndex = d2.getColumnIndex("name");
            int columnIndex2 = d2.getColumnIndex("origin");
            int columnIndex3 = d2.getColumnIndex("unique");
            if (!(columnIndex == -1 || columnIndex2 == -1 || columnIndex3 == -1)) {
                HashSet hashSet = new HashSet();
                while (d2.moveToNext()) {
                    if ("c".equals(d2.getString(columnIndex2))) {
                        String string = d2.getString(columnIndex);
                        boolean z = true;
                        if (d2.getInt(columnIndex3) != 1) {
                            z = false;
                        }
                        d a2 = a(cVar, string, z);
                        if (a2 == null) {
                            return null;
                        }
                        hashSet.add(a2);
                    }
                }
                return hashSet;
            }
            return null;
        } finally {
            d2.close();
        }
    }

    public boolean equals(Object obj) {
        Set<d> set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        String str = this.f1822a;
        if (str == null ? hVar.f1822a != null : !str.equals(hVar.f1822a)) {
            return false;
        }
        Map<String, a> map = this.f1823b;
        if (map == null ? hVar.f1823b != null : !map.equals(hVar.f1823b)) {
            return false;
        }
        Set<b> set2 = this.f1824c;
        if (set2 == null ? hVar.f1824c != null : !set2.equals(hVar.f1824c)) {
            return false;
        }
        Set<d> set3 = this.f1825d;
        if (set3 == null || (set = hVar.f1825d) == null) {
            return true;
        }
        return set3.equals(set);
    }

    public int hashCode() {
        String str = this.f1822a;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        Map<String, a> map = this.f1823b;
        int hashCode2 = (hashCode + (map != null ? map.hashCode() : 0)) * 31;
        Set<b> set = this.f1824c;
        if (set != null) {
            i = set.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        return "TableInfo{name='" + this.f1822a + "', columns=" + this.f1823b + ", foreignKeys=" + this.f1824c + ", indices=" + this.f1825d + '}';
    }

    private static List<c> a(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        int count = cursor.getCount();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < count; i++) {
            cursor.moveToPosition(i);
            arrayList.add(new c(cursor.getInt(columnIndex), cursor.getInt(columnIndex2), cursor.getString(columnIndex3), cursor.getString(columnIndex4)));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public h(String str, Map<String, a> map, Set<b> set) {
        this(str, map, set, Collections.emptySet());
    }

    @Nullable
    private static d a(b.k.a.c cVar, String str, boolean z) {
        Cursor d2 = cVar.d("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = d2.getColumnIndex("seqno");
            int columnIndex2 = d2.getColumnIndex("cid");
            int columnIndex3 = d2.getColumnIndex("name");
            if (!(columnIndex == -1 || columnIndex2 == -1 || columnIndex3 == -1)) {
                TreeMap treeMap = new TreeMap();
                while (d2.moveToNext()) {
                    if (d2.getInt(columnIndex2) >= 0) {
                        int i = d2.getInt(columnIndex);
                        treeMap.put(Integer.valueOf(i), d2.getString(columnIndex3));
                    }
                }
                ArrayList arrayList = new ArrayList(treeMap.size());
                arrayList.addAll(treeMap.values());
                return new d(str, z, arrayList);
            }
            return null;
        } finally {
            d2.close();
        }
    }
}
