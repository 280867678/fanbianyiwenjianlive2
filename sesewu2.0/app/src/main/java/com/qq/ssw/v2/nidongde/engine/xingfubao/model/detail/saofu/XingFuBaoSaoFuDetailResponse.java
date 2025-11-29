package com.qq.ssw.v2.nidongde.engine.xingfubao.model.detail.saofu;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XingFuBaoSaoFuDetailResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.engine.xingfubao.model.detail.saofu.XingFuBaoSaoFuDetailResponse */
/* loaded from: classes.dex */
public final class XingFuBaoSaoFuDetailResponse {
    private final int code;
    private final List<Data> data;
    private final String msg;

    public XingFuBaoSaoFuDetailResponse(int i, List<Data> list, String str) {
        C5964j.m2153e(list, "data");
        C5964j.m2153e(str, "msg");
        this.code = i;
        this.data = list;
        this.msg = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XingFuBaoSaoFuDetailResponse copy$default(XingFuBaoSaoFuDetailResponse xingFuBaoSaoFuDetailResponse, int i, List list, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = xingFuBaoSaoFuDetailResponse.code;
        }
        if ((i2 & 2) != 0) {
            list = xingFuBaoSaoFuDetailResponse.data;
        }
        if ((i2 & 4) != 0) {
            str = xingFuBaoSaoFuDetailResponse.msg;
        }
        return xingFuBaoSaoFuDetailResponse.copy(i, list, str);
    }

    public final int component1() {
        return this.code;
    }

    public final List<Data> component2() {
        return this.data;
    }

    public final String component3() {
        return this.msg;
    }

    public final XingFuBaoSaoFuDetailResponse copy(int i, List<Data> list, String str) {
        C5964j.m2153e(list, "data");
        C5964j.m2153e(str, "msg");
        return new XingFuBaoSaoFuDetailResponse(i, list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XingFuBaoSaoFuDetailResponse)) {
            return false;
        }
        XingFuBaoSaoFuDetailResponse xingFuBaoSaoFuDetailResponse = (XingFuBaoSaoFuDetailResponse) obj;
        return this.code == xingFuBaoSaoFuDetailResponse.code && C5964j.m2157a(this.data, xingFuBaoSaoFuDetailResponse.data) && C5964j.m2157a(this.msg, xingFuBaoSaoFuDetailResponse.msg);
    }

    public final int getCode() {
        return this.code;
    }

    public final List<Data> getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    public int hashCode() {
        return this.msg.hashCode() + outline.m3632d0(this.data, Integer.hashCode(this.code) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XingFuBaoSaoFuDetailResponse(code=");
        T.append(this.code);
        T.append(", data=");
        T.append(this.data);
        T.append(", msg=");
        return outline.m3654L(T, this.msg, ')');
    }
}
