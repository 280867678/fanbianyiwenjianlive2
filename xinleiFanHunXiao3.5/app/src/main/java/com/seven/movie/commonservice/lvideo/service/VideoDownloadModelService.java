package com.seven.movie.commonservice.lvideo.service;

import com.seven.movie.commonservice.common.BizService;
import com.seven.movie.commonservice.dialog.service.ShortVideoListener;
import com.seven.movie.commonservice.lvideo.bean.PhotoAlbumq;

/* loaded from: classes10.dex */
public interface VideoDownloadModelService extends BizService {
    void downloadCachePhoneAlbum(String str, String str2, PhotoAlbumq photoAlbumq, long j, int i, ShortVideoListener shortVideoListener);

    void downloadUrl(String str, String str2);

    void onCancelConcat();
}
