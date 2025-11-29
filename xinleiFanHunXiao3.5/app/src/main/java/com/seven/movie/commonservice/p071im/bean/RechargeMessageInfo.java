package com.seven.movie.commonservice.p071im.bean;

import androidx.core.app.NotificationCompat;
import com.seven.movie.commonservice.api.ApiConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\b\u0010\u0016\u001a\u00020\u0005H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0017"}, m104d2 = {"Lcom/seven/movie/commonservice/im/bean/RechargeMessageInfo;", "", NotificationCompat.CATEGORY_EVENT, "", "param", "", "(ILjava/lang/String;)V", "getEvent", "()I", "setEvent", "(I)V", "getParam", "()Ljava/lang/String;", "setParam", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", ApiConstant.SEARCH_RESULT.OTHER, "hashCode", "toString", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.commonservice.im.bean.RechargeMessageInfo */
/* loaded from: classes10.dex */
public final class RechargeMessageInfo {
    private int event;
    @NotNull
    private String param;

    public static /* synthetic */ RechargeMessageInfo copy$default(RechargeMessageInfo rechargeMessageInfo, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = rechargeMessageInfo.event;
        }
        if ((i2 & 2) != 0) {
            str = rechargeMessageInfo.param;
        }
        return rechargeMessageInfo.copy(i, str);
    }

    public final int component1() {
        return this.event;
    }

    @NotNull
    public final String component2() {
        return this.param;
    }

    @NotNull
    public final RechargeMessageInfo copy(int i, @NotNull String param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return new RechargeMessageInfo(i, param);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RechargeMessageInfo)) {
            return false;
        }
        RechargeMessageInfo rechargeMessageInfo = (RechargeMessageInfo) obj;
        return this.event == rechargeMessageInfo.event && Intrinsics.areEqual(this.param, rechargeMessageInfo.param);
    }

    public int hashCode() {
        int i = this.event * 31;
        String str = this.param;
        return i + (str != null ? str.hashCode() : 0);
    }

    public RechargeMessageInfo(int i, @NotNull String param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.event = i;
        this.param = param;
    }

    public final int getEvent() {
        return this.event;
    }

    public final void setEvent(int i) {
        this.event = i;
    }

    @NotNull
    public final String getParam() {
        return this.param;
    }

    public final void setParam(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.param = str;
    }

    @NotNull
    public String toString() {
        return super.toString();
    }
}
