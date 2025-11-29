package com.seven.movie.commonservice.p071im.service;

import com.luck.picture.lib.config.PictureConfig;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u000b"}, m231d2 = {"Lcom/seven/movie/commonservice/im/service/WorkCodeInfoCallBack;", "", "getImgInfo", "", "img", "", "getUploadLogName", "name", "getVideoInfo", PictureConfig.EXTRA_VIDEO_PATH, "coverImg", "CommonService_release"}, m230k = 1, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.commonservice.im.service.WorkCodeInfoCallBack */
/* loaded from: classes10.dex */
public interface WorkCodeInfoCallBack {
    void getImgInfo(@Nullable String str);

    void getUploadLogName(@Nullable String str);

    void getVideoInfo(@Nullable String str, @Nullable String str2);
}
