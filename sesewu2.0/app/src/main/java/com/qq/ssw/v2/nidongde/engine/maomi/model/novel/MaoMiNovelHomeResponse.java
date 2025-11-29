package com.qq.ssw.v2.nidongde.engine.maomi.model.novel;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MaoMiNovelHomeResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.engine.maomi.model.novel.MaoMiNovelHomeResponse */
/* loaded from: classes.dex */
public final class MaoMiNovelHomeResponse {
    private final int code;
    private final List<Data> data;
    private final String message;

    public MaoMiNovelHomeResponse(int i, List<Data> list, String str) {
        C5964j.m2153e(list, "data");
        C5964j.m2153e(str, "message");
        this.code = i;
        this.data = list;
        this.message = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MaoMiNovelHomeResponse copy$default(MaoMiNovelHomeResponse maoMiNovelHomeResponse, int i, List list, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = maoMiNovelHomeResponse.code;
        }
        if ((i2 & 2) != 0) {
            list = maoMiNovelHomeResponse.data;
        }
        if ((i2 & 4) != 0) {
            str = maoMiNovelHomeResponse.message;
        }
        return maoMiNovelHomeResponse.copy(i, list, str);
    }

    public final int component1() {
        return this.code;
    }

    public final List<Data> component2() {
        return this.data;
    }

    public final String component3() {
        return this.message;
    }

    public final MaoMiNovelHomeResponse copy(int i, List<Data> list, String str) {
        C5964j.m2153e(list, "data");
        C5964j.m2153e(str, "message");
        return new MaoMiNovelHomeResponse(i, list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaoMiNovelHomeResponse)) {
            return false;
        }
        MaoMiNovelHomeResponse maoMiNovelHomeResponse = (MaoMiNovelHomeResponse) obj;
        return this.code == maoMiNovelHomeResponse.code && C5964j.m2157a(this.data, maoMiNovelHomeResponse.data) && C5964j.m2157a(this.message, maoMiNovelHomeResponse.message);
    }

    public final int getCode() {
        return this.code;
    }

    public final List<Data> getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        return this.message.hashCode() + outline.m3632d0(this.data, Integer.hashCode(this.code) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MaoMiNovelHomeResponse(code=");
        T.append(this.code);
        T.append(", data=");
        T.append(this.data);
        T.append(", message=");
        return outline.m3654L(T, this.message, ')');
    }
}
