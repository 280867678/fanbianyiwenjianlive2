package com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: TianMeiFakeResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeResponse */
/* loaded from: classes.dex */
public final class TianMeiFakeResponse<T> {
    private final int code;
    private final T data;
    private final String msg;

    public TianMeiFakeResponse(int i, String str, T t) {
        C5964j.m2153e(str, "msg");
        this.code = i;
        this.msg = str;
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TianMeiFakeResponse copy$default(TianMeiFakeResponse tianMeiFakeResponse, int i, String str, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = tianMeiFakeResponse.code;
        }
        if ((i2 & 2) != 0) {
            str = tianMeiFakeResponse.msg;
        }
        if ((i2 & 4) != 0) {
            obj = tianMeiFakeResponse.data;
        }
        return tianMeiFakeResponse.copy(i, str, obj);
    }

    public final int component1() {
        return this.code;
    }

    public final String component2() {
        return this.msg;
    }

    public final T component3() {
        return this.data;
    }

    public final TianMeiFakeResponse<T> copy(int i, String str, T t) {
        C5964j.m2153e(str, "msg");
        return new TianMeiFakeResponse<>(i, str, t);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TianMeiFakeResponse)) {
            return false;
        }
        TianMeiFakeResponse tianMeiFakeResponse = (TianMeiFakeResponse) obj;
        return this.code == tianMeiFakeResponse.code && C5964j.m2157a(this.msg, tianMeiFakeResponse.msg) && C5964j.m2157a(this.data, tianMeiFakeResponse.data);
    }

    public final int getCode() {
        return this.code;
    }

    public final T getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    public int hashCode() {
        int S = outline.m3647S(this.msg, Integer.hashCode(this.code) * 31, 31);
        T t = this.data;
        return S + (t == null ? 0 : t.hashCode());
    }

    public String toString() {
        StringBuilder T = outline.m3646T("TianMeiFakeResponse(code=");
        T.append(this.code);
        T.append(", msg=");
        T.append(this.msg);
        T.append(", data=");
        return outline.m3655K(T, this.data, ')');
    }
}
