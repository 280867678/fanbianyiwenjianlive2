package com.qq.ssw.v2.nidongde.engine.maomi.model.cartoon.response.category;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MaoMiCartoonCategoryResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.engine.maomi.model.cartoon.response.category.MaoMiCartoonCategoryResponse */
/* loaded from: classes.dex */
public final class MaoMiCartoonCategoryResponse {
    private final int code;
    private final Data data;
    private final String message;

    public MaoMiCartoonCategoryResponse(int i, Data data, String str) {
        C5964j.m2153e(str, "message");
        this.code = i;
        this.data = data;
        this.message = str;
    }

    public static /* synthetic */ MaoMiCartoonCategoryResponse copy$default(MaoMiCartoonCategoryResponse maoMiCartoonCategoryResponse, int i, Data data, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = maoMiCartoonCategoryResponse.code;
        }
        if ((i2 & 2) != 0) {
            data = maoMiCartoonCategoryResponse.data;
        }
        if ((i2 & 4) != 0) {
            str = maoMiCartoonCategoryResponse.message;
        }
        return maoMiCartoonCategoryResponse.copy(i, data, str);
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

    public final MaoMiCartoonCategoryResponse copy(int i, Data data, String str) {
        C5964j.m2153e(str, "message");
        return new MaoMiCartoonCategoryResponse(i, data, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaoMiCartoonCategoryResponse)) {
            return false;
        }
        MaoMiCartoonCategoryResponse maoMiCartoonCategoryResponse = (MaoMiCartoonCategoryResponse) obj;
        return this.code == maoMiCartoonCategoryResponse.code && C5964j.m2157a(this.data, maoMiCartoonCategoryResponse.data) && C5964j.m2157a(this.message, maoMiCartoonCategoryResponse.message);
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
        int hashCode = Integer.hashCode(this.code) * 31;
        Data data = this.data;
        return this.message.hashCode() + ((hashCode + (data == null ? 0 : data.hashCode())) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MaoMiCartoonCategoryResponse(code=");
        T.append(this.code);
        T.append(", data=");
        T.append(this.data);
        T.append(", message=");
        return outline.m3654L(T, this.message, ')');
    }
}
