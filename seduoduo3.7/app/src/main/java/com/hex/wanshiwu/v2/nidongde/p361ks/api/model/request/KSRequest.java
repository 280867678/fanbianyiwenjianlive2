package com.hex.wanshiwu.v2.nidongde.p361ks.api.model.request;

import com.hex.wanshiwu.v2.nidongde.p361ks.util.KSSignUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KSRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.api.model.request.KSRequest */
/* loaded from: classes2.dex */
public final class KSRequest {
    @NotNull
    public final String data;
    public final long timestamp;

    public KSRequest(@NotNull String data, long j) {
        Intrinsics.m3923c(data, "data");
        this.data = data;
        this.timestamp = j;
    }

    public static /* synthetic */ KSRequest copy$default(KSRequest kSRequest, String str, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kSRequest.data;
        }
        if ((i & 2) != 0) {
            j = kSRequest.timestamp;
        }
        return kSRequest.copy(str, j);
    }

    @NotNull
    public final String component1() {
        return this.data;
    }

    public final long component2() {
        return this.timestamp;
    }

    @NotNull
    public final KSRequest copy(@NotNull String data, long j) {
        Intrinsics.m3923c(data, "data");
        return new KSRequest(data, j);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KSRequest)) {
            return false;
        }
        KSRequest kSRequest = (KSRequest) obj;
        return Intrinsics.m3933a((Object) this.data, (Object) kSRequest.data) && this.timestamp == kSRequest.timestamp;
    }

    @NotNull
    public final String getData() {
        return this.data;
    }

    @NotNull
    public final String getSign() {
        String a = KSSignUtil.m12789a(this.data, this.timestamp);
        Intrinsics.m3926b(a, "sign(data, timestamp)");
        return a;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Long.valueOf(this.timestamp).hashCode();
        return (this.data.hashCode() * 31) + hashCode;
    }

    @NotNull
    public String toString() {
        return "KSRequest(data=" + this.data + ", timestamp=" + this.timestamp + ')';
    }

    public /* synthetic */ KSRequest(String str, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? System.currentTimeMillis() / 1000 : j);
    }
}
