package tencent.p332jt;

import javax.annotation.Nullable;
import tencent.p704vt.BufferedSink;

/* compiled from: RequestBody.java */
/* renamed from: tencent.jt.f0 */
/* loaded from: classes.dex */
public class C2781f0 extends AbstractC2790h0 {

    /* renamed from: a */
    public final /* synthetic */ MediaType f12123a;

    /* renamed from: b */
    public final /* synthetic */ int f12124b;

    /* renamed from: c */
    public final /* synthetic */ byte[] f12125c;

    /* renamed from: d */
    public final /* synthetic */ int f12126d;

    public C2781f0(MediaType yVar, int i, byte[] bArr, int i2) {
        this.f12123a = yVar;
        this.f12124b = i;
        this.f12125c = bArr;
        this.f12126d = i2;
    }

    @Override // tencent.p332jt.AbstractC2790h0
    /* renamed from: a */
    public long mo7567a() {
        return this.f12124b;
    }

    @Override // tencent.p332jt.AbstractC2790h0
    @Nullable
    /* renamed from: b */
    public MediaType mo7566b() {
        return this.f12123a;
    }

    @Override // tencent.p332jt.AbstractC2790h0
    /* renamed from: e */
    public void mo7565e(BufferedSink gVar) {
        gVar.write(this.f12125c, this.f12126d, this.f12124b);
    }
}
