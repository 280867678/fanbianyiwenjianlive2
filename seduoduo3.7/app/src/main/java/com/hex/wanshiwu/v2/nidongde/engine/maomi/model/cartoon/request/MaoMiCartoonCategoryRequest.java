package com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.request;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MaoMiCartoonCategoryRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.request.MaoMiCartoonCategoryRequest */
/* loaded from: classes2.dex */
public final class MaoMiCartoonCategoryRequest {
    @NotNull

    /* renamed from: id */
    public final String f29631id;
    public final int page;
    public final int sort;

    public MaoMiCartoonCategoryRequest(int i, int i2, @NotNull String id) {
        Intrinsics.m3923c(id, "id");
        this.page = i;
        this.sort = i2;
        this.f29631id = id;
    }

    public static /* synthetic */ MaoMiCartoonCategoryRequest copy$default(MaoMiCartoonCategoryRequest maoMiCartoonCategoryRequest, int i, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = maoMiCartoonCategoryRequest.page;
        }
        if ((i3 & 2) != 0) {
            i2 = maoMiCartoonCategoryRequest.sort;
        }
        if ((i3 & 4) != 0) {
            str = maoMiCartoonCategoryRequest.f29631id;
        }
        return maoMiCartoonCategoryRequest.copy(i, i2, str);
    }

    public final int component1() {
        return this.page;
    }

    public final int component2() {
        return this.sort;
    }

    @NotNull
    public final String component3() {
        return this.f29631id;
    }

    @NotNull
    public final MaoMiCartoonCategoryRequest copy(int i, int i2, @NotNull String id) {
        Intrinsics.m3923c(id, "id");
        return new MaoMiCartoonCategoryRequest(i, i2, id);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaoMiCartoonCategoryRequest)) {
            return false;
        }
        MaoMiCartoonCategoryRequest maoMiCartoonCategoryRequest = (MaoMiCartoonCategoryRequest) obj;
        return this.page == maoMiCartoonCategoryRequest.page && this.sort == maoMiCartoonCategoryRequest.sort && Intrinsics.m3933a((Object) this.f29631id, (Object) maoMiCartoonCategoryRequest.f29631id);
    }

    @NotNull
    public final String getId() {
        return this.f29631id;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getSort() {
        return this.sort;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.page).hashCode();
        hashCode2 = Integer.valueOf(this.sort).hashCode();
        return (((hashCode * 31) + hashCode2) * 31) + this.f29631id.hashCode();
    }

    @NotNull
    public String toString() {
        return "MaoMiCartoonCategoryRequest(page=" + this.page + ", sort=" + this.sort + ", id=" + this.f29631id + ')';
    }

    public /* synthetic */ MaoMiCartoonCategoryRequest(int i, int i2, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 1 : i, (i3 & 2) != 0 ? 1 : i2, str);
    }
}
