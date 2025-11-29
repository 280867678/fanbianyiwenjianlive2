package com.seven.movie.dialog.view;

import android.content.Context;
import androidx.annotation.NonNull;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.commonsdk.core.RouterHub.CacheComponent;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonservice.cache.service.CacheService;
import com.seven.movie.commonservice.dialog.service.EncodeVideoListener;
import com.seven.movie.commonservice.lvideo.service.VideoDownloadModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.dialog.R;

public class CacheDownAlbumView extends CenterPopupView {
    private EncodeVideoListener encodeVideoListener;
    private CacheService mCacheService = ((CacheService) ARouterUtils.convertServiceForUri(CacheComponent.CACHE_SERVICE));
    private VideoDownloadModelService mVideoDownloadModelService = ((VideoDownloadModelService) ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_DOWNLOAD_MODEL_SERVICE));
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

    protected int getImplLayoutId() {
        return R.layout.m_cache_down_album;
    }

    protected void init() {
        super.init();
    }
}
