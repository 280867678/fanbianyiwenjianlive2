package com.seven.movie.dialog.view;

import android.content.Context;
import androidx.annotation.NonNull;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.service.CacheService;
import com.seven.movie.commonservice.dialog.service.EncodeVideoListener;
import com.seven.movie.commonservice.lvideo.service.VideoDownloadModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.dialog.C4417R;

/* loaded from: classes11.dex */
public class CacheDownAlbumView extends CenterPopupView {
    private EncodeVideoListener encodeVideoListener;
    private CacheService mCacheService = (CacheService) ARouterUtils.convertServiceForUri(RouterHub.CacheComponent.CACHE_SERVICE);
    private VideoDownloadModelService mVideoDownloadModelService = (VideoDownloadModelService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_DOWNLOAD_MODEL_SERVICE);
    private String movieName;
    private String moviePath;
    private int videoType;

    public CacheDownAlbumView(@NonNull Context context, String str, String str2, int i, EncodeVideoListener encodeVideoListener) {
        super(context);
        this.moviePath = str;
        this.movieName = str2;
        this.videoType = i;
        this.encodeVideoListener = encodeVideoListener;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_cache_down_album;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
    }
}
