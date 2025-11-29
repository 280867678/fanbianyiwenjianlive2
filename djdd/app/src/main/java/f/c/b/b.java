package f.c.b;

import f.b.c.d;
import f.b.c.e;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: ApiLockHelper.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static ConcurrentHashMap<String, c> f11478a = new ConcurrentHashMap<>();

    public static boolean a(String str, long j2) {
        boolean z = false;
        if (d.a(str)) {
            return false;
        }
        c cVar = f11478a.get(str);
        if (cVar != null) {
            if (Math.abs(j2 - cVar.f11480b) < cVar.f11481c) {
                z = true;
            } else {
                f11478a.remove(str);
                if (e.a(e.a.WarnEnable)) {
                    e.e("mtopsdk.ApiLockHelper", "[iSApiLocked]remove apiKey=" + str);
                }
            }
            if (e.a(e.a.WarnEnable)) {
                StringBuilder sb = new StringBuilder("[iSApiLocked] isLocked=");
                sb.append(z);
                sb.append(", ");
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append(", currentTime=");
                sb2.append(j2);
                sb2.append(", lockEntity=");
                sb2.append(cVar.toString());
                sb.append((Object) sb2);
                e.e("mtopsdk.ApiLockHelper", sb.toString());
            }
        }
        return z;
    }

    public static void a(String str, long j2, long j3) {
        c cVar;
        if (!d.a(str)) {
            c cVar2 = f11478a.get(str);
            long a2 = j3 > 0 ? j3 / 1000 : f.c.f.e.m().a(str);
            if (a2 <= 0) {
                a2 = f.c.f.e.m().a();
                if (a2 <= 0) {
                    a2 = 10;
                }
            }
            if (cVar2 == null) {
                cVar = new c(str, j2, a2);
            } else {
                cVar2.f11480b = j2;
                cVar2.f11481c = a2;
                cVar = cVar2;
            }
            f11478a.put(str, cVar);
            if (e.a(e.a.WarnEnable)) {
                StringBuilder sb = new StringBuilder("[lock]");
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append(", currentTime=");
                sb2.append(j2);
                sb2.append(", lockEntity=");
                sb2.append(cVar.toString());
                sb.append((Object) sb2);
                e.e("mtopsdk.ApiLockHelper", sb.toString());
            }
        }
    }
}
