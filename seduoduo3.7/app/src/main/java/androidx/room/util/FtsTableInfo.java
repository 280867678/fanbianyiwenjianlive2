package androidx.room.util;

import java.util.Set;

/* loaded from: classes.dex */
public final class FtsTableInfo {

    /* renamed from: a */
    public static final String[] f5731a = {"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", "prefix=", "uncompress="};

    /* renamed from: b */
    public final String f5732b;

    /* renamed from: c */
    public final Set<String> f5733c;

    /* renamed from: d */
    public final Set<String> f5734d;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FtsTableInfo)) {
            return false;
        }
        FtsTableInfo ftsTableInfo = (FtsTableInfo) obj;
        String str = this.f5732b;
        if (str == null ? ftsTableInfo.f5732b != null : !str.equals(ftsTableInfo.f5732b)) {
            return false;
        }
        Set<String> set = this.f5733c;
        if (set == null ? ftsTableInfo.f5733c != null : !set.equals(ftsTableInfo.f5733c)) {
            return false;
        }
        Set<String> set2 = this.f5734d;
        return set2 != null ? set2.equals(ftsTableInfo.f5734d) : ftsTableInfo.f5734d == null;
    }

    public int hashCode() {
        String str = this.f5732b;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        Set<String> set = this.f5733c;
        int hashCode2 = (hashCode + (set != null ? set.hashCode() : 0)) * 31;
        Set<String> set2 = this.f5734d;
        if (set2 != null) {
            i = set2.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        return "FtsTableInfo{name='" + this.f5732b + "', columns=" + this.f5733c + ", options=" + this.f5734d + '}';
    }
}
