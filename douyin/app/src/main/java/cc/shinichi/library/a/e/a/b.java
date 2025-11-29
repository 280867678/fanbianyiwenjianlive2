package cc.shinichi.library.a.e.a;

import android.text.TextUtils;
import cc.shinichi.library.a.e.a.c;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.w;
import okhttp3.z;

/* compiled from: ProgressManager.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static Map<String, cc.shinichi.library.a.e.a.a> f2838a = Collections.synchronizedMap(new HashMap());

    /* renamed from: b  reason: collision with root package name */
    public static final c.b f2839b = new a();

    /* compiled from: ProgressManager.java */
    /* loaded from: classes.dex */
    static class a implements c.b {
        a() {
        }

        @Override // cc.shinichi.library.a.e.a.c.b
        public void a(String str, long j, long j2) {
            cc.shinichi.library.a.e.a.a a2 = b.a(str);
            if (a2 != null) {
                int i = (int) (((((float) j) * 1.0f) / ((float) j2)) * 100.0f);
                boolean z = i >= 100;
                a2.a(str, z, i, j, j2);
                if (z) {
                    b.b(str);
                }
            }
        }
    }

    /* compiled from: ProgressManager.java */
    /* renamed from: cc.shinichi.library.a.e.a.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0103b implements w {
        C0103b() {
        }

        @Override // okhttp3.w
        public d0 a(w.a aVar) throws IOException {
            b0 x = aVar.x();
            d0 a2 = aVar.a(x);
            return a2.b0().a(new c(x.h().toString(), b.f2839b, a2.Q())).a();
        }
    }

    private b() {
    }

    public static z a() {
        z.b bVar = new z.b();
        bVar.b(new C0103b()).a(cc.shinichi.library.a.c.b()).a(cc.shinichi.library.a.c.a());
        bVar.b(30L, TimeUnit.SECONDS);
        bVar.e(30L, TimeUnit.SECONDS);
        bVar.d(30L, TimeUnit.SECONDS);
        return bVar.a();
    }

    public static void b(String str) {
        if (!TextUtils.isEmpty(str)) {
            f2838a.remove(str);
        }
    }

    public static void a(String str, cc.shinichi.library.a.e.a.a aVar) {
        if (!TextUtils.isEmpty(str) && aVar != null) {
            f2838a.put(str, aVar);
            aVar.a(str, false, 1, 0L, 0L);
        }
    }

    public static cc.shinichi.library.a.e.a.a a(String str) {
        Map<String, cc.shinichi.library.a.e.a.a> map;
        cc.shinichi.library.a.e.a.a aVar;
        if (TextUtils.isEmpty(str) || (map = f2838a) == null || map.size() == 0 || (aVar = f2838a.get(str)) == null) {
            return null;
        }
        return aVar;
    }
}
