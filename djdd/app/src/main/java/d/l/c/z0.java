package d.l.c;

import d.l.c.j;
import d.l.c.y0;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class z0 extends j.a {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ y0 f11083a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public z0(y0 y0Var) {
        this.f11083a = y0Var;
    }

    @Override // d.l.c.j.a
    /* renamed from: a */
    public int mo6002a() {
        return 100957;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList<y0.a> arrayList6;
        arrayList = this.f11083a.f11026e;
        synchronized (arrayList) {
            arrayList2 = this.f11083a.f11026e;
            if (arrayList2.size() > 0) {
                arrayList3 = this.f11083a.f11026e;
                if (arrayList3.size() > 1) {
                    y0 y0Var = this.f11083a;
                    arrayList6 = this.f11083a.f11026e;
                    y0Var.a(arrayList6);
                } else {
                    y0 y0Var2 = this.f11083a;
                    arrayList5 = this.f11083a.f11026e;
                    y0Var2.b((y0.a) arrayList5.get(0));
                }
                arrayList4 = this.f11083a.f11026e;
                arrayList4.clear();
                System.gc();
            }
        }
    }
}
