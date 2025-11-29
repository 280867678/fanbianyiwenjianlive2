package tencent.p768y0;

import android.graphics.Rect;
import android.view.View;

/* compiled from: DefaultSpecialEffectsController.java */
/* renamed from: tencent.y0.i */
/* loaded from: classes.dex */
public class RunnableC6882i implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ FragmentTransitionImpl f25936a;

    /* renamed from: b */
    public final /* synthetic */ View f25937b;

    /* renamed from: c */
    public final /* synthetic */ Rect f25938c;

    public RunnableC6882i(DefaultSpecialEffectsController cVar, FragmentTransitionImpl s0Var, View view, Rect rect) {
        this.f25936a = s0Var;
        this.f25937b = view;
        this.f25938c = rect;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f25936a.m859j(this.f25937b, this.f25938c);
    }
}
