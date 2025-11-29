package com.qq.ssw.v2.nidongde.engine.maomi.model.novel;

import tencent.p583s1.outline;

/* compiled from: MaoMiNovelHomeRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.engine.maomi.model.novel.MaoMiNovelHomeRequest */
/* loaded from: classes.dex */
public final class MaoMiNovelHomeRequest {
    private final int cate_id;
    private final int page;

    public MaoMiNovelHomeRequest(int i, int i2) {
        this.cate_id = i;
        this.page = i2;
    }

    public static /* synthetic */ MaoMiNovelHomeRequest copy$default(MaoMiNovelHomeRequest maoMiNovelHomeRequest, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = maoMiNovelHomeRequest.cate_id;
        }
        if ((i3 & 2) != 0) {
            i2 = maoMiNovelHomeRequest.page;
        }
        return maoMiNovelHomeRequest.copy(i, i2);
    }

    public final int component1() {
        return this.cate_id;
    }

    public final int component2() {
        return this.page;
    }

    public final MaoMiNovelHomeRequest copy(int i, int i2) {
        return new MaoMiNovelHomeRequest(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaoMiNovelHomeRequest)) {
            return false;
        }
        MaoMiNovelHomeRequest maoMiNovelHomeRequest = (MaoMiNovelHomeRequest) obj;
        return this.cate_id == maoMiNovelHomeRequest.cate_id && this.page == maoMiNovelHomeRequest.page;
    }

    public final int getCate_id() {
        return this.cate_id;
    }

    public final int getPage() {
        return this.page;
    }

    public int hashCode() {
        return Integer.hashCode(this.page) + (Integer.hashCode(this.cate_id) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MaoMiNovelHomeRequest(cate_id=");
        T.append(this.cate_id);
        T.append(", page=");
        return outline.m3658H(T, this.page, ')');
    }
}
