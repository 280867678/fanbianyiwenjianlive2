package com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.category;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Data.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.category.Data */
/* loaded from: classes2.dex */
public final class Data {
    @Nullable
    public final List<DataX> data;
    public final int total;
    public final int total_page;

    public Data(@Nullable List<DataX> list, int i, int i2) {
        this.data = list;
        this.total = i;
        this.total_page = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Data copy$default(Data data, List list, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = data.data;
        }
        if ((i3 & 2) != 0) {
            i = data.total;
        }
        if ((i3 & 4) != 0) {
            i2 = data.total_page;
        }
        return data.copy(list, i, i2);
    }

    @Nullable
    public final List<DataX> component1() {
        return this.data;
    }

    public final int component2() {
        return this.total;
    }

    public final int component3() {
        return this.total_page;
    }

    @NotNull
    public final Data copy(@Nullable List<DataX> list, int i, int i2) {
        return new Data(list, i, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Data)) {
            return false;
        }
        Data data = (Data) obj;
        return Intrinsics.m3933a(this.data, data.data) && this.total == data.total && this.total_page == data.total_page;
    }

    @Nullable
    public final List<DataX> getData() {
        return this.data;
    }

    public final int getTotal() {
        return this.total;
    }

    public final int getTotal_page() {
        return this.total_page;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        List<DataX> list = this.data;
        int hashCode3 = list == null ? 0 : list.hashCode();
        hashCode = Integer.valueOf(this.total).hashCode();
        hashCode2 = Integer.valueOf(this.total_page).hashCode();
        return (((hashCode3 * 31) + hashCode) * 31) + hashCode2;
    }

    @NotNull
    public String toString() {
        return "Data(data=" + this.data + ", total=" + this.total + ", total_page=" + this.total_page + ')';
    }
}
