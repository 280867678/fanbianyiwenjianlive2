package co.tinode.tinodesdk.model;

import co.tinode.tinodesdk.Tinode;
import com.fasterxml.jackson.annotation.AbstractC4752n;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class PrivateType extends HashMap<String, Object> {
    @AbstractC4752n
    private Object getValue(String str) {
        Object obj = get(str);
        if (Tinode.isNull(obj)) {
            return null;
        }
        return obj;
    }

    @AbstractC4752n
    public String getComment() {
        try {
            return (String) getValue("comment");
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @AbstractC4752n
    public void setComment(String str) {
        if (str == null || str.length() <= 0) {
            str = Tinode.NULL_VALUE;
        }
        put("comment", str);
    }

    @AbstractC4752n
    public Boolean isArchived() {
        try {
            return (Boolean) getValue("arch");
        } catch (ClassCastException unused) {
            return Boolean.FALSE;
        }
    }

    @AbstractC4752n
    public void setArchived(boolean z) {
        put("arch", z ? true : Tinode.NULL_VALUE);
    }
}
