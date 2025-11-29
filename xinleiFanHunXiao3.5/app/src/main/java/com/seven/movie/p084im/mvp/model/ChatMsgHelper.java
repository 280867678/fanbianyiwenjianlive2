package com.seven.movie.p084im.mvp.model;

import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commonservice.p071im.bean.ChatInfo;
import com.seven.movie.p084im.mvp.model.entity.req.MsgInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bJ\u0016\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\u00020\u00062\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\bJ\u0016\u0010\u0011\u001a\u00020\u00062\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\bJ\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\b¨\u0006\u0013"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/ChatMsgHelper;", "", "()V", "compareMsgInfoTime", "", "newMsgTime", "", "chatInfoEdits", "", "Lcom/seven/movie/common/mvp/model/entity/HEditBean;", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "filterChatId", "chatId", "msgId", "Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo;", "getFilterMaxMsgId", "msgInfos", "getFilterMinMsgId", "getFilterNoReadMsgIds", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.model.ChatMsgHelper */
/* loaded from: classes13.dex */
public final class ChatMsgHelper {
    public final boolean filterChatId(int i, @NotNull MsgInfo msgId) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        return msgId.getFromUid() == i;
    }

    @Nullable
    public final List<Integer> getFilterNoReadMsgIds(@Nullable List<MsgInfo> list) {
        int collectionSizeOrDefault;
        List<Integer> mutableList;
        if (list == null) {
            return null;
        }
        ArrayList<MsgInfo> arrayList = new ArrayList();
        for (Object obj : list) {
            if (((MsgInfo) obj).readFlag() == 0) {
                arrayList.add(obj);
            }
        }
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        for (MsgInfo msgInfo : arrayList) {
            arrayList2.add(Integer.valueOf(msgInfo.getMsgId()));
        }
        mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        return mutableList;
    }

    public final int getFilterMaxMsgId(@Nullable List<MsgInfo> list) {
        MsgInfo msgInfo = null;
        Object obj = null;
        if (list != null) {
            Iterator<T> it2 = list.iterator();
            if (it2.hasNext()) {
                obj = it2.next();
                if (it2.hasNext()) {
                    int msgId = ((MsgInfo) obj).getMsgId();
                    do {
                        Object next = it2.next();
                        int msgId2 = ((MsgInfo) next).getMsgId();
                        if (msgId < msgId2) {
                            obj = next;
                            msgId = msgId2;
                        }
                    } while (it2.hasNext());
                }
            }
            msgInfo = (MsgInfo) obj;
        }
        if (msgInfo != null) {
            return msgInfo.getMsgId();
        }
        return 0;
    }

    public final int getFilterMinMsgId(@Nullable List<MsgInfo> list) {
        ArrayList arrayList;
        MsgInfo msgInfo = null;
        Object obj = null;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((MsgInfo) obj2).getMsgId() > 0) {
                    arrayList.add(obj2);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                obj = it2.next();
                if (it2.hasNext()) {
                    int msgId = ((MsgInfo) obj).getMsgId();
                    do {
                        Object next = it2.next();
                        int msgId2 = ((MsgInfo) next).getMsgId();
                        if (msgId > msgId2) {
                            obj = next;
                            msgId = msgId2;
                        }
                    } while (it2.hasNext());
                }
            }
            msgInfo = (MsgInfo) obj;
        }
        if (msgInfo != null) {
            return msgInfo.getMsgId();
        }
        return 0;
    }

    public final boolean compareMsgInfoTime(int i, @NotNull List<HEditBean<ChatInfo>> chatInfoEdits) {
        Object obj;
        ChatInfo chatInfo;
        Intrinsics.checkNotNullParameter(chatInfoEdits, "chatInfoEdits");
        if (i == 0) {
            return false;
        }
        Iterator<T> it2 = chatInfoEdits.iterator();
        long j = 0;
        if (!it2.hasNext()) {
            obj = null;
        } else {
            obj = it2.next();
            if (it2.hasNext()) {
                ChatInfo chatInfo2 = (ChatInfo) ((HEditBean) obj).getData();
                long lastMsgTime = chatInfo2 != null ? chatInfo2.getLastMsgTime() : 0L;
                do {
                    Object next = it2.next();
                    ChatInfo chatInfo3 = (ChatInfo) ((HEditBean) next).getData();
                    long lastMsgTime2 = chatInfo3 != null ? chatInfo3.getLastMsgTime() : 0L;
                    if (lastMsgTime < lastMsgTime2) {
                        obj = next;
                        lastMsgTime = lastMsgTime2;
                    }
                } while (it2.hasNext());
            }
        }
        HEditBean hEditBean = (HEditBean) obj;
        if (!(hEditBean == null || (chatInfo = (ChatInfo) hEditBean.getData()) == null)) {
            j = chatInfo.getLastMsgTime();
        }
        return ((long) i) > j;
    }
}
