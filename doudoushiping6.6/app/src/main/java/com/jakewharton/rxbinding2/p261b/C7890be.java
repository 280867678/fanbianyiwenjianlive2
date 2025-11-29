package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0209ag;
import android.widget.SeekBar;
import com.jakewharton.rxbinding2.AbstractC7743a;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.p464a.AbstractC17726a;

/* renamed from: com.jakewharton.rxbinding2.b.be */
/* loaded from: classes4.dex */
final class C7890be extends AbstractC7743a<Integer> {

    /* renamed from: a */
    private final SeekBar f25883a;
    @AbstractC0209ag

    /* renamed from: b */
    private final Boolean f25884b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7890be(SeekBar seekBar, @AbstractC0209ag Boolean bool) {
        this.f25883a = seekBar;
        this.f25884b = bool;
    }

    @Override // com.jakewharton.rxbinding2.AbstractC7743a
    /* renamed from: b */
    protected void mo43747b(AbstractC17742ag<? super Integer> agVar) {
        if (C7951c.m43716a(agVar)) {
            C7891a aVar = new C7891a(this.f25883a, this.f25884b, agVar);
            this.f25883a.setOnSeekBarChangeListener(aVar);
            agVar.onSubscribe(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public Integer mo43748a() {
        return Integer.valueOf(this.f25883a.getProgress());
    }

    /* renamed from: com.jakewharton.rxbinding2.b.be$a */
    /* loaded from: classes4.dex */
    static final class C7891a extends AbstractC17726a implements SeekBar.OnSeekBarChangeListener {

        /* renamed from: a */
        private final SeekBar f25885a;

        /* renamed from: b */
        private final Boolean f25886b;

        /* renamed from: c */
        private final AbstractC17742ag<? super Integer> f25887c;

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }

        C7891a(SeekBar seekBar, Boolean bool, AbstractC17742ag<? super Integer> agVar) {
            this.f25885a = seekBar;
            this.f25886b = bool;
            this.f25887c = agVar;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (!isDisposed()) {
                Boolean bool = this.f25886b;
                if (bool == null || bool.booleanValue() == z) {
                    this.f25887c.onNext(Integer.valueOf(i));
                }
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25885a.setOnSeekBarChangeListener(null);
        }
    }
}
