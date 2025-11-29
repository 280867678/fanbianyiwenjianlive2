package com.seven.movie.common.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonres.R;
import com.seven.movie.commonres.utils.CopyUtils;
import com.seven.movie.commonres.utils.TimeManager;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.commonservice.operation.service.OperationManager;
import com.tencent.smtt.sdk.TbsConfig;

/* loaded from: classes9.dex */
public class ChatUitls {
    public static void setServiceChat(int i) {
        setServiceChat(i, false);
    }

    public static void setServiceChat(int i, boolean z) {
        if (z) {
            OperationManager instance = OperationManager.getInstance();
            instance.recordSecondLog("record_type_usa_normal_" + i);
        }
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                i = 1;
                break;
        }
        StartActivityUtils.JCService(i);
    }

    public static void setDedicatedServiceChat(int i, View.OnClickListener onClickListener) {
        OperationManager instance = OperationManager.getInstance();
        instance.recordSecondLog("record_type_usa_big_" + i);
        if (!TimeManager.INSTANCE.isBetweenStartTimeAndEndTime()) {
            String[] startAnaEndBigCustomerTime = SessionManager.getDefault().getSessionUser().getStartAnaEndBigCustomerTime();
            ToastUtils.showShort("专属客服上班时间" + startAnaEndBigCustomerTime[0] + "～" + startAnaEndBigCustomerTime[1] + "点之间，请使用24小时客服");
        } else if (ChannelInfoMgr.getChannelInfo().getPrivilegeToadConfigVo() == null) {
            ToastUtils.showShort("暂无专属客服，请稍后重试");
        } else {
            StartActivityUtils.JCService(6);
            if (onClickListener != null) {
                onClickListener.onClick(new View(AppManager.getAppManager().getTopActivity()));
            }
        }
    }

    public static void setShowDialog(String str) {
        setShowDialog(str, ChannelInfoMgr.getDownPotatoAndroid(), null);
    }

    public static void setShowDialog(String str, String str2) {
        setShowDialog(str, str2, null);
    }

    public static void setServiceShowPt(String str, int i, View.OnClickListener onClickListener) {
        if (!TimeManager.INSTANCE.isBetweenStartTimeAndEndTime()) {
            String[] startAnaEndBigCustomerTime = SessionManager.getDefault().getSessionUser().getStartAnaEndBigCustomerTime();
            ToastUtils.showShort("专属客服上班时间" + startAnaEndBigCustomerTime[0] + "～" + startAnaEndBigCustomerTime[1] + "点之间，请使用24小时客服");
            return;
        }
        OperationManager instance = OperationManager.getInstance();
        instance.recordSecondLog("record_type_usa_pt_" + i);
        if (TextUtils.isEmpty(str)) {
            ToastUtils.showShort("暂无PT客服，请稍后重试");
        } else {
            setShowDialog(str, ChannelInfoMgr.getDownPotatoAndroid(), onClickListener);
        }
    }

    public static void setShowDialog(final String str, final String str2, final View.OnClickListener onClickListener) {
        final Activity topActivity = AppManager.getAppManager().getTopActivity();
        final JumpDialog jumpDialog = new JumpDialog(topActivity);
        if (OtherAppLinkUtils.canOpenURL(topActivity, str)) {
            jumpDialog.setTtitle(topActivity.getResources().getString(R.string.dl_jump_title));
            jumpDialog.setContent(topActivity.getResources().getString(R.string.dl_jump_content));
            jumpDialog.show();
            jumpDialog.onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.common.utils.-$$Lambda$ChatUitls$CbRbINRbFhMiyW1JrVczpM9nZOE
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChatUitls.lambda$setShowDialog$0(onClickListener, jumpDialog, topActivity, str, view);
                }
            });
            return;
        }
        jumpDialog.setTtitle(topActivity.getResources().getString(R.string.dl_potato_title));
        jumpDialog.setContent(topActivity.getResources().getString(R.string.dl_potato_content));
        jumpDialog.setRightText(topActivity.getResources().getString(R.string.dl_potato_right_Text));
        jumpDialog.setLeftText(topActivity.getResources().getString(R.string.cancel));
        jumpDialog.show();
        jumpDialog.onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.common.utils.-$$Lambda$ChatUitls$EO1MC4hqE5pmFMwbSsasAnI19vs
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatUitls.lambda$setShowDialog$1(JumpDialog.this, topActivity, str2, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$setShowDialog$0(View.OnClickListener onClickListener, JumpDialog jumpDialog, Activity activity, String str, View view) {
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        jumpDialog.dismiss();
        OtherAppLinkUtils.openURL(activity, activity, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$setShowDialog$1(JumpDialog jumpDialog, Activity activity, String str, View view) {
        jumpDialog.dismiss();
        OtherAppLinkUtils.openURL(activity, activity, str);
        ToastUtils.showShort("前往下载");
    }

    public static boolean setPaymentToPt(PopupWindowService popupWindowService) {
        final Activity topActivity = AppManager.getAppManager().getTopActivity();
        if (OtherAppLinkUtils.canOpenURL(topActivity, SessionManager.getDefault().getSessionBrand().getPtUrl())) {
            return true;
        }
        popupWindowService.centerPopupPay(topActivity, "使用Potato支付需安裝Potato", "立即安装", R.color.text_title, R.drawable.tv_potato_pay_bg, new OnConfirm() { // from class: com.seven.movie.common.utils.ChatUitls.1
            @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
            public void onConfirm() {
                Activity activity = topActivity;
                OtherAppLinkUtils.openURL(activity, activity, ChannelInfoMgr.getDownPotatoAndroid());
            }
        }, "更换充值方式", null);
        return false;
    }

    public static boolean isPtUrl(String str) {
        return str.startsWith("pt");
    }

    public static void setQQ(Context context, String str) {
        if (isQQAvailable(context)) {
            jumpQQ(context, str);
        } else {
            ToastUtils.showShort("您尚未安装QQ");
        }
    }

    public static void jumpQQ(Context context, String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.setFlags(335544320);
        context.startActivity(intent);
    }

    private static boolean isQQAvailable(Context context) {
        for (PackageInfo packageInfo : context.getPackageManager().getInstalledPackages(0)) {
            if (packageInfo.packageName.equals(TbsConfig.APP_QQ)) {
                return true;
            }
        }
        return false;
    }

    public static void setPotato(String str) {
        if (!TextUtils.isEmpty(str)) {
            setShowDialog(str);
        } else {
            ToastUtils.showShort("potato账户错误，请重试!");
        }
    }

    public static void setWechat(String str) {
        CopyUtils.copyText(AppManager.getAppManager().getTopActivity(), str, "微信号【" + str + "】已经复制，需要通过微信搜索微微号联系推广客服");
    }
}
