package com.qq.ssw.v2.nidongde.zyd.api.model.request;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ZYDCategoryRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.zyd.api.model.request.ZYDCategoryRequest */
/* loaded from: classes.dex */
public final class ZYDCategoryRequest extends ZYDBaseRequest {
    private final String category_id;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZYDCategoryRequest(String str) {
        super(null, 1, null);
        C5964j.m2153e(str, "category_id");
        this.category_id = str;
    }

    public static /* synthetic */ ZYDCategoryRequest copy$default(ZYDCategoryRequest zYDCategoryRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zYDCategoryRequest.category_id;
        }
        return zYDCategoryRequest.copy(str);
    }

    public final String component1() {
        return this.category_id;
    }

    public final ZYDCategoryRequest copy(String str) {
        C5964j.m2153e(str, "category_id");
        return new ZYDCategoryRequest(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZYDCategoryRequest) && C5964j.m2157a(this.category_id, ((ZYDCategoryRequest) obj).category_id);
    }

    public final String getCategory_id() {
        return this.category_id;
    }

    public int hashCode() {
        return this.category_id.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("ZYDCategoryRequest(category_id="), this.category_id, ')');
    }
}
