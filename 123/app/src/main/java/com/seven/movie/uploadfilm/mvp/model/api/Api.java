package com.seven.movie.uploadfilm.mvp.model.api;

import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.uploadfile.bean.UploadMinioTokenp;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes5.dex */
public interface Api {
    @POST("/api/app/video/shortvideo/getPostsUploadMinioToken")
    Observable<BaseRep<UploadMinioTokenp>> getPostsUploadMinioToken(@Body BaseReq baseReq);
}
