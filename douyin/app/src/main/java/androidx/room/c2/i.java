package androidx.room.c2;

import android.database.Cursor;
import androidx.annotation.RestrictTo;
import b.k.a.c;

/* compiled from: ViewInfo.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final String f1838a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1839b;

    public i(String str, String str2) {
        this.f1838a = str;
        this.f1839b = str2;
    }

    public static i a(c cVar, String str) {
        Cursor d2 = cVar.d("SELECT name, sql FROM sqlite_master WHERE type = 'view' AND name = '" + str + "'");
        try {
            if (d2.moveToFirst()) {
                return new i(d2.getString(0), d2.getString(1));
            }
            return new i(str, null);
        } finally {
            d2.close();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        String str = this.f1838a;
        if (str == null ? iVar.f1838a == null : str.equals(iVar.f1838a)) {
            String str2 = this.f1839b;
            if (str2 != null) {
                if (str2.equals(iVar.f1839b)) {
                    return true;
                }
            } else if (iVar.f1839b == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f1838a;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f1839b;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "ViewInfo{name='" + this.f1838a + "', sql='" + this.f1839b + "'}";
    }
}
