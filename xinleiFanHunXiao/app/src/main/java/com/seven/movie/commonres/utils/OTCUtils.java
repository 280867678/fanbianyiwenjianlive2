package com.seven.movie.commonres.utils;

import android.text.TextUtils;
import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.cache.entity.SessionSysConfig;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class OTCUtils {
    public static HashMap<String, Object> getOTCUData() {
        HashMap<String, Object> hashMap = new HashMap<>();
        if (SessionManager.getDefault().isLogin()) {
            SessionSysConfig sessionSysConfig = SessionManager.getDefault().getSessionSysConfig();
            if (!TextUtils.isEmpty(sessionSysConfig.getOTCTtoken())) {
                hashMap.put("appToken", StringUtils.emptyString(sessionSysConfig.getOTCTtoken()));
            }
        }
        return hashMap;
    }
}
