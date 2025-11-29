package com.bumptech.glide.request.p156b;

import android.view.View;
import com.bumptech.glide.request.p156b.Transition;

/* renamed from: com.bumptech.glide.request.b.j */
/* loaded from: classes.dex */
public class ViewPropertyTransition<R> implements Transition<R> {

    /* renamed from: a */
    private final AbstractC2261a f14256a;

    /* compiled from: ViewPropertyTransition.java */
    /* renamed from: com.bumptech.glide.request.b.j$a */
    /* loaded from: classes.dex */
    public interface AbstractC2261a {
        /* renamed from: a */
        void m27466a(View view);
    }

    public ViewPropertyTransition(AbstractC2261a aVar) {
        this.f14256a = aVar;
    }

    @Override // com.bumptech.glide.request.p156b.Transition
    /* renamed from: a */
    public boolean mo27465a(R r, Transition.AbstractC2258a aVar) {
        if (aVar.m27468j() == null) {
            return false;
        }
        this.f14256a.m27466a(aVar.m27468j());
        return false;
    }
}
