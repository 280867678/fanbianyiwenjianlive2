package com.seven.movie.imgsearch.mvp.model.api;

import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.imgsearch.mvp.model.entity.ImgSearchDomain;
import com.seven.movie.imgsearch.mvp.model.entity.RepData;
import io.reactivex.Observable;
import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes13.dex */
public interface Api {
    public static final String BASE_URL = "https://staging110.dsccei.com/";

    @POST("/api/app/video/domain/querySearchImageDomain")
    Observable<BaseRep<ImgSearchDomain>> querySearchImageDomain(@Body BaseReq baseReq);

    @POST("/api/internel/v1/search_image")
    Observable<RepData> searchImage(@Body RequestBody requestBody);
}
