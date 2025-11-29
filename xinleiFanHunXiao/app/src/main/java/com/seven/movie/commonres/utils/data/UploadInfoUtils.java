package com.seven.movie.commonres.utils.data;

import android.text.TextUtils;
import com.common.use.util.GsonUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.lvideo.bean.UploadInfoConfig;

/* loaded from: classes10.dex */
public class UploadInfoUtils {
    public static void saveUploadInfoConfig(UploadInfoConfig uploadInfoConfig) {
        SessionManager.getDefault().putCommonCache(ApiConstant.CACHE_KEY.UPLOAD_INFO, GsonUtils.toJson(uploadInfoConfig));
    }

    public static UploadInfoConfig getUploadConfig() {
        String commonCache = SessionManager.getDefault().getCommonCache(ApiConstant.CACHE_KEY.UPLOAD_INFO);
        if (TextUtils.isEmpty(commonCache)) {
            return new UploadInfoConfig();
        }
        UploadInfoConfig uploadInfoConfig = (UploadInfoConfig) GsonUtils.fromJson(commonCache, (Class<Object>) UploadInfoConfig.class);
        return uploadInfoConfig != null ? uploadInfoConfig : new UploadInfoConfig();
    }
}
