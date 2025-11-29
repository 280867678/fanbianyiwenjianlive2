package com.qq.ssw.v2.nidongde.avfan.api.model.response;

import tencent.p127dc.AppConst;
import tencent.p444nh.LSJResponseDecryptUtil;
import tencent.p583s1.outline;
import tencent.p654ua.TypeToken;
import tencent.p686vb.GsonUtil;
import tencent.p703vs.C5964j;

/* compiled from: AVFEncryptResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFEncryptResponse */
/* loaded from: classes.dex */
public final class AVFEncryptResponse {
    private final int code;
    private final String encData;
    private final String msg;

    public AVFEncryptResponse(int i, String str, String str2) {
        C5964j.m2153e(str, "msg");
        C5964j.m2153e(str2, "encData");
        this.code = i;
        this.msg = str;
        this.encData = str2;
    }

    public static /* synthetic */ AVFEncryptResponse copy$default(AVFEncryptResponse aVFEncryptResponse, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = aVFEncryptResponse.code;
        }
        if ((i2 & 2) != 0) {
            str = aVFEncryptResponse.msg;
        }
        if ((i2 & 4) != 0) {
            str2 = aVFEncryptResponse.encData;
        }
        return aVFEncryptResponse.copy(i, str, str2);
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

    public final AVFEncryptResponse copy(int i, String str, String str2) {
        C5964j.m2153e(str, "msg");
        C5964j.m2153e(str2, "encData");
        return new AVFEncryptResponse(i, str, str2);
    }

    public final <T> T deserialization(TypeToken<T> aVar) {
        C5964j.m2153e(aVar, "typeToken");
        return (T) GsonUtil.m2230b(getDecryptContent(), aVar.getType());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AVFEncryptResponse)) {
            return false;
        }
        AVFEncryptResponse aVFEncryptResponse = (AVFEncryptResponse) obj;
        return this.code == aVFEncryptResponse.code && C5964j.m2157a(this.msg, aVFEncryptResponse.msg) && C5964j.m2157a(this.encData, aVFEncryptResponse.encData);
    }

    public final int getCode() {
        return this.code;
    }

    public final String getDecryptContent() {
        String a = LSJResponseDecryptUtil.m6766a(AppConst.f7504d, this.encData);
        C5964j.m2154d(a, "decrypt(AppConst.AVFConfig.TOKEN, encData)");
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
        StringBuilder T = outline.m3646T("AVFEncryptResponse(code=");
        T.append(this.code);
        T.append(", msg=");
        T.append(this.msg);
        T.append(", encData=");
        return outline.m3654L(T, this.encData, ')');
    }
}
