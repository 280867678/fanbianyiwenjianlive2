package android.arch.lifecycle;

import android.support.annotation.RestrictTo;
import java.util.HashMap;
import java.util.Map;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: android.arch.lifecycle.j */
/* loaded from: classes3.dex */
public class C0042j {

    /* renamed from: a */
    private Map<String, Integer> f98a = new HashMap();

    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public boolean m72497a(String str, int i) {
        Integer num = this.f98a.get(str);
        boolean z = false;
        int intValue = num != null ? num.intValue() : 0;
        if ((intValue & i) != 0) {
            z = true;
        }
        this.f98a.put(str, Integer.valueOf(i | intValue));
        return !z;
    }
}
