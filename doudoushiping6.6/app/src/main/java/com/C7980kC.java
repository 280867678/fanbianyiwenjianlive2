package com;

import android.transition.Transition;
import android.view.View;
import java.util.ArrayList;

/* compiled from: ۢۖۢۢۖۢۖۖۖۖۢۖۢۖۖۢۖۢۖۖۢۢۖۢۢۖۢۢۢۢ */
/* renamed from: com.kC */
/* loaded from: classes6.dex */
public class C7980kC implements Transition.TransitionListener {

    /* renamed from: a */
    public final /* synthetic */ Object f26068a;

    /* renamed from: b */
    public final /* synthetic */ ArrayList f26069b;

    /* renamed from: c */
    public final /* synthetic */ Object f26070c;

    /* renamed from: d */
    public final /* synthetic */ ArrayList f26071d;

    /* renamed from: e */
    public final /* synthetic */ Object f26072e;

    /* renamed from: f */
    public final /* synthetic */ ArrayList f26073f;

    /* renamed from: g */
    public final /* synthetic */ C7982kE f26074g;

    public C7980kC(C7982kE kEVar, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
        this.f26074g = kEVar;
        this.f26068a = obj;
        this.f26069b = arrayList;
        this.f26070c = obj2;
        this.f26071d = arrayList2;
        this.f26072e = obj3;
        this.f26073f = arrayList3;
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionEnd(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionResume(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionStart(Transition transition) {
        Object obj = this.f26068a;
        if (obj != null) {
            this.f26074g.mo43654a(obj, this.f26069b, (ArrayList<View>) null);
        }
        Object obj2 = this.f26070c;
        if (obj2 != null) {
            this.f26074g.mo43654a(obj2, this.f26071d, (ArrayList<View>) null);
        }
        Object obj3 = this.f26072e;
        if (obj3 != null) {
            this.f26074g.mo43654a(obj3, this.f26073f, (ArrayList<View>) null);
        }
    }
}
