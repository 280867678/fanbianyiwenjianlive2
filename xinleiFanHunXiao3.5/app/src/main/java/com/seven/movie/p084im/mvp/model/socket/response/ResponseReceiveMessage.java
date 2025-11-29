package com.seven.movie.p084im.mvp.model.socket.response;

import android.app.Activity;
import android.text.TextUtils;
import com.common.use.util.StringUtils;
import com.facebook.imagepipeline.producers.HttpUrlConnectionNetworkFetcher;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.commonservice.p069ad.service.NoticeMessageCache;
import com.seven.movie.commonservice.p071im.bean.NoticeInfo;
import com.seven.movie.commonservice.p071im.bean.SendMessageInfo;
import com.seven.movie.commonservice.p071im.bean.SocketMessageInfo;
import com.seven.movie.p084im.C4615R;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;
import timber.log.Timber;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J.\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fJ\u0010\u0010\u0010\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0013"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/socket/response/ResponseReceiveMessage;", "", "()V", "KEY_LF_MESSAGE_TIME", "", "getKEY_LF_MESSAGE_TIME", "()Ljava/lang/String;", "responseData", "", "text", "status", "", "imMessageListeners", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "Lkotlin/collections/ArrayList;", "setNotice", "data", "Lcom/seven/movie/commonservice/im/bean/SocketMessageInfo;", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.model.socket.response.ResponseReceiveMessage */
/* loaded from: classes13.dex */
public final class ResponseReceiveMessage {
    @NotNull
    private final String KEY_LF_MESSAGE_TIME = "key_lf_message_time";

    @NotNull
    public final String getKEY_LF_MESSAGE_TIME() {
        return this.KEY_LF_MESSAGE_TIME;
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [T, com.seven.movie.commonservice.im.bean.SocketMessageInfo] */
    public final void responseData(@NotNull String text, short s, @NotNull ArrayList<ImMessageListener> imMessageListeners) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(imMessageListeners, "imMessageListeners");
        Type type = new TypeToken<SendMessageInfo<SocketMessageInfo>>() { // from class: com.seven.movie.im.mvp.model.socket.response.ResponseReceiveMessage$responseData$type$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<SendM…etMessageInfo>>() {}.type");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = (SocketMessageInfo) ((SendMessageInfo) new Gson().fromJson(text, type)).getBody();
        for (final ImMessageListener imMessageListener : imMessageListeners) {
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            Activity topActivity = appManager.getTopActivity();
            if (topActivity != null) {
                topActivity.runOnUiThread(new Runnable() { // from class: com.seven.movie.im.mvp.model.socket.response.ResponseReceiveMessage$responseData$$inlined$forEach$lambda$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        SocketMessageInfo socketMessageInfo = (SocketMessageInfo) objectRef.element;
                        if (socketMessageInfo != null) {
                            ImMessageListener.this.receiveMessage(socketMessageInfo);
                        }
                    }
                });
            }
        }
        Timber.Tree tag = Timber.tag("kkk");
        tag.mo18i("response_other_message = " + StringUtils.emptyString(String.valueOf((SocketMessageInfo) objectRef.element)), new Object[0]);
        if (s == 1007) {
            setNotice((SocketMessageInfo) objectRef.element);
        }
    }

    public final void setNotice(@Nullable SocketMessageInfo socketMessageInfo) {
        if (System.currentTimeMillis() - SessionManager.getDefault().getCommonLongCache(this.KEY_LF_MESSAGE_TIME) > ((long) HttpUrlConnectionNetworkFetcher.HTTP_DEFAULT_TIMEOUT)) {
            SessionManager.getDefault().putCommonCache(this.KEY_LF_MESSAGE_TIME, System.currentTimeMillis());
            NoticeInfo noticeInfo = new NoticeInfo();
            noticeInfo.setName("楼凤私信");
            noticeInfo.setIcon(C4615R.mipmap.home_notice_lf);
            if (socketMessageInfo != null) {
                if (!TextUtils.isEmpty(socketMessageInfo.getVodPath())) {
                    noticeInfo.setContent("[视频]");
                } else if (!TextUtils.isEmpty(socketMessageInfo.getImgPath())) {
                    noticeInfo.setContent("[图片]");
                } else if (!TextUtils.isEmpty(socketMessageInfo.getContent())) {
                    noticeInfo.setContent(socketMessageInfo.getContent());
                }
            }
            noticeInfo.setStatus(1007);
            noticeInfo.setFromId(socketMessageInfo != null ? socketMessageInfo.getFromUid() : 0L);
            NoticeMessageCache.INSTANCE.cacheNotice(noticeInfo);
            EventBus.getDefault().post(true, EventBusHub.NOTICE_MESSAGE);
        }
    }
}
