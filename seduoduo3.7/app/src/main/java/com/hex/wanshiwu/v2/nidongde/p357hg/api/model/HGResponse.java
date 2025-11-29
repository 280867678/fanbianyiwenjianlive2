package com.hex.wanshiwu.v2.nidongde.p357hg.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HGResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hg.api.model.HGResponse */
/* loaded from: classes2.dex */
public final class HGResponse<T> {
    public final int code;
    public final T data;

    public HGResponse(int i, T t) {
        this.code = i;
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HGResponse copy$default(HGResponse hGResponse, int i, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = hGResponse.code;
        }
        if ((i2 & 2) != 0) {
            obj = hGResponse.data;
        }
        return hGResponse.copy(i, obj);
    }

    public final int component1() {
        return this.code;
    }

    public final T component2() {
        return this.data;
    }

    @NotNull
    public final HGResponse<T> copy(int i, T t) {
        return new HGResponse<>(i, t);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HGResponse)) {
            return false;
        }
        HGResponse hGResponse = (HGResponse) obj;
        return this.code == hGResponse.code && Intrinsics.m3933a(this.data, hGResponse.data);
    }

    public final int getCode() {
        return this.code;
    }

    public final T getData() {
        return this.data;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.code).hashCode();
        int i = hashCode * 31;
        T t = this.data;
        return i + (t == null ? 0 : t.hashCode());
    }

    @NotNull
    public String toString() {
        return "HGResponse(code=" + this.code + ", data=" + this.data + ')';
    }
}
