package com.bumptech.glide.request.p149b;

import android.view.View;
import com.bumptech.glide.request.p149b.Transition;

/* renamed from: com.bumptech.glide.request.b.j */
/* loaded from: classes.dex */
public class ViewPropertyTransition<R> implements Transition<R> {

    /* renamed from: a */
    private final AbstractC1976a f12512a;

    /* compiled from: ViewPropertyTransition.java */
    /* renamed from: com.bumptech.glide.request.b.j$a */
    /* loaded from: classes.dex */
    public interface AbstractC1976a {
        /* renamed from: a */
        void m24333a(View view);
    }

    public ViewPropertyTransition(AbstractC1976a aVar) {
        this.f12512a = aVar;
    }

    @Override // com.bumptech.glide.request.p149b.Transition
    /* renamed from: a */
    public boolean mo24332a(R r, Transition.AbstractC1973a aVar) {
        if (aVar.m24335j() == null) {
            return false;
        }
        this.f12512a.m24333a(aVar.m24335j());
        return false;
    }
}
