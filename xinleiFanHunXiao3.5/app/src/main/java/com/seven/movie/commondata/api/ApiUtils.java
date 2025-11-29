package com.seven.movie.commondata.api;

import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.api.ApiConstant;

/* loaded from: classes10.dex */
public class ApiUtils {
    public static boolean urlIsCipher(String str) {
        return !StringUtils.isEmpty(str) && str.contains(ApiConstant.FILE_CIPHER);
    }
}
