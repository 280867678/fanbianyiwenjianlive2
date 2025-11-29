package com.seven.movie.p084im.mvp.model.entity.req;

import com.facebook.common.util.UriUtil;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/entity/req/SendMsgReq;", "", "()V", UriUtil.LOCAL_CONTENT_SCHEME, "", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "seq", "", "getSeq", "()Ljava/lang/Long;", "setSeq", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "toUid", "", "getToUid", "()Ljava/lang/Integer;", "setToUid", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.model.entity.req.SendMsgReq */
/* loaded from: classes13.dex */
public final class SendMsgReq {
    @Nullable
    private String content;
    @Nullable
    private Long seq;
    @Nullable
    private Integer toUid;

    @Nullable
    public final String getContent() {
        return this.content;
    }

    public final void setContent(@Nullable String str) {
        this.content = str;
    }

    @Nullable
    public final Long getSeq() {
        return this.seq;
    }

    public final void setSeq(@Nullable Long l) {
        this.seq = l;
    }

    @Nullable
    public final Integer getToUid() {
        return this.toUid;
    }

    public final void setToUid(@Nullable Integer num) {
        this.toUid = num;
    }
}
