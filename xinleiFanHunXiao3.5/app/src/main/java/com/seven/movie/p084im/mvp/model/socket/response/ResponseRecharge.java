package com.seven.movie.p084im.mvp.model.socket.response;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.p069ad.service.NoticeMessageCache;
import com.seven.movie.commonservice.p071im.bean.NoticeInfo;
import com.seven.movie.commonservice.p071im.bean.RechargeMessageInfo;
import com.seven.movie.commonservice.p071im.bean.SendMessageInfo;
import com.seven.movie.p084im.C4615R;
import com.seven.movie.p084im.mvp.model.socket.MessageManager;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\n"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/socket/response/ResponseRecharge;", "", "()V", "responseData", "", "text", "", "messageListener", "Lcom/seven/movie/im/mvp/model/socket/MessageManager$MessageListener;", "Companion", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.model.socket.response.ResponseRecharge */
/* loaded from: classes13.dex */
public final class ResponseRecharge {
    public static final Companion Companion = new Companion(null);
    public static final int REFRESH_PAY_SUCCESS = 4;
    public static final int REFRESH_PROMOTION_SUCCESS = 3;
    public static final int REFRESH_RECHARGE_SUCCESS = 1;
    public static final int REFRESH_WORK_ORDER_CLOSE = 2;

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/socket/response/ResponseRecharge$Companion;", "", "()V", "REFRESH_PAY_SUCCESS", "", "REFRESH_PROMOTION_SUCCESS", "REFRESH_RECHARGE_SUCCESS", "REFRESH_WORK_ORDER_CLOSE", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.im.mvp.model.socket.response.ResponseRecharge$Companion */
    /* loaded from: classes13.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void responseData(@NotNull String text, @Nullable MessageManager.MessageListener messageListener) {
        Intrinsics.checkNotNullParameter(text, "text");
        Type type = new TypeToken<SendMessageInfo<RechargeMessageInfo>>() { // from class: com.seven.movie.im.mvp.model.socket.response.ResponseRecharge$responseData$type$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<SendM…geMessageInfo>>() {}.type");
        RechargeMessageInfo rechargeMessageInfo = (RechargeMessageInfo) ((SendMessageInfo) new Gson().fromJson(text, type)).getBody();
        String str = null;
        Integer valueOf = rechargeMessageInfo != null ? Integer.valueOf(rechargeMessageInfo.getEvent()) : null;
        if (rechargeMessageInfo != null) {
            str = rechargeMessageInfo.getParam();
        }
        if (valueOf != null && valueOf.intValue() == 1) {
            if (messageListener != null) {
                messageListener.refreshUserInfo();
            }
        } else if (valueOf != null && valueOf.intValue() == 2) {
            EventBus.getDefault().post(true, EventBusHub.WORK_ORDER_CLOSE);
        } else if (valueOf != null && valueOf.intValue() == 3) {
            NoticeInfo noticeInfo = new NoticeInfo();
            if (str == null) {
                str = "";
            }
            noticeInfo.setContent(str);
            noticeInfo.setIcon(C4615R.mipmap.tab_ic_qm_sel);
            noticeInfo.setName("推广成功");
            noticeInfo.setStatus(3);
            NoticeMessageCache.INSTANCE.cacheNotice(noticeInfo);
            EventBus.getDefault().post(true, EventBusHub.NOTICE_MESSAGE);
        } else if (valueOf != null && valueOf.intValue() == 4) {
            NoticeInfo noticeInfo2 = new NoticeInfo();
            if (str == null) {
                str = "";
            }
            noticeInfo2.setContent(str);
            noticeInfo2.setIcon(C4615R.mipmap.tab_ic_recharge_sel);
            noticeInfo2.setName("充值已到账");
            noticeInfo2.setStatus(4);
            NoticeMessageCache.INSTANCE.cacheNotice(noticeInfo2);
            EventBus.getDefault().post(true, EventBusHub.NOTICE_MESSAGE);
        }
    }
}
