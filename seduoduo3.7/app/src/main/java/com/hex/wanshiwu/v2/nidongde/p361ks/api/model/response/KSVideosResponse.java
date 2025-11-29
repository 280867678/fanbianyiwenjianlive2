package com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KSVideosResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.api.model.response.KSVideosResponse */
/* loaded from: classes2.dex */
public final class KSVideosResponse {
    @NotNull
    public final List<KSVideo> list;
    public final int total;

    public KSVideosResponse(int i, @NotNull List<KSVideo> list) {
        Intrinsics.m3923c(list, "list");
        this.total = i;
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KSVideosResponse copy$default(KSVideosResponse kSVideosResponse, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = kSVideosResponse.total;
        }
        if ((i2 & 2) != 0) {
            list = kSVideosResponse.list;
        }
        return kSVideosResponse.copy(i, list);
    }

    public final int component1() {
        return this.total;
    }

    @NotNull
    public final List<KSVideo> component2() {
        return this.list;
    }

    @NotNull
    public final KSVideosResponse copy(int i, @NotNull List<KSVideo> list) {
        Intrinsics.m3923c(list, "list");
        return new KSVideosResponse(i, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KSVideosResponse)) {
            return false;
        }
        KSVideosResponse kSVideosResponse = (KSVideosResponse) obj;
        return this.total == kSVideosResponse.total && Intrinsics.m3933a(this.list, kSVideosResponse.list);
    }

    @NotNull
    public final List<KSVideo> getList() {
        return this.list;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.total).hashCode();
        return (hashCode * 31) + this.list.hashCode();
    }

    @NotNull
    public String toString() {
        return "KSVideosResponse(total=" + this.total + ", list=" + this.list + ')';
    }
}
