package com.seven.movie.p084im.mvp.model.entity.req;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/entity/req/MsgReadReq;", "", "()V", "chatId", "", "getChatId", "()Ljava/lang/String;", "setChatId", "(Ljava/lang/String;)V", "idList", "", "", "getIdList", "()Ljava/util/List;", "setIdList", "(Ljava/util/List;)V", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.model.entity.req.MsgReadReq */
/* loaded from: classes13.dex */
public final class MsgReadReq {
    @Nullable
    private String chatId;
    @Nullable
    private List<Integer> idList;

    @Nullable
    public final String getChatId() {
        return this.chatId;
    }

    public final void setChatId(@Nullable String str) {
        this.chatId = str;
    }

    @Nullable
    public final List<Integer> getIdList() {
        return this.idList;
    }

    public final void setIdList(@Nullable List<Integer> list) {
        this.idList = list;
    }
}
