package androidx.room.util;

import android.database.Cursor;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.ColumnInfo;
import androidx.sqlite.p009db.SupportSQLiteDatabase;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class TableInfo {

    /* renamed from: a */
    public final String f5736a;

    /* renamed from: b */
    public final Map<String, Column> f5737b;

    /* renamed from: c */
    public final Set<ForeignKey> f5738c;
    @Nullable

    /* renamed from: d */
    public final Set<Index> f5739d;

    /* loaded from: classes.dex */
    public static final class ForeignKey {
        @NonNull

        /* renamed from: a */
        public final String f5747a;
        @NonNull

        /* renamed from: b */
        public final String f5748b;
        @NonNull

        /* renamed from: c */
        public final String f5749c;
        @NonNull

        /* renamed from: d */
        public final List<String> f5750d;
        @NonNull

        /* renamed from: e */
        public final List<String> f5751e;

        public ForeignKey(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull List<String> list, @NonNull List<String> list2) {
            this.f5747a = str;
            this.f5748b = str2;
            this.f5749c = str3;
            this.f5750d = Collections.unmodifiableList(list);
            this.f5751e = Collections.unmodifiableList(list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ForeignKey)) {
                return false;
            }
            ForeignKey foreignKey = (ForeignKey) obj;
            if (this.f5747a.equals(foreignKey.f5747a) && this.f5748b.equals(foreignKey.f5748b) && this.f5749c.equals(foreignKey.f5749c) && this.f5750d.equals(foreignKey.f5750d)) {
                return this.f5751e.equals(foreignKey.f5751e);
            }
            return false;
        }

        public int hashCode() {
            return (((((((this.f5747a.hashCode() * 31) + this.f5748b.hashCode()) * 31) + this.f5749c.hashCode()) * 31) + this.f5750d.hashCode()) * 31) + this.f5751e.hashCode();
        }

        public String toString() {
            return "ForeignKey{referenceTable='" + this.f5747a + "', onDelete='" + this.f5748b + "', onUpdate='" + this.f5749c + "', columnNames=" + this.f5750d + ", referenceColumnNames=" + this.f5751e + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class ForeignKeyWithSequence implements Comparable<ForeignKeyWithSequence> {

        /* renamed from: a */
        public final int f5752a;

        /* renamed from: b */
        public final int f5753b;

        /* renamed from: c */
        public final String f5754c;

        /* renamed from: d */
        public final String f5755d;

        public ForeignKeyWithSequence(int i, int i2, String str, String str2) {
            this.f5752a = i;
            this.f5753b = i2;
            this.f5754c = str;
            this.f5755d = str2;
        }

        /* renamed from: a */
        public int compareTo(@NonNull ForeignKeyWithSequence foreignKeyWithSequence) {
            int i = this.f5752a - foreignKeyWithSequence.f5752a;
            return i == 0 ? this.f5753b - foreignKeyWithSequence.f5753b : i;
        }
    }

    /* loaded from: classes.dex */
    public static final class Index {

        /* renamed from: a */
        public final String f5756a;

        /* renamed from: b */
        public final boolean f5757b;

        /* renamed from: c */
        public final List<String> f5758c;

        public Index(String str, boolean z, List<String> list) {
            this.f5756a = str;
            this.f5757b = z;
            this.f5758c = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Index)) {
                return false;
            }
            Index index = (Index) obj;
            if (this.f5757b != index.f5757b || !this.f5758c.equals(index.f5758c)) {
                return false;
            }
            if (this.f5756a.startsWith("index_")) {
                return index.f5756a.startsWith("index_");
            }
            return this.f5756a.equals(index.f5756a);
        }

        public int hashCode() {
            int i;
            if (this.f5756a.startsWith("index_")) {
                i = "index_".hashCode();
            } else {
                i = this.f5756a.hashCode();
            }
            return (((i * 31) + (this.f5757b ? 1 : 0)) * 31) + this.f5758c.hashCode();
        }

        public String toString() {
            return "Index{name='" + this.f5756a + "', unique=" + this.f5757b + ", columns=" + this.f5758c + '}';
        }
    }

    public TableInfo(String str, Map<String, Column> map, Set<ForeignKey> set, Set<Index> set2) {
        this.f5736a = str;
        this.f5737b = Collections.unmodifiableMap(map);
        this.f5738c = Collections.unmodifiableSet(set);
        this.f5739d = set2 == null ? null : Collections.unmodifiableSet(set2);
    }

    /* renamed from: a */
    public static TableInfo m36814a(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        return new TableInfo(str, m36812b(supportSQLiteDatabase, str), m36811c(supportSQLiteDatabase, str), m36810d(supportSQLiteDatabase, str));
    }

    /* renamed from: b */
    public static Map<String, Column> m36812b(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        Cursor query = supportSQLiteDatabase.query("PRAGMA table_info(`" + str + "`)");
        HashMap hashMap = new HashMap();
        try {
            if (query.getColumnCount() > 0) {
                int columnIndex = query.getColumnIndex(VUserManagerService.TAG_NAME);
                int columnIndex2 = query.getColumnIndex("type");
                int columnIndex3 = query.getColumnIndex("notnull");
                int columnIndex4 = query.getColumnIndex("pk");
                int columnIndex5 = query.getColumnIndex("dflt_value");
                while (query.moveToNext()) {
                    String string = query.getString(columnIndex);
                    hashMap.put(string, new Column(string, query.getString(columnIndex2), query.getInt(columnIndex3) != 0, query.getInt(columnIndex4), query.getString(columnIndex5), 2));
                }
            }
            return hashMap;
        } finally {
            query.close();
        }
    }

    /* renamed from: c */
    public static Set<ForeignKey> m36811c(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        HashSet hashSet = new HashSet();
        Cursor query = supportSQLiteDatabase.query("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int columnIndex = query.getColumnIndex(VUserManagerService.ATTR_ID);
            int columnIndex2 = query.getColumnIndex("seq");
            int columnIndex3 = query.getColumnIndex("table");
            int columnIndex4 = query.getColumnIndex("on_delete");
            int columnIndex5 = query.getColumnIndex("on_update");
            List<ForeignKeyWithSequence> a = m36815a(query);
            int count = query.getCount();
            for (int i = 0; i < count; i++) {
                query.moveToPosition(i);
                if (query.getInt(columnIndex2) == 0) {
                    int i2 = query.getInt(columnIndex);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (ForeignKeyWithSequence foreignKeyWithSequence : a) {
                        if (foreignKeyWithSequence.f5752a == i2) {
                            arrayList.add(foreignKeyWithSequence.f5754c);
                            arrayList2.add(foreignKeyWithSequence.f5755d);
                        }
                    }
                    hashSet.add(new ForeignKey(query.getString(columnIndex3), query.getString(columnIndex4), query.getString(columnIndex5), arrayList, arrayList2));
                }
            }
            return hashSet;
        } finally {
            query.close();
        }
    }

    @Nullable
    /* renamed from: d */
    public static Set<Index> m36810d(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        Cursor query = supportSQLiteDatabase.query("PRAGMA index_list(`" + str + "`)");
        try {
            int columnIndex = query.getColumnIndex(VUserManagerService.TAG_NAME);
            int columnIndex2 = query.getColumnIndex("origin");
            int columnIndex3 = query.getColumnIndex("unique");
            if (!(columnIndex == -1 || columnIndex2 == -1 || columnIndex3 == -1)) {
                HashSet hashSet = new HashSet();
                while (query.moveToNext()) {
                    if ("c".equals(query.getString(columnIndex2))) {
                        String string = query.getString(columnIndex);
                        boolean z = true;
                        if (query.getInt(columnIndex3) != 1) {
                            z = false;
                        }
                        Index a = m36813a(supportSQLiteDatabase, string, z);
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
            query.close();
        }
    }

    public boolean equals(Object obj) {
        Set<Index> set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TableInfo)) {
            return false;
        }
        TableInfo tableInfo = (TableInfo) obj;
        String str = this.f5736a;
        if (str == null ? tableInfo.f5736a != null : !str.equals(tableInfo.f5736a)) {
            return false;
        }
        Map<String, Column> map = this.f5737b;
        if (map == null ? tableInfo.f5737b != null : !map.equals(tableInfo.f5737b)) {
            return false;
        }
        Set<ForeignKey> set2 = this.f5738c;
        if (set2 == null ? tableInfo.f5738c != null : !set2.equals(tableInfo.f5738c)) {
            return false;
        }
        Set<Index> set3 = this.f5739d;
        if (set3 == null || (set = tableInfo.f5739d) == null) {
            return true;
        }
        return set3.equals(set);
    }

    public int hashCode() {
        String str = this.f5736a;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        Map<String, Column> map = this.f5737b;
        int hashCode2 = (hashCode + (map != null ? map.hashCode() : 0)) * 31;
        Set<ForeignKey> set = this.f5738c;
        if (set != null) {
            i = set.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        return "TableInfo{name='" + this.f5736a + "', columns=" + this.f5737b + ", foreignKeys=" + this.f5738c + ", indices=" + this.f5739d + '}';
    }

    /* renamed from: a */
    public static List<ForeignKeyWithSequence> m36815a(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex(VUserManagerService.ATTR_ID);
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        int count = cursor.getCount();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < count; i++) {
            cursor.moveToPosition(i);
            arrayList.add(new ForeignKeyWithSequence(cursor.getInt(columnIndex), cursor.getInt(columnIndex2), cursor.getString(columnIndex3), cursor.getString(columnIndex4)));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* loaded from: classes.dex */
    public static final class Column {

        /* renamed from: a */
        public final String f5740a;

        /* renamed from: b */
        public final String f5741b;
        @ColumnInfo.SQLiteTypeAffinity

        /* renamed from: c */
        public final int f5742c;

        /* renamed from: d */
        public final boolean f5743d;

        /* renamed from: e */
        public final int f5744e;

        /* renamed from: f */
        public final String f5745f;

        /* renamed from: g */
        public final int f5746g;

        public Column(String str, String str2, boolean z, int i, String str3, int i2) {
            this.f5740a = str;
            this.f5741b = str2;
            this.f5743d = z;
            this.f5744e = i;
            this.f5742c = m36808a(str2);
            this.f5745f = str3;
            this.f5746g = i2;
        }

        @ColumnInfo.SQLiteTypeAffinity
        /* renamed from: a */
        public static int m36808a(@Nullable String str) {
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
            if (!(obj instanceof Column)) {
                return false;
            }
            Column column = (Column) obj;
            if (Build.VERSION.SDK_INT >= 20) {
                if (this.f5744e != column.f5744e) {
                    return false;
                }
            } else if (m36809a() != column.m36809a()) {
                return false;
            }
            if (!this.f5740a.equals(column.f5740a) || this.f5743d != column.f5743d) {
                return false;
            }
            if (this.f5746g == 1 && column.f5746g == 2 && (str3 = this.f5745f) != null && !str3.equals(column.f5745f)) {
                return false;
            }
            if (this.f5746g == 2 && column.f5746g == 1 && (str2 = column.f5745f) != null && !str2.equals(this.f5745f)) {
                return false;
            }
            int i = this.f5746g;
            return (i == 0 || i != column.f5746g || ((str = this.f5745f) == null ? column.f5745f == null : str.equals(column.f5745f))) && this.f5742c == column.f5742c;
        }

        public int hashCode() {
            return (((((this.f5740a.hashCode() * 31) + this.f5742c) * 31) + (this.f5743d ? 1231 : 1237)) * 31) + this.f5744e;
        }

        public String toString() {
            return "Column{name='" + this.f5740a + "', type='" + this.f5741b + "', affinity='" + this.f5742c + "', notNull=" + this.f5743d + ", primaryKeyPosition=" + this.f5744e + ", defaultValue='" + this.f5745f + "'}";
        }

        /* renamed from: a */
        public boolean m36809a() {
            return this.f5744e > 0;
        }
    }

    @Nullable
    /* renamed from: a */
    public static Index m36813a(SupportSQLiteDatabase supportSQLiteDatabase, String str, boolean z) {
        Cursor query = supportSQLiteDatabase.query("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = query.getColumnIndex("seqno");
            int columnIndex2 = query.getColumnIndex("cid");
            int columnIndex3 = query.getColumnIndex(VUserManagerService.TAG_NAME);
            if (!(columnIndex == -1 || columnIndex2 == -1 || columnIndex3 == -1)) {
                TreeMap treeMap = new TreeMap();
                while (query.moveToNext()) {
                    if (query.getInt(columnIndex2) >= 0) {
                        int i = query.getInt(columnIndex);
                        treeMap.put(Integer.valueOf(i), query.getString(columnIndex3));
                    }
                }
                ArrayList arrayList = new ArrayList(treeMap.size());
                arrayList.addAll(treeMap.values());
                return new Index(str, z, arrayList);
            }
            return null;
        } finally {
            query.close();
        }
    }
}
