package com.seven.movie.user.mvp.model.entity.req;

import com.seven.movie.commonservice.api.ApiConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0017"}, m104d2 = {"Lcom/seven/movie/user/mvp/model/entity/req/UpLoginReq;", "", "status", "", "upToken", "", "(ILjava/lang/String;)V", "getStatus", "()I", "setStatus", "(I)V", "getUpToken", "()Ljava/lang/String;", "setUpToken", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", ApiConstant.SEARCH_RESULT.OTHER, "hashCode", "toString", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class UpLoginReq {
    private int status;
    @NotNull
    private String upToken;

    public static /* synthetic */ UpLoginReq copy$default(UpLoginReq upLoginReq, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = upLoginReq.status;
        }
        if ((i2 & 2) != 0) {
            str = upLoginReq.upToken;
        }
        return upLoginReq.copy(i, str);
    }

    public final int component1() {
        return this.status;
    }

    @NotNull
    public final String component2() {
        return this.upToken;
    }

    @NotNull
    public final UpLoginReq copy(int i, @NotNull String upToken) {
        Intrinsics.checkNotNullParameter(upToken, "upToken");
        return new UpLoginReq(i, upToken);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpLoginReq)) {
            return false;
        }
        UpLoginReq upLoginReq = (UpLoginReq) obj;
        return this.status == upLoginReq.status && Intrinsics.areEqual(this.upToken, upLoginReq.upToken);
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.status).hashCode();
        int i = hashCode * 31;
        String str = this.upToken;
        return i + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UpLoginReq(status=" + this.status + ", upToken=" + this.upToken + ")";
    }

    public UpLoginReq(int i, @NotNull String upToken) {
        Intrinsics.checkNotNullParameter(upToken, "upToken");
        this.status = i;
        this.upToken = upToken;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    @NotNull
    public final String getUpToken() {
        return this.upToken;
    }

    public final void setUpToken(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.upToken = str;
    }
}
