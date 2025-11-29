package com.seven.movie.cachemovie.mvp.model.entity;

import com.seven.movie.common.mvp.model.entity.DeleteBean;
import com.seven.movie.commonservice.cache.bean.DownloadData;

/* loaded from: classes9.dex */
public class CacheBean extends DeleteBean {
    private DownloadData mDownloadData;

    public CacheBean() {
    }

    public CacheBean(DownloadData downloadData) {
        this.mDownloadData = downloadData;
    }

    public DownloadData getDownloadData() {
        return this.mDownloadData;
    }

    public void setDownloadData(DownloadData downloadData) {
        this.mDownloadData = downloadData;
    }
}
