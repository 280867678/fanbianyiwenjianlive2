package com.seven.movie.p084im.mvp.model.entity.req;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u000e¨\u0006\u0016"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/entity/req/ChatReq;", "", "()V", "chatId", "", "getChatId", "()Ljava/lang/String;", "setChatId", "(Ljava/lang/String;)V", "maxMsgId", "", "getMaxMsgId", "()Ljava/lang/Integer;", "setMaxMsgId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "minMsgId", "getMinMsgId", "setMinMsgId", "otherUid", "getOtherUid", "setOtherUid", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.model.entity.req.ChatReq */
/* loaded from: classes13.dex */
public final class ChatReq {
    @Nullable
    private String chatId;
    @Nullable
    private Integer maxMsgId;
    @Nullable
    private Integer minMsgId;
    @Nullable
    private Integer otherUid;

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

    @Nullable
    public final Integer getOtherUid() {
        return this.otherUid;
    }

    public final void setOtherUid(@Nullable Integer num) {
        this.otherUid = num;
    }

    @Nullable
    public final String getChatId() {
        return this.chatId;
    }

    public final void setChatId(@Nullable String str) {
        this.chatId = str;
    }
}
