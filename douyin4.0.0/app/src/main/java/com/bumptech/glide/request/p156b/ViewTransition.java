package com.bumptech.glide.request.p156b;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import com.bumptech.glide.request.p156b.Transition;

/* renamed from: com.bumptech.glide.request.b.k */
/* loaded from: classes.dex */
public class ViewTransition<R> implements Transition<R> {

    /* renamed from: a */
    private final AbstractC2262a f14257a;

    /* compiled from: ViewTransition.java */
    /* renamed from: com.bumptech.glide.request.b.k$a */
    /* loaded from: classes.dex */
    interface AbstractC2262a {
        /* renamed from: a */
        Animation mo27464a(Context context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewTransition(AbstractC2262a aVar) {
        this.f14257a = aVar;
    }

    @Override // com.bumptech.glide.request.p156b.Transition
    /* renamed from: a */
    public boolean mo27465a(R r, Transition.AbstractC2258a aVar) {
        View j = aVar.m27468j();
        if (j == null) {
            return false;
        }
        j.clearAnimation();
        j.startAnimation(this.f14257a.mo27464a(j.getContext()));
        return false;
    }
}
