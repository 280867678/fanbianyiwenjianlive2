package com.seven.movie.commonservice.cache;

import kotlin.Metadata;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m104d2 = {"Lcom/seven/movie/commonservice/cache/AvatarInfoCache;", "", "()V", "isUploadAvatar", "", "()Z", "setUploadAvatar", "(Z)V", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class AvatarInfoCache {
    public static final AvatarInfoCache INSTANCE = new AvatarInfoCache();
    private static boolean isUploadAvatar;

    private AvatarInfoCache() {
    }

    public final boolean isUploadAvatar() {
        return isUploadAvatar;
    }

    public final void setUploadAvatar(boolean z) {
        isUploadAvatar = z;
    }
}
