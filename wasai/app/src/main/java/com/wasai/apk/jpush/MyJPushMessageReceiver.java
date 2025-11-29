package com.wasai.apk.jpush;

import android.content.Context;
import cn.jpush.android.api.JPushMessage;
import cn.jpush.android.service.JPushMessageReceiver;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ChatUserInfo;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.SharedPreferenceHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.socket.ConnectHelper;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class MyJPushMessageReceiver extends JPushMessageReceiver {
    @Override // cn.jpush.android.service.JPushMessageReceiver
    public void onTagOperatorResult(Context context, JPushMessage jPushMessage) {
        super.onTagOperatorResult(context, jPushMessage);
    }

    @Override // cn.jpush.android.service.JPushMessageReceiver
    public void onCheckTagOperatorResult(Context context, JPushMessage jPushMessage) {
        super.onCheckTagOperatorResult(context, jPushMessage);
    }

    @Override // cn.jpush.android.service.JPushMessageReceiver
    public void onAliasOperatorResult(Context context, JPushMessage jPushMessage) {
        C6047k.m3851a("设置别名: code " + jPushMessage.getErrorCode());
        if (jPushMessage.getErrorCode() == 0) {
            C6047k.m3851a(" 极光别名alisa: " + jPushMessage.getAlias());
            C6047k.m3851a(" 极光别名alisa toString: " + jPushMessage.toString());
            SharedPreferenceHelper.m4331e(context, jPushMessage.getAlias());
            m3796b(context);
        }
        super.onAliasOperatorResult(context, jPushMessage);
    }

    @Override // cn.jpush.android.service.JPushMessageReceiver
    public void onMobileNumberOperatorResult(Context context, JPushMessage jPushMessage) {
        super.onMobileNumberOperatorResult(context, jPushMessage);
    }

    @Override // cn.jpush.android.service.JPushMessageReceiver
    public void onConnected(Context context, boolean z) {
        if (z) {
            ConnectHelper.get().checkConnect();
        }
    }

    /* renamed from: b */
    private void m3796b(Context context) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", m3797a(context));
        OkHttpUtils.m387e().m380a(ChatApi.f21819ao).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.jpush.MyJPushMessageReceiver.1
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
            }
        });
    }

    /* renamed from: a */
    public String m3797a(Context context) {
        if (AppManager.m4489h() == null) {
            return "";
        }
        ChatUserInfo f = AppManager.m4489h().m4491f();
        if (f == null) {
            return String.valueOf(SharedPreferenceHelper.m4355a(context.getApplicationContext()).t_id);
        }
        int i = f.t_id;
        if (i >= 0) {
            return String.valueOf(i);
        }
        return "";
    }
}
