package tencent.p143ds;

import tencent.p578rr.SingleSource;
import tencent.p702vr.AbstractC5961d;
import tencent.p828zt.AbstractC7293a;

/* renamed from: tencent.ds.c */
/* loaded from: classes.dex */
public enum SingleInternalHelper implements AbstractC5961d<SingleSource, AbstractC7293a> {
    INSTANCE;

    @Override // tencent.p702vr.AbstractC5961d
    public AbstractC7293a apply(SingleSource oVar) {
        return new SingleToFlowable(oVar);
    }
}
