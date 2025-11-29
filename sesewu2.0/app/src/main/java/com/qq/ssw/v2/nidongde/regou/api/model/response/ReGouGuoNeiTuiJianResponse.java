package com.qq.ssw.v2.nidongde.regou.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ReGouGuoNeiTuiJianResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouGuoNeiTuiJianResponse */
/* loaded from: classes.dex */
public final class ReGouGuoNeiTuiJianResponse {
    private final List<ReGouGuoNeiTuiJianSection> secondDataVoList;

    public ReGouGuoNeiTuiJianResponse(List<ReGouGuoNeiTuiJianSection> list) {
        C5964j.m2153e(list, "secondDataVoList");
        this.secondDataVoList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReGouGuoNeiTuiJianResponse copy$default(ReGouGuoNeiTuiJianResponse reGouGuoNeiTuiJianResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = reGouGuoNeiTuiJianResponse.secondDataVoList;
        }
        return reGouGuoNeiTuiJianResponse.copy(list);
    }

    public final List<ReGouGuoNeiTuiJianSection> component1() {
        return this.secondDataVoList;
    }

    public final ReGouGuoNeiTuiJianResponse copy(List<ReGouGuoNeiTuiJianSection> list) {
        C5964j.m2153e(list, "secondDataVoList");
        return new ReGouGuoNeiTuiJianResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ReGouGuoNeiTuiJianResponse) && C5964j.m2157a(this.secondDataVoList, ((ReGouGuoNeiTuiJianResponse) obj).secondDataVoList);
    }

    public final List<ReGouGuoNeiTuiJianSection> getSecondDataVoList() {
        return this.secondDataVoList;
    }

    public int hashCode() {
        return this.secondDataVoList.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("ReGouGuoNeiTuiJianResponse(secondDataVoList="), this.secondDataVoList, ')');
    }
}
