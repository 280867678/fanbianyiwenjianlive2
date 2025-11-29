package tencent.p081bu;

import com.umeng.commonsdk.statistics.UMErrorCode;
import tencent.p176et.C1795b;
import tencent.p517ps.Continuation;
import tencent.p579rs.AbstractC5241c;
import tencent.p579rs.DebugMetadata;

/* compiled from: KotlinExtensions.kt */
@DebugMetadata(m3699c = "retrofit2.KotlinExtensions", m3698f = "KotlinExtensions.kt", m3697l = {UMErrorCode.E_UM_BE_RAW_OVERSIZE}, m3696m = "suspendAndThrow")
/* renamed from: tencent.bu.r */
/* loaded from: classes.dex */
public final class C1194r extends AbstractC5241c {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;

    public C1194r(Continuation aVar) {
        super(aVar);
    }

    @Override // tencent.p579rs.ContinuationImpl
    /* renamed from: b */
    public final Object mo3704b(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return C1795b.m8850h(null, this);
    }
}
