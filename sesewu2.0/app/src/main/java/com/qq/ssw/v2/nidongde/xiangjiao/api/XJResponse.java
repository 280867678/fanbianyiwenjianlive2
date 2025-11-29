package com.qq.ssw.v2.nidongde.xiangjiao.api;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.api.Response */
/* loaded from: classes.dex */
public final class XJResponse<T> {
    private final T data;
    private final String errmsg;
    private final int retcode;

    public XJResponse(int i, String str, T t) {
        C5964j.m2153e(str, "errmsg");
        this.retcode = i;
        this.errmsg = str;
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XJResponse copy$default(XJResponse response, int i, String str, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = response.retcode;
        }
        if ((i2 & 2) != 0) {
            str = response.errmsg;
        }
        if ((i2 & 4) != 0) {
            obj = response.data;
        }
        return response.copy(i, str, obj);
    }

    public final int component1() {
        return this.retcode;
    }

    public final String component2() {
        return this.errmsg;
    }

    public final T component3() {
        return this.data;
    }

    public final XJResponse<T> copy(int i, String str, T t) {
        C5964j.m2153e(str, "errmsg");
        return new XJResponse<>(i, str, t);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJResponse)) {
            return false;
        }
        XJResponse response = (XJResponse) obj;
        return this.retcode == response.retcode && C5964j.m2157a(this.errmsg, response.errmsg) && C5964j.m2157a(this.data, response.data);
    }

    public final T getData() {
        return this.data;
    }

    public final String getErrmsg() {
        return this.errmsg;
    }

    public final int getRetcode() {
        return this.retcode;
    }

    public int hashCode() {
        int S = outline.m3647S(this.errmsg, Integer.hashCode(this.retcode) * 31, 31);
        T t = this.data;
        return S + (t == null ? 0 : t.hashCode());
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Response(retcode=");
        T.append(this.retcode);
        T.append(", errmsg=");
        T.append(this.errmsg);
        T.append(", data=");
        return outline.m3655K(T, this.data, ')');
    }
}
