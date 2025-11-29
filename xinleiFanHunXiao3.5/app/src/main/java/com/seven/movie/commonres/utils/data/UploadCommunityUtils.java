package com.seven.movie.commonres.utils.data;

import android.text.TextUtils;
import com.common.use.util.GsonUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.uploadfile.bean.UploadMinioTokenp;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, m104d2 = {"Lcom/seven/movie/commonres/utils/data/UploadCommunityUtils;", "", "()V", "communityKey", "", "getUploadConfig", "Lcom/seven/movie/commonservice/uploadfile/bean/UploadMinioTokenp;", "saveUploadConfig", "", "uploadMinioTokenp", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class UploadCommunityUtils {
    public static final UploadCommunityUtils INSTANCE = new UploadCommunityUtils();
    private static final String communityKey = "community_key";

    private UploadCommunityUtils() {
    }

    public final void saveUploadConfig(@NotNull UploadMinioTokenp uploadMinioTokenp) {
        Intrinsics.checkNotNullParameter(uploadMinioTokenp, "uploadMinioTokenp");
        SessionManager.getDefault().putCommonCache(communityKey, GsonUtils.toJson(uploadMinioTokenp));
    }

    @NotNull
    public final UploadMinioTokenp getUploadConfig() {
        String commonCache = SessionManager.getDefault().getCommonCache(communityKey);
        if (TextUtils.isEmpty(commonCache)) {
            return new UploadMinioTokenp();
        }
        UploadMinioTokenp uploadMinioTokenp = (UploadMinioTokenp) GsonUtils.fromJson(commonCache, (Class<Object>) UploadMinioTokenp.class);
        return uploadMinioTokenp != null ? uploadMinioTokenp : new UploadMinioTokenp();
    }
}
