package com.tencent.open;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.widget.Toast;
import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.connect.auth.QQToken;
import com.tencent.connect.common.BaseApi;
import com.tencent.connect.common.Constants;
import com.tencent.open.p413a.C4195f;
import com.tencent.open.p414b.C4204d;
import com.tencent.open.utils.C4244k;
import com.tencent.open.utils.HttpUtils;

/* compiled from: ProGuard */
/* loaded from: classes.dex */
public class SocialOperation extends BaseApi {
    public static final String GAME_FRIEND_ADD_MESSAGE = "add_msg";
    public static final String GAME_FRIEND_LABEL = "friend_label";
    public static final String GAME_FRIEND_OPENID = "fopen_id";
    public static final String GAME_SIGNATURE = "signature";
    public static final String GAME_UNION_ID = "unionid";
    public static final String GAME_UNION_NAME = "union_name";
    public static final String GAME_ZONE_ID = "zoneid";

    public SocialOperation(QQToken qQToken) {
        super(qQToken);
    }

    public void makeFriend(Activity activity, Bundle bundle) {
        C4195f.m5591c("openSDK_LOG.GameAppOperation", "-->makeFriend()  -- start");
        if (bundle == null) {
            C4195f.m5588e("openSDK_LOG.GameAppOperation", "-->makeFriend params is null");
            C4204d.m5562a().m5560a(this.f18733b.getOpenId(), this.f18733b.getAppId(), Constants.VIA_MAKE_FRIEND, Constants.VIA_REPORT_TYPE_MAKE_FRIEND, "18", "1");
            return;
        }
        String string = bundle.getString(GAME_FRIEND_OPENID);
        if (TextUtils.isEmpty(string)) {
            C4195f.m5588e("openSDK_LOG.GameAppOperation", "-->make friend, fOpenid is empty.");
            C4204d.m5562a().m5560a(this.f18733b.getOpenId(), this.f18733b.getAppId(), Constants.VIA_MAKE_FRIEND, Constants.VIA_REPORT_TYPE_MAKE_FRIEND, "18", "1");
            return;
        }
        String string2 = bundle.getString(GAME_FRIEND_LABEL);
        String string3 = bundle.getString(GAME_FRIEND_ADD_MESSAGE);
        String a = C4244k.m5465a(activity);
        String openId = this.f18733b.getOpenId();
        String appId = this.f18733b.getAppId();
        C4195f.m5597a("openSDK_LOG.GameAppOperation", "-->make friend, fOpenid: " + string + " | label: " + string2 + " | message: " + string3 + " | openid: " + openId + " | appid:" + appId);
        StringBuffer stringBuffer = new StringBuffer("mqqapi://gamesdk/add_friend?src_type=app&version=1");
        StringBuilder sb = new StringBuilder();
        sb.append("&fopen_id=");
        sb.append(Base64.encodeToString(C4244k.m5435i(string), 2));
        stringBuffer.append(sb.toString());
        if (!TextUtils.isEmpty(openId)) {
            stringBuffer.append("&open_id=" + Base64.encodeToString(C4244k.m5435i(openId), 2));
        }
        if (!TextUtils.isEmpty(appId)) {
            stringBuffer.append("&app_id=" + appId);
        }
        if (!TextUtils.isEmpty(string2)) {
            stringBuffer.append("&friend_label=" + Base64.encodeToString(C4244k.m5435i(string2), 2));
        }
        if (!TextUtils.isEmpty(string3)) {
            stringBuffer.append("&add_msg=" + Base64.encodeToString(C4244k.m5435i(string3), 2));
        }
        if (!TextUtils.isEmpty(a)) {
            stringBuffer.append("&app_name=" + Base64.encodeToString(C4244k.m5435i(a), 2));
        }
        C4195f.m5597a("openSDK_LOG.GameAppOperation", "-->make friend, url: " + stringBuffer.toString());
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(stringBuffer.toString()));
        if (!m5719a(intent) || C4244k.m5440f(activity, "5.1.0")) {
            C4195f.m5589d("openSDK_LOG.GameAppOperation", "-->make friend, there is no activity.");
            m5650a(activity);
            C4204d.m5562a().m5560a(this.f18733b.getOpenId(), this.f18733b.getAppId(), Constants.VIA_MAKE_FRIEND, Constants.VIA_REPORT_TYPE_MAKE_FRIEND, "18", "1");
        } else {
            C4195f.m5591c("openSDK_LOG.GameAppOperation", "-->makeFriend target activity found, qqver greater than 5.1.0");
            try {
                activity.startActivity(intent);
                C4204d.m5562a().m5560a(this.f18733b.getOpenId(), this.f18733b.getAppId(), Constants.VIA_MAKE_FRIEND, Constants.VIA_REPORT_TYPE_MAKE_FRIEND, "18", "0");
            } catch (Exception e) {
                C4195f.m5593b("openSDK_LOG.GameAppOperation", "-->make friend, start activity exception.", e);
                m5650a(activity);
                C4204d.m5562a().m5560a(this.f18733b.getOpenId(), this.f18733b.getAppId(), Constants.VIA_MAKE_FRIEND, Constants.VIA_REPORT_TYPE_MAKE_FRIEND, "18", "1");
            }
        }
        C4195f.m5591c("openSDK_LOG.GameAppOperation", "-->makeFriend()  -- end");
    }

    public void bindQQGroup(Activity activity, Bundle bundle) {
        C4195f.m5591c("openSDK_LOG.GameAppOperation", "-->bindQQGroup()  -- start");
        if (activity == null) {
            C4195f.m5588e("openSDK_LOG.GameAppOperation", "-->bindQQGroup, activity is empty.");
            C4204d.m5562a().m5560a(this.f18733b.getOpenId(), this.f18733b.getAppId(), Constants.VIA_BIND_GROUP, "18", "18", "1");
        } else if (bundle == null) {
            Toast.makeText(activity, "Bundle参数为空", 0).show();
            C4195f.m5588e("openSDK_LOG.GameAppOperation", "-->bindQQGroup, params is empty.");
            C4204d.m5562a().m5560a(this.f18733b.getOpenId(), this.f18733b.getAppId(), Constants.VIA_BIND_GROUP, "18", "18", "1");
        } else {
            String a = C4244k.m5465a(activity);
            StringBuffer stringBuffer = new StringBuffer("mqqapi://gamesdk/bind_group?src_type=app&version=1");
            if (!TextUtils.isEmpty(a)) {
                stringBuffer.append("&app_name=" + Base64.encodeToString(C4244k.m5435i(a), 2));
            }
            String string = bundle.getString(GAME_UNION_ID);
            if (TextUtils.isEmpty(string)) {
                Toast.makeText(activity, "游戏公会ID为空", 0).show();
                C4195f.m5588e("openSDK_LOG.GameAppOperation", "-->bindQQGroup, game union id is empty.");
                C4204d.m5562a().m5560a(this.f18733b.getOpenId(), this.f18733b.getAppId(), Constants.VIA_BIND_GROUP, "18", "18", "1");
                return;
            }
            stringBuffer.append("&unionid=" + Base64.encodeToString(C4244k.m5435i(string), 2));
            String string2 = bundle.getString(GAME_UNION_NAME);
            if (TextUtils.isEmpty(string2)) {
                Toast.makeText(activity, "游戏公会名称为空", 0).show();
                C4195f.m5588e("openSDK_LOG.GameAppOperation", "-->bindQQGroup, game union name is empty.");
                C4204d.m5562a().m5560a(this.f18733b.getOpenId(), this.f18733b.getAppId(), Constants.VIA_BIND_GROUP, "18", "18", "1");
                return;
            }
            stringBuffer.append("&union_name=" + Base64.encodeToString(C4244k.m5435i(string2), 2));
            String string3 = bundle.getString(GAME_ZONE_ID);
            if (TextUtils.isEmpty(string3)) {
                Toast.makeText(activity, "游戏区域ID为空", 0).show();
                C4195f.m5588e("openSDK_LOG.GameAppOperation", "-->bindQQGroup, game zone id  is empty.");
                C4204d.m5562a().m5560a(this.f18733b.getOpenId(), this.f18733b.getAppId(), Constants.VIA_BIND_GROUP, "18", "18", "1");
                return;
            }
            stringBuffer.append("&zoneid=" + Base64.encodeToString(C4244k.m5435i(string3), 2));
            String string4 = bundle.getString(GAME_SIGNATURE);
            if (TextUtils.isEmpty(string4)) {
                Toast.makeText(activity, "游戏签名为空", 0).show();
                C4195f.m5588e("openSDK_LOG.GameAppOperation", "-->bindQQGroup, game signature is empty.");
                C4204d.m5562a().m5560a(this.f18733b.getOpenId(), this.f18733b.getAppId(), Constants.VIA_BIND_GROUP, "18", "18", "1");
                return;
            }
            stringBuffer.append("&signature=" + Base64.encodeToString(C4244k.m5435i(string4), 2));
            String openId = this.f18733b.getOpenId();
            if (!TextUtils.isEmpty(openId)) {
                stringBuffer.append("&openid=" + Base64.encodeToString(C4244k.m5435i(openId), 2));
                Bundle b = m5716b();
                for (String str : b.keySet()) {
                    b.putString(str, Base64.encodeToString(C4244k.m5435i(b.getString(str)), 2));
                }
                stringBuffer.append(ContainerUtils.FIELD_DELIMITER + HttpUtils.encodeUrl(b));
                C4195f.m5597a("openSDK_LOG.GameAppOperation", "-->bindQQGroup, url: " + stringBuffer.toString());
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(stringBuffer.toString()));
                if (!m5719a(intent) || C4244k.m5440f(activity, "5.1.0")) {
                    C4195f.m5589d("openSDK_LOG.GameAppOperation", "-->bind group, there is no activity, show download page.");
                    C4204d.m5562a().m5560a(this.f18733b.getOpenId(), this.f18733b.getAppId(), Constants.VIA_BIND_GROUP, "18", "18", "1");
                    m5650a(activity);
                } else {
                    C4195f.m5591c("openSDK_LOG.GameAppOperation", "-->bingQQGroup target activity found, qqver > 5.1.0");
                    try {
                        activity.startActivity(intent);
                        C4204d.m5562a().m5560a(this.f18733b.getOpenId(), this.f18733b.getAppId(), Constants.VIA_BIND_GROUP, "18", "18", "0");
                    } catch (Exception e) {
                        C4195f.m5593b("openSDK_LOG.GameAppOperation", "-->bind group, start activity exception.", e);
                        C4204d.m5562a().m5560a(this.f18733b.getOpenId(), this.f18733b.getAppId(), Constants.VIA_BIND_GROUP, "18", "18", "1");
                        m5650a(activity);
                    }
                }
                C4195f.m5591c("openSDK_LOG.GameAppOperation", "-->bindQQGroup()  -- end");
                return;
            }
            Toast.makeText(activity, "Openid为空", 0).show();
            C4195f.m5588e("openSDK_LOG.GameAppOperation", "-->bindQQGroup, openid is empty.");
            C4204d.m5562a().m5560a(this.f18733b.getOpenId(), this.f18733b.getAppId(), Constants.VIA_BIND_GROUP, "18", "18", "1");
        }
    }

    /* renamed from: a */
    private void m5650a(Activity activity) {
        m5649a(activity, "");
    }

    /* renamed from: a */
    private void m5649a(Activity activity, String str) {
        new TDialog(activity, "", m5717a(str), null, this.f18733b).show();
    }
}
