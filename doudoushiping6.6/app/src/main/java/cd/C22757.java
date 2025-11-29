package cd;

import android.support.annotation.RestrictTo;
import java.util.HashMap;
import java.util.Map;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̖̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22757 {

    /* renamed from: ̗̖̗̖  reason: not valid java name and contains not printable characters */
    private Map<String, Integer> f68879 = new HashMap();

    @RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: ̗ */
    public boolean m69109(String str, int i) {
        Integer num = this.f68879.get(str);
        boolean z = false;
        int intValue = num != null ? num.intValue() : 0;
        if ((intValue & i) != 0) {
            z = true;
        }
        this.f68879.put(str, Integer.valueOf(i | intValue));
        return !z;
    }
}
