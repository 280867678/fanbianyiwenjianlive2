package d.l.c;

import android.content.Context;
import d.l.c.m;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class z5 extends m.b {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ Context f11086a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public z5(Context context) {
        this.f11086a = context;
    }

    @Override // d.l.c.m.b
    /* renamed from: b */
    public void mo5714b() {
        Object obj;
        ArrayList arrayList;
        List list;
        List list2;
        obj = y5.f11051d;
        synchronized (obj) {
            list = y5.f11052e;
            arrayList = new ArrayList(list);
            list2 = y5.f11052e;
            list2.clear();
        }
        y5.b(this.f11086a, arrayList);
    }
}
