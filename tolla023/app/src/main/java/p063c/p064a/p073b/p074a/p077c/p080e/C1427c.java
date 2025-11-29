package p063c.p064a.p073b.p074a.p077c.p080e;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import p063c.p064a.p073b.p074a.p077c.C1418a;
import p063c.p064a.p073b.p074a.p077c.p079d.C1421a;
import p063c.p064a.p073b.p074a.p077c.p079d.C1423c;
import p063c.p064a.p073b.p074a.p077c.p081f.C1433e;
import p063c.p064a.p073b.p074a.p077c.p081f.C1438h;

/* renamed from: c.a.b.a.c.e.c */
/* loaded from: classes.dex */
public class C1427c {
    /* renamed from: a */
    public static boolean m21808a(C1418a c1418a, String str, Context context, String str2, long j, String str3, int i, Object obj, Object obj2, Object obj3, Map<String, String> map) {
        try {
            C1433e.m21771d("RestAPI start send log!");
            String m21811a = C1426b.m21811a(c1418a, str, j, str3, i, obj, obj2, obj3, map);
            if (!C1438h.m21758e(m21811a)) {
                C1433e.m21771d("UTRestAPI build data failure!");
                return false;
            }
            C1433e.m21771d("RestAPI build data succ!");
            HashMap hashMap = new HashMap(1);
            hashMap.put(String.valueOf(i), m21811a);
            byte[] bArr = null;
            try {
                bArr = C1421a.m21818b(c1418a, str, context, hashMap);
            } catch (Exception e) {
                C1433e.m21773b(e.toString());
            }
            if (bArr == null) {
                return false;
            }
            C1433e.m21771d("packRequest success!");
            return C1423c.m21812b(c1418a, str2, bArr).m21814a();
        } catch (Throwable th) {
            C1433e.m21772c("system error!", th);
            return false;
        }
    }
}
