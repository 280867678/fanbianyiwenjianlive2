package com.bumptech.glide.request.l;

import android.view.View;
import com.bumptech.glide.request.l.f;

/* compiled from: ViewPropertyTransition.java */
/* loaded from: classes.dex */
public class j<R> implements f<R> {

    /* renamed from: a  reason: collision with root package name */
    private final a f4226a;

    /* compiled from: ViewPropertyTransition.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(View view);
    }

    public j(a aVar) {
        this.f4226a = aVar;
    }

    @Override // com.bumptech.glide.request.l.f
    public boolean a(R r, f.a aVar) {
        if (aVar.getView() == null) {
            return false;
        }
        this.f4226a.a(aVar.getView());
        return false;
    }
}
