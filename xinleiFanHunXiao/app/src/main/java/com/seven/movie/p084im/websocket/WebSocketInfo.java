package com.seven.movie.p084im.websocket;

import com.seven.movie.commonservice.api.ApiConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001b"}, m231d2 = {"Lcom/seven/movie/im/websocket/WebSocketInfo;", "", "serverUri", "", "connectTimeout", "", "heartBeatRate", "", "heartBeatMsg", "(Ljava/lang/String;IJLjava/lang/String;)V", "getConnectTimeout", "()I", "getHeartBeatMsg", "()Ljava/lang/String;", "getHeartBeatRate", "()J", "getServerUri", "component1", "component2", "component3", "component4", "copy", "equals", "", ApiConstant.SEARCH_RESULT.OTHER, "hashCode", "toString", "module_im_hlwRelease"}, m230k = 1, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.websocket.WebSocketInfo */
/* loaded from: classes12.dex */
public final class WebSocketInfo {
    private final int connectTimeout;
    @NotNull
    private final String heartBeatMsg;
    private final long heartBeatRate;
    @NotNull
    private final String serverUri;

    public static /* synthetic */ WebSocketInfo copy$default(WebSocketInfo webSocketInfo, String str, int i, long j, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = webSocketInfo.serverUri;
        }
        if ((i2 & 2) != 0) {
            i = webSocketInfo.connectTimeout;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            j = webSocketInfo.heartBeatRate;
        }
        long j2 = j;
        if ((i2 & 8) != 0) {
            str2 = webSocketInfo.heartBeatMsg;
        }
        return webSocketInfo.copy(str, i3, j2, str2);
    }

    @NotNull
    public final String component1() {
        return this.serverUri;
    }

    public final int component2() {
        return this.connectTimeout;
    }

    public final long component3() {
        return this.heartBeatRate;
    }

    @NotNull
    public final String component4() {
        return this.heartBeatMsg;
    }

    @NotNull
    public final WebSocketInfo copy(@NotNull String serverUri, int i, long j, @NotNull String heartBeatMsg) {
        Intrinsics.checkNotNullParameter(serverUri, "serverUri");
        Intrinsics.checkNotNullParameter(heartBeatMsg, "heartBeatMsg");
        return new WebSocketInfo(serverUri, i, j, heartBeatMsg);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WebSocketInfo)) {
            return false;
        }
        WebSocketInfo webSocketInfo = (WebSocketInfo) obj;
        return Intrinsics.areEqual(this.serverUri, webSocketInfo.serverUri) && this.connectTimeout == webSocketInfo.connectTimeout && this.heartBeatRate == webSocketInfo.heartBeatRate && Intrinsics.areEqual(this.heartBeatMsg, webSocketInfo.heartBeatMsg);
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        String str = this.serverUri;
        int i = 0;
        int hashCode3 = str != null ? str.hashCode() : 0;
        hashCode = Integer.valueOf(this.connectTimeout).hashCode();
        hashCode2 = Long.valueOf(this.heartBeatRate).hashCode();
        int i2 = ((((hashCode3 * 31) + hashCode) * 31) + hashCode2) * 31;
        String str2 = this.heartBeatMsg;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return i2 + i;
    }

    @NotNull
    public String toString() {
        return "WebSocketInfo(serverUri=" + this.serverUri + ", connectTimeout=" + this.connectTimeout + ", heartBeatRate=" + this.heartBeatRate + ", heartBeatMsg=" + this.heartBeatMsg + ")";
    }

    public WebSocketInfo(@NotNull String serverUri, int i, long j, @NotNull String heartBeatMsg) {
        Intrinsics.checkNotNullParameter(serverUri, "serverUri");
        Intrinsics.checkNotNullParameter(heartBeatMsg, "heartBeatMsg");
        this.serverUri = serverUri;
        this.connectTimeout = i;
        this.heartBeatRate = j;
        this.heartBeatMsg = heartBeatMsg;
    }

    @NotNull
    public final String getServerUri() {
        return this.serverUri;
    }

    public final int getConnectTimeout() {
        return this.connectTimeout;
    }

    public /* synthetic */ WebSocketInfo(String str, int i, long j, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? 10000 : i, (i2 & 4) != 0 ? 10000L : j, str2);
    }

    public final long getHeartBeatRate() {
        return this.heartBeatRate;
    }

    @NotNull
    public final String getHeartBeatMsg() {
        return this.heartBeatMsg;
    }
}
