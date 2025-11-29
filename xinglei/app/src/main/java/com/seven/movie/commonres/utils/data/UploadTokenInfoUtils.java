package com.seven.movie.commonres.utils.data;

import android.text.TextUtils;
import com.common.use.util.GsonUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.lvideo.bean.UploadTokenConfigResponse;

/* loaded from: classes10.dex */
public class UploadTokenInfoUtils {
    public static void saveUploadConfig(UploadTokenConfigResponse uploadTokenConfigResponse) {
        SessionManager.getDefault().putCommonCache(ApiConstant.CACHE_KEY.UPLOAD_TOKEN_INFO, GsonUtils.toJson(uploadTokenConfigResponse));
    }

    public static UploadTokenConfigResponse getUploadConfig() {
        String commonCache = SessionManager.getDefault().getCommonCache(ApiConstant.CACHE_KEY.UPLOAD_TOKEN_INFO);
        if (TextUtils.isEmpty(commonCache)) {
            return new UploadTokenConfigResponse();
        }
        UploadTokenConfigResponse uploadTokenConfigResponse = (UploadTokenConfigResponse) GsonUtils.fromJson(commonCache, (Class<Object>) UploadTokenConfigResponse.class);
        return uploadTokenConfigResponse != null ? uploadTokenConfigResponse : new UploadTokenConfigResponse();
    }
}
