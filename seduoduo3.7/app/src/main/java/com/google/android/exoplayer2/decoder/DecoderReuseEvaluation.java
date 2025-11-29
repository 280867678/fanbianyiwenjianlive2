package com.google.android.exoplayer2.decoder;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Assertions;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class DecoderReuseEvaluation {

    /* renamed from: a */
    public final String f14859a;

    /* renamed from: b */
    public final Format f14860b;

    /* renamed from: c */
    public final Format f14861c;

    /* renamed from: d */
    public final int f14862d;

    /* renamed from: e */
    public final int f14863e;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface DecoderDiscardReasons {
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface DecoderReuseResult {
    }

    public DecoderReuseEvaluation(String str, Format format, Format format2, int i, int i2) {
        Assertions.m25714a(i == 0 || i2 == 0);
        Assertions.m25715a(str);
        this.f14859a = str;
        Assertions.m25717a(format);
        this.f14860b = format;
        Assertions.m25717a(format2);
        this.f14861c = format2;
        this.f14862d = i;
        this.f14863e = i2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DecoderReuseEvaluation.class != obj.getClass()) {
            return false;
        }
        DecoderReuseEvaluation decoderReuseEvaluation = (DecoderReuseEvaluation) obj;
        return this.f14862d == decoderReuseEvaluation.f14862d && this.f14863e == decoderReuseEvaluation.f14863e && this.f14859a.equals(decoderReuseEvaluation.f14859a) && this.f14860b.equals(decoderReuseEvaluation.f14860b) && this.f14861c.equals(decoderReuseEvaluation.f14861c);
    }

    public int hashCode() {
        return ((((((((527 + this.f14862d) * 31) + this.f14863e) * 31) + this.f14859a.hashCode()) * 31) + this.f14860b.hashCode()) * 31) + this.f14861c.hashCode();
    }
}
