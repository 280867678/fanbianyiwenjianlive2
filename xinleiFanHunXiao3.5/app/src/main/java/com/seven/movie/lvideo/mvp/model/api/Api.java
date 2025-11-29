package com.seven.movie.lvideo.mvp.model.api;

import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.content.bean.LVideoAddr;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.content.bean.PUpVideoPage;
import com.seven.movie.commonservice.content.bean.PublicVideoPage;
import com.seven.movie.commonservice.lvideo.bean.CommentBean;
import com.seven.movie.commonservice.lvideo.bean.CommentLikeResponse;
import com.seven.movie.commonservice.lvideo.bean.CommentReportResponse;
import com.seven.movie.commonservice.lvideo.bean.CommentSubmitResponse;
import com.seven.movie.commonservice.lvideo.bean.LevelDataBean;
import com.seven.movie.commonservice.lvideo.bean.LongVideoReview;
import com.seven.movie.commonservice.lvideo.bean.PhotoAlbumBean;
import com.seven.movie.commonservice.lvideo.bean.PhotoAlbumq;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import com.seven.movie.commonservice.lvideo.bean.TitleCheckBean;
import com.seven.movie.commonservice.lvideo.bean.TopVideoBean;
import com.seven.movie.commonservice.lvideo.bean.UpLevelLimit;
import com.seven.movie.commonservice.lvideo.bean.UpUserStat;
import com.seven.movie.commonservice.lvideo.bean.UploadAppServiceRequest;
import com.seven.movie.commonservice.lvideo.bean.UploadInfoConfig;
import com.seven.movie.commonservice.lvideo.bean.UploadTokenConfigResponse;
import com.seven.movie.commonservice.lvideo.bean.UploadTokenResponse;
import com.seven.movie.commonservice.p069ad.bean.PVideoAddr;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.search.bean.SearchLongParamsq;
import com.seven.movie.commonservice.search.bean.SearchResultq;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.lvideo.mvp.model.entity.FoundTagBean;
import com.seven.movie.lvideo.mvp.model.entity.HotRankBean;
import com.seven.movie.lvideo.mvp.model.entity.HotTopBean;
import com.seven.movie.lvideo.mvp.model.entity.QReviewVideo;
import com.seven.movie.lvideo.mvp.model.entity.TagBean;
import io.reactivex.Observable;
import java.util.List;
import okhttp3.MultipartBody;
import retrofit2.http.Body;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Part;
import retrofit2.http.Url;

/* loaded from: classes14.dex */
public interface Api {
    @POST("/api/app/video/info/myBuyVideo")
    Observable<BaseRep<List<PosterInfo>>> buyLongVideoList(@Body BasePageReq basePageReq);

    @POST("/api/app/video/shortvideo/buyVideoNew")
    Observable<BaseRep> buyShortVideo(@Body BaseReq<AddressInfoq> baseReq);

    @POST("/api/app/video/shortvideo/myBuyVideo")
    Observable<BaseRep<List<LVideoPage>>> buyShortVideoList(@Body BasePageReq basePageReq);

    @POST("/api/app/video/info/buyVideoNew")
    Observable<BaseRep<PVideoAddr>> buyVideo(@Body BaseReq<AddressInfoq> baseReq);

    @POST("/api/app/pay/platform/creatorApplication")
    Observable<BaseRep<LevelDataBean>> creatorApplication(@Body BaseReq baseReq);

    @POST("/api/app/video/shortvideo/deleteVideo")
    Observable<BaseRep<String>> deleteVideo(@Body BaseReq baseReq);

    @POST("/api/app/video/shortvideo/downVideoList")
    Observable<BaseRep<List<PublicVideoPage>>> downVideoList(@Body BasePageReq basePageReq);

    @POST("/api/app/video/shortvideo/downloadAddr")
    Observable<BaseRep<LVideoAddr>> downloadAddr(@Body BaseReq baseReq);

    @POST("/api/app/video/info/downVideoList")
    Observable<BaseRep<List<PublicVideoPage>>> downlongVideoList(@Body BasePageReq basePageReq);

