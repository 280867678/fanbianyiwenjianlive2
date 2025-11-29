package com.qq.ssw.v2.nidongde.qiukui.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: QiuKuiTuiJianResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiTuiJianResponse */
/* loaded from: classes.dex */
public final class QiuKuiTuiJianResponse {
    private final List<QiuKuiVideo> data;

    public QiuKuiTuiJianResponse(List<QiuKuiVideo> list) {
        C5964j.m2153e(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QiuKuiTuiJianResponse copy$default(QiuKuiTuiJianResponse qiuKuiTuiJianResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = qiuKuiTuiJianResponse.data;
        }
        return qiuKuiTuiJianResponse.copy(list);
    }

    public final List<QiuKuiVideo> component1() {
        return this.data;
    }

    public final QiuKuiTuiJianResponse copy(List<QiuKuiVideo> list) {
        C5964j.m2153e(list, "data");
        return new QiuKuiTuiJianResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof QiuKuiTuiJianResponse) && C5964j.m2157a(this.data, ((QiuKuiTuiJianResponse) obj).data);
    }

    public final List<QiuKuiVideo> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("QiuKuiTuiJianResponse(data="), this.data, ')');
    }
}
