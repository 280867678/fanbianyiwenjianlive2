package d.l.c;

import android.util.SparseArray;
import d.l.c.j;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class l extends j.b {

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ j f10552b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(j jVar, j.a aVar) {
        super(aVar);
        this.f10552b = jVar;
    }

    @Override // d.l.c.j.b
    void b() {
        Object obj;
        SparseArray sparseArray;
        obj = this.f10552b.f10379c;
        synchronized (obj) {
            sparseArray = this.f10552b.f10378b;
            sparseArray.remove(this.f10381a.mo6002a());
        }
    }
}
