package com.seven.movie.im.mvp.model;

import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commonservice.im.bean.ChatInfo;
import com.seven.movie.im.mvp.model.entity.rep.MsgOrderInfo;
import com.seven.movie.im.mvp.model.entity.req.MsgInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bJ\u0016\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\u00020\u00062\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\bJ\u0016\u0010\u0012\u001a\u00020\u00062\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\bJ\u000e\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0011J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\b¨\u0006\u0017"}, d2 = {"Lcom/seven/movie/im/mvp/model/ChatOrderMsgHelper;", "", "()V", "compareMsgInfoTime", "", "newMsgTime", "", "chatInfoEdits", "", "Lcom/seven/movie/common/mvp/model/entity/HEditBean;", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "filterChatId", "chatId", "msgId", "Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo;", "getFilterMaxMsgId", "msgInfos", "Lcom/seven/movie/im/mvp/model/entity/rep/MsgOrderInfo;", "getFilterMinMsgId", "msgOrderInfo2MsgInfo", "msgOrderInfo", "orderInfoList2MsgInfoLit", "msgOrderInfoList", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatOrderMsgHelper {
    public final boolean filterChatId(int i, @NotNull MsgInfo msgInfo) {
        Intrinsics.checkNotNullParameter(msgInfo, "msgId");
        return msgInfo.getFromUid() == i;
    }

    @NotNull
    public final MsgInfo msgOrderInfo2MsgInfo(@NotNull MsgOrderInfo msgOrderInfo) {
        Intrinsics.checkNotNullParameter(msgOrderInfo, "msgOrderInfo");
        return msgOrderInfo.toMsgInfo();
    }

    @NotNull
    public final List<MsgInfo> orderInfoList2MsgInfoLit(@Nullable List<MsgOrderInfo> list) {
        List<MsgInfo> arrayList = new ArrayList();
        if (list != null) {
            for (MsgOrderInfo toMsgInfo : list) {
                arrayList.add(toMsgInfo.toMsgInfo());
            }
        }
        return arrayList;
    }

    public final int getFilterMaxMsgId(@Nullable List<MsgOrderInfo> list) {
        MsgOrderInfo msgOrderInfo = null;
        if (list != null) {
            Object next;
            list = list.iterator();
            if (list.hasNext()) {
                next = list.next();
                if (list.hasNext()) {
                    int msgId = ((MsgOrderInfo) next).getMsgId();
                    do {
                        Object next2 = list.next();
                        int msgId2 = ((MsgOrderInfo) next2).getMsgId();
                        if (msgId < msgId2) {
                            next = next2;
                            msgId = msgId2;
                        }
                    } while (list.hasNext());
                }
            }
            msgOrderInfo = (MsgOrderInfo) next;
        }
        return msgOrderInfo != null ? msgOrderInfo.getMsgId() : null;
    }

    public final int getFilterMinMsgId(@Nullable List<MsgOrderInfo> list) {
        Iterable arrayList;
        Object next;
        MsgOrderInfo msgOrderInfo = null;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object next2 : list) {
                if ((((MsgOrderInfo) next2).getMsgId() > 0 ? 1 : null) != null) {
                    arrayList.add(next2);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            Object next3;
            list = arrayList.iterator();
            if (list.hasNext()) {
                next3 = list.next();
                if (list.hasNext()) {
                    int msgId = ((MsgOrderInfo) next3).getMsgId();
                    do {
                        next2 = list.next();
                        int msgId2 = ((MsgOrderInfo) next2).getMsgId();
                        if (msgId > msgId2) {
                            next3 = next2;
                            msgId = msgId2;
                        }
                    } while (list.hasNext());
                }
            }
            msgOrderInfo = (MsgOrderInfo) next3;
        }
        if (msgOrderInfo != null) {
            return msgOrderInfo.getMsgId();
        }
        return 0;
    }

    public final boolean compareMsgInfoTime(int i, @NotNull List<HEditBean<ChatInfo>> list) {
        Intrinsics.checkNotNullParameter(list, "chatInfoEdits");
        boolean z = false;
        if (i == 0) {
            return false;
        }
        Object next;
        list = list.iterator();
        long j = 0;
        if (list.hasNext()) {
            next = list.next();
            if (list.hasNext()) {
                ChatInfo chatInfo = (ChatInfo) ((HEditBean) next).getData();
                long lastMsgTime = chatInfo != null ? chatInfo.getLastMsgTime() : 0;
                do {
                    Object next2 = list.next();
                    ChatInfo chatInfo2 = (ChatInfo) ((HEditBean) next2).getData();
                    long lastMsgTime2 = chatInfo2 != null ? chatInfo2.getLastMsgTime() : 0;
                    if (lastMsgTime < lastMsgTime2) {
                        next = next2;
                        lastMsgTime = lastMsgTime2;
                    }
                } while (list.hasNext());
            }
        } else {
            next = null;
        }
        HEditBean hEditBean = (HEditBean) next;
        if (hEditBean != null) {
            ChatInfo chatInfo3 = (ChatInfo) hEditBean.getData();
            if (chatInfo3 != null) {
                j = chatInfo3.getLastMsgTime();
            }
        }
        if (((long) i) > j) {
            z = true;
        }
        return z;
    }
}
