package com.seven.movie.im.mvp.model.socket.response;

import com.google.gson.Gson;
import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.commonservice.im.bean.SendMessageInfo;
import com.seven.movie.im.mvp.model.socket.BaseData;
import com.seven.movie.im.mvp.model.socket.MessageManager;
import com.seven.movie.im.mvp.model.socket.MessageManager$MessageListener;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import timber.log.Timber;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002J8\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u0010¨\u0006\u0011"}, d2 = {"Lcom/seven/movie/im/mvp/model/socket/response/ResponseLogin;", "", "()V", "loginError", "", "code", "", "messageManager", "Lcom/seven/movie/im/mvp/model/socket/MessageManager;", "messageListener", "Lcom/seven/movie/im/mvp/model/socket/MessageManager$MessageListener;", "responseData", "text", "imMessageListeners", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "Lkotlin/collections/ArrayList;", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ResponseLogin {
    public final void responseData(@NotNull String str, @NotNull MessageManager messageManager, @Nullable MessageManager$MessageListener messageManager$MessageListener, @NotNull ArrayList<ImMessageListener> arrayList) {
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        Intrinsics.checkNotNullParameter(arrayList, "imMessageListeners");
        Type type = new ResponseLogin$responseData$type$1().getType();
        Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<SendM…eData<String>>>() {}.type");
        SendMessageInfo sendMessageInfo = (SendMessageInfo) new Gson().fromJson(str, type);
        BaseData baseData = (BaseData) sendMessageInfo.getBody();
        Object obj = null;
        String str2 = "WebSocket";
        if (Intrinsics.areEqual(baseData != null ? baseData.getSuccess() : null, Boolean.valueOf(true))) {
            for (ImMessageListener loginSuccess : arrayList) {
                loginSuccess.loginSuccess();
            }
            messageManager.setLogin(true);
            Timber.tag(str2).i("isLogin登录成功", new Object[0]);
            return;
        }
        Timber.tag(str2).i("isLogin登录失败", new Object[0]);
        messageManager.setLogin(false);
        BaseData baseData2 = (BaseData) sendMessageInfo.getBody();
        if (baseData2 != null) {
            obj = Integer.valueOf(baseData2.getCode());
        }
        loginError(String.valueOf(obj), messageManager, messageManager$MessageListener);
    }

    private final void loginError(String str, MessageManager messageManager, MessageManager$MessageListener messageManager$MessageListener) {
        messageManager = str.hashCode();
        if (messageManager != 49) {
            if (messageManager == 1537406) {
                str = str.equals(MessageManager.ERROR_CODE_LOGIN_IM_MAINTAIN);
            }
        } else if (str.equals("1") != null && messageManager$MessageListener != null) {
            messageManager$MessageListener.loginTokenError();
        }
    }
}
