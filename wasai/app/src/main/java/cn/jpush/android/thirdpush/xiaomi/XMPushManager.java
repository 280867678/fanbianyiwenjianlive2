package cn.jpush.android.thirdpush.xiaomi;

import android.content.Context;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.helper.Logger;
import com.xiaomi.mipush.sdk.AbstractC6266g;

/* loaded from: classes.dex */
public class XMPushManager extends JThirdPlatFormInterface {
    private static final String TAG = "XMPushManager";

    @Override // cn.jpush.android.api.JThirdPlatFormInterface
    public boolean needSendToMainProcess() {
        return true;
    }

    @Override // cn.jpush.android.api.JThirdPlatFormInterface
    public void init(Context context) {
        XMPushHelper.m17819b(context);
    }

    @Override // cn.jpush.android.api.JThirdPlatFormInterface
    public String getToken(Context context) {
        return XMPushHelper.m17814g(context);
    }

    @Override // cn.jpush.android.api.JThirdPlatFormInterface
    public boolean isSupport(Context context) {
        return XMPushHelper.m17823a(context);
    }

    @Override // cn.jpush.android.api.JThirdPlatFormInterface
    public byte getRomType(Context context) {
        return XMPushHelper.m17817d(context);
    }

    @Override // cn.jpush.android.api.JThirdPlatFormInterface
    public void register(Context context) {
        XMPushHelper.m17818c(context);
    }

    @Override // cn.jpush.android.api.JThirdPlatFormInterface
    public String getRomName() {
        return XMPushHelper.f7116a;
    }

    @Override // cn.jpush.android.api.JThirdPlatFormInterface
    public String getAppkey(Context context) {
        return XMPushHelper.m17816e(context);
    }

    @Override // cn.jpush.android.api.JThirdPlatFormInterface
    public String getAppId(Context context) {
        return XMPushHelper.m17815f(context);
    }

    @Override // cn.jpush.android.api.JThirdPlatFormInterface
    public boolean isNeedClearToken(Context context) {
        return XMPushHelper.m17813h(context);
    }

    @Override // cn.jpush.android.api.JThirdPlatFormInterface
    public void clearNotification(Context context, int i) {
        XMPushHelper.m17822a(context, i);
    }

    @Override // cn.jpush.android.api.JThirdPlatFormInterface
    public void stopPush(Context context) {
        Logger.m18398d(TAG, "stopPush");
        AbstractC6266g.m2825h(context);
    }

    @Override // cn.jpush.android.api.JThirdPlatFormInterface
    public void resumePush(Context context) {
        Logger.m18398d(TAG, "resumePush");
        AbstractC6266g.m2823i(context);
    }
}
