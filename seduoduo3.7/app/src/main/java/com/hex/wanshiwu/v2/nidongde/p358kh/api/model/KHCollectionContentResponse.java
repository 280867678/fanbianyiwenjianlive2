package com.hex.wanshiwu.v2.nidongde.p358kh.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KHCollectionContentResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.api.model.KHCollectionContentResponse */
/* loaded from: classes2.dex */
public final class KHCollectionContentResponse {
    public final int current;
    public final int pages;
    @NotNull
    public final List<KHVideo> records;
    public final int total;

    public KHCollectionContentResponse(int i, int i2, int i3, @NotNull List<KHVideo> records) {
        Intrinsics.m3923c(records, "records");
        this.current = i;
        this.pages = i2;
        this.total = i3;
        this.records = records;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KHCollectionContentResponse copy$default(KHCollectionContentResponse kHCollectionContentResponse, int i, int i2, int i3, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = kHCollectionContentResponse.current;
        }
        if ((i4 & 2) != 0) {
            i2 = kHCollectionContentResponse.pages;
        }
        if ((i4 & 4) != 0) {
            i3 = kHCollectionContentResponse.total;
        }
        if ((i4 & 8) != 0) {
            list = kHCollectionContentResponse.records;
        }
        return kHCollectionContentResponse.copy(i, i2, i3, list);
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
    public final List<KHVideo> component4() {
        return this.records;
    }

    @NotNull
    public final KHCollectionContentResponse copy(int i, int i2, int i3, @NotNull List<KHVideo> records) {
        Intrinsics.m3923c(records, "records");
        return new KHCollectionContentResponse(i, i2, i3, records);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KHCollectionContentResponse)) {
            return false;
        }
        KHCollectionContentResponse kHCollectionContentResponse = (KHCollectionContentResponse) obj;
        return this.current == kHCollectionContentResponse.current && this.pages == kHCollectionContentResponse.pages && this.total == kHCollectionContentResponse.total && Intrinsics.m3933a(this.records, kHCollectionContentResponse.records);
    }

    public final int getCurrent() {
        return this.current;
    }

    public final int getPages() {
        return this.pages;
    }

    @NotNull
    public final List<KHVideo> getRecords() {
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
        return "KHCollectionContentResponse(current=" + this.current + ", pages=" + this.pages + ", total=" + this.total + ", records=" + this.records + ')';
    }
}
