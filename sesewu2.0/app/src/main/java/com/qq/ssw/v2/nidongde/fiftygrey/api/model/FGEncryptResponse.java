package com.qq.ssw.v2.nidongde.fiftygrey.api.model;

import com.qq.lib.EncryptUtil;
import tencent.p583s1.outline;
import tencent.p654ua.TypeToken;
import tencent.p686vb.GsonUtil;
import tencent.p703vs.C5964j;

/* compiled from: FGEncryptResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGEncryptResponse */
/* loaded from: classes.dex */
public final class FGEncryptResponse {
    private final String data;
    private final int errcode;

    public FGEncryptResponse(int i, String str) {
        C5964j.m2153e(str, "data");
        this.errcode = i;
        this.data = str;
    }

    public static /* synthetic */ FGEncryptResponse copy$default(FGEncryptResponse fGEncryptResponse, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = fGEncryptResponse.errcode;
        }
        if ((i2 & 2) != 0) {
            str = fGEncryptResponse.data;
        }
        return fGEncryptResponse.copy(i, str);
    }

    public final int component1() {
        return this.errcode;
    }

    public final String component2() {
        return this.data;
    }

    public final FGEncryptResponse copy(int i, String str) {
        C5964j.m2153e(str, "data");
        return new FGEncryptResponse(i, str);
    }

    public final <T> T deserialization(TypeToken<T> aVar) {
        C5964j.m2153e(aVar, "typeToken");
        return (T) GsonUtil.m2230b(getDecryptContent(), aVar.getType());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FGEncryptResponse)) {
            return false;
        }
        FGEncryptResponse fGEncryptResponse = (FGEncryptResponse) obj;
        return this.errcode == fGEncryptResponse.errcode && C5964j.m2157a(this.data, fGEncryptResponse.data);
    }

    public final String getData() {
        return this.data;
    }

    public final String getDecryptContent() {
        String decrypt = EncryptUtil.decrypt(this.data, "BwcnBzRjN2U/MmZhYjRmND4xPjI+NWQwZWU0YmI2MWQ3YjAzKw8cEywsIS4BIg==");
        C5964j.m2154d(decrypt, "decrypt(data)");
        return decrypt;
    }

    public final int getErrcode() {
        return this.errcode;
    }

    public int hashCode() {
        return this.data.hashCode() + (Integer.hashCode(this.errcode) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("FGEncryptResponse(errcode=");
        T.append(this.errcode);
        T.append(", data=");
        return outline.m3654L(T, this.data, ')');
    }
}
