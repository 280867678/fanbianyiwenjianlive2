package tencent.p456nt;

import javax.annotation.Nullable;
import tencent.p332jt.C2793i0;
import tencent.p332jt.Request;
import tencent.p425mt.RealConnection;
import tencent.p704vt.AbstractC5977y;
import tencent.p704vt.Sink;

/* renamed from: tencent.nt.c */
/* loaded from: classes.dex */
public interface ExchangeCodec {
    /* renamed from: a */
    void mo4854a();

    /* renamed from: b */
    void mo4853b(Request d0Var);

    /* renamed from: c */
    void mo4852c();

    void cancel();

    /* renamed from: d */
    long mo4851d(C2793i0 i0Var);

    /* renamed from: e */
    AbstractC5977y mo4850e(C2793i0 i0Var);

    /* renamed from: f */
    Sink mo4849f(Request d0Var, long j);

    @Nullable
    /* renamed from: g */
    C2793i0.C2794a mo4848g(boolean z);

    /* renamed from: h */
    RealConnection mo4847h();
}
