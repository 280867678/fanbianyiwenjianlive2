package androidx.room.p057c;

import android.database.Cursor;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.p043h.p044a.SupportSQLiteDatabase;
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

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.room.c.b */
/* loaded from: classes.dex */
public class TableInfo {

    /* renamed from: a */
    public final String f6842a;

    /* renamed from: b */
    public final Map<String, C0918a> f6843b;

    /* renamed from: c */
    public final Set<C0919b> f6844c;
    @Nullable

    /* renamed from: d */
    public final Set<C0921d> f6845d;

    public TableInfo(String str, Map<String, C0918a> map, Set<C0919b> set, Set<C0921d> set2) {
        this.f6842a = str;
        this.f6843b = Collections.unmodifiableMap(map);
        this.f6844c = Collections.unmodifiableSet(set);
        this.f6845d = set2 == null ? null : Collections.unmodifiableSet(set2);
    }

    public TableInfo(String str, Map<String, C0918a> map, Set<C0919b> set) {
        this(str, map, set, Collections.emptySet());
    }

    public boolean equals(Object obj) {
        Set<C0921d> set;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TableInfo bVar = (TableInfo) obj;
        String str = this.f6842a;
        if (str == null ? bVar.f6842a != null : !str.equals(bVar.f6842a)) {
            return false;
        }
        Map<String, C0918a> map = this.f6843b;
        if (map == null ? bVar.f6843b != null : !map.equals(bVar.f6843b)) {
            return false;
        }
        Set<C0919b> set2 = this.f6844c;
        if (set2 == null ? bVar.f6844c != null : !set2.equals(bVar.f6844c)) {
            return false;
        }
        Set<C0921d> set3 = this.f6845d;
        if (set3 == null || (set = bVar.f6845d) == null) {
            return true;
        }
        return set3.equals(set);
    }

