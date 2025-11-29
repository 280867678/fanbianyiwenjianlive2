package com.seven.movie.p084im.mvp.model.socket.response.feedback;

import android.app.Activity;
import com.common.use.util.ToastUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.commonservice.p071im.bean.SendMessageInfo;
import com.seven.movie.commonservice.p071im.bean.SocketMessageInfo;
import com.seven.movie.p084im.mvp.model.socket.BaseData;
import com.seven.movie.p084im.mvp.model.socket.MessageManager;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import timber.log.Timber;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nJ4\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00062\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u000e2\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0002¨\u0006\u000f"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/socket/response/feedback/ResponseFeedBackSendMessage;", "", "()V", "responseData", "", "text", "", "imMessageListeners", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "Lkotlin/collections/ArrayList;", "sendMessageError", "code", "sendMessageInfo", "Lcom/seven/movie/commonservice/im/bean/SendMessageInfo;", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.model.socket.response.feedback.ResponseFeedBackSendMessage */
/* loaded from: classes13.dex */
public final class ResponseFeedBackSendMessage {
    /* JADX WARN: Type inference failed for: r0v7, types: [com.seven.movie.im.mvp.model.socket.BaseData, T] */
    /* JADX WARN: Type inference failed for: r8v2, types: [T, com.seven.movie.commonservice.im.bean.SendMessageInfo] */
    public final void responseData(@NotNull String text, @NotNull ArrayList<ImMessageListener> imMessageListeners) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(imMessageListeners, "imMessageListeners");
        Type type = new TypeToken<SendMessageInfo<BaseData<Integer>>>() { // from class: com.seven.movie.im.mvp.model.socket.response.feedback.ResponseFeedBackSendMessage$responseData$type$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<SendM…BaseData<Int>>>() {}.type");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = (SendMessageInfo) new Gson().fromJson(text, type);
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = (BaseData) ((SendMessageInfo) objectRef.element).getBody();
        Timber.Tree tag = Timber.tag("kkk");
        BaseData baseData = (BaseData) objectRef2.element;
        Integer num = null;
        tag.mo18i(baseData != null ? baseData.toString() : null, new Object[0]);
        BaseData baseData2 = (BaseData) objectRef2.element;
        if (Intrinsics.areEqual((Object) (baseData2 != null ? baseData2.getSuccess() : null), (Object) true)) {
            for (final ImMessageListener imMessageListener : imMessageListeners) {
                AppManager appManager = AppManager.getAppManager();
                Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                Activity topActivity = appManager.getTopActivity();
                if (topActivity != null) {
                    topActivity.runOnUiThread(new Runnable() { // from class: com.seven.movie.im.mvp.model.socket.response.feedback.ResponseFeedBackSendMessage$responseData$$inlined$forEach$lambda$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            SendMessageInfo sendMessageInfo = (SendMessageInfo) objectRef.element;
                            Integer num2 = (Integer) ((BaseData) objectRef2.element).getData();
                            sendMessageInfo.setMsgId(num2 != null ? num2.intValue() : 0);
                            ImMessageListener imMessageListener2 = ImMessageListener.this;
                            SendMessageInfo<Object> sendMessageInfo2 = (SendMessageInfo) objectRef.element;
                            if (sendMessageInfo2 != null) {
                                imMessageListener2.feedbackSendMessage(sendMessageInfo2);
                                return;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.im.bean.SendMessageInfo<kotlin.Any>");
                        }
                    });
                }
            }
            Timber.tag("kkk").mo18i("发送成功", new Object[0]);
            return;
        }
        BaseData baseData3 = (BaseData) objectRef2.element;
        if (baseData3 != null) {
            num = Integer.valueOf(baseData3.getCode());
        }
        String valueOf = String.valueOf(num);
        SendMessageInfo<?> sendMessageInfo = (SendMessageInfo) objectRef.element;
        Intrinsics.checkNotNullExpressionValue(sendMessageInfo, "sendMessageInfo");
        sendMessageError(valueOf, sendMessageInfo, imMessageListeners);
    }

    private final void sendMessageError(String str, final SendMessageInfo<?> sendMessageInfo, ArrayList<ImMessageListener> arrayList) {
        if (str.hashCode() == 1537404 && str.equals(MessageManager.ERROR_CODE_SEND_MESSAGE_ERROR)) {
            Timber.Tree tag = Timber.tag("kkk");
            tag.mo21e("error_code_send_message_error = " + str, new Object[0]);
        }
        ToastUtils.showShort(str);
        for (final ImMessageListener imMessageListener : arrayList) {
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            Activity topActivity = appManager.getTopActivity();
            if (topActivity != null) {
                topActivity.runOnUiThread(new Runnable() { // from class: com.seven.movie.im.mvp.model.socket.response.feedback.ResponseFeedBackSendMessage$sendMessageError$$inlined$forEach$lambda$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        SocketMessageInfo socketMessageInfo = new SocketMessageInfo(0L, 0L, 0L, null, null, 0L, 0, null, null, 511, null);
                        socketMessageInfo.setMsgId(sendMessageInfo.getSeq());
                        ImMessageListener.this.sendMessageError(socketMessageInfo);
                    }
                });
            }
        }
    }
}
