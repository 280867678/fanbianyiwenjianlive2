package com.seven.movie.comment.mvp.model.api;

import com.seven.movie.comment.mvp.model.entity.PLikeComment;
import com.seven.movie.comment.mvp.model.entity.PReportComment;
import com.seven.movie.comment.mvp.model.entity.PSubmitComment;
import com.seven.movie.comment.mvp.model.entity.QSubmitComment;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.comment.bean.PQueryComment;
import com.seven.movie.commonservice.comment.bean.QQueryComment;
import io.reactivex.Observable;
import java.util.List;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes9.dex */
public interface Api {
    @POST("/api/app/video/comment/deleteComment")
    Observable<BaseRep<Boolean>> deleteComment(@Body BaseReq<QQueryComment> baseReq);

    @POST("/api/app/video/comment/likeComment")
    Observable<BaseRep<PLikeComment>> likeComment(@Body BaseReq baseReq);

    @POST("/api/app/video/comment/queryChildComment")
    Observable<BaseRep<List<PQueryComment>>> queryChildComment(@Body BasePageReq<QQueryComment> basePageReq);

    @POST("/api/app/video/comment/queryComment")
    Observable<BaseRep<List<PQueryComment>>> queryComment(@Body BasePageReq<QQueryComment> basePageReq);

    @POST("/api/app/video/comment/reportComment")
    Observable<BaseRep<PReportComment>> reportComment(@Body BaseReq baseReq);

    @POST("/api/app/video/comment/submitComment")
    Observable<BaseRep<PSubmitComment>> submitComment(@Body BaseReq<QSubmitComment> baseReq);
}
