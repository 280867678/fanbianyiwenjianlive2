package tencent.p332jt;

import javax.annotation.Nullable;
import tencent.p704vt.BufferedSource;

/* renamed from: tencent.jt.j0 */
/* loaded from: classes.dex */
public class ResponseBody extends AbstractC2797k0 {

    /* renamed from: b */
    public final /* synthetic */ MediaType f12198b;

    /* renamed from: c */
    public final /* synthetic */ long f12199c;

    /* renamed from: d */
    public final /* synthetic */ BufferedSource f12200d;

    public ResponseBody(MediaType yVar, long j, BufferedSource hVar) {
        this.f12198b = yVar;
        this.f12199c = j;
        this.f12200d = hVar;
    }

    @Override // tencent.p332jt.AbstractC2797k0
    @Nullable
    /* renamed from: Q */
    public MediaType mo5351Q() {
        return this.f12198b;
    }

    @Override // tencent.p332jt.AbstractC2797k0
    /* renamed from: T */
    public BufferedSource mo5350T() {
        return this.f12200d;
    }

    @Override // tencent.p332jt.AbstractC2797k0
    /* renamed from: s */
    public long mo5349s() {
        return this.f12199c;
    }
}
