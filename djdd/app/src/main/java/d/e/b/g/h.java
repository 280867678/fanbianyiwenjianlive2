package d.e.b.g;

import com.duoduo.data.model.r;
import d.e.b.e.b;
import d.e.b.f.j;
import i.b.a.c;
import java.util.List;

/* compiled from: HistoryMgr.java */
/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private static h f7975a = new h();

    private h() {
    }

    public static h c() {
        if (f7975a == null) {
            f7975a = new h();
        }
        return f7975a;
    }

    public final boolean a(int i2) {
        boolean c2 = b.k().c(i2);
        c.e().c(new j());
        return c2;
    }

    public List<r> b() {
        return b.k().f();
    }

    public final boolean a() {
        boolean d2 = b.k().d();
        c.e().c(new j());
        return d2;
    }

    public final boolean a(com.duoduo.data.model.j jVar) {
        boolean a2 = b.k().a(jVar);
        c.e().c(new j());
        return a2;
    }
}
