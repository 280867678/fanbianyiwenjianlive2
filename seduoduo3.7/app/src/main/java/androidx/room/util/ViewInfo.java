package androidx.room.util;

/* loaded from: classes.dex */
public final class ViewInfo {

    /* renamed from: a */
    public final String f5759a;

    /* renamed from: b */
    public final String f5760b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ViewInfo)) {
            return false;
        }
        ViewInfo viewInfo = (ViewInfo) obj;
        String str = this.f5759a;
        if (str == null ? viewInfo.f5759a == null : str.equals(viewInfo.f5759a)) {
            String str2 = this.f5760b;
            if (str2 != null) {
                if (str2.equals(viewInfo.f5760b)) {
                    return true;
                }
            } else if (viewInfo.f5760b == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f5759a;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f5760b;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "ViewInfo{name='" + this.f5759a + "', sql='" + this.f5760b + "'}";
    }
}
