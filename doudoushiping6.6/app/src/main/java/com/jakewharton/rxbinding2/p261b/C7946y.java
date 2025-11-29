package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.widget.SeekBar;
import com.alipay.sdk.util.C2794j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.jakewharton.rxbinding2.b.y */
/* loaded from: classes4.dex */
public final class C7946y extends AbstractC7894bh {

    /* renamed from: a */
    private final SeekBar f25975a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7946y(SeekBar seekBar) {
        if (seekBar != null) {
            this.f25975a = seekBar;
            return;
        }
        throw new NullPointerException("Null view");
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7887bc
    @AbstractC0208af
    /* renamed from: a */
    public SeekBar mo43720a() {
        return this.f25975a;
    }

    public String toString() {
        return "SeekBarStopChangeEvent{view=" + this.f25975a + C2794j.f5766d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC7894bh) {
            return this.f25975a.equals(((AbstractC7894bh) obj).mo43720a());
        }
        return false;
    }

    public int hashCode() {
        return this.f25975a.hashCode() ^ 1000003;
    }
}
