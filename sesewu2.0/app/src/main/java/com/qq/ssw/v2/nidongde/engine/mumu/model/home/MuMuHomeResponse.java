package com.qq.ssw.v2.nidongde.engine.mumu.model.home;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MuMuHomeResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.engine.mumu.model.home.MuMuHomeResponse */
/* loaded from: classes.dex */
public final class MuMuHomeResponse {
    private final int code;
    private final Data data;
    private final String message;

    public MuMuHomeResponse(int i, Data data, String str) {
        C5964j.m2153e(data, "data");
        C5964j.m2153e(str, "message");
        this.code = i;
        this.data = data;
        this.message = str;
    }

    public static /* synthetic */ MuMuHomeResponse copy$default(MuMuHomeResponse muMuHomeResponse, int i, Data data, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = muMuHomeResponse.code;
        }
        if ((i2 & 2) != 0) {
            data = muMuHomeResponse.data;
        }
        if ((i2 & 4) != 0) {
            str = muMuHomeResponse.message;
        }
        return muMuHomeResponse.copy(i, data, str);
    }

    public final int component1() {
        return this.code;
    }

    public final Data component2() {
        return this.data;
    }

    public final String component3() {
        return this.message;
    }

    public final MuMuHomeResponse copy(int i, Data data, String str) {
        C5964j.m2153e(data, "data");
        C5964j.m2153e(str, "message");
        return new MuMuHomeResponse(i, data, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MuMuHomeResponse)) {
            return false;
        }
        MuMuHomeResponse muMuHomeResponse = (MuMuHomeResponse) obj;
        return this.code == muMuHomeResponse.code && C5964j.m2157a(this.data, muMuHomeResponse.data) && C5964j.m2157a(this.message, muMuHomeResponse.message);
    }

    public final int getCode() {
        return this.code;
    }

    public final Data getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int hashCode = this.data.hashCode();
        return this.message.hashCode() + ((hashCode + (Integer.hashCode(this.code) * 31)) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MuMuHomeResponse(code=");
        T.append(this.code);
        T.append(", data=");
        T.append(this.data);
        T.append(", message=");
        return outline.m3654L(T, this.message, ')');
    }
}
