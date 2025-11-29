package com.seven.movie.commonres.utils;

import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;

/* loaded from: classes10.dex */
public class RedUtils {
    public static boolean isShowSettingRed() {
        return !StringUtils.isNotEmpty(SessionManager.getDefault().getCommonCache("patternLock")) && !TimeUtils.isToday(SessionManager.getDefault().getCommonLongCache("launcher_password"));
    }
}
