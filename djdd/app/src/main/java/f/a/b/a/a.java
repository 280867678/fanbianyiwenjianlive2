package f.a.b.a;

import com.taobao.tao.remotebusiness.b.e;
import f.a.a.d;
import f.a.b.b;
import f.b.c.e;
import java.util.LinkedList;
import java.util.List;

/* compiled from: AbstractFilterManager.java */
/* loaded from: classes.dex */
public abstract class a implements b {

    /* renamed from: a  reason: collision with root package name */
    private List<d> f11427a = new LinkedList();

    /* renamed from: b  reason: collision with root package name */
    private List<f.a.a.b> f11428b = new LinkedList();

    public final void a(d dVar) {
        this.f11427a.add(dVar);
    }

    @Override // f.a.b.b
    public final void b(String str, e eVar) {
        String str2 = null;
        boolean a2 = f.b.c.d.a(null);
        for (f.a.a.b bVar : this.f11428b) {
            if (!a2) {
                if (!str2.equals(bVar.a())) {
                    continue;
                } else {
                    if (f.b.c.e.a(e.a.InfoEnable)) {
                        String str3 = eVar.h;
                        f.b.c.e.c("mtopsdk.AbstractFilterManager", str3, "[callback]jump to afterFilter:" + ((String) null));
                    }
                    a2 = true;
                }
            }
            long currentTimeMillis = System.currentTimeMillis();
            String a3 = bVar.a(eVar);
            if (f.b.c.e.a(e.a.DebugEnable)) {
                String str4 = eVar.h;
                f.b.c.e.a("mtopsdk.AbstractFilterManager", str4, "[callback]execute AfterFilter: " + bVar.a() + ",time(ms)= " + (System.currentTimeMillis() - currentTimeMillis));
            }
            if ("STOP".equals(a3)) {
                if (f.b.c.e.a(e.a.InfoEnable)) {
                    String str5 = eVar.h;
                    f.b.c.e.c("mtopsdk.AbstractFilterManager", str5, "[callback]execute AfterFilter: " + bVar.a() + ",result=" + a3);
                    return;
                }
                return;
            }
        }
    }

    public final void a(f.a.a.b bVar) {
        this.f11428b.add(bVar);
    }

    @Override // f.a.b.b
    public final void a(String str, com.taobao.tao.remotebusiness.b.e eVar) {
        boolean a2 = f.b.c.d.a(str);
        for (d dVar : this.f11427a) {
            if (!a2) {
                if (!str.equals(dVar.a())) {
                    continue;
                } else {
                    if (f.b.c.e.a(e.a.InfoEnable)) {
                        String str2 = eVar.h;
                        f.b.c.e.c("mtopsdk.AbstractFilterManager", str2, "[start]jump to beforeFilter:" + str);
                    }
                    a2 = true;
                }
            }
            long currentTimeMillis = System.currentTimeMillis();
            String b2 = dVar.b(eVar);
            if (f.b.c.e.a(e.a.DebugEnable)) {
                String str3 = eVar.h;
                f.b.c.e.a("mtopsdk.AbstractFilterManager", str3, "[start]execute BeforeFilter: " + dVar.a() + ",time(ms)= " + (System.currentTimeMillis() - currentTimeMillis));
            }
            if ("STOP".equals(b2)) {
                if (f.b.c.e.a(e.a.InfoEnable)) {
                    String str4 = eVar.h;
                    f.b.c.e.c("mtopsdk.AbstractFilterManager", str4, "[start]execute BeforeFilter: " + dVar.a() + ",result=" + b2);
                    return;
                }
                return;
            }
        }
    }
}
