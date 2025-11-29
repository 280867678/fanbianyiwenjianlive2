package com.seven.movie.p084im.mvp.model.entity.req;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/entity/req/UserReq;", "", "()V", "block", "", "getBlock", "()Ljava/lang/Boolean;", "setBlock", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "otherUid", "", "getOtherUid", "()Ljava/lang/Integer;", "setOtherUid", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.model.entity.req.UserReq */
/* loaded from: classes13.dex */
public final class UserReq {
    @Nullable
    private Boolean block;
    @Nullable
    private Integer otherUid;

    @Nullable
    public final Integer getOtherUid() {
        return this.otherUid;
    }

    public final void setOtherUid(@Nullable Integer num) {
        this.otherUid = num;
    }

    @Nullable
    public final Boolean getBlock() {
        return this.block;
    }

    public final void setBlock(@Nullable Boolean bool) {
        this.block = bool;
    }
}
