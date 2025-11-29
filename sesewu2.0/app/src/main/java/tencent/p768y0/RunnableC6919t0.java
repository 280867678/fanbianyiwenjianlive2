package tencent.p768y0;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p458o0.ViewCompat;

/* compiled from: FragmentTransitionImpl.java */
/* renamed from: tencent.y0.t0 */
/* loaded from: classes.dex */
public class RunnableC6919t0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ ArrayList f26124a;

    /* renamed from: b */
    public final /* synthetic */ Map f26125b;

    public RunnableC6919t0(FragmentTransitionImpl s0Var, ArrayList arrayList, Map map) {
        this.f26124a = arrayList;
        this.f26125b = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        int size = this.f26124a.size();
        for (int i = 0; i < size; i++) {
            View view = (View) this.f26124a.get(i);
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            String transitionName = view.getTransitionName();
            if (transitionName != null) {
                Iterator it = this.f26125b.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str = null;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    if (transitionName.equals(entry.getValue())) {
                        str = (String) entry.getKey();
                        break;
                    }
                }
                view.setTransitionName(str);
            }
        }
    }
}
