package com.qq.ssw.v2.nidongde.smt.api.modle.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: SMTVipVideosResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTVipVideosResponse */
/* loaded from: classes.dex */
public final class SMTVipVideosResponse {
    private final List<SMTCategory> list;

    public SMTVipVideosResponse(List<SMTCategory> list) {
        C5964j.m2153e(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SMTVipVideosResponse copy$default(SMTVipVideosResponse sMTVipVideosResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = sMTVipVideosResponse.list;
        }
        return sMTVipVideosResponse.copy(list);
    }

    public final List<SMTCategory> component1() {
        return this.list;
    }

    public final SMTVipVideosResponse copy(List<SMTCategory> list) {
        C5964j.m2153e(list, "list");
        return new SMTVipVideosResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SMTVipVideosResponse) && C5964j.m2157a(this.list, ((SMTVipVideosResponse) obj).list);
    }

    public final List<SMTCategory> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("SMTVipVideosResponse(list="), this.list, ')');
    }
}
