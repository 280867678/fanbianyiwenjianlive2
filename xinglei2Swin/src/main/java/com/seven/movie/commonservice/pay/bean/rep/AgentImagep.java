package com.seven.movie.commonservice.pay.bean.rep;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/seven/movie/commonservice/pay/bean/rep/AgentImagep;", "", "()V", "agentLevelImage", "", "getAgentLevelImage", "()Ljava/lang/String;", "setAgentLevelImage", "(Ljava/lang/String;)V", "differentialImage", "getDifferentialImage", "setDifferentialImage", "incomeImage", "getIncomeImage", "setIncomeImage", "pt", "getPt", "setPt", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class AgentImagep {
    @NotNull
    private String agentLevelImage;
    @NotNull
    private String differentialImage;
    @NotNull
    private String incomeImage;
    @NotNull
    private String pt;

    public AgentImagep() {
        String str = "";
        this.agentLevelImage = str;
        this.differentialImage = str;
        this.incomeImage = str;
        this.pt = str;
    }

    @NotNull
    public final String getAgentLevelImage() {
        return this.agentLevelImage;
    }

    public final void setAgentLevelImage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.agentLevelImage = str;
    }

    @NotNull
    public final String getDifferentialImage() {
        return this.differentialImage;
    }

    public final void setDifferentialImage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.differentialImage = str;
    }

    @NotNull
    public final String getIncomeImage() {
        return this.incomeImage;
    }

    public final void setIncomeImage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.incomeImage = str;
    }

    @NotNull
    public final String getPt() {
        return this.pt;
    }

    public final void setPt(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pt = str;
    }
}
