package com.hex.wanshiwu.v2.nidongde.engine.maomi.model.novel;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MaoMiNovelHomeRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.model.novel.MaoMiNovelHomeRequest */
/* loaded from: classes2.dex */
public final class MaoMiNovelHomeRequest {
    public final int cate_id;
    public final int page;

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

    @NotNull
    public final MaoMiNovelHomeRequest copy(int i, int i2) {
        return new MaoMiNovelHomeRequest(i, i2);
    }

    public boolean equals(@Nullable Object obj) {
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
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.cate_id).hashCode();
        hashCode2 = Integer.valueOf(this.page).hashCode();
        return (hashCode * 31) + hashCode2;
    }

    @NotNull
    public String toString() {
        return "MaoMiNovelHomeRequest(cate_id=" + this.cate_id + ", page=" + this.page + ')';
    }
}
