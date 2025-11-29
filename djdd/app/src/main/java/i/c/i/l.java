package i.c.i;

import i.c.a;
import i.c.c;
import i.c.h.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: SubstituteLoggerFactory.java */
/* loaded from: classes.dex */
public class l implements a {

    /* renamed from: a  reason: collision with root package name */
    boolean f12765a = false;

    /* renamed from: b  reason: collision with root package name */
    final Map<String, k> f12766b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    final LinkedBlockingQueue<e> f12767c = new LinkedBlockingQueue<>();

    @Override // i.c.a
    public synchronized c a(String str) {
        k kVar;
        kVar = this.f12766b.get(str);
        if (kVar == null) {
            kVar = new k(str, this.f12767c, this.f12765a);
            this.f12766b.put(str, kVar);
        }
        return kVar;
    }

    public LinkedBlockingQueue<e> b() {
        return this.f12767c;
    }

    public List<String> c() {
        return new ArrayList(this.f12766b.keySet());
    }

    public List<k> d() {
        return new ArrayList(this.f12766b.values());
    }

    public void e() {
        this.f12765a = true;
    }

    public void a() {
        this.f12766b.clear();
        this.f12767c.clear();
    }
}
