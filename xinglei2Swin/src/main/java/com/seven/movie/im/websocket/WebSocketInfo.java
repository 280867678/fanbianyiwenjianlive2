package com.seven.movie.im.websocket;

import defpackage.C$r8$java8methods$utility$Integer$hashCode$II;
import defpackage.C$r8$java8methods$utility$Long$hashCode$IJ;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/seven/movie/im/websocket/WebSocketInfo;", "", "serverUri", "", "connectTimeout", "", "heartBeatRate", "", "heartBeatMsg", "(Ljava/lang/String;IJLjava/lang/String;)V", "getConnectTimeout", "()I", "getHeartBeatMsg", "()Ljava/lang/String;", "getHeartBeatRate", "()J", "getServerUri", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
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
    public final WebSocketInfo copy(@NotNull String str, int i, long j, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "serverUri");
        Intrinsics.checkNotNullParameter(str2, "heartBeatMsg");
        return new WebSocketInfo(str, i, j, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof WebSocketInfo) {
                WebSocketInfo webSocketInfo = (WebSocketInfo) obj;
                if (Intrinsics.areEqual(this.serverUri, webSocketInfo.serverUri) && this.connectTimeout == webSocketInfo.connectTimeout && this.heartBeatRate == webSocketInfo.heartBeatRate && Intrinsics.areEqual(this.heartBeatMsg, webSocketInfo.heartBeatMsg)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.serverUri;
        int i = 0;
        int hashCode = (((((str != null ? str.hashCode() : 0) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.connectTimeout)) * 31) + C$r8$java8methods$utility$Long$hashCode$IJ.hashCode(this.heartBeatRate)) * 31;
        String str2 = this.heartBeatMsg;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("WebSocketInfo(serverUri=");
        stringBuilder.append(this.serverUri);
        stringBuilder.append(", connectTimeout=");
        stringBuilder.append(this.connectTimeout);
        stringBuilder.append(", heartBeatRate=");
        stringBuilder.append(this.heartBeatRate);
        stringBuilder.append(", heartBeatMsg=");
        stringBuilder.append(this.heartBeatMsg);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public WebSocketInfo(@NotNull String str, int i, long j, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "serverUri");
        Intrinsics.checkNotNullParameter(str2, "heartBeatMsg");
        this.serverUri = str;
        this.connectTimeout = i;
        this.heartBeatRate = j;
        this.heartBeatMsg = str2;
    }

    @NotNull
    public final String getServerUri() {
        return this.serverUri;
    }

    public final int getConnectTimeout() {
        return this.connectTimeout;
    }

    public /* synthetic */ WebSocketInfo(String str, int i, long j, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        int i3 = (i2 & 2) != null ? 10000 : i;
        if ((i2 & 4) != 0) {
            j = 10000;
        }
        this(str, i3, j, str2);
    }

    public final long getHeartBeatRate() {
        return this.heartBeatRate;
    }

    @NotNull
    public final String getHeartBeatMsg() {
        return this.heartBeatMsg;
    }
}
