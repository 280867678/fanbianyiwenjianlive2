package p063c.p064a.p073b.p074a.p077c.p080e;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import p063c.p064a.p073b.p074a.p077c.C1392a;
import p063c.p064a.p073b.p074a.p077c.p079d.C1395a;
import p063c.p064a.p073b.p074a.p077c.p079d.C1397c;
import p063c.p064a.p073b.p074a.p077c.p081f.C1407e;
import p063c.p064a.p073b.p074a.p077c.p081f.C1412h;

/* renamed from: c.a.b.a.c.e.c */
/* loaded from: classes.dex */
public class C1401c {
    /* renamed from: a */
    public static boolean m7271a(C1392a c1392a, String str, Context context, String str2, long j, String str3, int i, Object obj, Object obj2, Object obj3, Map<String, String> map) {
        try {
            C1407e.m7308d("RestAPI start send log!");
            String m7268a = C1400b.m7268a(c1392a, str, j, str3, i, obj, obj2, obj3, map);
            if (!C1412h.m7321e(m7268a)) {
                C1407e.m7308d("UTRestAPI build data failure!");
                return false;
            }
            C1407e.m7308d("RestAPI build data succ!");
            HashMap hashMap = new HashMap(1);
            hashMap.put(String.valueOf(i), m7268a);
            byte[] bArr = null;
            try {
                bArr = C1395a.m7261b(c1392a, str, context, hashMap);
            } catch (Exception e) {
                C1407e.m7306b(e.toString());
            }
            if (bArr == null) {
                return false;
            }
            C1407e.m7308d("packRequest success!");
            return C1397c.m7267b(c1392a, str2, bArr).mo6724a();
        } catch (Throwable th) {
            C1407e.m7307c("system error!", th);
            return false;
        }
    }
}
