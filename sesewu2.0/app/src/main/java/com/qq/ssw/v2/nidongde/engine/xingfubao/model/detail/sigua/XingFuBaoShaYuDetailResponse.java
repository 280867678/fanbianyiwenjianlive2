package com.qq.ssw.v2.nidongde.engine.xingfubao.model.detail.sigua;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XingFuBaoShaYuDetailResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.engine.xingfubao.model.detail.sigua.XingFuBaoShaYuDetailResponse */
/* loaded from: classes.dex */
public final class XingFuBaoShaYuDetailResponse {
    private final int code;
    private final String msg;
    private final Rescont rescont;

    public XingFuBaoShaYuDetailResponse(int i, String str, Rescont rescont) {
        C5964j.m2153e(str, "msg");
        C5964j.m2153e(rescont, "rescont");
        this.code = i;
        this.msg = str;
        this.rescont = rescont;
    }

    public static /* synthetic */ XingFuBaoShaYuDetailResponse copy$default(XingFuBaoShaYuDetailResponse xingFuBaoShaYuDetailResponse, int i, String str, Rescont rescont, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = xingFuBaoShaYuDetailResponse.code;
        }
        if ((i2 & 2) != 0) {
            str = xingFuBaoShaYuDetailResponse.msg;
        }
        if ((i2 & 4) != 0) {
            rescont = xingFuBaoShaYuDetailResponse.rescont;
        }
        return xingFuBaoShaYuDetailResponse.copy(i, str, rescont);
    }

    public final int component1() {
        return this.code;
    }

    public final String component2() {
        return this.msg;
    }

    public final Rescont component3() {
        return this.rescont;
    }

    public final XingFuBaoShaYuDetailResponse copy(int i, String str, Rescont rescont) {
        C5964j.m2153e(str, "msg");
        C5964j.m2153e(rescont, "rescont");
        return new XingFuBaoShaYuDetailResponse(i, str, rescont);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XingFuBaoShaYuDetailResponse)) {
            return false;
        }
        XingFuBaoShaYuDetailResponse xingFuBaoShaYuDetailResponse = (XingFuBaoShaYuDetailResponse) obj;
        return this.code == xingFuBaoShaYuDetailResponse.code && C5964j.m2157a(this.msg, xingFuBaoShaYuDetailResponse.msg) && C5964j.m2157a(this.rescont, xingFuBaoShaYuDetailResponse.rescont);
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final Rescont getRescont() {
        return this.rescont;
    }

    public int hashCode() {
        return this.rescont.hashCode() + outline.m3647S(this.msg, Integer.hashCode(this.code) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XingFuBaoShaYuDetailResponse(code=");
        T.append(this.code);
        T.append(", msg=");
        T.append(this.msg);
        T.append(", rescont=");
        T.append(this.rescont);
        T.append(')');
        return T.toString();
    }
}
