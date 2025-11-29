package com.hex.wanshiwu.v2.nidongde.engine.zhibo.model.home;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Data.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.zhibo.model.home.Data */
/* loaded from: classes2.dex */
public final class Data {
    public final int code;
    @NotNull
    public final List<Info> info;
    @NotNull
    public final String msg;

    public Data(int i, @NotNull List<Info> info, @NotNull String msg) {
        Intrinsics.m3923c(info, "info");
        Intrinsics.m3923c(msg, "msg");
        this.code = i;
        this.info = info;
        this.msg = msg;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Data copy$default(Data data, int i, List list, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = data.code;
        }
        if ((i2 & 2) != 0) {
            list = data.info;
        }
        if ((i2 & 4) != 0) {
            str = data.msg;
        }
        return data.copy(i, list, str);
    }

    public final int component1() {
        return this.code;
    }

    @NotNull
    public final List<Info> component2() {
        return this.info;
    }

    @NotNull
    public final String component3() {
        return this.msg;
    }

    @NotNull
    public final Data copy(int i, @NotNull List<Info> info, @NotNull String msg) {
        Intrinsics.m3923c(info, "info");
        Intrinsics.m3923c(msg, "msg");
        return new Data(i, info, msg);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Data)) {
            return false;
        }
        Data data = (Data) obj;
        return this.code == data.code && Intrinsics.m3933a(this.info, data.info) && Intrinsics.m3933a((Object) this.msg, (Object) data.msg);
    }

    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final List<Info> getInfo() {
        return this.info;
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.code).hashCode();
        return (((hashCode * 31) + this.info.hashCode()) * 31) + this.msg.hashCode();
    }

    @NotNull
    public String toString() {
        return "Data(code=" + this.code + ", info=" + this.info + ", msg=" + this.msg + ')';
    }
}
