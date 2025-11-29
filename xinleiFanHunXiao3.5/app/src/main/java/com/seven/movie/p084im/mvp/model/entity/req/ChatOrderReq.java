package com.seven.movie.p084im.mvp.model.entity.req;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/entity/req/ChatOrderReq;", "", "()V", "maxMsgId", "", "getMaxMsgId", "()Ljava/lang/Integer;", "setMaxMsgId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "minMsgId", "getMinMsgId", "setMinMsgId", "workCode", "", "getWorkCode", "()Ljava/lang/String;", "setWorkCode", "(Ljava/lang/String;)V", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.model.entity.req.ChatOrderReq */
/* loaded from: classes13.dex */
public final class ChatOrderReq {
    @Nullable
    private Integer maxMsgId;
    @Nullable
    private Integer minMsgId;
    @NotNull
    private String workCode = "";

    @Nullable
    public final Integer getMaxMsgId() {
        return this.maxMsgId;
    }

    public final void setMaxMsgId(@Nullable Integer num) {
        this.maxMsgId = num;
    }

    @Nullable
    public final Integer getMinMsgId() {
        return this.minMsgId;
    }

    public final void setMinMsgId(@Nullable Integer num) {
        this.minMsgId = num;
    }

    @NotNull
    public final String getWorkCode() {
        return this.workCode;
    }

    public final void setWorkCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.workCode = str;
    }
}
