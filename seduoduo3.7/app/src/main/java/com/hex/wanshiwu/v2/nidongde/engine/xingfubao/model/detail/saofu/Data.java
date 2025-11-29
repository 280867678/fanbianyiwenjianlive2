package com.hex.wanshiwu.v2.nidongde.engine.xingfubao.model.detail.saofu;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Data.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.xingfubao.model.detail.saofu.Data */
/* loaded from: classes2.dex */
public final class Data {
    @NotNull
    public final String pid;
    @NotNull
    public final String size;
    @NotNull
    public final String url;
    public final int vid;

    public Data(@NotNull String pid, @NotNull String size, @NotNull String url, int i) {
        Intrinsics.m3923c(pid, "pid");
        Intrinsics.m3923c(size, "size");
        Intrinsics.m3923c(url, "url");
        this.pid = pid;
        this.size = size;
        this.url = url;
        this.vid = i;
    }

    public static /* synthetic */ Data copy$default(Data data, String str, String str2, String str3, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = data.pid;
        }
        if ((i2 & 2) != 0) {
            str2 = data.size;
        }
        if ((i2 & 4) != 0) {
            str3 = data.url;
        }
        if ((i2 & 8) != 0) {
            i = data.vid;
        }
        return data.copy(str, str2, str3, i);
    }

    @NotNull
    public final String component1() {
        return this.pid;
    }

    @NotNull
    public final String component2() {
        return this.size;
    }

    @NotNull
    public final String component3() {
        return this.url;
    }

    public final int component4() {
        return this.vid;
    }

    @NotNull
    public final Data copy(@NotNull String pid, @NotNull String size, @NotNull String url, int i) {
        Intrinsics.m3923c(pid, "pid");
        Intrinsics.m3923c(size, "size");
        Intrinsics.m3923c(url, "url");
        return new Data(pid, size, url, i);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Data)) {
            return false;
        }
        Data data = (Data) obj;
        return Intrinsics.m3933a((Object) this.pid, (Object) data.pid) && Intrinsics.m3933a((Object) this.size, (Object) data.size) && Intrinsics.m3933a((Object) this.url, (Object) data.url) && this.vid == data.vid;
    }

    @NotNull
    public final String getPid() {
        return this.pid;
    }

    @NotNull
    public final String getSize() {
        return this.size;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final int getVid() {
        return this.vid;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.vid).hashCode();
        return (((((this.pid.hashCode() * 31) + this.size.hashCode()) * 31) + this.url.hashCode()) * 31) + hashCode;
    }

    @NotNull
    public String toString() {
        return "Data(pid=" + this.pid + ", size=" + this.size + ", url=" + this.url + ", vid=" + this.vid + ')';
    }
}
