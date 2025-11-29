package com.seven.movie.commonres.utils.data;

import android.text.TextUtils;
import com.common.use.util.GsonUtils;
import com.seven.movie.commonservice.api.ApiConstant.CACHE_KEY;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.lvideo.bean.UploadInfoConfig;

public class UploadInfoUtils {
    public static void saveUploadInfoConfig(UploadInfoConfig uploadInfoConfig) {
        SessionManager.getDefault().putCommonCache(CACHE_KEY.UPLOAD_INFO, GsonUtils.toJson(uploadInfoConfig));
    }

    public static UploadInfoConfig getUploadConfig() {
        Object commonCache = SessionManager.getDefault().getCommonCache(CACHE_KEY.UPLOAD_INFO);
        if (TextUtils.isEmpty(commonCache)) {
            return new UploadInfoConfig();
        }
        UploadInfoConfig uploadInfoConfig = (UploadInfoConfig) GsonUtils.fromJson(commonCache, UploadInfoConfig.class);
        if (uploadInfoConfig != null) {
            return uploadInfoConfig;
        }
        return new UploadInfoConfig();
    }
}
