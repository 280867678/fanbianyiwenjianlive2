package com.seven.movie.commonservice.user.bean;

import com.luck.picture.lib.config.PictureConfig;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001d¨\u0006!"}, m104d2 = {"Lcom/seven/movie/commonservice/user/bean/OrderJcPaymentq;", "", "()V", "appFlag", "", "getAppFlag", "()Ljava/lang/String;", "setAppFlag", "(Ljava/lang/String;)V", "appUserId", "getAppUserId", "setAppUserId", "clientApiKey", "getClientApiKey", "setClientApiKey", "clientSecretKey", "getClientSecretKey", "setClientSecretKey", "createTimeBegin", "getCreateTimeBegin", "setCreateTimeBegin", "createTimeEnd", "getCreateTimeEnd", "setCreateTimeEnd", PictureConfig.EXTRA_PAGE, "", "getPage", "()I", "setPage", "(I)V", "size", "getSize", "setSize", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class OrderJcPaymentq {
    @Nullable
    private String appFlag;
    @Nullable
    private String appUserId;
    @Nullable
    private String clientApiKey;
    @Nullable
    private String clientSecretKey;
    @Nullable
    private String createTimeBegin;
    @Nullable
    private String createTimeEnd;
    private int page;
    private int size = 10;

    public final int getPage() {
        return this.page;
    }

    public final void setPage(int i) {
        this.page = i;
    }

    public final int getSize() {
        return this.size;
    }

    public final void setSize(int i) {
        this.size = i;
    }

    @Nullable
    public final String getAppUserId() {
        return this.appUserId;
    }

    public final void setAppUserId(@Nullable String str) {
        this.appUserId = str;
    }

    @Nullable
    public final String getAppFlag() {
        return this.appFlag;
    }

    public final void setAppFlag(@Nullable String str) {
        this.appFlag = str;
    }

    @Nullable
    public final String getClientApiKey() {
        return this.clientApiKey;
    }

    public final void setClientApiKey(@Nullable String str) {
        this.clientApiKey = str;
    }

    @Nullable
    public final String getClientSecretKey() {
        return this.clientSecretKey;
    }

    public final void setClientSecretKey(@Nullable String str) {
        this.clientSecretKey = str;
    }

    @Nullable
    public final String getCreateTimeBegin() {
        return this.createTimeBegin;
    }

    public final void setCreateTimeBegin(@Nullable String str) {
        this.createTimeBegin = str;
    }

    @Nullable
    public final String getCreateTimeEnd() {
        return this.createTimeEnd;
    }

    public final void setCreateTimeEnd(@Nullable String str) {
        this.createTimeEnd = str;
    }
}
