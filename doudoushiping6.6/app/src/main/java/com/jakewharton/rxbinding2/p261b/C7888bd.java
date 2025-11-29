package com.jakewharton.rxbinding2.p261b;

import android.widget.SeekBar;
import com.jakewharton.rxbinding2.AbstractC7743a;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.p464a.AbstractC17726a;

/* renamed from: com.jakewharton.rxbinding2.b.bd */
/* loaded from: classes4.dex */
final class C7888bd extends AbstractC7743a<AbstractC7887bc> {

    /* renamed from: a */
    private final SeekBar f25880a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7888bd(SeekBar seekBar) {
        this.f25880a = seekBar;
    }

    @Override // com.jakewharton.rxbinding2.AbstractC7743a
    /* renamed from: b */
    protected void mo43747b(AbstractC17742ag<? super AbstractC7887bc> agVar) {
        if (C7951c.m43716a(agVar)) {
            C7889a aVar = new C7889a(this.f25880a, agVar);
            this.f25880a.setOnSeekBarChangeListener(aVar);
            agVar.onSubscribe(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public AbstractC7887bc mo43748a() {
        SeekBar seekBar = this.f25880a;
        return AbstractC7892bf.m43778a(seekBar, seekBar.getProgress(), false);
    }

    /* renamed from: com.jakewharton.rxbinding2.b.bd$a */
    /* loaded from: classes4.dex */
    static final class C7889a extends AbstractC17726a implements SeekBar.OnSeekBarChangeListener {

        /* renamed from: a */
        private final SeekBar f25881a;

        /* renamed from: b */
        private final AbstractC17742ag<? super AbstractC7887bc> f25882b;

        C7889a(SeekBar seekBar, AbstractC17742ag<? super AbstractC7887bc> agVar) {
            this.f25881a = seekBar;
            this.f25882b = agVar;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (!isDisposed()) {
                this.f25882b.onNext(AbstractC7892bf.m43778a(seekBar, i, z));
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            if (!isDisposed()) {
                this.f25882b.onNext(AbstractC7893bg.m43777a(seekBar));
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (!isDisposed()) {
                this.f25882b.onNext(AbstractC7894bh.m43776a(seekBar));
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25881a.setOnSeekBarChangeListener(null);
        }
    }
}