    @POST("/api/app/video/bootads/getBootadsVideoAddr")
    Observable<BaseRep<String>> getBootadsVideoAddr(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/video/shortvideo/newPlayAddr")
    Observable<BaseRep<LVideoAddr>> getPlayAddr(@Body BaseReq<AddressInfoq> baseReq);

    @POST("/api/app/video/info/getReviewVideo")
    Observable<BaseRep<LongVideoReview>> getReviewLongVideo(@Body BaseReq baseReq);

    @POST("/api/app/video/shortvideo/getReviewVideo")
    Observable<BaseRep<LVideoPage>> getReviewVideo(@Body BaseReq baseReq);

    @POST("/api/app/video/vodType/searchType")
    Observable<BaseRep<List<SearchTypep>>> getSearchTypeInfo(@Body BaseReq<Integer> baseReq);

    @PUT
    @Multipart
    Observable<UploadTokenResponse> getToken(@Url String str, @Part MultipartBody.Part part);

    @POST("/api/app/video/shortvideo/getUploadConfig")
    Observable<BaseRep<UploadInfoConfig>> getUploadConfig(@Body BaseReq baseReq);

    @POST("/api/app/video/shortvideo/getStsUploadToken")
    Observable<BaseRep<UploadTokenConfigResponse>> getUploadToken(@Body BaseReq baseReq);

    @POST("/api/app/video/comment/likeComment")
    Observable<BaseRep<CommentLikeResponse>> likeComment(@Body BaseReq baseReq);

    @POST("/api/app/video/shortvideo/likeVideo")
    Observable<BaseRep<String>> likeVideo(@Body BaseReq baseReq);

    @POST("/api/app/video/shortvideo/likesVideoList")
    Observable<BaseRep<List<LVideoPage>>> likesVideoList(@Body BasePageReq basePageReq);

    @POST("/api/app/video/info/deleteVideo")
    Observable<BaseRep<String>> longDeleteVideo(@Body BaseReq baseReq);

    @POST("/api/app/video/comment/queryComment")
    Observable<BaseRep<List<CommentBean>>> queryComment(@Body BasePageReq basePageReq);

    @POST("/api/app/video/shortvideo/fansList")
    Observable<BaseRep<List<ShortAuthorRep>>> queryFansList(@Body BasePageReq basePageReq);

    @POST("/api/app/video/shortvideo/followerList")
    Observable<BaseRep<List<ShortAuthorRep>>> queryFollowerList(@Body BasePageReq basePageReq);

    @POST("/api/app/video/shortvideo/queryHotShortVideoTagList")
    Observable<BaseRep<List<TagBean>>> queryHotShortVideoTagList(@Body BaseReq baseReq);

    @POST("/api/app/video/info/queryPhotoAlbum")
    Observable<BaseRep<PhotoAlbumBean>> queryPhotoAlbum(@Body BaseReq<PhotoAlbumq> baseReq);

    @POST("/api/app/video/shortvideo/queryShortRank")
    Observable<BaseRep<List<LVideoPage>>> queryShortRank(@Body BasePageReq basePageReq);

    @POST("/api/app/video/shortvideo/queryShortUserRank")
    Observable<BaseRep<List<HotRankBean>>> queryShortUserRank(@Body BasePageReq basePageReq);

    @POST("/api/app/video/shortvideo/queryShortUserRankTopOne")
    Observable<BaseRep<List<HotTopBean>>> queryShortUserRankTopOne(@Body BaseReq baseReq);

    @POST("/api/app/video/shortvideo/queryShortVideoTag")
    Observable<BaseRep<List<TagBean>>> queryShortVideoTag(@Body BaseReq baseReq);

    @POST("/api/app/video/shortvideo/queryUpLevelLimit")
    Observable<BaseRep<UpLevelLimit>> queryUpLevelLimit(@Body BaseReq baseReq);

    @POST("/api/app/video/shortvideo/queryUserUploadArea")
    Observable<BaseRep<List<LVideoPage>>> queryUserUploadArea(@Body BasePageReq basePageReq);

    @POST("/api/app/video/shortvideo/queryWonderfulFind")
    Observable<BaseRep<List<FoundTagBean>>> queryWonderfulFind(@Body BasePageReq basePageReq);

    @POST("/api/app/video/shortvideo/queryWorksVideoInfo")
    Observable<BaseRep<LVideoPage>> queryWorksVideoInfo(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/video/shortvideo/recommendVideoList")
    Observable<BaseRep<List<LVideoPage>>> recommendVideoList(@Body BasePageReq basePageReq);

    @POST("/api/app/video/comment/reportComment")
    Observable<BaseRep<CommentReportResponse>> reportComment(@Body BaseReq baseReq);

    @POST("/api/app/video/info/reviewVideo")
    Observable<BaseRep> reviewLongVideo(@Body BaseReq<QReviewVideo> baseReq);

    @POST("/api/app/video/shortvideo/reviewVideo")
    Observable<BaseRep> reviewVideo(@Body BaseReq<QReviewVideo> baseReq);

    @POST("/api/app/video/info/searchShortVodOptScoll")
    Observable<BaseRep<List<LVideoPage>>> searchShortVodOptScoll(@Body BasePageReq<SearchResultq> basePageReq);

    @POST("/api/app/video/info/setTop")
    Observable<BaseRep<Boolean>> setLongTop(@Body BaseReq<TopVideoBean> baseReq);

    @POST("/api/app/video/shortvideo/setTop")
    Observable<BaseRep<Boolean>> setShortTop(@Body BaseReq<TopVideoBean> baseReq);

    @POST("/api/app/video/comment/submitComment")
    Observable<BaseRep<CommentSubmitResponse>> submitComment(@Body BaseReq baseReq);

    @POST("/api/app/member/feedback/submitShortVideoFeedback")
    Observable<BaseRep<String>> submitShortVideoFeedback(@Body BaseReq baseReq);

    @POST("/api/app/video/shortvideo/subscribeUpUser")
    Observable<BaseRep<String>> subscribeUpUser(@Body BaseReq baseReq);

    @POST("/api/app/video/shortvideo/subscribeVideoList")
    Observable<BaseRep<List<LVideoPage>>> subscribeVideoList(@Body BasePageReq basePageReq);

    @POST("/api/app/video/shortvideo/tagVideoList")
    Observable<BaseRep<List<LVideoPage>>> tagVideoList(@Body BasePageReq basePageReq);

    @POST("/api/app/video/shortvideo/unlikeVideo")
    Observable<BaseRep<String>> unLikeVideo(@Body BaseReq baseReq);

    @POST("/api/app/video/shortvideo/unsubscribeUpUser")
    Observable<BaseRep<String>> unsubscribeUpUser(@Body BaseReq baseReq);

    @POST("/api/app/pay/platform/upLevelCenter")
    Observable<BaseRep<LevelDataBean>> upLevelCenter(@Body BaseReq baseReq);

    @POST("/api/app/video/shortvideo/upUserInfo")
    Observable<BaseRep<ShortAuthorRep>> upUserInfo(@Body BaseReq baseReq);

    @POST("/api/app/video/shortvideo/upUserStat")
    Observable<BaseRep<UpUserStat>> upUserStat(@Body BaseReq baseReq);

    @POST("/api/app/video/shortvideo/uploadVideoList")
    Observable<BaseRep<List<PublicVideoPage>>> uploadNewVideoList(@Body BasePageReq basePageReq);

    @POST("/api/app/video/shortvideo/uploadMinioVideo")
    Observable<BaseRep> uploadVideo(@Body BaseReq<UploadAppServiceRequest> baseReq);

    @POST("/api/app/video/shortvideo/uploadVideoList")
    Observable<BaseRep<List<LVideoPage>>> uploadVideoList(@Body BasePageReq basePageReq);

    @POST("/api/app/video/info/userReleaseWorks")
    Observable<BaseRep<List<PublicVideoPage>>> userNewReleaseWorks(@Body BasePageReq basePageReq);

    @POST("/api/app/video/info/userReleaseWorks")
    Observable<BaseRep<List<PUpVideoPage>>> userReleaseWorks(@Body BasePageReq<Integer> basePageReq);

    @POST("/api/app/video/info/userReleaseWorksNew")
    Observable<BaseRep<List<PublicVideoPage>>> userReleaseWorksNew(@Body BasePageReq<SearchLongParamsq> basePageReq);

    @POST("/api/app/video/info/userSnapshotWorks")
    Observable<BaseRep<List<PublicVideoPage>>> userSnapshotWorks(@Body BasePageReq basePageReq);

    @POST("/api/app/video/shortvideo/validateUpLevelUpload")
    Observable<BaseRep<Integer>> validateUpLevelUpload(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/video/shortvideo/videoTitleCheck")
    Observable<BaseRep> videoTitleCheck(@Body BaseReq<TitleCheckBean> baseReq);

    @POST("/api/app/video/shortvideo/worksVideoList")
    Observable<BaseRep<List<PublicVideoPage>>> worksNewVideoList(@Body BasePageReq basePageReq);

    @POST("/api/app/video/shortvideo/worksVideoList")
    Observable<BaseRep<List<LVideoPage>>> worksVideoList(@Body BasePageReq basePageReq);

    @POST("/api/app/video/shortvideo/worksVideoListNew")
    Observable<BaseRep<List<PublicVideoPage>>> worksVideoListNew(@Body BasePageReq<SearchLongParamsq> basePageReq);
}
