package com.seven.movie.commonservice.pay.bean.rep;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b¨\u0006\u0012"}, m104d2 = {"Lcom/seven/movie/commonservice/pay/bean/rep/AgentConfigp;", "", "()V", "maxRate", "", "getMaxRate", "()Ljava/lang/String;", "setMaxRate", "(Ljava/lang/String;)V", "openAgent", "", "getOpenAgent", "()Z", "setOpenAgent", "(Z)V", "totalIncome", "getTotalIncome", "setTotalIncome", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class AgentConfigp {
    private boolean openAgent;
    @NotNull
    private String maxRate = "0%";
    @NotNull
    private String totalIncome = "0.00";

    @NotNull
    public final String getMaxRate() {
        return this.maxRate;
    }

    public final void setMaxRate(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.maxRate = str;
    }

    public final boolean getOpenAgent() {
        return this.openAgent;
    }

    public final void setOpenAgent(boolean z) {
        this.openAgent = z;
    }

    @NotNull
    public final String getTotalIncome() {
        return this.totalIncome;
    }

    public final void setTotalIncome(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.totalIncome = str;
    }
}
