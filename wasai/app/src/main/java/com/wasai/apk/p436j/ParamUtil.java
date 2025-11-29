package com.wasai.apk.p436j;

import android.text.TextUtils;
import com.p168a.p169a.JSON;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.bean.ChatUserInfo;
import com.wasai.apk.log.C6080Ls;
import java.util.Map;

/* renamed from: com.wasai.apk.j.n */
/* loaded from: classes2.dex */
public class ParamUtil {
    /* renamed from: a */
    public static String m3839a(Map map) {
        try {
            if (!TextUtils.isEmpty(AppManager.m4489h().m4490g())) {
                map.put("t_token", AppManager.m4489h().m4490g());
            }
            map.put("tokenId", m3840a());
            String a = JSON.m17447a(map);
            C6080Ls.logStack(1, "getParam", a);
            return RUtil.m3837a(a);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public static String m3838a(Map<String, Object> map, boolean z) {
        try {
            if (!TextUtils.isEmpty(AppManager.m4489h().m4490g())) {
                map.put("t_token", AppManager.m4489h().m4490g());
            }
            map.put("tokenId", m3840a());
            String a = JSON.m17447a(map);
            C6047k.m3851a("==--http json==: " + a);
            return RUtil.m3837a(a);
        } catch (Exception e) {
            e.printStackTrace();
            C6047k.m3851a("==--http res==: " + z);
            return "";
        }
    }

    /* renamed from: a */
    private static String m3840a() {
        ChatUserInfo f;
        int i;
        if (AppManager.m4489h() == null || (f = AppManager.m4489h().m4491f()) == null || (i = f.t_id) < 0) {
            return "0";
        }
        return String.valueOf(i);
    }
}
