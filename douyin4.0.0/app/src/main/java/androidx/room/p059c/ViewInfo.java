package androidx.room.p059c;

import android.database.Cursor;
import androidx.annotation.RestrictTo;
import androidx.p046h.p047a.SupportSQLiteDatabase;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.room.c.i */
/* loaded from: classes.dex */
public class ViewInfo {

    /* renamed from: a */
    public final String f8188a;

    /* renamed from: b */
    public final String f8189b;

    public ViewInfo(String str, String str2) {
        this.f8188a = str;
        this.f8189b = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ViewInfo iVar = (ViewInfo) obj;
        String str = this.f8188a;
        if (str == null ? iVar.f8188a == null : str.equals(iVar.f8188a)) {
            String str2 = this.f8189b;
            if (str2 != null) {
                if (str2.equals(iVar.f8189b)) {
                    return true;
                }
            } else if (iVar.f8189b == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f8188a;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f8189b;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "ViewInfo{name='" + this.f8188a + "', sql='" + this.f8189b + "'}";
    }

    /* renamed from: a */
    public static ViewInfo m35936a(SupportSQLiteDatabase cVar, String str) {
        Cursor b = cVar.mo37269b("SELECT name, sql FROM sqlite_master WHERE type = 'view' AND name = '" + str + "'");
        try {
            if (b.moveToFirst()) {
                return new ViewInfo(b.getString(0), b.getString(1));
            }
            return new ViewInfo(str, null);
        } finally {
            b.close();
        }
    }
}
