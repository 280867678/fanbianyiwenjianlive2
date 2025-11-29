package com;

import android.transition.Transition;
import android.view.View;
import java.util.ArrayList;

/* compiled from: ۖۖۢۢۖۖۢۖۢۖۢۢۢۢۢۖۖۖۢۖۢۢۖۖۢۖۢۢۢۢ */
/* renamed from: com.ka */
/* loaded from: classes6.dex */
public class C8004ka implements Transition.TransitionListener {

    /* renamed from: a */
    public final /* synthetic */ View f26123a;

    /* renamed from: b */
    public final /* synthetic */ ArrayList f26124b;

    public C8004ka(C7982kE kEVar, View view, ArrayList arrayList) {
        this.f26123a = view;
        this.f26124b = arrayList;
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionEnd(Transition transition) {
        transition.removeListener(this);
        this.f26123a.setVisibility(8);
        int size = this.f26124b.size();
        for (int i = 0; i < size; i++) {
            ((View) this.f26124b.get(i)).setVisibility(0);
        }
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionResume(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionStart(Transition transition) {
    }
}
