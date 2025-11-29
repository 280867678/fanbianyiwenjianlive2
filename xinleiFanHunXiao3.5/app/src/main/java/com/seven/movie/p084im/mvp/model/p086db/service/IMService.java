package com.seven.movie.p084im.mvp.model.p086db.service;

import cn.droidlover.xrichtext.BaseImageLoader;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.p071im.bean.ChatInfo;
import com.seven.movie.p084im.mvp.model.p086db.IMDB;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0004J\u0006\u0010\u001c\u001a\u00020\u001aJ\u0006\u0010\u001d\u001a\u00020\u001aJ\b\u0010\u001e\u001a\u00020\u0007H\u0002J\u0006\u0010\u001f\u001a\u00020 J\u0006\u0010!\u001a\u00020\u0004J\u0006\u0010\"\u001a\u00020\u0004J\u0006\u0010#\u001a\u00020\u001aJ\u0010\u0010$\u001a\u00020\u001a2\b\u0010%\u001a\u0004\u0018\u00010\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R&\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006&"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/db/service/IMService;", "", "()V", "IM_TYPE_LOU_FENG", "", "IM_TYPE_NORMAL", "KEY_IM_RECOMMEND_CHAT", "", "WATCH_CHAT_MSG_TIMEOUT", "getWATCH_CHAT_MSG_TIMEOUT", "()I", "setWATCH_CHAT_MSG_TIMEOUT", "(I)V", "mChatInfo", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "getMChatInfo", "()Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "setMChatInfo", "(Lcom/seven/movie/commonservice/im/bean/ChatInfo;)V", "readNewMsgMap", "", "getReadNewMsgMap", "()Ljava/util/Map;", "setReadNewMsgMap", "(Ljava/util/Map;)V", "addReadMsgCount", "", "readCount", "cleanReadMsgMap", "clearIMData", "getRecommendChatId", "isRecommendChat", "", "readMsgCount", "readMsgMapKey", "readRecommendChat", "startChatWithAnyone", "chatInfo", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.model.db.service.IMService */
/* loaded from: classes13.dex */
public final class IMService {
    public static final int IM_TYPE_LOU_FENG = 2;
    public static final int IM_TYPE_NORMAL = 1;
    private static final String KEY_IM_RECOMMEND_CHAT = "key_im_recommend_chat";
    @Nullable
    private static ChatInfo mChatInfo;
    public static final IMService INSTANCE = new IMService();
    private static int WATCH_CHAT_MSG_TIMEOUT = BaseImageLoader.DEFAULT_HTTP_READ_TIMEOUT;
    @NotNull
    private static Map<Integer, Integer> readNewMsgMap = new LinkedHashMap();

    private IMService() {
    }

    public final int getWATCH_CHAT_MSG_TIMEOUT() {
        return WATCH_CHAT_MSG_TIMEOUT;
    }

    public final void setWATCH_CHAT_MSG_TIMEOUT(int i) {
        WATCH_CHAT_MSG_TIMEOUT = i;
    }

    @NotNull
    public final Map<Integer, Integer> getReadNewMsgMap() {
        return readNewMsgMap;
    }

    public final void setReadNewMsgMap(@NotNull Map<Integer, Integer> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        readNewMsgMap = map;
    }

    @Nullable
    public final ChatInfo getMChatInfo() {
        return mChatInfo;
    }

    public final void setMChatInfo(@Nullable ChatInfo chatInfo) {
        mChatInfo = chatInfo;
    }

    private final String getRecommendChatId() {
        StringBuilder sb = new StringBuilder();
        sb.append("key_im_recommend_chat_");
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        sb.append(sessionUser != null ? Integer.valueOf(sessionUser.getUserId()) : null);
        return sb.toString();
    }

    public final boolean isRecommendChat() {
        return SessionManager.getDefault().getCommonBoolCache(getRecommendChatId());
    }

    public final void readRecommendChat() {
        SessionManager.getDefault().putCommonCache(getRecommendChatId(), true);
    }

    public final void startChatWithAnyone(@Nullable ChatInfo chatInfo) {
        readNewMsgMap.clear();
        mChatInfo = chatInfo;
    }

    public final void addReadMsgCount(int i) {
        ChatInfo chatInfo = mChatInfo;
        readNewMsgMap.put(Integer.valueOf(chatInfo != null ? chatInfo.getOtherUid() : 0), Integer.valueOf(readMsgCount() + i));
    }

    public final int readMsgCount() {
        ChatInfo chatInfo = mChatInfo;
        Integer num = readNewMsgMap.get(Integer.valueOf(chatInfo != null ? chatInfo.getOtherUid() : 0));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int readMsgMapKey() {
        ChatInfo chatInfo = mChatInfo;
        if (chatInfo != null) {
            return chatInfo.getOtherUid();
        }
        return 0;
    }

    public final void cleanReadMsgMap() {
        readNewMsgMap.clear();
    }

    public final void clearIMData() {
        IMDB.INSTANCE.clean();
    }
}
