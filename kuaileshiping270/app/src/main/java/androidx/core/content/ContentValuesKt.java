package androidx.core.content;

import android.content.ContentValues;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class ContentValuesKt {
    public static final ContentValues contentValuesOf(C1795qs<String, ? extends Object>... qsVarArr) {
        C1907tw.OooO0o0(qsVarArr, "pairs");
        ContentValues contentValues = new ContentValues(qsVarArr.length);
        int length = qsVarArr.length;
        int i = 0;
        while (i < length) {
            C1795qs<String, ? extends Object> qsVar = qsVarArr[i];
            i++;
            String OooO00o = qsVar.OooO00o();
            Object OooO0O0 = qsVar.OooO0O0();
            if (OooO0O0 == null) {
                contentValues.putNull(OooO00o);
            } else if (OooO0O0 instanceof String) {
                contentValues.put(OooO00o, (String) OooO0O0);
            } else if (OooO0O0 instanceof Integer) {
                contentValues.put(OooO00o, (Integer) OooO0O0);
            } else if (OooO0O0 instanceof Long) {
                contentValues.put(OooO00o, (Long) OooO0O0);
            } else if (OooO0O0 instanceof Boolean) {
                contentValues.put(OooO00o, (Boolean) OooO0O0);
            } else if (OooO0O0 instanceof Float) {
                contentValues.put(OooO00o, (Float) OooO0O0);
            } else if (OooO0O0 instanceof Double) {
                contentValues.put(OooO00o, (Double) OooO0O0);
            } else if (OooO0O0 instanceof byte[]) {
                contentValues.put(OooO00o, (byte[]) OooO0O0);
            } else if (OooO0O0 instanceof Byte) {
                contentValues.put(OooO00o, (Byte) OooO0O0);
            } else if (OooO0O0 instanceof Short) {
                contentValues.put(OooO00o, (Short) OooO0O0);
            } else {
                String canonicalName = OooO0O0.getClass().getCanonicalName();
                throw new IllegalArgumentException("Illegal value type " + ((Object) canonicalName) + " for key \"" + OooO00o + '\"');
            }
        }
        return contentValues;
    }
}
