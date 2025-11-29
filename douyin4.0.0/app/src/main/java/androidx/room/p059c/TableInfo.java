package androidx.room.p059c;

import android.database.Cursor;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.p046h.p047a.SupportSQLiteDatabase;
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

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.room.c.h */
/* loaded from: classes.dex */
public class TableInfo {

    /* renamed from: a */
    public static final int f8161a = 0;

    /* renamed from: b */
    public static final int f8162b = 1;

    /* renamed from: c */
    public static final int f8163c = 2;

    /* renamed from: d */
    public final String f8164d;

    /* renamed from: e */
    public final Map<String, C1062a> f8165e;

    /* renamed from: f */
    public final Set<C1063b> f8166f;
    @Nullable

    /* renamed from: g */
    public final Set<C1065d> f8167g;

    public TableInfo(String str, Map<String, C1062a> map, Set<C1063b> set, Set<C1065d> set2) {
        this.f8164d = str;
        this.f8165e = Collections.unmodifiableMap(map);
        this.f8166f = Collections.unmodifiableSet(set);
        this.f8167g = set2 == null ? null : Collections.unmodifiableSet(set2);
    }

    public TableInfo(String str, Map<String, C1062a> map, Set<C1063b> set) {
        this(str, map, set, Collections.emptySet());
    }

    public boolean equals(Object obj) {
        Set<C1065d> set;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TableInfo hVar = (TableInfo) obj;
        String str = this.f8164d;
        if (str == null ? hVar.f8164d != null : !str.equals(hVar.f8164d)) {
            return false;
        }
        Map<String, C1062a> map = this.f8165e;
        if (map == null ? hVar.f8165e != null : !map.equals(hVar.f8165e)) {
            return false;
        }
        Set<C1063b> set2 = this.f8166f;
        if (set2 == null ? hVar.f8166f != null : !set2.equals(hVar.f8166f)) {
            return false;
        }
        Set<C1065d> set3 = this.f8167g;
        if (set3 == null || (set = hVar.f8167g) == null) {
            return true;
        }
        return set3.equals(set);
    }

