package com.seven.movie.user.app.service;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.ChatUitls;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.commonservice.user.service.DedicatedServiceBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.slzhibo.library.utils.LogConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Route(name = "大客服专属", path = RouterHub.USER_SDEDICATED_SERVICE_MODEL_SERVICEIMPL)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m104d2 = {"Lcom/seven/movie/user/app/service/DedicatedServiceModelServiceImpl;", "Lcom/seven/movie/commonservice/common/HBizService;", "Lcom/seven/movie/commonservice/user/service/DedicatedServiceBizService;", "()V", "popupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "dedicatedService", "", "context", "Landroid/content/Context;", LogConstants.SERVICE_TYPE, "", "normalService", "openDedicatedService", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class DedicatedServiceModelServiceImpl extends HBizService implements DedicatedServiceBizService {
    private PopupWindowService popupWindowService;

    @Override // com.seven.movie.commonservice.user.service.DedicatedServiceBizService
    public void openDedicatedService(@NotNull Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        ChannelInfop channelInfop = ChannelInfoMgr.getChannelInfo();
        Intrinsics.checkNotNullExpressionValue(channelInfop, "channelInfop");
        if (channelInfop.isShowDedicatedService()) {
            dedicatedService(context, i);
        } else {
            normalService(i);
        }
    }

    private final void dedicatedService(Context context, int i) {
        if (this.popupWindowService == null) {
            this.popupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        }
        PopupWindowService popupWindowService = this.popupWindowService;
        if (popupWindowService != null) {
            popupWindowService.dedicatedServiceView(context, i);
        }
    }

    @Override // com.seven.movie.commonservice.user.service.DedicatedServiceBizService
    public void normalService(int i) {
        ChatUitls.setServiceChat(i);
    }
}
