package com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiaoZhuChannelsResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model.XiaoZhuChannelsResponse */
/* loaded from: classes2.dex */
public final class XiaoZhuChannelsResponse {
    @NotNull
    public final List<XiaoZhuChannel> channels;

    public XiaoZhuChannelsResponse(@NotNull List<XiaoZhuChannel> channels) {
        Intrinsics.m3923c(channels, "channels");
        this.channels = channels;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiaoZhuChannelsResponse copy$default(XiaoZhuChannelsResponse xiaoZhuChannelsResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = xiaoZhuChannelsResponse.channels;
        }
        return xiaoZhuChannelsResponse.copy(list);
    }

    @NotNull
    public final List<XiaoZhuChannel> component1() {
        return this.channels;
    }

    @NotNull
    public final XiaoZhuChannelsResponse copy(@NotNull List<XiaoZhuChannel> channels) {
        Intrinsics.m3923c(channels, "channels");
        return new XiaoZhuChannelsResponse(channels);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiaoZhuChannelsResponse) && Intrinsics.m3933a(this.channels, ((XiaoZhuChannelsResponse) obj).channels);
    }

    @NotNull
    public final List<XiaoZhuChannel> getChannels() {
        return this.channels;
    }

    public int hashCode() {
        return this.channels.hashCode();
    }

    @NotNull
    public String toString() {
        return "XiaoZhuChannelsResponse(channels=" + this.channels + ')';
    }
}
