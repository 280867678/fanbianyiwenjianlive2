package com.jakewharton.rxbinding2.p261b;

import android.widget.AbsListView;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;

/* renamed from: com.jakewharton.rxbinding2.b.b */
/* loaded from: classes4.dex */
final class C7882b extends AbstractC18590z<AbstractC7819a> {

    /* renamed from: a */
    private final AbsListView f25873a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7882b(AbsListView absListView) {
        this.f25873a = absListView;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super AbstractC7819a> agVar) {
        if (C7951c.m43716a(agVar)) {
            C7883a aVar = new C7883a(this.f25873a, agVar);
            agVar.onSubscribe(aVar);
            this.f25873a.setOnScrollListener(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.b.b$a */
    /* loaded from: classes4.dex */
    static final class C7883a extends AbstractC17726a implements AbsListView.OnScrollListener {

        /* renamed from: a */
        private final AbsListView f25874a;

        /* renamed from: b */
        private final AbstractC17742ag<? super AbstractC7819a> f25875b;

        /* renamed from: c */
        private int f25876c = 0;

        C7883a(AbsListView absListView, AbstractC17742ag<? super AbstractC7819a> agVar) {
            this.f25874a = absListView;
            this.f25875b = agVar;
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            this.f25876c = i;
            if (!isDisposed()) {
                AbsListView absListView2 = this.f25874a;
                this.f25875b.onNext(AbstractC7819a.m43879a(absListView2, i, absListView2.getFirstVisiblePosition(), this.f25874a.getChildCount(), this.f25874a.getCount()));
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
            if (!isDisposed()) {
                this.f25875b.onNext(AbstractC7819a.m43879a(this.f25874a, this.f25876c, i, i2, i3));
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25874a.setOnScrollListener(null);
        }
    }
}
