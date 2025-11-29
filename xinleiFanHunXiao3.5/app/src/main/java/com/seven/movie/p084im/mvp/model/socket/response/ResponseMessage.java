package com.seven.movie.p084im.mvp.model.socket.response;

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

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nJ>\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000f2\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0002¨\u0006\u0010"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/socket/response/ResponseMessage;", "", "()V", "responseData", "", "text", "", "imMessageListeners", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "Lkotlin/collections/ArrayList;", "sendMessageError", "code", "des", "sendMessageInfo", "Lcom/seven/movie/commonservice/im/bean/SendMessageInfo;", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.model.socket.response.ResponseMessage */
/* loaded from: classes13.dex */
public final class ResponseMessage {
    /* JADX WARN: Type inference failed for: r0v7, types: [com.seven.movie.im.mvp.model.socket.BaseData, T] */
    /* JADX WARN: Type inference failed for: r7v2, types: [T, com.seven.movie.commonservice.im.bean.SendMessageInfo] */
    public final void responseData(@NotNull String text, @NotNull ArrayList<ImMessageListener> imMessageListeners) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(imMessageListeners, "imMessageListeners");
        Type type = new TypeToken<SendMessageInfo<BaseData<Double>>>() { // from class: com.seven.movie.im.mvp.model.socket.response.ResponseMessage$responseData$type$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<SendM…eData<Double>>>() {}.type");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = (SendMessageInfo) new Gson().fromJson(text, type);
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = (BaseData) ((SendMessageInfo) objectRef.element).getBody();
        Timber.tag("kkk").mo18i(String.valueOf(((SendMessageInfo) objectRef.element).getBody()), new Object[0]);
        BaseData baseData = (BaseData) objectRef2.element;
        String str = null;
        if (Intrinsics.areEqual((Object) (baseData != null ? baseData.getSuccess() : null), (Object) true)) {
            for (final ImMessageListener imMessageListener : imMessageListeners) {
                AppManager appManager = AppManager.getAppManager();
                Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                Activity topActivity = appManager.getTopActivity();
                if (topActivity != null) {
                    topActivity.runOnUiThread(new Runnable() { // from class: com.seven.movie.im.mvp.model.socket.response.ResponseMessage$responseData$$inlined$forEach$lambda$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            SendMessageInfo sendMessageInfo = (SendMessageInfo) objectRef.element;
                            Double d = (Double) ((BaseData) objectRef2.element).getData();
                            sendMessageInfo.setMsgId(d != null ? (int) d.doubleValue() : 0);
                            ImMessageListener imMessageListener2 = ImMessageListener.this;
                            SendMessageInfo<Object> sendMessageInfo2 = (SendMessageInfo) objectRef.element;
                            if (sendMessageInfo2 != null) {
                                imMessageListener2.sendMessageSuccess(sendMessageInfo2);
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
        BaseData baseData2 = (BaseData) objectRef2.element;
        String valueOf = String.valueOf(baseData2 != null ? Integer.valueOf(baseData2.getCode()) : null);
        BaseData baseData3 = (BaseData) objectRef2.element;
        if (baseData3 != null) {
            str = baseData3.getDescription();
        }
        SendMessageInfo<?> sendMessageInfo = (SendMessageInfo) objectRef.element;
        Intrinsics.checkNotNullExpressionValue(sendMessageInfo, "sendMessageInfo");
        sendMessageError(valueOf, str, sendMessageInfo, imMessageListeners);
    }

    private final void sendMessageError(String str, String str2, final SendMessageInfo<?> sendMessageInfo, ArrayList<ImMessageListener> arrayList) {
        int hashCode = str.hashCode();
        if (hashCode != 1537404) {
            if (hashCode == 1537462 && str.equals(MessageManager.ERROR_CODE_SEND_MESSAGE_BLACKLIST_ERROR)) {
                Timber.Tree tag = Timber.tag("kkk");
                tag.mo21e("error_code_send_message_error = " + str, new Object[0]);
            }
        } else if (str.equals(MessageManager.ERROR_CODE_SEND_MESSAGE_ERROR)) {
            Timber.Tree tag2 = Timber.tag("kkk");
            tag2.mo21e("error_code_send_message_error = " + str, new Object[0]);
        }
        ToastUtils.showShort(str2);
        for (final ImMessageListener imMessageListener : arrayList) {
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            Activity topActivity = appManager.getTopActivity();
            if (topActivity != null) {
                topActivity.runOnUiThread(new Runnable() { // from class: com.seven.movie.im.mvp.model.socket.response.ResponseMessage$sendMessageError$$inlined$forEach$lambda$1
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
