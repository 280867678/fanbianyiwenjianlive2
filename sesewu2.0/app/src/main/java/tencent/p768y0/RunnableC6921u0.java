package tencent.p768y0;

import android.view.View;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p458o0.ViewCompat;

/* compiled from: FragmentTransitionImpl.java */
/* renamed from: tencent.y0.u0 */
/* loaded from: classes.dex */
public class RunnableC6921u0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ ArrayList f26131a;

    /* renamed from: b */
    public final /* synthetic */ Map f26132b;

    public RunnableC6921u0(FragmentTransitionImpl s0Var, ArrayList arrayList, Map map) {
        this.f26131a = arrayList;
        this.f26132b = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        int size = this.f26131a.size();
        for (int i = 0; i < size; i++) {
            View view = (View) this.f26131a.get(i);
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            view.setTransitionName((String) this.f26132b.get(view.getTransitionName()));
        }
    }
}
