package tencent.p465o7;

import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.r8 */
/* loaded from: classes.dex */
public final class C3930r8 {
    /* renamed from: a */
    public static final int m5740a(int i, Object obj, Object obj2) {
        C3915q8 q8Var = (C3915q8) obj;
        C3900p8 p8Var = (C3900p8) obj2;
        if (q8Var.isEmpty()) {
            return 0;
        }
        Iterator it = q8Var.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
    }

    /* renamed from: b */
    public static final Object m5739b(Object obj, Object obj2) {
        C3915q8 q8Var = (C3915q8) obj;
        C3915q8 q8Var2 = (C3915q8) obj2;
        if (!q8Var2.isEmpty()) {
            if (!q8Var.m5785b()) {
                q8Var = q8Var.isEmpty() ? new C3915q8() : new C3915q8(q8Var);
            }
            q8Var.m5783d();
            if (!q8Var2.isEmpty()) {
                q8Var.putAll(q8Var2);
            }
        }
        return q8Var;
    }
}
