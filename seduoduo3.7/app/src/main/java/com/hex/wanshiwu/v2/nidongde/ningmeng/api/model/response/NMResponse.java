package com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: NMResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NMResponse */
/* loaded from: classes2.dex */
public final class NMResponse<T> {
    public final T data;

    public NMResponse(T t) {
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NMResponse copy$default(NMResponse nMResponse, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = nMResponse.data;
        }
        return nMResponse.copy(obj);
    }

    public final T component1() {
        return this.data;
    }

    @NotNull
    public final NMResponse<T> copy(T t) {
        return new NMResponse<>(t);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NMResponse) && Intrinsics.m3933a(this.data, ((NMResponse) obj).data);
    }

    public final T getData() {
        return this.data;
    }

    public int hashCode() {
        T t = this.data;
        if (t == null) {
            return 0;
        }
        return t.hashCode();
    }

    @NotNull
    public String toString() {
        return "NMResponse(data=" + this.data + ')';
    }
}
