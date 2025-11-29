package androidx.core.p003os;

import android.os.Build;
import android.os.PersistableBundle;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;

/* renamed from: androidx.core.os.PersistableBundleKt */
/* loaded from: classes3.dex */
public final class PersistableBundleKt {
    @RequiresApi(21)
    public static final PersistableBundle persistableBundleOf(C1795qs<String, ? extends Object>... qsVarArr) {
        C1907tw.OooO0o0(qsVarArr, "pairs");
        PersistableBundle persistableBundle = new PersistableBundle(qsVarArr.length);
        int length = qsVarArr.length;
        int i = 0;
        while (i < length) {
            C1795qs<String, ? extends Object> qsVar = qsVarArr[i];
            i++;
            String OooO00o = qsVar.OooO00o();
            Object OooO0O0 = qsVar.OooO0O0();
            if (OooO0O0 == null) {
                persistableBundle.putString(OooO00o, null);
            } else if (OooO0O0 instanceof Boolean) {
                if (Build.VERSION.SDK_INT >= 22) {
                    persistableBundle.putBoolean(OooO00o, ((Boolean) OooO0O0).booleanValue());
                } else {
                    throw new IllegalArgumentException("Illegal value type boolean for key \"" + OooO00o + '\"');
                }
            } else if (OooO0O0 instanceof Double) {
                persistableBundle.putDouble(OooO00o, ((Number) OooO0O0).doubleValue());
            } else if (OooO0O0 instanceof Integer) {
                persistableBundle.putInt(OooO00o, ((Number) OooO0O0).intValue());
            } else if (OooO0O0 instanceof Long) {
                persistableBundle.putLong(OooO00o, ((Number) OooO0O0).longValue());
            } else if (OooO0O0 instanceof String) {
                persistableBundle.putString(OooO00o, (String) OooO0O0);
            } else if (OooO0O0 instanceof boolean[]) {
                if (Build.VERSION.SDK_INT >= 22) {
                    persistableBundle.putBooleanArray(OooO00o, (boolean[]) OooO0O0);
                } else {
                    throw new IllegalArgumentException("Illegal value type boolean[] for key \"" + OooO00o + '\"');
                }
            } else if (OooO0O0 instanceof double[]) {
                persistableBundle.putDoubleArray(OooO00o, (double[]) OooO0O0);
            } else if (OooO0O0 instanceof int[]) {
                persistableBundle.putIntArray(OooO00o, (int[]) OooO0O0);
            } else if (OooO0O0 instanceof long[]) {
                persistableBundle.putLongArray(OooO00o, (long[]) OooO0O0);
            } else if (OooO0O0 instanceof Object[]) {
                Class<?> componentType = OooO0O0.getClass().getComponentType();
                C1907tw.OooO0OO(componentType);
                if (!String.class.isAssignableFrom(componentType)) {
                    String canonicalName = componentType.getCanonicalName();
                    throw new IllegalArgumentException("Illegal value array type " + ((Object) canonicalName) + " for key \"" + OooO00o + '\"');
                } else if (OooO0O0 != null) {
                    persistableBundle.putStringArray(OooO00o, (String[]) OooO0O0);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                }
            } else {
                String canonicalName2 = OooO0O0.getClass().getCanonicalName();
                throw new IllegalArgumentException("Illegal value type " + ((Object) canonicalName2) + " for key \"" + OooO00o + '\"');
            }
        }
        return persistableBundle;
    }
}
