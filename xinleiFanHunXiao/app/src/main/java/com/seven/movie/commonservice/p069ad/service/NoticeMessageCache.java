package com.seven.movie.commonservice.p069ad.service;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.p071im.bean.NoticeInfo;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0014\u0010\u0005\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nJ\u0006\u0010\u000b\u001a\u00020\u0006J\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m231d2 = {"Lcom/seven/movie/commonservice/ad/service/NoticeMessageCache;", "", "()V", "KEY_NOTICE_MESSAGE", "", "cacheNotice", "", "noticeInfo", "Lcom/seven/movie/commonservice/im/bean/NoticeInfo;", "noticeInfolist", "", "clearNoticeInfo", "getNoticeInfo", "Ljava/util/LinkedList;", "CommonService_release"}, m230k = 1, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.commonservice.ad.service.NoticeMessageCache */
/* loaded from: classes10.dex */
public final class NoticeMessageCache {
    public static final NoticeMessageCache INSTANCE = new NoticeMessageCache();
    private static final String KEY_NOTICE_MESSAGE = "key_notice_message";

    private NoticeMessageCache() {
    }

    public final void cacheNotice(@NotNull NoticeInfo noticeInfo) {
        Intrinsics.checkNotNullParameter(noticeInfo, "noticeInfo");
        LinkedList<NoticeInfo> noticeInfo2 = getNoticeInfo();
        noticeInfo2.add(noticeInfo);
        SessionManager.getDefault().putApiCache(KEY_NOTICE_MESSAGE, new Gson().toJson(noticeInfo2));
    }

    @NotNull
    public final LinkedList<NoticeInfo> getNoticeInfo() {
        LinkedList<NoticeInfo> linkedList = (LinkedList) new Gson().fromJson(SessionManager.getDefault().getCommonCache(KEY_NOTICE_MESSAGE), new TypeToken<LinkedList<NoticeInfo>>() { // from class: com.seven.movie.commonservice.ad.service.NoticeMessageCache$getNoticeInfo$noticeInfos$1
        }.getType());
        return (linkedList == null || linkedList.isEmpty()) ? new LinkedList<>() : linkedList;
    }

    public final void clearNoticeInfo() {
        SessionManager.getDefault().clearCommonKey(KEY_NOTICE_MESSAGE);
    }

    public final void cacheNotice(@NotNull List<NoticeInfo> noticeInfolist) {
        Intrinsics.checkNotNullParameter(noticeInfolist, "noticeInfolist");
        for (NoticeInfo noticeInfo : noticeInfolist) {
            INSTANCE.cacheNotice(noticeInfo);
        }
    }
}