    public int hashCode() {
        String str = this.f6842a;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        Map<String, C0918a> map = this.f6843b;
        int hashCode2 = (hashCode + (map != null ? map.hashCode() : 0)) * 31;
        Set<C0919b> set = this.f6844c;
        if (set != null) {
            i = set.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        return "TableInfo{name='" + this.f6842a + "', columns=" + this.f6843b + ", foreignKeys=" + this.f6844c + ", indices=" + this.f6845d + '}';
    }

    /* renamed from: a */
    public static TableInfo m31925a(SupportSQLiteDatabase cVar, String str) {
        return new TableInfo(str, m31922c(cVar, str), m31923b(cVar, str), m31921d(cVar, str));
    }

    /* renamed from: b */
    private static Set<C0919b> m31923b(SupportSQLiteDatabase cVar, String str) {
        HashSet hashSet = new HashSet();
        Cursor b = cVar.mo33593b("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int columnIndex = b.getColumnIndex("id");
            int columnIndex2 = b.getColumnIndex("seq");
            int columnIndex3 = b.getColumnIndex("table");
            int columnIndex4 = b.getColumnIndex("on_delete");
            int columnIndex5 = b.getColumnIndex("on_update");
            List<C0920c> a = m31926a(b);
            int count = b.getCount();
            for (int i = 0; i < count; i++) {
                b.moveToPosition(i);
                if (b.getInt(columnIndex2) == 0) {
                    int i2 = b.getInt(columnIndex);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (C0920c cVar2 : a) {
                        if (cVar2.f6856a == i2) {
                            arrayList.add(cVar2.f6858c);
                            arrayList2.add(cVar2.f6859d);
                        }
                    }
                    hashSet.add(new C0919b(b.getString(columnIndex3), b.getString(columnIndex4), b.getString(columnIndex5), arrayList, arrayList2));
                }
            }
            return hashSet;
        } finally {
            b.close();
        }
    }

    /* renamed from: a */
    private static List<C0920c> m31926a(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        int count = cursor.getCount();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < count; i++) {
            cursor.moveToPosition(i);
            arrayList.add(new C0920c(cursor.getInt(columnIndex), cursor.getInt(columnIndex2), cursor.getString(columnIndex3), cursor.getString(columnIndex4)));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* renamed from: c */
    private static Map<String, C0918a> m31922c(SupportSQLiteDatabase cVar, String str) {
        Cursor b = cVar.mo33593b("PRAGMA table_info(`" + str + "`)");
        HashMap hashMap = new HashMap();
        try {
            if (b.getColumnCount() > 0) {
                int columnIndex = b.getColumnIndex("name");
                int columnIndex2 = b.getColumnIndex("type");
                int columnIndex3 = b.getColumnIndex("notnull");
                int columnIndex4 = b.getColumnIndex("pk");
                while (b.moveToNext()) {
                    String string = b.getString(columnIndex);
                    hashMap.put(string, new C0918a(string, b.getString(columnIndex2), b.getInt(columnIndex3) != 0, b.getInt(columnIndex4)));
                }
            }
            return hashMap;
        } finally {
            b.close();
        }
    }

    @Nullable
    /* renamed from: d */
    private static Set<C0921d> m31921d(SupportSQLiteDatabase cVar, String str) {
        Cursor b = cVar.mo33593b("PRAGMA index_list(`" + str + "`)");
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
                        C0921d a = m31924a(cVar, string, z);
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
    private static C0921d m31924a(SupportSQLiteDatabase cVar, String str, boolean z) {
        Cursor b = cVar.mo33593b("PRAGMA index_xinfo(`" + str + "`)");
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
                return new C0921d(str, z, arrayList);
            }
            return null;
        } finally {
            b.close();
        }
    }

    /* compiled from: TableInfo.java */
    /* renamed from: androidx.room.c.b$a */
    /* loaded from: classes.dex */
    public static class C0918a {

        /* renamed from: a */
        public final String f6846a;

        /* renamed from: b */
        public final String f6847b;
        @ColumnInfo.SQLiteTypeAffinity

        /* renamed from: c */
        public final int f6848c;

        /* renamed from: d */
        public final boolean f6849d;

        /* renamed from: e */
        public final int f6850e;

        public C0918a(String str, String str2, boolean z, int i) {
            this.f6846a = str;
            this.f6847b = str2;
            this.f6849d = z;
            this.f6850e = i;
            this.f6848c = m31919a(str2);
        }

        @ColumnInfo.SQLiteTypeAffinity
        /* renamed from: a */
        private static int m31919a(@Nullable String str) {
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
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C0918a aVar = (C0918a) obj;
            if (Build.VERSION.SDK_INT >= 20) {
                if (this.f6850e != aVar.f6850e) {
                    return false;
                }
            } else if (m31920a() != aVar.m31920a()) {
                return false;
            }
            return this.f6846a.equals(aVar.f6846a) && this.f6849d == aVar.f6849d && this.f6848c == aVar.f6848c;
        }

        /* renamed from: a */
        public boolean m31920a() {
            return this.f6850e > 0;
        }

        public int hashCode() {
            return (((((this.f6846a.hashCode() * 31) + this.f6848c) * 31) + (this.f6849d ? 1231 : 1237)) * 31) + this.f6850e;
        }

        public String toString() {
            return "Column{name='" + this.f6846a + "', type='" + this.f6847b + "', affinity='" + this.f6848c + "', notNull=" + this.f6849d + ", primaryKeyPosition=" + this.f6850e + '}';
        }
    }

    /* compiled from: TableInfo.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: androidx.room.c.b$b */
    /* loaded from: classes.dex */
    public static class C0919b {
        @NonNull

        /* renamed from: a */
        public final String f6851a;
        @NonNull

        /* renamed from: b */
        public final String f6852b;
        @NonNull

        /* renamed from: c */
        public final String f6853c;
        @NonNull

        /* renamed from: d */
        public final List<String> f6854d;
        @NonNull

        /* renamed from: e */
        public final List<String> f6855e;

        public C0919b(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull List<String> list, @NonNull List<String> list2) {
            this.f6851a = str;
            this.f6852b = str2;
            this.f6853c = str3;
            this.f6854d = Collections.unmodifiableList(list);
            this.f6855e = Collections.unmodifiableList(list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C0919b bVar = (C0919b) obj;
            if (this.f6851a.equals(bVar.f6851a) && this.f6852b.equals(bVar.f6852b) && this.f6853c.equals(bVar.f6853c) && this.f6854d.equals(bVar.f6854d)) {
                return this.f6855e.equals(bVar.f6855e);
            }
            return false;
        }

        public int hashCode() {
            return (((((((this.f6851a.hashCode() * 31) + this.f6852b.hashCode()) * 31) + this.f6853c.hashCode()) * 31) + this.f6854d.hashCode()) * 31) + this.f6855e.hashCode();
        }

        public String toString() {
            return "ForeignKey{referenceTable='" + this.f6851a + "', onDelete='" + this.f6852b + "', onUpdate='" + this.f6853c + "', columnNames=" + this.f6854d + ", referenceColumnNames=" + this.f6855e + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TableInfo.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: androidx.room.c.b$c */
    /* loaded from: classes.dex */
    public static class C0920c implements Comparable<C0920c> {

        /* renamed from: a */
        final int f6856a;

        /* renamed from: b */
        final int f6857b;

        /* renamed from: c */
        final String f6858c;

        /* renamed from: d */
        final String f6859d;

        C0920c(int i, int i2, String str, String str2) {
            this.f6856a = i;
            this.f6857b = i2;
            this.f6858c = str;
            this.f6859d = str2;
        }

        /* renamed from: a */
        public int compareTo(@NonNull C0920c cVar) {
            int i = this.f6856a - cVar.f6856a;
            return i == 0 ? this.f6857b - cVar.f6857b : i;
        }
    }

    /* compiled from: TableInfo.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: androidx.room.c.b$d */
    /* loaded from: classes.dex */
    public static class C0921d {

        /* renamed from: a */
        public static final String f6860a = "index_";

        /* renamed from: b */
        public final String f6861b;

        /* renamed from: c */
        public final boolean f6862c;

        /* renamed from: d */
        public final List<String> f6863d;

        public C0921d(String str, boolean z, List<String> list) {
            this.f6861b = str;
            this.f6862c = z;
            this.f6863d = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C0921d dVar = (C0921d) obj;
            if (this.f6862c != dVar.f6862c || !this.f6863d.equals(dVar.f6863d)) {
                return false;
            }
            if (this.f6861b.startsWith(f6860a)) {
                return dVar.f6861b.startsWith(f6860a);
            }
            return this.f6861b.equals(dVar.f6861b);
        }

        public int hashCode() {
            int i;
            if (this.f6861b.startsWith(f6860a)) {
                i = f6860a.hashCode();
            } else {
                i = this.f6861b.hashCode();
            }
            return (((i * 31) + (this.f6862c ? 1 : 0)) * 31) + this.f6863d.hashCode();
        }

        public String toString() {
            return "Index{name='" + this.f6861b + "', unique=" + this.f6862c + ", columns=" + this.f6863d + '}';
        }
    }
}
