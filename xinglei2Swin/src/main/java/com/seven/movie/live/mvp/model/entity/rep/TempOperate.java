package com.seven.movie.live.mvp.model.entity.rep;

import android.app.Dialog;
import android.view.View;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;

public class TempOperate {
    public boolean checkVip() {
        if (ChannelInfoMgr.getChannelInfo().getIsLiveToll() == 0 || SessionManager.getDefault().isFreePlayPermissions()) {
            return true;
        }
        tipBecomeVip();
        return false;
    }

    private void tipBecomeVip() {
        String format;
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        Dialog jumpDialog = new JumpDialog(AppManager.getAppManager().getTopActivity());
        jumpDialog.setTtitle("成为VIP会员观看直播");
        String str = "充值VIP";
        if (sessionUser.isPromoteVipSwitch()) {
            format = String.format("成功推广1人送%d天VIP，可无限叠加!当天累积%d人直接送1个月VIP", new Object[]{Integer.valueOf(sessionUser.getPromoteNum1()), Integer.valueOf(sessionUser.getPromoteNum2())});
            jumpDialog.setRightText("立即分享");
            jumpDialog.setLeftText(str);
            jumpDialog.onConfirmClickListener(new -$$Lambda$TempOperate$RtY6t-EsZzY_CurnvZihFGY3VvU(jumpDialog));
            jumpDialog.onCancelClickListener(new -$$Lambda$TempOperate$ld7Qu9PVscvMNsroVwHrWwqEPFw(jumpDialog));
        } else {
            jumpDialog.setStatus(1);
            jumpDialog.setOneBtnText(str);
            jumpDialog.onOneCliclistener(new -$$Lambda$TempOperate$u7HaaFybl8dXZ0FyY9BjisPiXVk(jumpDialog));
            format = "您尚未开启vip特权，无法观看直播";
        }
        jumpDialog.setContent(format);
        jumpDialog.show();
    }

    static /* synthetic */ void lambda$tipBecomeVip$0(JumpDialog jumpDialog, View view) {
        jumpDialog.dismiss();
        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_PROMOTION_VIP);
    }

    static /* synthetic */ void lambda$tipBecomeVip$1(JumpDialog jumpDialog, View view) {
        jumpDialog.dismiss();
        StartActivityUtils.promotionVIPBuy();
    }

    static /* synthetic */ void lambda$tipBecomeVip$2(JumpDialog jumpDialog, View view) {
        jumpDialog.dismiss();
        StartActivityUtils.promotionVIPBuy();
    }
}
