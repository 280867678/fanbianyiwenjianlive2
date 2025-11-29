package com.jakewharton.rxbinding2.p261b;

import android.view.KeyEvent;
import android.widget.TextView;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;
import io.reactivex.p468c.AbstractC17784r;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.jakewharton.rxbinding2.b.bo */
/* loaded from: classes4.dex */
public final class C7904bo extends AbstractC18590z<Integer> {

    /* renamed from: a */
    private final TextView f25899a;

    /* renamed from: b */
    private final AbstractC17784r<? super Integer> f25900b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7904bo(TextView textView, AbstractC17784r<? super Integer> rVar) {
        this.f25899a = textView;
        this.f25900b = rVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super Integer> agVar) {
        if (C7951c.m43716a(agVar)) {
            C7905a aVar = new C7905a(this.f25899a, agVar, this.f25900b);
            agVar.onSubscribe(aVar);
            this.f25899a.setOnEditorActionListener(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.b.bo$a */
    /* loaded from: classes4.dex */
    static final class C7905a extends AbstractC17726a implements TextView.OnEditorActionListener {

        /* renamed from: a */
        private final TextView f25901a;

        /* renamed from: b */
        private final AbstractC17742ag<? super Integer> f25902b;

        /* renamed from: c */
        private final AbstractC17784r<? super Integer> f25903c;

        C7905a(TextView textView, AbstractC17742ag<? super Integer> agVar, AbstractC17784r<? super Integer> rVar) {
            this.f25901a = textView;
            this.f25902b = agVar;
            this.f25903c = rVar;
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            try {
                if (isDisposed() || !this.f25903c.test(Integer.valueOf(i))) {
                    return false;
                }
                this.f25902b.onNext(Integer.valueOf(i));
                return true;
            } catch (Exception e) {
                this.f25902b.onError(e);
                dispose();
                return false;
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25901a.setOnEditorActionListener(null);
        }
    }
}
