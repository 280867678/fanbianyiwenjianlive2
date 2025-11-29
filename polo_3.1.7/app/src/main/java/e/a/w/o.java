package e.a.w;

import com.amazonaws.logging.LogFactory;
import e.a.o.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: TimingInfoFullSupport.java */
/* loaded from: classes.dex */
public class o extends n {

    /* renamed from: c  reason: collision with root package name */
    public final Map<String, List<n>> f7856c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    public final Map<String, Number> f7857d = new HashMap();

    public o(Long l, long j, Long l2) {
        super(l, j, l2);
    }

    @Override // e.a.w.n
    public void a(String str, n nVar) {
        List<n> list = this.f7856c.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.f7856c.put(str, list);
        }
        if (nVar.h()) {
            list.add(nVar);
            return;
        }
        c a2 = LogFactory.a(o.class);
        a2.a("Skip submeasurement timing info with no end time for " + str);
    }

    public Number b(String str) {
        return this.f7857d.get(str);
    }

    @Override // e.a.w.n
    public Map<String, List<n>> e() {
        return this.f7856c;
    }

    @Override // e.a.w.n
    public Map<String, Number> b() {
        return this.f7857d;
    }

    @Override // e.a.w.n
    public void a(String str, long j) {
        this.f7857d.put(str, Long.valueOf(j));
    }

    @Override // e.a.w.n
    public void a(String str) {
        Number b2 = b(str);
        a(str, (b2 != null ? b2.intValue() : 0) + 1);
    }
}
