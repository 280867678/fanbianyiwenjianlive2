package com.hex.wanshiwu.v2.nidongde.engine.maomi.model.home.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Data.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.model.home.response.Data */
/* loaded from: classes2.dex */
public final class Data {
    public final int count;
    @NotNull
    public final List<DataX> data;
    public final int total_page;

    public Data(int i, @NotNull List<DataX> data, int i2) {
        Intrinsics.m3923c(data, "data");
        this.count = i;
        this.data = data;
        this.total_page = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Data copy$default(Data data, int i, List list, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = data.count;
        }
        if ((i3 & 2) != 0) {
            list = data.data;
        }
        if ((i3 & 4) != 0) {
            i2 = data.total_page;
        }
        return data.copy(i, list, i2);
    }

    public final int component1() {
        return this.count;
    }

    @NotNull
    public final List<DataX> component2() {
        return this.data;
    }

    public final int component3() {
        return this.total_page;
    }

    @NotNull
    public final Data copy(int i, @NotNull List<DataX> data, int i2) {
        Intrinsics.m3923c(data, "data");
        return new Data(i, data, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Data)) {
            return false;
        }
        Data data = (Data) obj;
        return this.count == data.count && Intrinsics.m3933a(this.data, data.data) && this.total_page == data.total_page;
    }

    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final List<DataX> getData() {
        return this.data;
    }

    public final int getTotal_page() {
        return this.total_page;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.count).hashCode();
        hashCode2 = Integer.valueOf(this.total_page).hashCode();
        return (((hashCode * 31) + this.data.hashCode()) * 31) + hashCode2;
    }

    @NotNull
    public String toString() {
        return "Data(count=" + this.count + ", data=" + this.data + ", total_page=" + this.total_page + ')';
    }
}
