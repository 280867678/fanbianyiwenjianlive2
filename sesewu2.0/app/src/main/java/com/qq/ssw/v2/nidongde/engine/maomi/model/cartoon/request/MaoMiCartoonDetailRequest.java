package com.qq.ssw.v2.nidongde.engine.maomi.model.cartoon.request;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MaoMiCartoonDetailRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.engine.maomi.model.cartoon.request.MaoMiCartoonDetailRequest */
/* loaded from: classes.dex */
public final class MaoMiCartoonDetailRequest {
    private final String list_id;

    public MaoMiCartoonDetailRequest(String str) {
        C5964j.m2153e(str, "list_id");
        this.list_id = str;
    }

    public static /* synthetic */ MaoMiCartoonDetailRequest copy$default(MaoMiCartoonDetailRequest maoMiCartoonDetailRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = maoMiCartoonDetailRequest.list_id;
        }
        return maoMiCartoonDetailRequest.copy(str);
    }

    public final String component1() {
        return this.list_id;
    }

    public final MaoMiCartoonDetailRequest copy(String str) {
        C5964j.m2153e(str, "list_id");
        return new MaoMiCartoonDetailRequest(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MaoMiCartoonDetailRequest) && C5964j.m2157a(this.list_id, ((MaoMiCartoonDetailRequest) obj).list_id);
    }

    public final String getList_id() {
        return this.list_id;
    }

    public int hashCode() {
        return this.list_id.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("MaoMiCartoonDetailRequest(list_id="), this.list_id, ')');
    }
}
