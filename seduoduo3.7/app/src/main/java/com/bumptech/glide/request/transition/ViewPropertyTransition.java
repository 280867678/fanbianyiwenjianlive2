package com.bumptech.glide.request.transition;

import android.view.View;
import com.bumptech.glide.request.transition.Transition;

/* loaded from: classes.dex */
public class ViewPropertyTransition<R> implements Transition<R> {

    /* renamed from: a */
    public final Animator f12335a;

    /* loaded from: classes.dex */
    public interface Animator {
        /* renamed from: a */
        void m32118a(View view);
    }

    public ViewPropertyTransition(Animator animator) {
        this.f12335a = animator;
    }

    @Override // com.bumptech.glide.request.transition.Transition
    /* renamed from: a */
    public boolean mo32117a(R r, Transition.ViewAdapter viewAdapter) {
        if (viewAdapter.getView() == null) {
            return false;
        }
        this.f12335a.m32118a(viewAdapter.getView());
        return false;
    }
}
