package p063c.p064a.p073b.p074a.p077c.p080e;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import p063c.p064a.p073b.p074a.p077c.C1410a;
import p063c.p064a.p073b.p074a.p077c.p079d.C1413a;
import p063c.p064a.p073b.p074a.p077c.p079d.C1415c;
import p063c.p064a.p073b.p074a.p077c.p081f.C1425e;
import p063c.p064a.p073b.p074a.p077c.p081f.C1430h;

/* renamed from: c.a.b.a.c.e.c */
/* loaded from: classes.dex */
public class C1419c {
    /* renamed from: a */
    public static boolean m20763a(C1410a c1410a, String str, Context context, String str2, long j, String str3, int i, Object obj, Object obj2, Object obj3, Map<String, String> map) {
        try {
            C1425e.m20726d("RestAPI start send log!");
            String m20766a = C1418b.m20766a(c1410a, str, j, str3, i, obj, obj2, obj3, map);
            if (!C1430h.m20713e(m20766a)) {
                C1425e.m20726d("UTRestAPI build data failure!");
                return false;
            }
            C1425e.m20726d("RestAPI build data succ!");
            HashMap hashMap = new HashMap(1);
            hashMap.put(String.valueOf(i), m20766a);
            byte[] bArr = null;
            try {
                bArr = C1413a.m20773b(c1410a, str, context, hashMap);
            } catch (Exception e) {
                C1425e.m20728b(e.toString());
            }
            if (bArr == null) {
                return false;
            }
            C1425e.m20726d("packRequest success!");
            return C1415c.m20767b(c1410a, str2, bArr).m20769a();
        } catch (Throwable th) {
            C1425e.m20727c("system error!", th);
            return false;
        }
    }
}
