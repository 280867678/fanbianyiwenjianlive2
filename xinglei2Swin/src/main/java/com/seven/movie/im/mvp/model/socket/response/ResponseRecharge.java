package com.seven.movie.im.mvp.model.socket.response;

import com.google.gson.Gson;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.ad.service.NoticeMessageCache;
import com.seven.movie.commonservice.im.bean.NoticeInfo;
import com.seven.movie.commonservice.im.bean.RechargeMessageInfo;
import com.seven.movie.commonservice.im.bean.SendMessageInfo;
import com.seven.movie.im.R;
import com.seven.movie.im.mvp.model.socket.MessageManager$MessageListener;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\n"}, d2 = {"Lcom/seven/movie/im/mvp/model/socket/response/ResponseRecharge;", "", "()V", "responseData", "", "text", "", "messageListener", "Lcom/seven/movie/im/mvp/model/socket/MessageManager$MessageListener;", "Companion", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ResponseRecharge {
    public static final Companion Companion = new Companion();
    public static final int REFRESH_PAY_SUCCESS = 4;
    public static final int REFRESH_PROMOTION_SUCCESS = 3;
    public static final int REFRESH_RECHARGE_SUCCESS = 1;
    public static final int REFRESH_WORK_ORDER_CLOSE = 2;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/seven/movie/im/mvp/model/socket/response/ResponseRecharge$Companion;", "", "()V", "REFRESH_PAY_SUCCESS", "", "REFRESH_PROMOTION_SUCCESS", "REFRESH_RECHARGE_SUCCESS", "REFRESH_WORK_ORDER_CLOSE", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }
    }

    public final void responseData(@NotNull String str, @Nullable MessageManager$MessageListener messageManager$MessageListener) {
        Intrinsics.checkNotNullParameter(str, "text");
        Type type = new ResponseRecharge$responseData$type$1().getType();
        Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<SendM…geMessageInfo>>() {}.type");
        RechargeMessageInfo rechargeMessageInfo = (RechargeMessageInfo) ((SendMessageInfo) new Gson().fromJson(str, type)).getBody();
        String str2 = null;
        Integer valueOf = rechargeMessageInfo != null ? Integer.valueOf(rechargeMessageInfo.getEvent()) : null;
        if (rechargeMessageInfo != null) {
            str2 = rechargeMessageInfo.getParam();
        }
        if (valueOf != null) {
            if (valueOf.intValue() == 1) {
                if (messageManager$MessageListener != null) {
                    messageManager$MessageListener.refreshUserInfo();
                    return;
                }
                return;
            }
        }
        if (valueOf != null) {
            if (valueOf.intValue() == 2) {
                EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.WORK_ORDER_CLOSE);
                return;
            }
        }
        messageManager$MessageListener = EventBusHub.NOTICE_MESSAGE;
        String str3 = "";
        if (valueOf != null) {
            if (valueOf.intValue() == 3) {
                NoticeInfo noticeInfo = new NoticeInfo();
                if (str2 == null) {
                    str2 = str3;
                }
                noticeInfo.setContent(str2);
                noticeInfo.setIcon(R.mipmap.tab_ic_qm_sel);
                noticeInfo.setName("推广成功");
                noticeInfo.setStatus(3);
                NoticeMessageCache.INSTANCE.cacheNotice(noticeInfo);
                EventBus.getDefault().post(Boolean.valueOf(true), messageManager$MessageListener);
                return;
            }
        }
        if (valueOf != null) {
            if (valueOf.intValue() == 4) {
                noticeInfo = new NoticeInfo();
                if (str2 == null) {
                    str2 = str3;
                }
                noticeInfo.setContent(str2);
                noticeInfo.setIcon(R.mipmap.tab_ic_recharge_sel);
                noticeInfo.setName("充值已到账");
                noticeInfo.setStatus(4);
                NoticeMessageCache.INSTANCE.cacheNotice(noticeInfo);
                EventBus.getDefault().post(Boolean.valueOf(true), messageManager$MessageListener);
            }
        }
    }
}
