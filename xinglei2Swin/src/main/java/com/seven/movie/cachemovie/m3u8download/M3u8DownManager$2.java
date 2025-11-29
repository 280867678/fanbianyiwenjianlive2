package com.seven.movie.cachemovie.m3u8download;

import com.seven.movie.commonservice.cache.bean.DownloadData;
import java.util.Comparator;

class M3u8DownManager$2 implements Comparator<DownloadData> {
    final /* synthetic */ M3u8DownManager this$0;

    M3u8DownManager$2(M3u8DownManager m3u8DownManager) {
        this.this$0 = m3u8DownManager;
    }

    public int compare(DownloadData downloadData, DownloadData downloadData2) {
        return (int) (downloadData.getAddTime() - downloadData2.getAddTime());
    }
}
