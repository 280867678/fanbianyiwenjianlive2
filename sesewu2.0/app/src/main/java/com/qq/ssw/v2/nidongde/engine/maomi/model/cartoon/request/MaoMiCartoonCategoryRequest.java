package com.qq.ssw.v2.nidongde.engine.maomi.model.cartoon.request;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: MaoMiCartoonCategoryRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.engine.maomi.model.cartoon.request.MaoMiCartoonCategoryRequest */
/* loaded from: classes.dex */
public final class MaoMiCartoonCategoryRequest {

    /* renamed from: id */
    private final String f2740id;
    private final int page;
    private final int sort;

    public MaoMiCartoonCategoryRequest(int i, int i2, String str) {
        C5964j.m2153e(str, "id");
        this.page = i;
        this.sort = i2;
        this.f2740id = str;
    }

    public static /* synthetic */ MaoMiCartoonCategoryRequest copy$default(MaoMiCartoonCategoryRequest maoMiCartoonCategoryRequest, int i, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = maoMiCartoonCategoryRequest.page;
        }
        if ((i3 & 2) != 0) {
            i2 = maoMiCartoonCategoryRequest.sort;
        }
        if ((i3 & 4) != 0) {
            str = maoMiCartoonCategoryRequest.f2740id;
        }
        return maoMiCartoonCategoryRequest.copy(i, i2, str);
    }

    public final int component1() {
        return this.page;
    }

    public final int component2() {
        return this.sort;
    }

    public final String component3() {
        return this.f2740id;
    }

    public final MaoMiCartoonCategoryRequest copy(int i, int i2, String str) {
        C5964j.m2153e(str, "id");
        return new MaoMiCartoonCategoryRequest(i, i2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaoMiCartoonCategoryRequest)) {
            return false;
        }
        MaoMiCartoonCategoryRequest maoMiCartoonCategoryRequest = (MaoMiCartoonCategoryRequest) obj;
        return this.page == maoMiCartoonCategoryRequest.page && this.sort == maoMiCartoonCategoryRequest.sort && C5964j.m2157a(this.f2740id, maoMiCartoonCategoryRequest.f2740id);
    }

    public final String getId() {
        return this.f2740id;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getSort() {
        return this.sort;
    }

    public int hashCode() {
        return this.f2740id.hashCode() + outline.m3637b(this.sort, Integer.hashCode(this.page) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MaoMiCartoonCategoryRequest(page=");
        T.append(this.page);
        T.append(", sort=");
        T.append(this.sort);
        T.append(", id=");
        return outline.m3654L(T, this.f2740id, ')');
    }

    public /* synthetic */ MaoMiCartoonCategoryRequest(int i, int i2, String str, int i3, DefaultConstructorMarker fVar) {
        this((i3 & 1) != 0 ? 1 : i, (i3 & 2) != 0 ? 1 : i2, str);
    }
}
