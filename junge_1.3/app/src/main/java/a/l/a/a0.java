package a.l.a;

import a.h.j.m;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class a0 implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f998b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Map f999c;

    public a0(c0 c0Var, ArrayList arrayList, Map map) {
        this.f998b = arrayList;
        this.f999c = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        int size = this.f998b.size();
        for (int i = 0; i < size; i++) {
            View view = (View) this.f998b.get(i);
            String k = m.k(view);
            if (k != null) {
                Iterator it = this.f999c.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str = null;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    if (k.equals(entry.getValue())) {
                        str = (String) entry.getKey();
                        break;
                    }
                }
                m.B(view, str);
            }
        }
    }
}
