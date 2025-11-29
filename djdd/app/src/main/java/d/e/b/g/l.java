package d.e.b.g;

import com.duoduo.util.f0;
import com.duoduo.util.g;
import d.e.b.b;

/* compiled from: ModeManager.java */
/* loaded from: classes.dex */
public class l {

    /* renamed from: b  reason: collision with root package name */
    private static l f7984b;

    /* renamed from: a  reason: collision with root package name */
    private b f7985a;

    public static synchronized l a() {
        l lVar;
        synchronized (l.class) {
            if (f7984b == null) {
                f7984b = new l();
            }
            lVar = f7984b;
        }
        return lVar;
    }

    public final void a(b bVar) {
        this.f7985a = bVar;
    }

    public final void a(boolean z) {
        f0.b(g.SP_NIGHT_MODEL, z);
        b bVar = this.f7985a;
        if (bVar != null) {
            bVar.a(z);
        }
    }
}
