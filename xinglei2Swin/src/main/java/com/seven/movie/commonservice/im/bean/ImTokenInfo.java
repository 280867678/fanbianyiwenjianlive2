package com.seven.movie.commonservice.im.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f¨\u0006 "}, d2 = {"Lcom/seven/movie/commonservice/im/bean/ImTokenInfo;", "", "tcpHost", "", "token", "userId", "", "wsHost", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getTcpHost", "()Ljava/lang/String;", "setTcpHost", "(Ljava/lang/String;)V", "getToken", "setToken", "getUserId", "()J", "setUserId", "(J)V", "getWsHost", "setWsHost", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class ImTokenInfo {
    @Nullable
    private String tcpHost;
    @Nullable
    private String token;
    private long userId;
    @Nullable
    private String wsHost;

    public static /* synthetic */ ImTokenInfo copy$default(ImTokenInfo imTokenInfo, String str, String str2, long j, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = imTokenInfo.tcpHost;
        }
        if ((i & 2) != 0) {
            str2 = imTokenInfo.token;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            j = imTokenInfo.userId;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            str3 = imTokenInfo.wsHost;
        }
        return imTokenInfo.copy(str, str4, j2, str3);
    }

    @Nullable
    public final String component1() {
        return this.tcpHost;
    }

    @Nullable
    public final String component2() {
        return this.token;
    }

    public final long component3() {
        return this.userId;
    }

    @Nullable
    public final String component4() {
        return this.wsHost;
    }

    @NotNull
    public final ImTokenInfo copy(@Nullable String str, @Nullable String str2, long j, @Nullable String str3) {
        return new ImTokenInfo(str, str2, j, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof ImTokenInfo) {
                ImTokenInfo imTokenInfo = (ImTokenInfo) obj;
                if (Intrinsics.areEqual(this.tcpHost, imTokenInfo.tcpHost) && Intrinsics.areEqual(this.token, imTokenInfo.token) && this.userId == imTokenInfo.userId && Intrinsics.areEqual(this.wsHost, imTokenInfo.wsHost)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.tcpHost;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.token;
        hashCode = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        long j = this.userId;
        hashCode = (hashCode + ((int) (j ^ (j >>> 32)))) * 31;
        str2 = this.wsHost;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ImTokenInfo(tcpHost=");
        stringBuilder.append(this.tcpHost);
        stringBuilder.append(", token=");
        stringBuilder.append(this.token);
        stringBuilder.append(", userId=");
        stringBuilder.append(this.userId);
        stringBuilder.append(", wsHost=");
        stringBuilder.append(this.wsHost);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public ImTokenInfo(@Nullable String str, @Nullable String str2, long j, @Nullable String str3) {
        this.tcpHost = str;
        this.token = str2;
        this.userId = j;
        this.wsHost = str3;
    }

    @Nullable
    public final String getTcpHost() {
        return this.tcpHost;
    }

    public final void setTcpHost(@Nullable String str) {
        this.tcpHost = str;
    }

    @Nullable
    public final String getToken() {
        return this.token;
    }

    public final void setToken(@Nullable String str) {
        this.token = str;
    }

    public final long getUserId() {
        return this.userId;
    }

    public final void setUserId(long j) {
        this.userId = j;
    }

    public /* synthetic */ ImTokenInfo(String str, String str2, long j, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != null ? null : str, (i & 2) != null ? null : str2, j, (i & 8) != null ? null : str3);
    }

    @Nullable
    public final String getWsHost() {
        return this.wsHost;
    }

    public final void setWsHost(@Nullable String str) {
        this.wsHost = str;
    }
}
