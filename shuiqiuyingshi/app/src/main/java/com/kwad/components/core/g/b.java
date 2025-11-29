package com.kwad.components.core.g;

import android.view.View;
import com.kwad.components.core.g.a;
import com.kwad.sdk.mvp.Presenter;

/* loaded from: classes6.dex */
public abstract class b<T extends a> extends com.kwad.components.core.h.a {
    public T mCallerContext;
    protected Presenter mPresenter;
    public View mRootView;

    private void notifyOnCreate() {
        T t = this.mCallerContext;
        if (t == null) {
            return;
        }
        for (com.kwad.components.core.g.kwai.a aVar : t.J) {
            aVar.g();
        }
    }

    private void notifyOnDestroy() {
        T t = this.mCallerContext;
        if (t == null) {
            return;
        }
        for (com.kwad.components.core.g.kwai.a aVar : t.J) {
            aVar.k();
        }
    }

    private void notifyOnPause() {
        T t = this.mCallerContext;
        if (t == null) {
            return;
        }
        for (com.kwad.components.core.g.kwai.a aVar : t.J) {
            aVar.j();
        }
    }

    private void notifyOnResume() {
        T t = this.mCallerContext;
        if (t == null) {
            return;
        }
        for (com.kwad.components.core.g.kwai.a aVar : t.J) {
            aVar.h();
        }
    }

    public void onActivityCreated(View view) {
        this.mRootView = view;
        this.mCallerContext = mo2339onCreateCallerContext();
        if (this.mPresenter == null) {
            Presenter onCreatePresenter = onCreatePresenter();
            this.mPresenter = onCreatePresenter;
            onCreatePresenter.c(this.mRootView);
        }
        this.mPresenter.a(this.mCallerContext);
        notifyOnCreate();
    }

    /* renamed from: onCreateCallerContext */
    protected abstract T mo2339onCreateCallerContext();

    protected abstract Presenter onCreatePresenter();

    @Override // com.kwad.components.core.h.a, com.kwad.sdk.api.proxy.IActivityProxy
    public void onDestroy() {
        notifyOnDestroy();
        T t = this.mCallerContext;
        if (t != null) {
            t.a();
        }
        Presenter presenter = this.mPresenter;
        if (presenter != null) {
            presenter.p();
        }
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void onPause() {
        notifyOnPause();
    }

    @Override // com.kwad.components.core.h.a, com.kwad.sdk.api.proxy.IActivityProxy
    public void onResume() {
        super.onResume();
        notifyOnResume();
    }
}
