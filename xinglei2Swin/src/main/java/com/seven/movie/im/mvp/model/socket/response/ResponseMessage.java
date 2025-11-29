package com.seven.movie.im.mvp.model.socket.response;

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

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nJ>\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000f2\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0002¨\u0006\u0010"}, d2 = {"Lcom/seven/movie/im/mvp/model/socket/response/ResponseMessage;", "", "()V", "responseData", "", "text", "", "imMessageListeners", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "Lkotlin/collections/ArrayList;", "sendMessageError", "code", "des", "sendMessageInfo", "Lcom/seven/movie/commonservice/im/bean/SendMessageInfo;", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ResponseMessage {
    public final void responseData(@NotNull String str, @NotNull ArrayList<ImMessageListener> arrayList) {
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(arrayList, "imMessageListeners");
        Type type = new ResponseMessage$responseData$type$1().getType();
        Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<SendM…eData<Double>>>() {}.type");
        ObjectRef objectRef = new ObjectRef();
        objectRef.element = (SendMessageInfo) new Gson().fromJson(str, type);
        str = new ObjectRef();
        str.element = (BaseData) ((SendMessageInfo) objectRef.element).getBody();
        String str2 = "kkk";
        Timber.tag(str2).i(String.valueOf(((SendMessageInfo) objectRef.element).getBody()), new Object[0]);
        BaseData baseData = (BaseData) str.element;
        String str3 = null;
        if (Intrinsics.areEqual(baseData != null ? baseData.getSuccess() : null, Boolean.valueOf(true))) {
            for (ImMessageListener imMessageListener : arrayList) {
                AppManager appManager = AppManager.getAppManager();
                Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                Activity topActivity = appManager.getTopActivity();
                if (topActivity != null) {
                    topActivity.runOnUiThread(new ResponseMessage$responseData$$inlined$forEach$lambda$1(imMessageListener, objectRef, str));
                }
            }
            Timber.tag(str2).i("发送成功", new Object[0]);
            return;
        }
        BaseData baseData2 = (BaseData) str.element;
        str2 = String.valueOf(baseData2 != null ? Integer.valueOf(baseData2.getCode()) : null);
        BaseData baseData3 = (BaseData) str.element;
        if (baseData3 != null) {
            str3 = baseData3.getDescription();
        }
        SendMessageInfo sendMessageInfo = (SendMessageInfo) objectRef.element;
        Intrinsics.checkNotNullExpressionValue(sendMessageInfo, "sendMessageInfo");
        sendMessageError(str2, str3, sendMessageInfo, arrayList);
    }

    private final void sendMessageError(String str, String str2, SendMessageInfo<?> sendMessageInfo, ArrayList<ImMessageListener> arrayList) {
        int hashCode = str.hashCode();
        String str3 = "error_code_send_message_error = ";
        String str4 = "kkk";
        Tree tag;
        StringBuilder stringBuilder;
        if (hashCode != 1537404) {
            if (hashCode == 1537462) {
                if (str.equals(MessageManager.ERROR_CODE_SEND_MESSAGE_BLACKLIST_ERROR)) {
                    tag = Timber.tag(str4);
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str3);
                    stringBuilder.append(str);
                    tag.e(stringBuilder.toString(), new Object[0]);
                }
            }
        } else if (str.equals(MessageManager.ERROR_CODE_SEND_MESSAGE_ERROR)) {
            tag = Timber.tag(str4);
            stringBuilder = new StringBuilder();
            stringBuilder.append(str3);
            stringBuilder.append(str);
            tag.e(stringBuilder.toString(), new Object[0]);
        }
        ToastUtils.showShort(str2);
        for (ImMessageListener imMessageListener : arrayList) {
            arrayList = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(arrayList, "AppManager.getAppManager()");
            arrayList = arrayList.getTopActivity();
            if (arrayList != null) {
                arrayList.runOnUiThread(new ResponseMessage$sendMessageError$$inlined$forEach$lambda$1(imMessageListener, sendMessageInfo));
            }
        }
    }
}
