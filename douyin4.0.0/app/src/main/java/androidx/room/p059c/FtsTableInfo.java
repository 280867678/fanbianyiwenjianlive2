package androidx.room.p059c;

import android.database.Cursor;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.p046h.p047a.SupportSQLiteDatabase;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.room.c.e */
/* loaded from: classes.dex */
public class FtsTableInfo {

    /* renamed from: d */
    private static final String[] f8156d = {"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", "prefix=", "uncompress="};

    /* renamed from: a */
    public final String f8157a;

    /* renamed from: b */
    public final Set<String> f8158b;

    /* renamed from: c */
    public final Set<String> f8159c;

    public FtsTableInfo(String str, Set<String> set, Set<String> set2) {
        this.f8157a = str;
        this.f8158b = set;
        this.f8159c = set2;
    }

    public FtsTableInfo(String str, Set<String> set, String str2) {
        this.f8157a = str;
        this.f8158b = set;
        this.f8159c = m35954a(str2);
    }

    /* renamed from: a */
    public static FtsTableInfo m35955a(SupportSQLiteDatabase cVar, String str) {
        return new FtsTableInfo(str, m35953b(cVar, str), m35952c(cVar, str));
    }

    /* renamed from: b */
    private static Set<String> m35953b(SupportSQLiteDatabase cVar, String str) {
        Cursor b = cVar.mo37269b("PRAGMA table_info(`" + str + "`)");
        HashSet hashSet = new HashSet();
        try {
            if (b.getColumnCount() > 0) {
                int columnIndex = b.getColumnIndex("name");
                while (b.moveToNext()) {
                    hashSet.add(b.getString(columnIndex));
                }
            }
            return hashSet;
        } finally {
            b.close();
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: c */
    private static Set<String> m35952c(SupportSQLiteDatabase cVar, String str) {
        String str2 = "";
        Cursor b = cVar.mo37269b("SELECT * FROM sqlite_master WHERE `name` = '" + str + "'");
        try {
            if (b.moveToFirst()) {
                str2 = b.getString(b.getColumnIndexOrThrow("sql"));
            }
            b.close();
            return m35954a(str2);
        } catch (Throwable th) {
            b.close();
            throw th;
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    static Set<String> m35954a(String str) {
        if (str.isEmpty()) {
            return new HashSet();
        }
        String substring = str.substring(str.indexOf(40) + 1, str.lastIndexOf(41));
        ArrayList<String> arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque();
        int i = -1;
        for (int i2 = 0; i2 < substring.length(); i2++) {
            char charAt = substring.charAt(i2);
            if (!(charAt == '\"' || charAt == '\'')) {
                if (charAt != ',') {
                    if (charAt != '[') {
                        if (charAt != ']') {
                            if (charAt != '`') {
                            }
                        } else if (!arrayDeque.isEmpty() && ((Character) arrayDeque.peek()).charValue() == '[') {
                            arrayDeque.pop();
                        }
                    } else if (arrayDeque.isEmpty()) {
                        arrayDeque.push(Character.valueOf(charAt));
                    }
                } else if (arrayDeque.isEmpty()) {
                    arrayList.add(substring.substring(i + 1, i2).trim());
                    i = i2;
                }
            }
            if (arrayDeque.isEmpty()) {
                arrayDeque.push(Character.valueOf(charAt));
            } else if (((Character) arrayDeque.peek()).charValue() == charAt) {
                arrayDeque.pop();
            }
        }
        arrayList.add(substring.substring(i + 1).trim());
        HashSet hashSet = new HashSet();
        for (String str2 : arrayList) {
            for (String str3 : f8156d) {
                if (str2.startsWith(str3)) {
                    hashSet.add(str2);
                }
            }
        }
        return hashSet;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        FtsTableInfo eVar = (FtsTableInfo) obj;
        String str = this.f8157a;
        if (str == null ? eVar.f8157a != null : !str.equals(eVar.f8157a)) {
            return false;
        }
        Set<String> set = this.f8158b;
        if (set == null ? eVar.f8158b != null : !set.equals(eVar.f8158b)) {
            return false;
        }
        Set<String> set2 = this.f8159c;
        return set2 != null ? set2.equals(eVar.f8159c) : eVar.f8159c == null;
    }

    public int hashCode() {
        String str = this.f8157a;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        Set<String> set = this.f8158b;
        int hashCode2 = (hashCode + (set != null ? set.hashCode() : 0)) * 31;
        Set<String> set2 = this.f8159c;
        if (set2 != null) {
            i = set2.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        return "FtsTableInfo{name='" + this.f8157a + "', columns=" + this.f8158b + ", options=" + this.f8159c + '}';
    }
}
