package com.qq.ssw.v2.nidongde.lsj.api.model.response;

import tencent.p127dc.C1547p;
import tencent.p444nh.LSJResponseDecryptUtil;
import tencent.p583s1.outline;
import tencent.p654ua.TypeToken;
import tencent.p686vb.GsonUtil;
import tencent.p703vs.C5964j;

/* compiled from: LSJEncryptResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJEncryptResponse */
/* loaded from: classes.dex */
public final class LSJEncryptResponse {
    private final int code;
    private final String encData;
    private final String msg;

    public LSJEncryptResponse(int i, String str, String str2) {
        C5964j.m2153e(str, "msg");
        C5964j.m2153e(str2, "encData");
        this.code = i;
        this.msg = str;
        this.encData = str2;
    }

    public static /* synthetic */ LSJEncryptResponse copy$default(LSJEncryptResponse lSJEncryptResponse, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = lSJEncryptResponse.code;
        }
        if ((i2 & 2) != 0) {
            str = lSJEncryptResponse.msg;
        }
        if ((i2 & 4) != 0) {
            str2 = lSJEncryptResponse.encData;
        }
        return lSJEncryptResponse.copy(i, str, str2);
    }

    public final int component1() {
        return this.code;
    }

    public final String component2() {
        return this.msg;
    }

    public final String component3() {
        return this.encData;
    }

    public final LSJEncryptResponse copy(int i, String str, String str2) {
        C5964j.m2153e(str, "msg");
        C5964j.m2153e(str2, "encData");
        return new LSJEncryptResponse(i, str, str2);
    }

    public final <T> T deserialization(TypeToken<T> aVar) {
        C5964j.m2153e(aVar, "typeToken");
        return (T) GsonUtil.m2230b(getDecryptContent(), aVar.getType());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LSJEncryptResponse)) {
            return false;
        }
        LSJEncryptResponse lSJEncryptResponse = (LSJEncryptResponse) obj;
        return this.code == lSJEncryptResponse.code && C5964j.m2157a(this.msg, lSJEncryptResponse.msg) && C5964j.m2157a(this.encData, lSJEncryptResponse.encData);
    }

    public final int getCode() {
        return this.code;
    }

    public final String getDecryptContent() {
        String a = LSJResponseDecryptUtil.m6766a(C1547p.f7676c, this.encData);
        C5964j.m2154d(a, "decrypt(AppConst.LSJConfig.TOKEN, encData)");
        return a;
    }

    public final String getEncData() {
        return this.encData;
    }

    public final String getMsg() {
        return this.msg;
    }

    public int hashCode() {
        return this.encData.hashCode() + outline.m3647S(this.msg, Integer.hashCode(this.code) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LSJEncryptResponse(code=");
        T.append(this.code);
        T.append(", msg=");
        T.append(this.msg);
        T.append(", encData=");
        return outline.m3654L(T, this.encData, ')');
    }
}
