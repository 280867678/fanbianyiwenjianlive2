package com.qq.ssw.v2.nidongde.avfan.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: AVFYuanChuangResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFYuanChuangResponse */
/* loaded from: classes.dex */
public final class AVFYuanChuangResponse {
    private final List<AVFYuanChuangModel> data;
    private final String domain;

    public AVFYuanChuangResponse(List<AVFYuanChuangModel> list, String str) {
        C5964j.m2153e(list, "data");
        C5964j.m2153e(str, "domain");
        this.data = list;
        this.domain = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AVFYuanChuangResponse copy$default(AVFYuanChuangResponse aVFYuanChuangResponse, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = aVFYuanChuangResponse.data;
        }
        if ((i & 2) != 0) {
            str = aVFYuanChuangResponse.domain;
        }
        return aVFYuanChuangResponse.copy(list, str);
    }

    public final List<AVFYuanChuangModel> component1() {
        return this.data;
    }

    public final String component2() {
        return this.domain;
    }

    public final AVFYuanChuangResponse copy(List<AVFYuanChuangModel> list, String str) {
        C5964j.m2153e(list, "data");
        C5964j.m2153e(str, "domain");
        return new AVFYuanChuangResponse(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AVFYuanChuangResponse)) {
            return false;
        }
        AVFYuanChuangResponse aVFYuanChuangResponse = (AVFYuanChuangResponse) obj;
        return C5964j.m2157a(this.data, aVFYuanChuangResponse.data) && C5964j.m2157a(this.domain, aVFYuanChuangResponse.domain);
    }

    public final List<AVFYuanChuangModel> getData() {
        return this.data;
    }

    public final String getDomain() {
        return this.domain;
    }

    public int hashCode() {
        return this.domain.hashCode() + (this.data.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("AVFYuanChuangResponse(data=");
        T.append(this.data);
        T.append(", domain=");
        return outline.m3654L(T, this.domain, ')');
    }
}
