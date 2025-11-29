package com.slzhibo.library.utils.router;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.ui.activity.home.AnchorAuthResultActivity;
import com.slzhibo.library.ui.activity.home.TransparentDialogActivity;
import com.slzhibo.library.ui.activity.noble.NobilityOpenActivity;
import com.slzhibo.library.ui.activity.noble.NobilityPrivilegeActivity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.live.LiveManagerUtils;
import com.slzhibo.library.utils.router.callbacks.InterceptorCallback;

public abstract class AbsRouterInterceptor implements IInterceptor {
    abstract void onProcess(String str, Intent intent, Context context, InterceptorCallback interceptorCallback);

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void process(java.lang.String r2, android.content.Intent r3, android.content.Context r4, com.slzhibo.library.utils.router.callbacks.InterceptorCallback r5) {
        /*
        r1 = this;
        r0 = r2.hashCode();
        switch(r0) {
            case -1652202474: goto L_0x007c;
            case -1060275016: goto L_0x0072;
            case -906336856: goto L_0x0067;
            case -736437516: goto L_0x005d;
            case -353951458: goto L_0x0053;
            case 96673: goto L_0x0048;
            case 104336008: goto L_0x003e;
            case 354942579: goto L_0x0034;
            case 553250824: goto L_0x0029;
            case 989204668: goto L_0x001f;
            case 1417629671: goto L_0x0014;
            case 1531068502: goto L_0x0009;
            default: goto L_0x0007;
        };
    L_0x0007:
        goto L_0x0087;
    L_0x0009:
        r0 = "myNobility";
        r0 = r2.equals(r0);
        if (r0 == 0) goto L_0x0087;
    L_0x0011:
        r0 = 4;
        goto L_0x0088;
    L_0x0014:
        r0 = "liveRoom";
        r0 = r2.equals(r0);
        if (r0 == 0) goto L_0x0087;
    L_0x001c:
        r0 = 5;
        goto L_0x0088;
    L_0x001f:
        r0 = "recommend";
        r0 = r2.equals(r0);
        if (r0 == 0) goto L_0x0087;
    L_0x0027:
        r0 = 7;
        goto L_0x0088;
    L_0x0029:
        r0 = "carMall";
        r0 = r2.equals(r0);
        if (r0 == 0) goto L_0x0087;
    L_0x0031:
        r0 = 11;
        goto L_0x0088;
    L_0x0034:
        r0 = "PrepareLive";
        r0 = r2.equals(r0);
        if (r0 == 0) goto L_0x0087;
    L_0x003c:
        r0 = 1;
        goto L_0x0088;
    L_0x003e:
        r0 = "myCar";
        r0 = r2.equals(r0);
        if (r0 == 0) goto L_0x0087;
    L_0x0046:
        r0 = 0;
        goto L_0x0088;
    L_0x0048:
        r0 = "all";
        r0 = r2.equals(r0);
        if (r0 == 0) goto L_0x0087;
    L_0x0050:
        r0 = 8;
        goto L_0x0088;
    L_0x0053:
        r0 = "attention";
        r0 = r2.equals(r0);
        if (r0 == 0) goto L_0x0087;
    L_0x005b:
        r0 = 6;
        goto L_0x0088;
    L_0x005d:
        r0 = "openNobility";
        r0 = r2.equals(r0);
        if (r0 == 0) goto L_0x0087;
    L_0x0065:
        r0 = 3;
        goto L_0x0088;
    L_0x0067:
        r0 = "search";
        r0 = r2.equals(r0);
        if (r0 == 0) goto L_0x0087;
    L_0x006f:
        r0 = 9;
        goto L_0x0088;
    L_0x0072:
        r0 = "myLive";
        r0 = r2.equals(r0);
        if (r0 == 0) goto L_0x0087;
    L_0x007a:
        r0 = 2;
        goto L_0x0088;
    L_0x007c:
        r0 = "Ranking";
        r0 = r2.equals(r0);
        if (r0 == 0) goto L_0x0087;
    L_0x0084:
        r0 = 10;
        goto L_0x0088;
    L_0x0087:
        r0 = -1;
    L_0x0088:
        switch(r0) {
            case 0: goto L_0x00a7;
            case 1: goto L_0x00a3;
            case 2: goto L_0x009f;
            case 3: goto L_0x009b;
            case 4: goto L_0x0097;
            case 5: goto L_0x0093;
            case 6: goto L_0x008f;
            case 7: goto L_0x008f;
            case 8: goto L_0x008f;
            case 9: goto L_0x008f;
            case 10: goto L_0x008f;
            case 11: goto L_0x008f;
            default: goto L_0x008b;
        };
    L_0x008b:
        r1.onProcess(r2, r3, r4, r5);
        return;
    L_0x008f:
        r5.onContinue(r3);
        goto L_0x00aa;
    L_0x0093:
        r1.dealLiveRoomJump(r3, r4, r5);
        goto L_0x00aa;
    L_0x0097:
        r1.dealMyNobilityJump(r3, r4, r5);
        goto L_0x00aa;
    L_0x009b:
        r1.dealOpenNobilityJump(r3, r4, r5);
        goto L_0x00aa;
    L_0x009f:
        r1.dealMyLiveJump(r3, r4, r5);
        goto L_0x00aa;
    L_0x00a3:
        r1.dealPrepareLiveJump(r3, r4, r5);
        goto L_0x00aa;
    L_0x00a7:
        r1.dealMyCarJump(r3, r4, r5);
    L_0x00aa:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.router.AbsRouterInterceptor.process(java.lang.String, android.content.Intent, android.content.Context, com.slzhibo.library.utils.router.callbacks.InterceptorCallback):void");
    }

    private void dealOpenNobilityJump(Intent intent, Context context, InterceptorCallback interceptorCallback) {
        if (AppUtils.isConsumptionPermissionUser(context)) {
            if (AppUtils.isNobilityUser()) {
                intent = new Intent(context, NobilityPrivilegeActivity.class);
                intent.addFlags(268435456);
                interceptorCallback.onContinue(intent);
            } else {
                interceptorCallback.onContinue(intent);
            }
        }
    }

    private void dealLiveRoomJump(Intent intent, Context context, InterceptorCallback interceptorCallback) {
        if (TextUtils.isEmpty(UserInfoManager.getInstance().getToken())) {
            AppUtils.onLoginListener(context);
        } else if (!AppUtils.isVisitor() || SysConfigInfoManager.getInstance().isEnableVisitorLive()) {
            context = new LiveEntity();
            context.liveId = intent.getStringExtra(ConstantUtils.RESULT_ID);
            LiveManagerUtils.getInstance().initCurrentLiveItemInfo(context.liveId, context);
            interceptorCallback.onContinue(intent);
        } else {
            AppUtils.onLoginListener(context);
        }
    }

    private void dealMyNobilityJump(Intent intent, Context context, InterceptorCallback interceptorCallback) {
        if (AppUtils.isConsumptionPermissionUser(context)) {
            if (AppUtils.isNobilityUser()) {
                interceptorCallback.onContinue(intent);
            } else {
                intent = new Intent(context, NobilityOpenActivity.class);
                intent.addFlags(268435456);
                interceptorCallback.onContinue(intent);
            }
        }
    }

    private void dealMyLiveJump(Intent intent, Context context, InterceptorCallback interceptorCallback) {
        if (AppUtils.isConsumptionPermissionUser(context) != null) {
            interceptorCallback.onContinue(intent);
        }
    }

    private void dealPrepareLiveJump(Intent intent, Context context, InterceptorCallback interceptorCallback) {
        if (AppUtils.isLogin(context)) {
            ApiRequestManager.getInstance().onAnchorAuth(new -$$Lambda$AbsRouterInterceptor$QtHTmLTADm4YcPaBxl23A5wK_JQ(context, interceptorCallback, intent));
        }
    }

    static /* synthetic */ void lambda$dealPrepareLiveJump$0(Context context, InterceptorCallback interceptorCallback, Intent intent, AnchorEntity anchorEntity) {
        int i = anchorEntity.isChecked;
        String str = ConstantUtils.RESULT_FLAG;
        if (i == -2) {
            intent = new Intent(context, TransparentDialogActivity.class);
            intent.putExtra(str, TransparentDialogActivity.DIALOG_TYPE_AUTH);
            intent.addFlags(268435456);
            interceptorCallback.onContinue(intent);
        } else if (i == -1 || i == 0) {
            intent = new Intent(context, AnchorAuthResultActivity.class);
            intent.addFlags(268435456);
            intent.putExtra(ConstantUtils.AUTH_TYPE, anchorEntity.isChecked);
            interceptorCallback.onContinue(intent);
        } else if (i == 1) {
            if (anchorEntity.isFrozenFlag() != null) {
                intent = new Intent(context, TransparentDialogActivity.class);
                intent.putExtra(str, TransparentDialogActivity.DIALOG_TYPE_WARN);
                intent.addFlags(268435456);
                interceptorCallback.onContinue(intent);
                return;
            }
            interceptorCallback.onContinue(intent);
        }
    }

    private void dealMyCarJump(Intent intent, Context context, InterceptorCallback interceptorCallback) {
        if (AppUtils.isConsumptionPermissionUser(context) == null) {
            interceptorCallback.onInterrupt(null);
        } else {
            interceptorCallback.onContinue(intent);
        }
    }
}
