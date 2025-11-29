package com.kwad.components.core.g;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.mvp.a;

/* loaded from: classes6.dex */
public abstract class c<T extends com.kwad.sdk.mvp.a> extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    protected Presenter f2564a;

    /* renamed from: b  reason: collision with root package name */
    public T f2565b;
    protected ViewGroup c = (ViewGroup) inflate(getContext(), getLayoutId(), this);

    public c(Context context) {
        super(context);
    }

    private void c() {
        Presenter presenter = this.f2564a;
        if (presenter != null) {
            presenter.p();
        }
        this.c = null;
    }

    public abstract Presenter a();

    protected abstract T b();

    protected abstract int getLayoutId();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f2565b = b();
        if (this.f2564a == null) {
            Presenter a2 = a();
            this.f2564a = a2;
            a2.c(this.c);
        }
        this.f2564a.a(this.f2565b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        T t = this.f2565b;
        if (t != null) {
            t.a();
        }
        c();
    }
}
