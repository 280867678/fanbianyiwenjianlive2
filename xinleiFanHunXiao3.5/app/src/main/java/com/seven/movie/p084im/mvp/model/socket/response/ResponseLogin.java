package com.seven.movie.p084im.mvp.model.socket.response;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.commonservice.p071im.bean.SendMessageInfo;
import com.seven.movie.p084im.mvp.model.socket.BaseData;
import com.seven.movie.p084im.mvp.model.socket.MessageManager;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import timber.log.Timber;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002J8\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u0010¨\u0006\u0011"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/socket/response/ResponseLogin;", "", "()V", "loginError", "", "code", "", "messageManager", "Lcom/seven/movie/im/mvp/model/socket/MessageManager;", "messageListener", "Lcom/seven/movie/im/mvp/model/socket/MessageManager$MessageListener;", "responseData", "text", "imMessageListeners", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "Lkotlin/collections/ArrayList;", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.model.socket.response.ResponseLogin */
/* loaded from: classes13.dex */
public final class ResponseLogin {
    public final void responseData(@NotNull String text, @NotNull MessageManager messageManager, @Nullable MessageManager.MessageListener messageListener, @NotNull ArrayList<ImMessageListener> imMessageListeners) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        Intrinsics.checkNotNullParameter(imMessageListeners, "imMessageListeners");
        Type type = new TypeToken<SendMessageInfo<BaseData<String>>>() { // from class: com.seven.movie.im.mvp.model.socket.response.ResponseLogin$responseData$type$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<SendM…eData<String>>>() {}.type");
        SendMessageInfo sendMessageInfo = (SendMessageInfo) new Gson().fromJson(text, type);
        BaseData baseData = (BaseData) sendMessageInfo.getBody();
        Integer num = null;
        if (Intrinsics.areEqual((Object) (baseData != null ? baseData.getSuccess() : null), (Object) true)) {
            for (ImMessageListener imMessageListener : imMessageListeners) {
                imMessageListener.loginSuccess();
            }
            messageManager.setLogin(true);
            Timber.tag("WebSocket").mo18i("isLogin登录成功", new Object[0]);
            return;
        }
        Timber.tag("WebSocket").mo18i("isLogin登录失败", new Object[0]);
        messageManager.setLogin(false);
        BaseData baseData2 = (BaseData) sendMessageInfo.getBody();
        if (baseData2 != null) {
            num = Integer.valueOf(baseData2.getCode());
        }
        loginError(String.valueOf(num), messageManager, messageListener);
    }

    private final void loginError(String str, MessageManager messageManager, MessageManager.MessageListener messageListener) {
        int hashCode = str.hashCode();
        if (hashCode != 49) {
            if (hashCode == 1537406) {
                str.equals(MessageManager.ERROR_CODE_LOGIN_IM_MAINTAIN);
            }
        } else if (str.equals("1") && messageListener != null) {
            messageListener.loginTokenError();
        }
    }
}
