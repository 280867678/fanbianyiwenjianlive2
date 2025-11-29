package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.widget.SeekBar;
import com.alipay.sdk.util.C2794j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.jakewharton.rxbinding2.b.x */
/* loaded from: classes4.dex */
public final class C7945x extends AbstractC7893bg {

    /* renamed from: a */
    private final SeekBar f25974a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7945x(SeekBar seekBar) {
        if (seekBar != null) {
            this.f25974a = seekBar;
            return;
        }
        throw new NullPointerException("Null view");
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7887bc
    @AbstractC0208af
    /* renamed from: a */
    public SeekBar mo43720a() {
        return this.f25974a;
    }

    public String toString() {
        return "SeekBarStartChangeEvent{view=" + this.f25974a + C2794j.f5766d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC7893bg) {
            return this.f25974a.equals(((AbstractC7893bg) obj).mo43720a());
        }
        return false;
    }

    public int hashCode() {
        return this.f25974a.hashCode() ^ 1000003;
    }
}
