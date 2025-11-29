package com.qq.ssw.v2.nidongde.engine.maomi.model.cartoon.response.home;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MaoMiCartoonHomeResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.engine.maomi.model.cartoon.response.home.MaoMiCartoonHomeResponse */
/* loaded from: classes.dex */
public final class MaoMiCartoonHomeResponse {
    private final int code;
    private final Data data;
    private final String message;

    public MaoMiCartoonHomeResponse(int i, Data data, String str) {
        C5964j.m2153e(data, "data");
        C5964j.m2153e(str, "message");
        this.code = i;
        this.data = data;
        this.message = str;
    }

    public static /* synthetic */ MaoMiCartoonHomeResponse copy$default(MaoMiCartoonHomeResponse maoMiCartoonHomeResponse, int i, Data data, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = maoMiCartoonHomeResponse.code;
        }
        if ((i2 & 2) != 0) {
            data = maoMiCartoonHomeResponse.data;
        }
        if ((i2 & 4) != 0) {
            str = maoMiCartoonHomeResponse.message;
        }
        return maoMiCartoonHomeResponse.copy(i, data, str);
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

    public final MaoMiCartoonHomeResponse copy(int i, Data data, String str) {
        C5964j.m2153e(data, "data");
        C5964j.m2153e(str, "message");
        return new MaoMiCartoonHomeResponse(i, data, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaoMiCartoonHomeResponse)) {
            return false;
        }
        MaoMiCartoonHomeResponse maoMiCartoonHomeResponse = (MaoMiCartoonHomeResponse) obj;
        return this.code == maoMiCartoonHomeResponse.code && C5964j.m2157a(this.data, maoMiCartoonHomeResponse.data) && C5964j.m2157a(this.message, maoMiCartoonHomeResponse.message);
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
        StringBuilder T = outline.m3646T("MaoMiCartoonHomeResponse(code=");
        T.append(this.code);
        T.append(", data=");
        T.append(this.data);
        T.append(", message=");
        return outline.m3654L(T, this.message, ')');
    }
}
