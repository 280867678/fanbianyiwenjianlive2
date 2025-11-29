package f.c.g;

import f.b.c.e;
import f.c.c.m;
import f.c.i.c;
import f.c.j.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: MtopPrefetch.java */
/* loaded from: classes.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    private long f11596a = 5000;

    /* renamed from: b  reason: collision with root package name */
    private volatile long f11597b = 0;

    /* renamed from: c  reason: collision with root package name */
    private long f11598c = 0;

    /* renamed from: d  reason: collision with root package name */
    private m f11599d = null;

    /* renamed from: e  reason: collision with root package name */
    private a f11600e = null;

    /* renamed from: f  reason: collision with root package name */
    private c f11601f;

    /* compiled from: MtopPrefetch.java */
    /* loaded from: classes.dex */
    public interface a {
    }

    public l(c cVar) {
        new AtomicBoolean(false);
        new ReentrantLock();
        new ArrayList();
        this.f11601f = null;
        this.f11601f = cVar;
        System.currentTimeMillis();
    }

    public final void a(long j2) {
        this.f11596a = j2;
    }

    public final void a(m mVar) {
        this.f11599d = mVar;
    }

    public final a a() {
        return this.f11600e;
    }

    public final void a(a aVar) {
        this.f11600e = aVar;
    }

    public static void a(f.c.g.a aVar) {
        if (aVar != null && !aVar.f().isEmpty() && 15000 < System.currentTimeMillis() - aVar.f11577b) {
            synchronized (l.class) {
                try {
                    if (!aVar.f().isEmpty()) {
                        Iterator<String> it = aVar.f().keySet().iterator();
                        while (it.hasNext()) {
                            b bVar = aVar.f().get(it.next());
                            if (bVar != null && System.currentTimeMillis() - bVar.getMtopPrefetch().f11597b > bVar.getMtopPrefetch().f11596a) {
                                if (e.a(e.a.DebugEnable)) {
                                    e.a("mtopsdk.MtopPrefetch", "clean prefetch cache " + bVar.request.c());
                                }
                                a("TYPE_CLEAR", bVar.getMtopPrefetch(), bVar.f11586c, null);
                                it.remove();
                            }
                        }
                    }
                }
            }
        }
    }

    public static void a(String str, l lVar, com.taobao.tao.remotebusiness.b.e eVar, HashMap<String, String> hashMap) {
        HashMap<String, String> hashMap2;
        if (lVar != null) {
            if (lVar == null || eVar == null) {
                hashMap2 = null;
            } else {
                try {
                    hashMap2 = new HashMap<>();
                    hashMap2.put("data_seq", eVar.h);
                    hashMap2.put("data_key", eVar.b.c());
                    hashMap2.put("data_api", eVar.b.a());
                    hashMap2.put("data_version", eVar.b.e());
                    hashMap2.put("data_cost_time", String.valueOf(-1L));
                    if ("TYPE_MISS".equals(str)) {
                        hashMap2.put("data_req_param", eVar.b.b());
                    }
                } catch (Throwable th) {
                    e.b("mtopsdk.MtopPrefetch", "onPrefetch Error" + th.toString());
                    return;
                }
            }
            d.a(new m(lVar, str, hashMap2));
            if (lVar.f11601f != null) {
                lVar.f11601f.a(str, hashMap2);
            }
        }
    }
}
