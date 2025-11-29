package com.qq.ssw.v2.nidongde.qiyou.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: QiYouDetailResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouDetailResponse */
/* loaded from: classes.dex */
public final class QiYouDetailResponse {
    private final List<QiYouVideo> av_list;

    public QiYouDetailResponse(List<QiYouVideo> list) {
        C5964j.m2153e(list, "av_list");
        this.av_list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QiYouDetailResponse copy$default(QiYouDetailResponse qiYouDetailResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = qiYouDetailResponse.av_list;
        }
        return qiYouDetailResponse.copy(list);
    }

    public final List<QiYouVideo> component1() {
        return this.av_list;
    }

    public final QiYouDetailResponse copy(List<QiYouVideo> list) {
        C5964j.m2153e(list, "av_list");
        return new QiYouDetailResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof QiYouDetailResponse) && C5964j.m2157a(this.av_list, ((QiYouDetailResponse) obj).av_list);
    }

    public final List<QiYouVideo> getAv_list() {
        return this.av_list;
    }

    public int hashCode() {
        return this.av_list.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("QiYouDetailResponse(av_list="), this.av_list, ')');
    }
}
