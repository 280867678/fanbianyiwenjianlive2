package tencent.p768y0;

import android.view.View;
import java.util.ArrayList;

/* compiled from: FragmentTransition.java */
/* renamed from: tencent.y0.n0 */
/* loaded from: classes.dex */
public class RunnableC6900n0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Object f26055a;

    /* renamed from: b */
    public final /* synthetic */ FragmentTransitionImpl f26056b;

    /* renamed from: c */
    public final /* synthetic */ View f26057c;

    /* renamed from: d */
    public final /* synthetic */ Fragment f26058d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f26059e;

    /* renamed from: f */
    public final /* synthetic */ ArrayList f26060f;

    /* renamed from: g */
    public final /* synthetic */ ArrayList f26061g;

    /* renamed from: h */
    public final /* synthetic */ Object f26062h;

    public RunnableC6900n0(Object obj, FragmentTransitionImpl s0Var, View view, Fragment mVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Object obj2) {
        this.f26055a = obj;
        this.f26056b = s0Var;
        this.f26057c = view;
        this.f26058d = mVar;
        this.f26059e = arrayList;
        this.f26060f = arrayList2;
        this.f26061g = arrayList3;
        this.f26062h = obj2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj = this.f26055a;
        if (obj != null) {
            this.f26056b.mo854o(obj, this.f26057c);
            this.f26060f.addAll(C6906q0.m878h(this.f26056b, this.f26055a, this.f26058d, this.f26059e, this.f26057c));
        }
        if (this.f26061g != null) {
            if (this.f26062h != null) {
                ArrayList<View> arrayList = new ArrayList<>();
                arrayList.add(this.f26057c);
                this.f26056b.mo853p(this.f26062h, this.f26061g, arrayList);
            }
            this.f26061g.clear();
            this.f26061g.add(this.f26057c);
        }
    }
}
