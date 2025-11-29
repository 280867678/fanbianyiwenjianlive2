package tencent.p768y0;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import tencent.p643u.ArrayMap;
import tencent.p768y0.C6906q0;

/* compiled from: FragmentTransition.java */
/* renamed from: tencent.y0.p0 */
/* loaded from: classes.dex */
public class RunnableC6905p0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ FragmentTransitionImpl f26075a;

    /* renamed from: b */
    public final /* synthetic */ ArrayMap f26076b;

    /* renamed from: c */
    public final /* synthetic */ Object f26077c;

    /* renamed from: d */
    public final /* synthetic */ C6906q0.C6908b f26078d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f26079e;

    /* renamed from: f */
    public final /* synthetic */ View f26080f;

    /* renamed from: g */
    public final /* synthetic */ Fragment f26081g;

    /* renamed from: h */
    public final /* synthetic */ Fragment f26082h;

    /* renamed from: i */
    public final /* synthetic */ boolean f26083i;

    /* renamed from: j */
    public final /* synthetic */ ArrayList f26084j;

    /* renamed from: k */
    public final /* synthetic */ Object f26085k;

    /* renamed from: l */
    public final /* synthetic */ Rect f26086l;

    public RunnableC6905p0(FragmentTransitionImpl s0Var, ArrayMap aVar, Object obj, C6906q0.C6908b bVar, ArrayList arrayList, View view, Fragment mVar, Fragment mVar2, boolean z, ArrayList arrayList2, Object obj2, Rect rect) {
        this.f26075a = s0Var;
        this.f26076b = aVar;
        this.f26077c = obj;
        this.f26078d = bVar;
        this.f26079e = arrayList;
        this.f26080f = view;
        this.f26081g = mVar;
        this.f26082h = mVar2;
        this.f26083i = z;
        this.f26084j = arrayList2;
        this.f26085k = obj2;
        this.f26086l = rect;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayMap<String, View> e = C6906q0.m881e(this.f26075a, this.f26076b, this.f26077c, this.f26078d);
        if (e != null) {
            this.f26079e.addAll(e.values());
            this.f26079e.add(this.f26080f);
        }
        C6906q0.m883c(this.f26081g, this.f26082h, this.f26083i, e, false);
        Object obj = this.f26077c;
        if (obj != null) {
            this.f26075a.mo845x(obj, this.f26084j, this.f26079e);
            View k = C6906q0.m875k(e, this.f26078d, this.f26085k, this.f26083i);
            if (k != null) {
                this.f26075a.m859j(k, this.f26086l);
            }
        }
    }
}
