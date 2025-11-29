package com.seven.movie.commonservice.lvideo.service;

import android.util.ArrayMap;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.svideo.bean.QVideoInfo;
import io.reactivex.ObservableTransformer;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0014\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005H&J>\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n2\u0018\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\rH&JF\u0010\u000e\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\rH&J:\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\rH&¨\u0006\u0019"}, m104d2 = {"Lcom/seven/movie/commonservice/lvideo/service/FileCacheService;", "", "destroy", "", "getSearchContentData", "Landroid/util/ArrayMap;", "", "searchContent", "url", "compose", "Lio/reactivex/ObservableTransformer;", "", "callBack", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "searchLike", "params", "Lcom/seven/movie/commonservice/api/BasePageReq;", "Lcom/seven/movie/commonservice/svideo/bean/QVideoInfo;", "isThirdPartyRecommend", "", "", "Lcom/seven/movie/commonservice/content/bean/PVideoPage;", "searchPostsContent", "id", "", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public interface FileCacheService {
    void destroy();

    @NotNull
    ArrayMap<String, String> getSearchContentData();

    void searchContent(@NotNull String str, @NotNull ObservableTransformer observableTransformer, @NotNull NetModelCallback<ArrayMap<String, String>> netModelCallback);

    void searchLike(@NotNull BasePageReq<QVideoInfo> basePageReq, boolean z, @NotNull ObservableTransformer observableTransformer, @NotNull NetModelCallback<List<PVideoPage>> netModelCallback);

    void searchPostsContent(int i, @NotNull String str, @NotNull ObservableTransformer observableTransformer, @NotNull NetModelCallback<String> netModelCallback);
}
