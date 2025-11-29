package com.seven.movie.commonres.utils;

import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import kotlin.Metadata;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004¨\u0006\b"}, m104d2 = {"Lcom/seven/movie/commonres/utils/VideoBuyTipsManager;", "", "()V", "getVideoBuyTips", "", "setVideoBuyTips", "", "isBuyTips", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class VideoBuyTipsManager {
    public static final VideoBuyTipsManager INSTANCE = new VideoBuyTipsManager();

    public final boolean getVideoBuyTips() {
        return false;
    }

    private VideoBuyTipsManager() {
    }

    public final void setVideoBuyTips(boolean z) {
        SessionManager.getDefault().getCommonBoolCache(ApiConstant.VIDEO_BUY_TIPS, z);
    }
}
