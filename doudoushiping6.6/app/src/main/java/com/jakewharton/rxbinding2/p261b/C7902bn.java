package com.jakewharton.rxbinding2.p261b;

import android.view.KeyEvent;
import android.widget.TextView;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;
import io.reactivex.p468c.AbstractC17784r;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.jakewharton.rxbinding2.b.bn */
/* loaded from: classes4.dex */
public final class C7902bn extends AbstractC18590z<AbstractC7901bm> {

    /* renamed from: a */
    private final TextView f25894a;

    /* renamed from: b */
    private final AbstractC17784r<? super AbstractC7901bm> f25895b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7902bn(TextView textView, AbstractC17784r<? super AbstractC7901bm> rVar) {
        this.f25894a = textView;
        this.f25895b = rVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super AbstractC7901bm> agVar) {
        if (C7951c.m43716a(agVar)) {
            C7903a aVar = new C7903a(this.f25894a, agVar, this.f25895b);
            agVar.onSubscribe(aVar);
            this.f25894a.setOnEditorActionListener(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.b.bn$a */
    /* loaded from: classes4.dex */
    static final class C7903a extends AbstractC17726a implements TextView.OnEditorActionListener {

        /* renamed from: a */
        private final TextView f25896a;

        /* renamed from: b */
        private final AbstractC17742ag<? super AbstractC7901bm> f25897b;

        /* renamed from: c */
        private final AbstractC17784r<? super AbstractC7901bm> f25898c;

        C7903a(TextView textView, AbstractC17742ag<? super AbstractC7901bm> agVar, AbstractC17784r<? super AbstractC7901bm> rVar) {
            this.f25896a = textView;
            this.f25897b = agVar;
            this.f25898c = rVar;
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            AbstractC7901bm a = AbstractC7901bm.m43765a(this.f25896a, i, keyEvent);
            try {
                if (isDisposed() || !this.f25898c.test(a)) {
                    return false;
                }
                this.f25897b.onNext(a);
                return true;
            } catch (Exception e) {
                this.f25897b.onError(e);
                dispose();
                return false;
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25896a.setOnEditorActionListener(null);
        }
    }
}
