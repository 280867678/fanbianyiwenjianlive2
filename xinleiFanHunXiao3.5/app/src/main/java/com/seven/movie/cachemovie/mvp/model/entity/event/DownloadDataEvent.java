package com.seven.movie.cachemovie.mvp.model.entity.event;

import com.seven.movie.commonservice.cache.bean.DownloadData;
import java.io.Serializable;

/* loaded from: classes9.dex */
public class DownloadDataEvent implements Serializable {
    private DownloadData data;

    public DownloadDataEvent(DownloadData downloadData) {
        this.data = downloadData;
    }

    public DownloadData getData() {
        return this.data;
    }

    public void setData(DownloadData downloadData) {
        this.data = downloadData;
    }
}
