package com.hex.wanshiwu.v2.nidongde.zyd.api.model.request;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ZYDBaseRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.api.model.request.ZYDBaseRequest */
/* loaded from: classes2.dex */
public class ZYDBaseRequest {
    @NotNull
    public final String time;

    public ZYDBaseRequest() {
        this(null, 1, null);
    }

    public ZYDBaseRequest(@NotNull String time) {
        Intrinsics.m3923c(time, "time");
        this.time = time;
    }

    @NotNull
    public final String getTime() {
        return this.time;
    }

    public /* synthetic */ ZYDBaseRequest(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? String.valueOf(System.currentTimeMillis() / 1000) : str);
    }
}
