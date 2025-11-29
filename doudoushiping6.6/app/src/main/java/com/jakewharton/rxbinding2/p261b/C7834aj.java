package com.jakewharton.rxbinding2.p261b;

import android.widget.RatingBar;
import com.jakewharton.rxbinding2.AbstractC7743a;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.p464a.AbstractC17726a;

/* renamed from: com.jakewharton.rxbinding2.b.aj */
/* loaded from: classes4.dex */
final class C7834aj extends AbstractC7743a<Float> {

    /* renamed from: a */
    private final RatingBar f25837a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7834aj(RatingBar ratingBar) {
        this.f25837a = ratingBar;
    }

    @Override // com.jakewharton.rxbinding2.AbstractC7743a
    /* renamed from: b */
    protected void mo43747b(AbstractC17742ag<? super Float> agVar) {
        if (C7951c.m43716a(agVar)) {
            C7835a aVar = new C7835a(this.f25837a, agVar);
            this.f25837a.setOnRatingBarChangeListener(aVar);
            agVar.onSubscribe(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public Float mo43748a() {
        return Float.valueOf(this.f25837a.getRating());
    }

    /* renamed from: com.jakewharton.rxbinding2.b.aj$a */
    /* loaded from: classes4.dex */
    static final class C7835a extends AbstractC17726a implements RatingBar.OnRatingBarChangeListener {

        /* renamed from: a */
        private final RatingBar f25838a;

        /* renamed from: b */
        private final AbstractC17742ag<? super Float> f25839b;

        C7835a(RatingBar ratingBar, AbstractC17742ag<? super Float> agVar) {
            this.f25838a = ratingBar;
            this.f25839b = agVar;
        }

        @Override // android.widget.RatingBar.OnRatingBarChangeListener
        public void onRatingChanged(RatingBar ratingBar, float f, boolean z) {
            if (!isDisposed()) {
                this.f25839b.onNext(Float.valueOf(f));
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25838a.setOnRatingBarChangeListener(null);
        }
    }
}
