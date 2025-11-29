package com.bumptech.glide.request.p149b;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import com.bumptech.glide.request.p149b.Transition;

/* renamed from: com.bumptech.glide.request.b.k */
/* loaded from: classes.dex */
public class ViewTransition<R> implements Transition<R> {

    /* renamed from: a */
    private final AbstractC1977a f12513a;

    /* compiled from: ViewTransition.java */
    /* renamed from: com.bumptech.glide.request.b.k$a */
    /* loaded from: classes.dex */
    interface AbstractC1977a {
        /* renamed from: a */
        Animation mo24331a(Context context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewTransition(AbstractC1977a aVar) {
        this.f12513a = aVar;
    }

    @Override // com.bumptech.glide.request.p149b.Transition
    /* renamed from: a */
    public boolean mo24332a(R r, Transition.AbstractC1973a aVar) {
        View j = aVar.m24335j();
        if (j == null) {
            return false;
        }
        j.clearAnimation();
        j.startAnimation(this.f12513a.mo24331a(j.getContext()));
        return false;
    }
}
