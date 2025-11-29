package tencent.p376lb;

import tencent.p376lb.C3072d;
import tencent.p702vr.BiFunction;

/* compiled from: RetryWhenNetworkException.java */
/* renamed from: tencent.lb.c */
/* loaded from: classes.dex */
public class C3071c implements BiFunction<Throwable, Integer, C3072d.C3073a> {
    public final /* synthetic */ C3072d this$0;

    public C3071c(C3072d dVar) {
        this.this$0 = dVar;
    }

    @Override // tencent.p702vr.BiFunction
    /* renamed from: a */
    public C3072d.C3073a mo2164a(Throwable th, Integer num) {
        return new C3072d.C3073a(this.this$0, th, num.intValue());
    }
}
