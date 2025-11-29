package com.seven.movie.p084im.mvp.model.socket.response.feedback;

import android.app.Activity;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.commonservice.p071im.bean.DeleteMessageInfo;
import com.seven.movie.commonservice.p071im.bean.SendMessageInfo;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import timber.log.Timber;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n¨\u0006\u000b"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/socket/response/feedback/ResponseFeedBackDeleteReceiveMessage;", "", "()V", "responseData", "", "text", "", "imMessageListeners", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "Lkotlin/collections/ArrayList;", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.model.socket.response.feedback.ResponseFeedBackDeleteReceiveMessage */
/* loaded from: classes13.dex */
public final class ResponseFeedBackDeleteReceiveMessage {
    /* JADX WARN: Type inference failed for: r4v4, types: [T, com.seven.movie.commonservice.im.bean.DeleteMessageInfo] */
    public final void responseData(@NotNull String text, @NotNull ArrayList<ImMessageListener> imMessageListeners) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(imMessageListeners, "imMessageListeners");
        Type type = new TypeToken<SendMessageInfo<DeleteMessageInfo>>() { // from class: com.seven.movie.im.mvp.model.socket.response.feedback.ResponseFeedBackDeleteReceiveMessage$responseData$type$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<SendM…teMessageInfo>>() {}.type");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = (DeleteMessageInfo) ((SendMessageInfo) new Gson().fromJson(text, type)).getBody();
        Timber.tag("kkk").mo18i(String.valueOf((DeleteMessageInfo) objectRef.element), new Object[0]);
        for (final ImMessageListener imMessageListener : imMessageListeners) {
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            Activity topActivity = appManager.getTopActivity();
            if (topActivity != null) {
                topActivity.runOnUiThread(new Runnable() { // from class: com.seven.movie.im.mvp.model.socket.response.feedback.ResponseFeedBackDeleteReceiveMessage$responseData$$inlined$forEach$lambda$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        T t = objectRef.element;
                        if (((DeleteMessageInfo) t) != null) {
                            ImMessageListener.this.feedbackDeleteMessage((DeleteMessageInfo) t);
                        }
                    }
                });
            }
        }
    }
}
