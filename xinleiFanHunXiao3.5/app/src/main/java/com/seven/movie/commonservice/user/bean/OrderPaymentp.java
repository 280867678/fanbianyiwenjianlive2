package com.seven.movie.commonservice.user.bean;

import com.seven.movie.commonservice.utils.MoneyUtils;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0018\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010!\u001a\u0004\u0018\u00010\u0004R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001a\u0010\u0018\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001a\u0010\u001e\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\f\"\u0004\b \u0010\u000e¨\u0006\""}, m104d2 = {"Lcom/seven/movie/commonservice/user/bean/OrderPaymentp;", "", "()V", "agentNickname", "", "getAgentNickname", "()Ljava/lang/String;", "setAgentNickname", "(Ljava/lang/String;)V", "amount", "", "getAmount", "()I", "setAmount", "(I)V", "createTime", "getCreateTime", "setCreateTime", "endTime", "getEndTime", "setEndTime", "id", "getId", "setId", "payAmount", "getPayAmount", "setPayAmount", "skuName", "getSkuName", "setSkuName", "status", "getStatus", "setStatus", "getRealTradeAmount", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class OrderPaymentp {
    @Nullable
    private String agentNickname;
    private int amount;
    @Nullable
    private String createTime;
    @Nullable
    private String endTime;
    @Nullable

    /* renamed from: id */
    private String f1964id;
    private int payAmount;
    @Nullable
    private String skuName;
    private int status;

    @Nullable
    public final String getId() {
        return this.f1964id;
    }

    public final void setId(@Nullable String str) {
        this.f1964id = str;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    @Nullable
    public final String getCreateTime() {
        return this.createTime;
    }

    public final void setCreateTime(@Nullable String str) {
        this.createTime = str;
    }

    @Nullable
    public final String getEndTime() {
        return this.endTime;
    }

    public final void setEndTime(@Nullable String str) {
        this.endTime = str;
    }

    public final int getPayAmount() {
        return this.payAmount;
    }

    public final void setPayAmount(int i) {
        this.payAmount = i;
    }

    public final int getAmount() {
        return this.amount;
    }

    public final void setAmount(int i) {
        this.amount = i;
    }

    @Nullable
    public final String getSkuName() {
        return this.skuName;
    }

    public final void setSkuName(@Nullable String str) {
        this.skuName = str;
    }

    @Nullable
    public final String getAgentNickname() {
        return this.agentNickname;
    }

    public final void setAgentNickname(@Nullable String str) {
        this.agentNickname = str;
    }

    @Nullable
    public final String getRealTradeAmount() {
        return MoneyUtils.getRealMoneyCent(this.amount);
    }
}
