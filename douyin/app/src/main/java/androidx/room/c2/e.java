package androidx.room.c2;

import android.database.Cursor;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import b.k.a.c;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* compiled from: FtsTableInfo.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public final class e {

    /* renamed from: d  reason: collision with root package name */
    private static final String[] f1817d = {"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", "prefix=", "uncompress="};

    /* renamed from: a  reason: collision with root package name */
    public final String f1818a;

    /* renamed from: b  reason: collision with root package name */
    public final Set<String> f1819b;

    /* renamed from: c  reason: collision with root package name */
    public final Set<String> f1820c;

    public e(String str, Set<String> set, Set<String> set2) {
        this.f1818a = str;
        this.f1819b = set;
        this.f1820c = set2;
    }

    public static e a(c cVar, String str) {
        return new e(str, b(cVar, str), c(cVar, str));
    }

    private static Set<String> b(c cVar, String str) {
        Cursor d2 = cVar.d("PRAGMA table_info(`" + str + "`)");
        HashSet hashSet = new HashSet();
        try {
            if (d2.getColumnCount() > 0) {
                int columnIndex = d2.getColumnIndex("name");
                while (d2.moveToNext()) {
                    hashSet.add(d2.getString(columnIndex));
                }
            }
            return hashSet;
        } finally {
            d2.close();
        }
    }

    /* JADX WARN: Finally extract failed */
    private static Set<String> c(c cVar, String str) {
        Cursor d2 = cVar.d("SELECT * FROM sqlite_master WHERE `name` = '" + str + "'");
        try {
            String string = d2.moveToFirst() ? d2.getString(d2.getColumnIndexOrThrow("sql")) : "";
            d2.close();
            return a(string);
        } catch (Throwable th) {
            d2.close();
            throw th;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        String str = this.f1818a;
        if (str == null ? eVar.f1818a != null : !str.equals(eVar.f1818a)) {
            return false;
        }
        Set<String> set = this.f1819b;
        if (set == null ? eVar.f1819b != null : !set.equals(eVar.f1819b)) {
            return false;
        }
        Set<String> set2 = this.f1820c;
        Set<String> set3 = eVar.f1820c;
        return set2 != null ? set2.equals(set3) : set3 == null;
    }

    public int hashCode() {
        String str = this.f1818a;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        Set<String> set = this.f1819b;
        int hashCode2 = (hashCode + (set != null ? set.hashCode() : 0)) * 31;
        Set<String> set2 = this.f1820c;
        if (set2 != null) {
            i = set2.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        return "FtsTableInfo{name='" + this.f1818a + "', columns=" + this.f1819b + ", options=" + this.f1820c + '}';
    }

    @VisibleForTesting
    static Set<String> a(String str) {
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
            for (String str3 : f1817d) {
                if (str2.startsWith(str3)) {
                    hashSet.add(str2);
                }
            }
        }
        return hashSet;
    }

    public e(String str, Set<String> set, String str2) {
        this.f1818a = str;
        this.f1819b = set;
        this.f1820c = a(str2);
    }
}
