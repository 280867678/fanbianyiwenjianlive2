package tencent.p456nt;

import javax.annotation.Nullable;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.MediaType;
import tencent.p704vt.BufferedSource;

/* renamed from: tencent.nt.g */
/* loaded from: classes.dex */
public final class RealResponseBody extends AbstractC2797k0 {
    @Nullable

    /* renamed from: b */
    public final String f15045b;

    /* renamed from: c */
    public final long f15046c;

    /* renamed from: d */
    public final BufferedSource f15047d;

    public RealResponseBody(@Nullable String str, long j, BufferedSource hVar) {
        this.f15045b = str;
        this.f15046c = j;
        this.f15047d = hVar;
    }

    @Override // tencent.p332jt.AbstractC2797k0
    /* renamed from: Q */
    public MediaType mo5351Q() {
        String str = this.f15045b;
        if (str != null) {
            return MediaType.m7568c(str);
        }
        return null;
    }

    @Override // tencent.p332jt.AbstractC2797k0
    /* renamed from: T */
    public BufferedSource mo5350T() {
        return this.f15047d;
    }

    @Override // tencent.p332jt.AbstractC2797k0
    /* renamed from: s */
    public long mo5349s() {
        return this.f15046c;
    }
}