    public int hashCode() {
        String str = this.f8164d;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        Map<String, C1062a> map = this.f8165e;
        int hashCode2 = (hashCode + (map != null ? map.hashCode() : 0)) * 31;
        Set<C1063b> set = this.f8166f;
        if (set != null) {
            i = set.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        return "TableInfo{name='" + this.f8164d + "', columns=" + this.f8165e + ", foreignKeys=" + this.f8166f + ", indices=" + this.f8167g + '}';
    }

    /* renamed from: a */
    public static TableInfo m35944a(SupportSQLiteDatabase cVar, String str) {
        return new TableInfo(str, m35941c(cVar, str), m35942b(cVar, str), m35940d(cVar, str));
    }

    /* renamed from: b */
    private static Set<C1063b> m35942b(SupportSQLiteDatabase cVar, String str) {
        HashSet hashSet = new HashSet();
        Cursor b = cVar.mo37269b("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int columnIndex = b.getColumnIndex("id");
            int columnIndex2 = b.getColumnIndex("seq");
            int columnIndex3 = b.getColumnIndex("table");
            int columnIndex4 = b.getColumnIndex("on_delete");
            int columnIndex5 = b.getColumnIndex("on_update");
            List<C1064c> a = m35945a(b);
            int count = b.getCount();
            for (int i = 0; i < count; i++) {
                b.moveToPosition(i);
                if (b.getInt(columnIndex2) == 0) {
                    int i2 = b.getInt(columnIndex);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (C1064c cVar2 : a) {
                        if (cVar2.f8180a == i2) {
                            arrayList.add(cVar2.f8182c);
                            arrayList2.add(cVar2.f8183d);
                        }
                    }
                    hashSet.add(new C1063b(b.getString(columnIndex3), b.getString(columnIndex4), b.getString(columnIndex5), arrayList, arrayList2));
                }
            }
            return hashSet;
        } finally {
            b.close();
        }
    }

    /* renamed from: a */
    private static List<C1064c> m35945a(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        int count = cursor.getCount();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < count; i++) {
            cursor.moveToPosition(i);
            arrayList.add(new C1064c(cursor.getInt(columnIndex), cursor.getInt(columnIndex2), cursor.getString(columnIndex3), cursor.getString(columnIndex4)));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* renamed from: c */
    private static Map<String, C1062a> m35941c(SupportSQLiteDatabase cVar, String str) {
        Cursor b = cVar.mo37269b("PRAGMA table_info(`" + str + "`)");
        HashMap hashMap = new HashMap();
        try {
            if (b.getColumnCount() > 0) {
                int columnIndex = b.getColumnIndex("name");
                int columnIndex2 = b.getColumnIndex("type");
                int columnIndex3 = b.getColumnIndex("notnull");
                int columnIndex4 = b.getColumnIndex("pk");
                int columnIndex5 = b.getColumnIndex("dflt_value");
                while (b.moveToNext()) {
                    String string = b.getString(columnIndex);
                    hashMap.put(string, new C1062a(string, b.getString(columnIndex2), b.getInt(columnIndex3) != 0, b.getInt(columnIndex4), b.getString(columnIndex5), 2));
                }
            }
            return hashMap;
        } finally {
            b.close();
        }
    }

    @Nullable
    /* renamed from: d */
    private static Set<C1065d> m35940d(SupportSQLiteDatabase cVar, String str) {
        Cursor b = cVar.mo37269b("PRAGMA index_list(`" + str + "`)");
        try {
            int columnIndex = b.getColumnIndex("name");
            int columnIndex2 = b.getColumnIndex("origin");
            int columnIndex3 = b.getColumnIndex("unique");
            if (!(columnIndex == -1 || columnIndex2 == -1 || columnIndex3 == -1)) {
                HashSet hashSet = new HashSet();
                while (b.moveToNext()) {
                    if ("c".equals(b.getString(columnIndex2))) {
                        String string = b.getString(columnIndex);
                        boolean z = true;
                        if (b.getInt(columnIndex3) != 1) {
                            z = false;
                        }
                        C1065d a = m35943a(cVar, string, z);
                        if (a == null) {
                            return null;
                        }
                        hashSet.add(a);
                    }
                }
                return hashSet;
            }
            return null;
        } finally {
            b.close();
        }
    }

    @Nullable
    /* renamed from: a */
    private static C1065d m35943a(SupportSQLiteDatabase cVar, String str, boolean z) {
        Cursor b = cVar.mo37269b("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = b.getColumnIndex("seqno");
            int columnIndex2 = b.getColumnIndex("cid");
            int columnIndex3 = b.getColumnIndex("name");
            if (!(columnIndex == -1 || columnIndex2 == -1 || columnIndex3 == -1)) {
                TreeMap treeMap = new TreeMap();
                while (b.moveToNext()) {
                    if (b.getInt(columnIndex2) >= 0) {
                        int i = b.getInt(columnIndex);
                        treeMap.put(Integer.valueOf(i), b.getString(columnIndex3));
                    }
                }
                ArrayList arrayList = new ArrayList(treeMap.size());
                arrayList.addAll(treeMap.values());
                return new C1065d(str, z, arrayList);
            }
            return null;
        } finally {
            b.close();
        }
    }

    /* compiled from: TableInfo.java */
    /* renamed from: androidx.room.c.h$a */
    /* loaded from: classes.dex */
    public static class C1062a {

        /* renamed from: a */
        public final String f8168a;

        /* renamed from: b */
        public final String f8169b;
        @ColumnInfo.SQLiteTypeAffinity

        /* renamed from: c */
        public final int f8170c;

        /* renamed from: d */
        public final boolean f8171d;

        /* renamed from: e */
        public final int f8172e;

        /* renamed from: f */
        public final String f8173f;

        /* renamed from: g */
        private final int f8174g;

        @Deprecated
        public C1062a(String str, String str2, boolean z, int i) {
            this(str, str2, z, i, null, 0);
        }

        public C1062a(String str, String str2, boolean z, int i, String str3, int i2) {
            this.f8168a = str;
            this.f8169b = str2;
            this.f8171d = z;
            this.f8172e = i;
            this.f8170c = m35938a(str2);
            this.f8173f = str3;
            this.f8174g = i2;
        }

        @ColumnInfo.SQLiteTypeAffinity
        /* renamed from: a */
        private static int m35938a(@Nullable String str) {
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
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C1062a aVar = (C1062a) obj;
            if (Build.VERSION.SDK_INT >= 20) {
                if (this.f8172e != aVar.f8172e) {
                    return false;
                }
            } else if (m35939a() != aVar.m35939a()) {
                return false;
            }
            if (!this.f8168a.equals(aVar.f8168a) || this.f8171d != aVar.f8171d) {
                return false;
            }
            if (this.f8174g == 1 && aVar.f8174g == 2 && (str3 = this.f8173f) != null && !str3.equals(aVar.f8173f)) {
                return false;
            }
            if (this.f8174g == 2 && aVar.f8174g == 1 && (str2 = aVar.f8173f) != null && !str2.equals(this.f8173f)) {
                return false;
            }
            int i = this.f8174g;
            return (i == 0 || i != aVar.f8174g || ((str = this.f8173f) == null ? aVar.f8173f == null : str.equals(aVar.f8173f))) && this.f8170c == aVar.f8170c;
        }

        /* renamed from: a */
        public boolean m35939a() {
            return this.f8172e > 0;
        }

        public int hashCode() {
            return (((((this.f8168a.hashCode() * 31) + this.f8170c) * 31) + (this.f8171d ? 1231 : 1237)) * 31) + this.f8172e;
        }

        public String toString() {
            return "Column{name='" + this.f8168a + "', type='" + this.f8169b + "', affinity='" + this.f8170c + "', notNull=" + this.f8171d + ", primaryKeyPosition=" + this.f8172e + ", defaultValue='" + this.f8173f + "'}";
        }
    }

    /* compiled from: TableInfo.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: androidx.room.c.h$b */
    /* loaded from: classes.dex */
    public static class C1063b {
        @NonNull

        /* renamed from: a */
        public final String f8175a;
        @NonNull

        /* renamed from: b */
        public final String f8176b;
        @NonNull

        /* renamed from: c */
        public final String f8177c;
        @NonNull

        /* renamed from: d */
        public final List<String> f8178d;
        @NonNull

        /* renamed from: e */
        public final List<String> f8179e;

        public C1063b(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull List<String> list, @NonNull List<String> list2) {
            this.f8175a = str;
            this.f8176b = str2;
            this.f8177c = str3;
            this.f8178d = Collections.unmodifiableList(list);
            this.f8179e = Collections.unmodifiableList(list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C1063b bVar = (C1063b) obj;
            if (this.f8175a.equals(bVar.f8175a) && this.f8176b.equals(bVar.f8176b) && this.f8177c.equals(bVar.f8177c) && this.f8178d.equals(bVar.f8178d)) {
                return this.f8179e.equals(bVar.f8179e);
            }
            return false;
        }

        public int hashCode() {
            return (((((((this.f8175a.hashCode() * 31) + this.f8176b.hashCode()) * 31) + this.f8177c.hashCode()) * 31) + this.f8178d.hashCode()) * 31) + this.f8179e.hashCode();
        }

        public String toString() {
            return "ForeignKey{referenceTable='" + this.f8175a + "', onDelete='" + this.f8176b + "', onUpdate='" + this.f8177c + "', columnNames=" + this.f8178d + ", referenceColumnNames=" + this.f8179e + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TableInfo.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: androidx.room.c.h$c */
    /* loaded from: classes.dex */
    public static class C1064c implements Comparable<C1064c> {

        /* renamed from: a */
        final int f8180a;

        /* renamed from: b */
        final int f8181b;

        /* renamed from: c */
        final String f8182c;

        /* renamed from: d */
        final String f8183d;

        C1064c(int i, int i2, String str, String str2) {
            this.f8180a = i;
            this.f8181b = i2;
            this.f8182c = str;
            this.f8183d = str2;
        }

        /* renamed from: a */
        public int compareTo(@NonNull C1064c cVar) {
            int i = this.f8180a - cVar.f8180a;
            return i == 0 ? this.f8181b - cVar.f8181b : i;
        }
    }

    /* compiled from: TableInfo.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: androidx.room.c.h$d */
    /* loaded from: classes.dex */
    public static class C1065d {

        /* renamed from: a */
        public static final String f8184a = "index_";

        /* renamed from: b */
        public final String f8185b;

        /* renamed from: c */
        public final boolean f8186c;

        /* renamed from: d */
        public final List<String> f8187d;

        public C1065d(String str, boolean z, List<String> list) {
            this.f8185b = str;
            this.f8186c = z;
            this.f8187d = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C1065d dVar = (C1065d) obj;
            if (this.f8186c != dVar.f8186c || !this.f8187d.equals(dVar.f8187d)) {
                return false;
            }
            if (this.f8185b.startsWith(f8184a)) {
                return dVar.f8185b.startsWith(f8184a);
            }
            return this.f8185b.equals(dVar.f8185b);
        }

        public int hashCode() {
            int i;
            if (this.f8185b.startsWith(f8184a)) {
                i = f8184a.hashCode();
            } else {
                i = this.f8185b.hashCode();
            }
            return (((i * 31) + (this.f8186c ? 1 : 0)) * 31) + this.f8187d.hashCode();
        }

        public String toString() {
            return "Index{name='" + this.f8185b + "', unique=" + this.f8186c + ", columns=" + this.f8187d + '}';
        }
    }
}
