package androidx.lifecycle;

import androidx.annotation.RestrictTo;
import java.util.HashMap;
import java.util.Map;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.lifecycle.p */
/* loaded from: classes.dex */
public class MethodCallsLogger {

    /* renamed from: a */
    private Map<String, Integer> f5551a = new HashMap();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public boolean m33445a(String str, int i) {
        Integer num = this.f5551a.get(str);
        boolean z = false;
        int intValue = num != null ? num.intValue() : 0;
        if ((intValue & i) != 0) {
            z = true;
        }
        this.f5551a.put(str, Integer.valueOf(i | intValue));
        return !z;
    }
}
