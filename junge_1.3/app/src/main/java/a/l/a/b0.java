package a.l.a;

import a.h.j.m;
import android.view.View;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
public class b0 implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f1006b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Map f1007c;

    public b0(c0 c0Var, ArrayList arrayList, Map map) {
        this.f1006b = arrayList;
        this.f1007c = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        int size = this.f1006b.size();
        for (int i = 0; i < size; i++) {
            View view = (View) this.f1006b.get(i);
            m.B(view, (String) this.f1007c.get(m.k(view)));
        }
    }
}
