package com.jakewharton.rxbinding2.p261b;

import android.widget.RatingBar;
import com.jakewharton.rxbinding2.AbstractC7743a;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.p464a.AbstractC17726a;

/* renamed from: com.jakewharton.rxbinding2.b.ai */
/* loaded from: classes4.dex */
final class C7832ai extends AbstractC7743a<AbstractC7831ah> {

    /* renamed from: a */
    private final RatingBar f25834a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7832ai(RatingBar ratingBar) {
        this.f25834a = ratingBar;
    }

    @Override // com.jakewharton.rxbinding2.AbstractC7743a
    /* renamed from: b */
    protected void mo43747b(AbstractC17742ag<? super AbstractC7831ah> agVar) {
        if (C7951c.m43716a(agVar)) {
            C7833a aVar = new C7833a(this.f25834a, agVar);
            this.f25834a.setOnRatingBarChangeListener(aVar);
            agVar.onSubscribe(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public AbstractC7831ah mo43748a() {
        RatingBar ratingBar = this.f25834a;
        return AbstractC7831ah.m43876a(ratingBar, ratingBar.getRating(), false);
    }

    /* renamed from: com.jakewharton.rxbinding2.b.ai$a */
    /* loaded from: classes4.dex */
    static final class C7833a extends AbstractC17726a implements RatingBar.OnRatingBarChangeListener {

        /* renamed from: a */
        private final RatingBar f25835a;

        /* renamed from: b */
        private final AbstractC17742ag<? super AbstractC7831ah> f25836b;

        C7833a(RatingBar ratingBar, AbstractC17742ag<? super AbstractC7831ah> agVar) {
            this.f25835a = ratingBar;
            this.f25836b = agVar;
        }

        @Override // android.widget.RatingBar.OnRatingBarChangeListener
        public void onRatingChanged(RatingBar ratingBar, float f, boolean z) {
            if (!isDisposed()) {
                this.f25836b.onNext(AbstractC7831ah.m43876a(ratingBar, f, z));
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25835a.setOnRatingBarChangeListener(null);
        }
    }
}
