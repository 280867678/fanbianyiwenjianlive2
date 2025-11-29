package com.seven.movie.commonres.utils.data;

import android.text.TextUtils;
import com.common.use.util.GsonUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.user.bean.UploadTokenFeedBackResponse;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¨\u0006\b"}, m104d2 = {"Lcom/seven/movie/commonres/utils/data/UploadFeedBackInfoUtils;", "", "()V", "getUploadConfig", "Lcom/seven/movie/commonservice/user/bean/UploadTokenFeedBackResponse;", "saveUploadInfoConfig", "", "uploadInfoConfig", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class UploadFeedBackInfoUtils {
    public static final UploadFeedBackInfoUtils INSTANCE = new UploadFeedBackInfoUtils();

    private UploadFeedBackInfoUtils() {
    }

    public final void saveUploadInfoConfig(@Nullable UploadTokenFeedBackResponse uploadTokenFeedBackResponse) {
        SessionManager.getDefault().putCommonCache(ApiConstant.CACHE_KEY.UPLOAD_FEED_BACK_INFO, GsonUtils.toJson(uploadTokenFeedBackResponse));
    }

    @Nullable
    public final UploadTokenFeedBackResponse getUploadConfig() {
        String commonCache = SessionManager.getDefault().getCommonCache(ApiConstant.CACHE_KEY.UPLOAD_FEED_BACK_INFO);
        if (TextUtils.isEmpty(commonCache)) {
            return new UploadTokenFeedBackResponse();
        }
        UploadTokenFeedBackResponse uploadTokenFeedBackResponse = (UploadTokenFeedBackResponse) GsonUtils.fromJson(commonCache, (Class<Object>) UploadTokenFeedBackResponse.class);
        return uploadTokenFeedBackResponse != null ? uploadTokenFeedBackResponse : new UploadTokenFeedBackResponse();
    }
}
