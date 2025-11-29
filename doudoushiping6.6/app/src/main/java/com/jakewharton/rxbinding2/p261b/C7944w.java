package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.widget.SeekBar;
import com.alipay.sdk.util.C2794j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.jakewharton.rxbinding2.b.w */
/* loaded from: classes4.dex */
public final class C7944w extends AbstractC7892bf {

    /* renamed from: a */
    private final SeekBar f25971a;

    /* renamed from: b */
    private final int f25972b;

    /* renamed from: c */
    private final boolean f25973c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7944w(SeekBar seekBar, int i, boolean z) {
        if (seekBar != null) {
            this.f25971a = seekBar;
            this.f25972b = i;
            this.f25973c = z;
            return;
        }
        throw new NullPointerException("Null view");
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7887bc
    @AbstractC0208af
    /* renamed from: a */
    public SeekBar mo43720a() {
        return this.f25971a;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7892bf
    /* renamed from: b */
    public int mo43722b() {
        return this.f25972b;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7892bf
    /* renamed from: c */
    public boolean mo43721c() {
        return this.f25973c;
    }

    public String toString() {
        return "SeekBarProgressChangeEvent{view=" + this.f25971a + ", progress=" + this.f25972b + ", fromUser=" + this.f25973c + C2794j.f5766d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC7892bf)) {
            return false;
        }
        AbstractC7892bf bfVar = (AbstractC7892bf) obj;
        return this.f25971a.equals(bfVar.mo43720a()) && this.f25972b == bfVar.mo43722b() && this.f25973c == bfVar.mo43721c();
    }

    public int hashCode() {
        return ((((this.f25971a.hashCode() ^ 1000003) * 1000003) ^ this.f25972b) * 1000003) ^ (this.f25973c ? 1231 : 1237);
    }
}
