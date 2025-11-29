package com.hex.wanshiwu.v2.nidongde.p358kh.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KHHeJiCategoryResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.api.model.KHHeJiCategoryResponse */
/* loaded from: classes2.dex */
public final class KHHeJiCategoryResponse {
    public final int current;
    public final int pages;
    @NotNull
    public final List<KHHeJiCategory> records;
    public final int total;

    public KHHeJiCategoryResponse(int i, int i2, int i3, @NotNull List<KHHeJiCategory> records) {
        Intrinsics.m3923c(records, "records");
        this.current = i;
        this.pages = i2;
        this.total = i3;
        this.records = records;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KHHeJiCategoryResponse copy$default(KHHeJiCategoryResponse kHHeJiCategoryResponse, int i, int i2, int i3, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = kHHeJiCategoryResponse.current;
        }
        if ((i4 & 2) != 0) {
            i2 = kHHeJiCategoryResponse.pages;
        }
        if ((i4 & 4) != 0) {
            i3 = kHHeJiCategoryResponse.total;
        }
        if ((i4 & 8) != 0) {
            list = kHHeJiCategoryResponse.records;
        }
        return kHHeJiCategoryResponse.copy(i, i2, i3, list);
    }

    public final int component1() {
        return this.current;
    }

    public final int component2() {
        return this.pages;
    }

    public final int component3() {
        return this.total;
    }

    @NotNull
    public final List<KHHeJiCategory> component4() {
        return this.records;
    }

    @NotNull
    public final KHHeJiCategoryResponse copy(int i, int i2, int i3, @NotNull List<KHHeJiCategory> records) {
        Intrinsics.m3923c(records, "records");
        return new KHHeJiCategoryResponse(i, i2, i3, records);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KHHeJiCategoryResponse)) {
            return false;
        }
        KHHeJiCategoryResponse kHHeJiCategoryResponse = (KHHeJiCategoryResponse) obj;
        return this.current == kHHeJiCategoryResponse.current && this.pages == kHHeJiCategoryResponse.pages && this.total == kHHeJiCategoryResponse.total && Intrinsics.m3933a(this.records, kHHeJiCategoryResponse.records);
    }

    public final int getCurrent() {
        return this.current;
    }

    public final int getPages() {
        return this.pages;
    }

    @NotNull
    public final List<KHHeJiCategory> getRecords() {
        return this.records;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        hashCode = Integer.valueOf(this.current).hashCode();
        hashCode2 = Integer.valueOf(this.pages).hashCode();
        hashCode3 = Integer.valueOf(this.total).hashCode();
        return (((((hashCode * 31) + hashCode2) * 31) + hashCode3) * 31) + this.records.hashCode();
    }

    @NotNull
    public String toString() {
        return "KHHeJiCategoryResponse(current=" + this.current + ", pages=" + this.pages + ", total=" + this.total + ", records=" + this.records + ')';
    }
}
