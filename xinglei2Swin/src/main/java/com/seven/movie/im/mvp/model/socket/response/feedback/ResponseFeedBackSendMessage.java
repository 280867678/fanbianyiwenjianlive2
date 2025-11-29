package com.seven.movie.im.mvp.model.socket.response.feedback;

import android.app.Activity;
import com.common.use.util.ToastUtils;
import com.google.gson.Gson;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.commonservice.im.bean.SendMessageInfo;
import com.seven.movie.im.mvp.model.socket.BaseData;
import com.seven.movie.im.mvp.model.socket.MessageManager;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;
import timber.log.Timber;
import timber.log.Timber.Tree;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nJ4\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00062\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u000e2\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0002¨\u0006\u000f"}, d2 = {"Lcom/seven/movie/im/mvp/model/socket/response/feedback/ResponseFeedBackSendMessage;", "", "()V", "responseData", "", "text", "", "imMessageListeners", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "Lkotlin/collections/ArrayList;", "sendMessageError", "code", "sendMessageInfo", "Lcom/seven/movie/commonservice/im/bean/SendMessageInfo;", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ResponseFeedBackSendMessage {
    public final void responseData(@NotNull String str, @NotNull ArrayList<ImMessageListener> arrayList) {
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(arrayList, "imMessageListeners");
        Type type = new ResponseFeedBackSendMessage$responseData$type$1().getType();
        Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<SendM…BaseData<Int>>>() {}.type");
        ObjectRef objectRef = new ObjectRef();
        objectRef.element = (SendMessageInfo) new Gson().fromJson(str, type);
        str = new ObjectRef();
        str.element = (BaseData) ((SendMessageInfo) objectRef.element).getBody();
        String str2 = "kkk";
        BaseData baseData = (BaseData) str.element;
        Object obj = null;
        Timber.tag(str2).i(baseData != null ? baseData.toString() : null, new Object[0]);
        BaseData baseData2 = (BaseData) str.element;
        if (Intrinsics.areEqual(baseData2 != null ? baseData2.getSuccess() : null, Boolean.valueOf(true))) {
            for (ImMessageListener imMessageListener : arrayList) {
                AppManager appManager = AppManager.getAppManager();
                Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                Activity topActivity = appManager.getTopActivity();
                if (topActivity != null) {
                    topActivity.runOnUiThread(new ResponseFeedBackSendMessage$responseData$$inlined$forEach$lambda$1(imMessageListener, objectRef, str));
                }
            }
            Timber.tag(str2).i("发送成功", new Object[0]);
            return;
        }
        BaseData baseData3 = (BaseData) str.element;
        if (baseData3 != null) {
            obj = Integer.valueOf(baseData3.getCode());
        }
        str = String.valueOf(obj);
        SendMessageInfo sendMessageInfo = (SendMessageInfo) objectRef.element;
        Intrinsics.checkNotNullExpressionValue(sendMessageInfo, "sendMessageInfo");
        sendMessageError(str, sendMessageInfo, arrayList);
    }

    private final void sendMessageError(String str, SendMessageInfo<?> sendMessageInfo, ArrayList<ImMessageListener> arrayList) {
        if (str.hashCode() == 1537404) {
            if (str.equals(MessageManager.ERROR_CODE_SEND_MESSAGE_ERROR)) {
                Tree tag = Timber.tag("kkk");
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("error_code_send_message_error = ");
                stringBuilder.append(str);
                tag.e(stringBuilder.toString(), new Object[0]);
            }
        }
        ToastUtils.showShort(str);
        for (ImMessageListener imMessageListener : arrayList) {
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            Activity topActivity = appManager.getTopActivity();
            if (topActivity != null) {
                topActivity.runOnUiThread(new ResponseFeedBackSendMessage$sendMessageError$$inlined$forEach$lambda$1(imMessageListener, sendMessageInfo));
            }
        }
    }
}
