package cn.jpush.android.helper;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.api.JCoreManager;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p144d.C1356d;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.helper.c */
/* loaded from: classes.dex */
public class C1374c {
    /* renamed from: a */
    public static void m18379a(Context context, int i, String str, JSONObject jSONObject) {
        if (context != null) {
            Logger.m18398d("JPushReportHelper", "reportPushAnylysis code:" + i + ", msg:" + str + ", jsonExtra:" + jSONObject);
            Bundle bundle = new Bundle();
            bundle.putInt(JThirdPlatFormInterface.KEY_CODE, i);
            bundle.putString("msg", str);
            JCoreManager.onEvent(context, JPushConstants.SDK_TYPE, 87, null, bundle, jSONObject);
            return;
        }
        throw new IllegalArgumentException("NULL context");
    }

    /* renamed from: a */
    public static void m18378a(Context context, JSONObject jSONObject) {
        if (context == null) {
            throw new IllegalArgumentException("NULL context");
        } else if (jSONObject != null && jSONObject.length() > 0) {
            Logger.m18398d("JPushReportHelper", "action:reportOperation - content:" + jSONObject.toString());
            JCoreManager.onEvent(context, JPushConstants.SDK_TYPE, 14, null, null, jSONObject);
        }
    }

    /* renamed from: a */
    public static void m18377a(String str, int i, Context context) {
        m18376a(str, i, (String) null, context);
    }

    /* renamed from: a */
    public static void m18376a(String str, int i, String str2, Context context) {
        if (context == null) {
            Logger.m18398d("JPushReportHelper", "context did not init, return");
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("action:reportActionResult - messageId: " + str + ", code: " + i + "-" + C1381f.m18351a(i));
        if (!TextUtils.isEmpty(str2)) {
            stringBuffer.append("， report content: " + str2);
        }
        String b = C1356d.m18422b(str);
        if (!TextUtils.isEmpty(b)) {
            stringBuffer.append("， report jData:" + b);
        }
        Logger.m18398d("JPushReportHelper", stringBuffer.toString());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(JThirdPlatFormInterface.KEY_MSG_ID, str);
            jSONObject.put("result", i);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("data", str2);
            }
            if (!TextUtils.isEmpty(b)) {
                jSONObject.put("_j_data_", b);
            }
            JSONObject fillBase = JCoreHelper.fillBase(context, jSONObject, "msg_status");
            if (fillBase == null) {
                Logger.m18387ww("JPushReportHelper", "report msg json is null, code: " + i);
                return;
            }
            fillBase.put("type", "msg_status");
            m18378a(context, fillBase);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m18375a(String str, String str2, byte b, int i, Context context) {
        m18374a(str, str2, b, i, context, null);
    }

    /* renamed from: a */
    public static void m18374a(String str, String str2, byte b, int i, Context context, String str3) {
        if (context == null) {
            Logger.m18398d("JPushReportHelper", "context did not init, return");
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("action:reportThirdSDKMsgActionResult - messageId: " + str + ", code: " + i);
        String b2 = C1356d.m18422b(str);
        if (TextUtils.isEmpty(b2) && !TextUtils.isEmpty(str3)) {
            try {
                b2 = new JSONObject(str3).optString("_j_data_", "");
                Logger.m18398d("JPushReportHelper", "get jdata from third push msg:" + b2);
            } catch (Throwable th) {
                Logger.m18398d("JPushReportHelper", "get jdata from third push msg error:" + th.getMessage());
            }
        }
        if (!TextUtils.isEmpty(b2)) {
            stringBuffer.append("， report jData:" + b2);
        }
        Logger.m18398d("JPushReportHelper", stringBuffer.toString());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(JThirdPlatFormInterface.KEY_MSG_ID, str);
            jSONObject.put("tmsg_id", str2);
            jSONObject.put("result", i);
            jSONObject.put("sdk_type", (int) b);
            if (!TextUtils.isEmpty(b2)) {
                jSONObject.put("_j_data_", b2);
            }
            JSONObject fillBase = JCoreHelper.fillBase(context, jSONObject, "third_msg_status");
            if (fillBase == null) {
                Logger.m18387ww("JPushReportHelper", "report third sdk msg json is null, code: " + i);
                return;
            }
            fillBase.put("type", "third_msg_status");
            m18378a(context, fillBase);
        } catch (Throwable unused) {
        }
    }
}
