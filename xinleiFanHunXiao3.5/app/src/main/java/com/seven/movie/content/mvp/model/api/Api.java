package com.seven.movie.content.mvp.model.api;

import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.content.bean.DeleteLikeq;
import com.seven.movie.commonservice.content.bean.Likeq;
import com.seven.movie.commonservice.content.bean.McnInfoDetailInfop;
import com.seven.movie.commonservice.content.bean.McnInfoDetailInfoq;
import com.seven.movie.commonservice.content.bean.McnInfop;
import com.seven.movie.commonservice.content.bean.McnInfoq;
import com.seven.movie.commonservice.content.bean.PCollect;
import com.seven.movie.commonservice.content.bean.PUpVideoPage;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import io.reactivex.Observable;
import java.util.List;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes11.dex */
public interface Api {
    @POST("/api/app/video/likes/addLikes")
    Observable<BaseRep<Boolean>> addLikes(@Body BaseReq<Likeq> baseReq);

    @POST("/api/app/video/likes/queryGirlList")
    Observable<BaseRep<List<PActress>>> queryGirlList(@Body BasePageReq basePageReq);

    @POST("/api/app/video/likes/queryLikes")
    Observable<BaseRep<PCollect>> queryLikes(@Body BaseReq<Likeq> baseReq);

    @POST("/api/app/video/likes/queryLikesByLongVod")
    Observable<BaseRep<List<PUpVideoPage>>> queryLikesByLongVod(@Body BasePageReq basePageReq);

    @POST("/api/app/video/vodUp/queryModulePage")
    Observable<BaseRep<List<McnInfop>>> queryModulePage(@Body BasePageReq<McnInfoq> basePageReq);

    @POST("/api/app/video/vodUp/queryModuleUpInfo")
    Observable<BaseRep<McnInfoDetailInfop>> queryModuleUpInfo(@Body BaseReq<McnInfoDetailInfoq> baseReq);

    @POST("/api/app/video/vodUp/queryModuleVodInfoPage")
    Observable<BaseRep<List<PVideoPage>>> queryModuleVodInfoPage(@Body BasePageReq<McnInfoDetailInfoq> basePageReq);

    @POST("/api/app/video/likes/removeLikes")
    Observable<BaseRep<Boolean>> removeLikes(@Body BaseReq<DeleteLikeq> baseReq);
}
