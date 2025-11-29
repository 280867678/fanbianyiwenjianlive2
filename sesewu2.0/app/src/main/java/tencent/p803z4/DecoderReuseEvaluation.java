package tencent.p803z4;

import android.text.TextUtils;
import java.util.Objects;
import tencent.p583s1.outline;
import tencent.p679v4.Format;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.z4.g */
/* loaded from: classes.dex */
public final class DecoderReuseEvaluation {

    /* renamed from: a */
    public final String f26961a;

    /* renamed from: b */
    public final Format f26962b;

    /* renamed from: c */
    public final Format f26963c;

    /* renamed from: d */
    public final int f26964d;

    /* renamed from: e */
    public final int f26965e;

    public DecoderReuseEvaluation(String str, Format y0Var, Format y0Var2, int i, int i2) {
        C5817h0.m2460f(i == 0 || i2 == 0);
        if (!TextUtils.isEmpty(str)) {
            this.f26961a = str;
            Objects.requireNonNull(y0Var);
            this.f26962b = y0Var;
            this.f26963c = y0Var2;
            this.f26964d = i;
            this.f26965e = i2;
            return;
        }
        throw new IllegalArgumentException();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DecoderReuseEvaluation.class != obj.getClass()) {
            return false;
        }
        DecoderReuseEvaluation gVar = (DecoderReuseEvaluation) obj;
        return this.f26964d == gVar.f26964d && this.f26965e == gVar.f26965e && this.f26961a.equals(gVar.f26961a) && this.f26962b.equals(gVar.f26962b) && this.f26963c.equals(gVar.f26963c);
    }

    public int hashCode() {
        int S = outline.m3647S(this.f26961a, (((this.f26964d + 527) * 31) + this.f26965e) * 31, 31);
        return this.f26963c.hashCode() + ((this.f26962b.hashCode() + S) * 31);
    }
}
