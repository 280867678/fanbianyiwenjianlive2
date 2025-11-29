package com.seven.movie.p084im.mvp.model.entity.rep;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R$\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/entity/rep/EnterChatOrder;", "", "()V", "lastMsgList", "", "Lcom/seven/movie/im/mvp/model/entity/rep/MsgOrderInfo;", "getLastMsgList", "()Ljava/util/List;", "setLastMsgList", "(Ljava/util/List;)V", "orderVo", "Lcom/seven/movie/im/mvp/model/entity/rep/IMOrderInfo;", "getOrderVo", "()Lcom/seven/movie/im/mvp/model/entity/rep/IMOrderInfo;", "setOrderVo", "(Lcom/seven/movie/im/mvp/model/entity/rep/IMOrderInfo;)V", "workCode", "", "getWorkCode", "()Ljava/lang/String;", "setWorkCode", "(Ljava/lang/String;)V", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.model.entity.rep.EnterChatOrder */
/* loaded from: classes13.dex */
public final class EnterChatOrder {
    @Nullable
    private List<MsgOrderInfo> lastMsgList;
    @Nullable
    private IMOrderInfo orderVo;
    @NotNull
    private String workCode = "";

    public final void setLastMsgList(@Nullable List<MsgOrderInfo> list) {
        this.lastMsgList = list;
    }

    @Nullable
    public final List<MsgOrderInfo> getLastMsgList() {
        List<MsgOrderInfo> list = this.lastMsgList;
        if (list != null) {
            for (MsgOrderInfo msgOrderInfo : list) {
                msgOrderInfo.setWorkCode(this.workCode);
            }
        }
        return this.lastMsgList;
    }

    @Nullable
    public final IMOrderInfo getOrderVo() {
        return this.orderVo;
    }

    public final void setOrderVo(@Nullable IMOrderInfo iMOrderInfo) {
        this.orderVo = iMOrderInfo;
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
