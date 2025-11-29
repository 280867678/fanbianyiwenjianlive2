package com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KSResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.api.model.response.KSResponse */
/* loaded from: classes2.dex */
public final class KSResponse<T> {
    public final T data;

    public KSResponse(T t) {
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KSResponse copy$default(KSResponse kSResponse, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = kSResponse.data;
        }
        return kSResponse.copy(obj);
    }

    public final T component1() {
        return this.data;
    }

    @NotNull
    public final KSResponse<T> copy(T t) {
        return new KSResponse<>(t);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof KSResponse) && Intrinsics.m3933a(this.data, ((KSResponse) obj).data);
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
        return "KSResponse(data=" + this.data + ')';
    }
}
