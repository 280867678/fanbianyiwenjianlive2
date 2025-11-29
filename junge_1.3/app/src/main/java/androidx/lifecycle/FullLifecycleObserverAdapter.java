package androidx.lifecycle;

import a.n.b;
import a.n.d;
import a.n.e;
import a.n.g;
import com.junge.algorithmAide.db.DaoMaster;

/* loaded from: classes.dex */
public class FullLifecycleObserverAdapter implements e {

    /* renamed from: a  reason: collision with root package name */
    public final b f1768a;

    /* renamed from: b  reason: collision with root package name */
    public final e f1769b;

    public FullLifecycleObserverAdapter(b bVar, e eVar) {
        this.f1768a = bVar;
        this.f1769b = eVar;
    }

    @Override // a.n.e
    public void d(g gVar, d.a aVar) {
        switch (aVar.ordinal()) {
            case 0:
                this.f1768a.c(gVar);
                break;
            case DaoMaster.SCHEMA_VERSION /* 1 */:
                this.f1768a.g(gVar);
                break;
            case 2:
                this.f1768a.a(gVar);
                break;
            case 3:
                this.f1768a.e(gVar);
                break;
            case 4:
                this.f1768a.f(gVar);
                break;
            case 5:
                this.f1768a.b(gVar);
                break;
            case 6:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        e eVar = this.f1769b;
        if (eVar != null) {
            eVar.d(gVar, aVar);
        }
    }
}
