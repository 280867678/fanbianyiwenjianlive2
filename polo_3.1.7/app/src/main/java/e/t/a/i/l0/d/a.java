package e.t.a.i.l0.d;

import e.t.a.i.l0.b;
import e.t.a.i.l0.c.d;
import java.util.ArrayList;

/* compiled from: BaseTask.java */
/* loaded from: classes2.dex */
public abstract class a implements b {

    /* renamed from: a  reason: collision with root package name */
    public b f14021a;

    /* renamed from: b  reason: collision with root package name */
    public e f14022b;

    /* renamed from: c  reason: collision with root package name */
    public c f14023c;

    /* renamed from: d  reason: collision with root package name */
    public d f14024d;

    public a(e eVar) {
        this.f14022b = eVar;
        this.f14023c = new c(this.f14022b, this);
        this.f14024d = new d(this.f14022b, this);
    }

    @Override // e.t.a.i.l0.d.b
    public void a() {
        b bVar = this.f14021a;
        if (bVar != null) {
            bVar.request();
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f14022b.j);
        arrayList.addAll(this.f14022b.k);
        arrayList.addAll(this.f14022b.f14029e);
        e eVar = this.f14022b;
        if (eVar.f14030f) {
            if (b.a(eVar.f14025a, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                this.f14022b.f14033i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            } else {
                arrayList.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            }
        }
        d dVar = this.f14022b.n;
        if (dVar != null) {
            dVar.a(arrayList.isEmpty(), new ArrayList(this.f14022b.f14033i), arrayList);
        }
    }

    @Override // e.t.a.i.l0.d.b
    public c b() {
        return this.f14023c;
    }

    @Override // e.t.a.i.l0.d.b
    public d c() {
        return this.f14024d;
    }
}
