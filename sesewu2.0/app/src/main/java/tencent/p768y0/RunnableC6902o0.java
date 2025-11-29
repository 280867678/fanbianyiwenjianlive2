package tencent.p768y0;

import android.graphics.Rect;
import android.view.View;
import tencent.p643u.ArrayMap;

/* compiled from: FragmentTransition.java */
/* renamed from: tencent.y0.o0 */
/* loaded from: classes.dex */
public class RunnableC6902o0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Fragment f26063a;

    /* renamed from: b */
    public final /* synthetic */ Fragment f26064b;

    /* renamed from: c */
    public final /* synthetic */ boolean f26065c;

    /* renamed from: d */
    public final /* synthetic */ ArrayMap f26066d;

    /* renamed from: e */
    public final /* synthetic */ View f26067e;

    /* renamed from: f */
    public final /* synthetic */ FragmentTransitionImpl f26068f;

    /* renamed from: g */
    public final /* synthetic */ Rect f26069g;

    public RunnableC6902o0(Fragment mVar, Fragment mVar2, boolean z, ArrayMap aVar, View view, FragmentTransitionImpl s0Var, Rect rect) {
        this.f26063a = mVar;
        this.f26064b = mVar2;
        this.f26065c = z;
        this.f26066d = aVar;
        this.f26067e = view;
        this.f26068f = s0Var;
        this.f26069g = rect;
    }

    @Override // java.lang.Runnable
    public void run() {
        C6906q0.m883c(this.f26063a, this.f26064b, this.f26065c, this.f26066d, false);
        View view = this.f26067e;
        if (view != null) {
            this.f26068f.m859j(view, this.f26069g);
        }
    }
}
