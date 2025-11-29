package com.seven.movie.commonres.utils.data;

import android.text.TextUtils;
import com.common.use.util.GsonUtils;
import com.seven.movie.commonservice.api.ApiConstant.CACHE_KEY;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.lvideo.bean.UploadTokenConfigResponse;

public class UploadTokenInfoUtils {
    public static void saveUploadConfig(UploadTokenConfigResponse uploadTokenConfigResponse) {
        SessionManager.getDefault().putCommonCache(CACHE_KEY.UPLOAD_TOKEN_INFO, GsonUtils.toJson(uploadTokenConfigResponse));
    }

    public static UploadTokenConfigResponse getUploadConfig() {
        Object commonCache = SessionManager.getDefault().getCommonCache(CACHE_KEY.UPLOAD_TOKEN_INFO);
        if (TextUtils.isEmpty(commonCache)) {
            return new UploadTokenConfigResponse();
        }
        UploadTokenConfigResponse uploadTokenConfigResponse = (UploadTokenConfigResponse) GsonUtils.fromJson(commonCache, UploadTokenConfigResponse.class);
        if (uploadTokenConfigResponse != null) {
            return uploadTokenConfigResponse;
        }
        return new UploadTokenConfigResponse();
    }
}
