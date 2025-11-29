package com.seven.movie.player.mvp.model.api;

import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.content.bean.Likeq;
import com.seven.movie.commonservice.content.bean.PCollect;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.content.bean.PageParamReq;
import com.seven.movie.commonservice.content.bean.VideoListBean;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.p069ad.bean.PVideoAddr;
import com.seven.movie.commonservice.p069ad.bean.PVideoDetail;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.svideo.bean.QVideoInfo;
import com.seven.movie.commonservice.user.bean.Feedbackq;
import com.seven.movie.player.mvp.model.entity.rep.PHotSearch;
import com.seven.movie.player.mvp.model.entity.rep.SearchTypeBean;
import com.seven.movie.player.mvp.model.entity.req.AddrParamReq;
import com.seven.movie.player.mvp.model.entity.req.AvQueryBean;
import com.seven.movie.player.mvp.model.entity.req.DownAdressReq;
import com.seven.movie.player.mvp.model.entity.req.HistoryInfoq;
import com.seven.movie.player.mvp.model.entity.req.IsLikeReq;
import com.seven.movie.player.mvp.model.entity.req.QActress;
import com.seven.movie.player.mvp.model.entity.req.QVideo;
import io.reactivex.Observable;
import java.util.List;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes3.dex */
public interface Api {
    @POST("/api/app/video/likes/addHistory")
    Observable<BaseRep> addHistory(@Body BaseReq<HistoryInfoq> baseReq);

    @POST("/api/app/video/info/getDownloadAddr")
    Observable<BaseRep<PVideoAddr>> getDownloadAddr(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/video/info/getFcDownloadAddr")
    Observable<BaseRep<List<PVideoAddr>>> getFcDownloadAddr(@Body BaseReq<DownAdressReq> baseReq);

    @POST("/api/app/video/info/getFcPlayAddr")
    Observable<BaseRep<PVideoAddr>> getFcPlayAddr(@Body BaseReq<AddrParamReq> baseReq);

    @POST("/api/app/video/info/newPlayAddr")
    Observable<BaseRep<PVideoAddr>> getPlayAddr(@Body BaseReq<AddressInfoq> baseReq);

    @POST("/api/app/video/bootads/queryBootads")
    Observable<BaseRep<List<PBootADs>>> queryBootads(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/video/vodFemale/queryFemaleByModuleParams")
    Observable<BaseRep<List<PActress>>> queryFemaleByModuleParams(@Body BasePageReq basePageReq);

    @POST("/api/app/video/vodFemale/queryFemaleByParams")
    Observable<BaseRep<List<PActress>>> queryFemaleByParams(@Body BasePageReq<AvQueryBean> basePageReq);

    @POST("/api/app/video/info/queryHomePage")
    Observable<BaseRep<List<PVideoPage>>> queryHomePage(@Body BasePageReq<QVideo> basePageReq);

    @POST("/api/app/video/info/queryHomeRankPage")
    Observable<BaseRep<List<PVideoPage>>> queryHomeRankPage(@Body BasePageReq<Integer> basePageReq);

    @POST("/api/app/video/info/queryHotSearch")
    Observable<BaseRep<PHotSearch>> queryHotSearch(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/video/likes/queryLikes")
    Observable<BaseRep<PCollect>> queryLikes(@Body BaseReq<Likeq> baseReq);

    @POST("/api/app/video/info/queryVodByFemaleId")
    Observable<BaseRep<List<PVideoPage>>> queryVodByFemaleId(@Body BasePageReq<QActress> basePageReq);

    @POST("/api/app/video/vodType/recommendType")
    Observable<BaseRep<List<SearchTypeBean>>> recommendType(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/video/info/searchByContent")
    Observable<BaseRep<List<String>>> searchByContent(@Body BasePageReq basePageReq);

    @POST("/api/app/video/info/searchByParams")
    Observable<BaseRep<List<String>>> searchByParams(@Body BasePageReq basePageReq);

    @POST("/api/app/video/info/searchDetail")
    Observable<BaseRep<PVideoDetail>> searchDetail(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/video/info/searchEpisodePage")
    Observable<BaseRep<List<VideoListBean>>> searchEpisodePage(@Body BaseReq<PageParamReq> baseReq);

    @POST("/api/app/video/info/searchLike")
    Observable<BaseRep<List<PVideoPage>>> searchLike1(@Body BasePageReq<QVideoInfo> basePageReq);

    @POST("/api/app/video/info/searchOptLike")
    Observable<BaseRep<String>> searchOpLike(@Body BasePageReq<QVideoInfo> basePageReq);

    @POST("/api/app/video/info/searchOptLikeNew")
    Observable<BaseRep<List<PVideoPage>>> searchOptLikeNew(@Body BasePageReq<QVideoInfo> basePageReq);

    @POST("/api/app/video/vodType/searchType")
    Observable<BaseRep<List<SearchTypeBean>>> searchType(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/member/feedback/submitFeedback")
    Observable<BaseRep> submitFeedback(@Body BaseReq<Feedbackq> baseReq);

    @POST("/api/app/video/info/userIsLikeSet")
    Observable<BaseRep> userIsLikeSet(@Body BaseReq<IsLikeReq> baseReq);
}
