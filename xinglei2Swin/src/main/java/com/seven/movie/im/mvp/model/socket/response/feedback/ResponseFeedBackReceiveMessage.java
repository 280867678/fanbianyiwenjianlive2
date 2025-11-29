package com.seven.movie.im.mvp.model.socket.response.feedback;

import android.app.Activity;
import android.text.TextUtils;
import com.common.use.util.StringUtils;
import com.google.gson.Gson;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.ad.service.NoticeMessageCache;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.commonservice.im.bean.FeedBackReceiveMessageInfo;
import com.seven.movie.commonservice.im.bean.NoticeInfo;
import com.seven.movie.commonservice.im.bean.SendMessageInfo;
import com.seven.movie.im.R;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.EventBus;
import timber.log.Timber;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\rR\u0014\u0010\u0003\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/seven/movie/im/mvp/model/socket/response/feedback/ResponseFeedBackReceiveMessage;", "", "()V", "KEY_WORK_MESSAGE_TIME", "", "getKEY_WORK_MESSAGE_TIME", "()Ljava/lang/String;", "responseData", "", "text", "imMessageListeners", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "Lkotlin/collections/ArrayList;", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ResponseFeedBackReceiveMessage {
    @NotNull
    private final String KEY_WORK_MESSAGE_TIME = "key_work_message_time";

    @NotNull
    public final String getKEY_WORK_MESSAGE_TIME() {
        return this.KEY_WORK_MESSAGE_TIME;
    }

    public final void responseData(@NotNull String str, @NotNull ArrayList<ImMessageListener> arrayList) {
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(arrayList, "imMessageListeners");
        Type type = new ResponseFeedBackReceiveMessage$responseData$type$1().getType();
        Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<SendM…veMessageInfo>>() {}.type");
        SendMessageInfo sendMessageInfo = (SendMessageInfo) new Gson().fromJson(str, type);
        ObjectRef objectRef = new ObjectRef();
        objectRef.element = (FeedBackReceiveMessageInfo) sendMessageInfo.getBody();
        for (ImMessageListener imMessageListener : arrayList) {
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            Activity topActivity = appManager.getTopActivity();
            if (topActivity != null) {
                topActivity.runOnUiThread(new ResponseFeedBackReceiveMessage$responseData$$inlined$forEach$lambda$1(imMessageListener, objectRef));
            }
        }
        if (System.currentTimeMillis() - SessionManager.getDefault().getCommonLongCache(this.KEY_WORK_MESSAGE_TIME) > ((long) 30000)) {
            SessionManager.getDefault().putCommonCache(this.KEY_WORK_MESSAGE_TIME, System.currentTimeMillis());
            str = new NoticeInfo();
            str.setName("您的意见反馈有新回复");
            str.setIcon(R.mipmap.tab_ic_service_sel);
            arrayList = objectRef.element;
            if (((FeedBackReceiveMessageInfo) arrayList) != null) {
                if (TextUtils.isEmpty(((FeedBackReceiveMessageInfo) arrayList).getVodPath()) == null) {
                    str.setContent("[视频]");
                } else if (TextUtils.isEmpty(((FeedBackReceiveMessageInfo) objectRef.element).getImgPath()) == null) {
                    str.setContent("[图片]");
                } else if (TextUtils.isEmpty(((FeedBackReceiveMessageInfo) objectRef.element).getContent()) == null) {
                    str.setContent(((FeedBackReceiveMessageInfo) objectRef.element).getContent());
                }
            }
            str.setStatus(1004);
            FeedBackReceiveMessageInfo feedBackReceiveMessageInfo = (FeedBackReceiveMessageInfo) objectRef.element;
            str.setWorkCode(feedBackReceiveMessageInfo != null ? feedBackReceiveMessageInfo.getWorkCode() : null);
            NoticeMessageCache.INSTANCE.cacheNotice(str);
            EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.NOTICE_MESSAGE);
        }
        str = Timber.tag("kkk");
        arrayList = new StringBuilder();
        arrayList.append("response_other_message = ");
        arrayList.append(StringUtils.emptyString(String.valueOf((FeedBackReceiveMessageInfo) objectRef.element)));
        str.i(arrayList.toString(), new Object[0]);
    }
}
