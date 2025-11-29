package com.jakewharton.rxbinding2.p261b;

import android.view.View;
import android.widget.AdapterView;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;
import java.util.concurrent.Callable;

/* renamed from: com.jakewharton.rxbinding2.b.i */
/* loaded from: classes4.dex */
final class C7926i extends AbstractC18590z<Integer> {

    /* renamed from: a */
    private final AdapterView<?> f25933a;

    /* renamed from: b */
    private final Callable<Boolean> f25934b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7926i(AdapterView<?> adapterView, Callable<Boolean> callable) {
        this.f25933a = adapterView;
        this.f25934b = callable;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super Integer> agVar) {
        if (C7951c.m43716a(agVar)) {
            C7927a aVar = new C7927a(this.f25933a, agVar, this.f25934b);
            agVar.onSubscribe(aVar);
            this.f25933a.setOnItemLongClickListener(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.b.i$a */
    /* loaded from: classes4.dex */
    static final class C7927a extends AbstractC17726a implements AdapterView.OnItemLongClickListener {

        /* renamed from: a */
        private final AdapterView<?> f25935a;

        /* renamed from: b */
        private final AbstractC17742ag<? super Integer> f25936b;

        /* renamed from: c */
        private final Callable<Boolean> f25937c;

        C7927a(AdapterView<?> adapterView, AbstractC17742ag<? super Integer> agVar, Callable<Boolean> callable) {
            this.f25935a = adapterView;
            this.f25936b = agVar;
            this.f25937c = callable;
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (isDisposed()) {
                return false;
            }
            try {
                if (!this.f25937c.call().booleanValue()) {
                    return false;
                }
                this.f25936b.onNext(Integer.valueOf(i));
                return true;
            } catch (Exception e) {
                this.f25936b.onError(e);
                dispose();
                return false;
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25935a.setOnItemLongClickListener(null);
        }
    }
}
