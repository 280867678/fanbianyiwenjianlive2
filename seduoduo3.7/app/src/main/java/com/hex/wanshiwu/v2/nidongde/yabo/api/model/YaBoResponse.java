package com.hex.wanshiwu.v2.nidongde.yabo.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YaBoResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoResponse */
/* loaded from: classes2.dex */
public final class YaBoResponse<T> {
    public final T result;
    public final int status;

    public YaBoResponse(int i, T t) {
        this.status = i;
        this.result = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YaBoResponse copy$default(YaBoResponse yaBoResponse, int i, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = yaBoResponse.status;
        }
        if ((i2 & 2) != 0) {
            obj = yaBoResponse.result;
        }
        return yaBoResponse.copy(i, obj);
    }

    public final int component1() {
        return this.status;
    }

    public final T component2() {
        return this.result;
    }

    @NotNull
    public final YaBoResponse<T> copy(int i, T t) {
        return new YaBoResponse<>(i, t);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YaBoResponse)) {
            return false;
        }
        YaBoResponse yaBoResponse = (YaBoResponse) obj;
        return this.status == yaBoResponse.status && Intrinsics.m3933a(this.result, yaBoResponse.result);
    }

    public final T getResult() {
        return this.result;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.status).hashCode();
        int i = hashCode * 31;
        T t = this.result;
        return i + (t == null ? 0 : t.hashCode());
    }

    @NotNull
    public String toString() {
        return "YaBoResponse(status=" + this.status + ", result=" + this.result + ')';
    }
}
