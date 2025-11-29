package com.kwad.components.core.page.recycle;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.kwad.sdk.mvp.Presenter;

/* loaded from: classes6.dex */
public final class c extends RecyclerView.ViewHolder {

    /* renamed from: a */
    public final Presenter f2721a;

    /* renamed from: b */
    public final e f2722b;

    public c(View view, Presenter presenter, e eVar) {
        super(view);
        this.f2722b = eVar;
        this.f2721a = presenter;
        presenter.c(view);
    }
}
