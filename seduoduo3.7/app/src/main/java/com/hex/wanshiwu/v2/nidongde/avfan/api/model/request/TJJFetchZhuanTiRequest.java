package com.hex.wanshiwu.v2.nidongde.avfan.api.model.request;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TJJFetchZhuanTiRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.api.model.request.TJJFetchZhuanTiRequest */
/* loaded from: classes2.dex */
public final class TJJFetchZhuanTiRequest {
    public final int choiceId;
    public final int choiceSort;
    public final int lastId;
    public final int pageSize;

    public TJJFetchZhuanTiRequest(int i, int i2, int i3, int i4) {
        this.choiceId = i;
        this.choiceSort = i2;
        this.lastId = i3;
        this.pageSize = i4;
    }

    public static /* synthetic */ TJJFetchZhuanTiRequest copy$default(TJJFetchZhuanTiRequest tJJFetchZhuanTiRequest, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = tJJFetchZhuanTiRequest.choiceId;
        }
        if ((i5 & 2) != 0) {
            i2 = tJJFetchZhuanTiRequest.choiceSort;
        }
        if ((i5 & 4) != 0) {
            i3 = tJJFetchZhuanTiRequest.lastId;
        }
        if ((i5 & 8) != 0) {
            i4 = tJJFetchZhuanTiRequest.pageSize;
        }
        return tJJFetchZhuanTiRequest.copy(i, i2, i3, i4);
    }

    public final int component1() {
        return this.choiceId;
    }

    public final int component2() {
        return this.choiceSort;
    }

    public final int component3() {
        return this.lastId;
    }

    public final int component4() {
        return this.pageSize;
    }

    @NotNull
    public final TJJFetchZhuanTiRequest copy(int i, int i2, int i3, int i4) {
        return new TJJFetchZhuanTiRequest(i, i2, i3, i4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TJJFetchZhuanTiRequest)) {
            return false;
        }
        TJJFetchZhuanTiRequest tJJFetchZhuanTiRequest = (TJJFetchZhuanTiRequest) obj;
        return this.choiceId == tJJFetchZhuanTiRequest.choiceId && this.choiceSort == tJJFetchZhuanTiRequest.choiceSort && this.lastId == tJJFetchZhuanTiRequest.lastId && this.pageSize == tJJFetchZhuanTiRequest.pageSize;
    }

    public final int getChoiceId() {
        return this.choiceId;
    }

    public final int getChoiceSort() {
        return this.choiceSort;
    }

    public final int getLastId() {
        return this.lastId;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        hashCode = Integer.valueOf(this.choiceId).hashCode();
        hashCode2 = Integer.valueOf(this.choiceSort).hashCode();
        hashCode3 = Integer.valueOf(this.lastId).hashCode();
        hashCode4 = Integer.valueOf(this.pageSize).hashCode();
        return (((((hashCode * 31) + hashCode2) * 31) + hashCode3) * 31) + hashCode4;
    }

    @NotNull
    public String toString() {
        return "TJJFetchZhuanTiRequest(choiceId=" + this.choiceId + ", choiceSort=" + this.choiceSort + ", lastId=" + this.lastId + ", pageSize=" + this.pageSize + ')';
    }

    public /* synthetic */ TJJFetchZhuanTiRequest(int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? 30 : i4);
    }
}
