package com.jakewharton.rxbinding2.p260a;

import android.view.View;
import android.view.ViewGroup;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;

/* renamed from: com.jakewharton.rxbinding2.a.z */
/* loaded from: classes4.dex */
final class C7816z extends AbstractC18590z<AbstractC7815y> {

    /* renamed from: a */
    private final ViewGroup f25805a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7816z(ViewGroup viewGroup) {
        this.f25805a = viewGroup;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super AbstractC7815y> agVar) {
        if (C7951c.m43716a(agVar)) {
            ViewGroup$OnHierarchyChangeListenerC7817a aVar = new ViewGroup$OnHierarchyChangeListenerC7817a(this.f25805a, agVar);
            agVar.onSubscribe(aVar);
            this.f25805a.setOnHierarchyChangeListener(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.a.z$a */
    /* loaded from: classes4.dex */
    static final class ViewGroup$OnHierarchyChangeListenerC7817a extends AbstractC17726a implements ViewGroup.OnHierarchyChangeListener {

        /* renamed from: a */
        private final ViewGroup f25806a;

        /* renamed from: b */
        private final AbstractC17742ag<? super AbstractC7815y> f25807b;

        ViewGroup$OnHierarchyChangeListenerC7817a(ViewGroup viewGroup, AbstractC17742ag<? super AbstractC7815y> agVar) {
            this.f25806a = viewGroup;
            this.f25807b = agVar;
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            if (!isDisposed()) {
                this.f25807b.onNext(AbstractC7746aa.m43961a(this.f25806a, view2));
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            if (!isDisposed()) {
                this.f25807b.onNext(AbstractC7747ab.m43960a(this.f25806a, view2));
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25806a.setOnHierarchyChangeListener(null);
        }
    }
}
