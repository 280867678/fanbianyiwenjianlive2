package com.seven.movie.commonservice.lvideo.service;

import com.seven.movie.commonservice.common.BizService;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\"\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH&¨\u0006\n"}, m104d2 = {"Lcom/seven/movie/commonservice/lvideo/service/SharePostService;", "Lcom/seven/movie/commonservice/common/BizService;", "SendPost", "", "movieId", "", "videoType", "sharePost", "title", "", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public interface SharePostService extends BizService {
    void SendPost(int i, int i2);

    void sharePost(int i, int i2, @Nullable String str);
}
