package com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.home;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Data.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.home.Data */
/* loaded from: classes2.dex */
public final class Data {
    @NotNull
    public final List<DataX> data;
    public final int total_page;

    public Data(@NotNull List<DataX> data, int i) {
        Intrinsics.m3923c(data, "data");
        this.data = data;
        this.total_page = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Data copy$default(Data data, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = data.data;
        }
        if ((i2 & 2) != 0) {
            i = data.total_page;
        }
        return data.copy(list, i);
    }

    @NotNull
    public final List<DataX> component1() {
        return this.data;
    }

    public final int component2() {
        return this.total_page;
    }

    @NotNull
    public final Data copy(@NotNull List<DataX> data, int i) {
        Intrinsics.m3923c(data, "data");
        return new Data(data, i);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Data)) {
            return false;
        }
        Data data = (Data) obj;
        return Intrinsics.m3933a(this.data, data.data) && this.total_page == data.total_page;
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
        hashCode = Integer.valueOf(this.total_page).hashCode();
        return (this.data.hashCode() * 31) + hashCode;
    }

    @NotNull
    public String toString() {
        return "Data(data=" + this.data + ", total_page=" + this.total_page + ')';
    }
}
