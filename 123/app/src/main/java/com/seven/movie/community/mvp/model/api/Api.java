package com.seven.movie.community.mvp.model.api;

import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.community.bean.ActivityMarqueep;
import com.seven.movie.commonservice.community.bean.ActivityUserInfop;
import com.seven.movie.commonservice.community.bean.OperationRep;
import com.seven.movie.commonservice.community.bean.PostContent;
import com.seven.movie.commonservice.community.bean.RewardAppendMoviep;
import com.seven.movie.commonservice.community.bean.Rewardp;
import com.seven.movie.commonservice.community.bean.TagRep;
import com.seven.movie.commonservice.community.bean.rep.ActivityRecordResponse;
import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import com.seven.movie.commonservice.community.bean.rep.AskVideoItemp;
import com.seven.movie.commonservice.community.bean.rep.OneDollarResponse;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.commonservice.content.bean.BestVideoq;
import com.seven.movie.commonservice.content.bean.CommentErrorData;
import com.seven.movie.commonservice.content.bean.CommentLikeq;
import com.seven.movie.commonservice.content.bean.CommentQueryPagep;
import com.seven.movie.commonservice.content.bean.CommentQueryPageq;
import com.seven.movie.commonservice.content.bean.SavaPostq;
import com.seven.movie.community.mvp.model.entity.rep.CmtActivityArea;
import com.seven.movie.community.mvp.model.entity.rep.PageEditRep;
import com.seven.movie.community.mvp.model.entity.rep.PostsMenuRep;
import com.seven.movie.community.mvp.model.entity.rep.TagDetailRep;
import io.reactivex.Observable;
import java.util.List;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes10.dex */
public interface Api {
    @POST("api/app/video/cmt/askvideo/askSaveOrUpdate")
    Observable<BaseRep<Integer>> askSaveOrUpdate(@Body BaseReq<PostContent> baseReq);

    @POST("/api/app/video/cmt/askvideo/askVideoOver")
    Observable<BaseRep<String>> askVideoOver(@Body BaseReq<BestVideoq> baseReq);

    @POST("/api/app/video/cmt/askvideo/queryPage")
    Observable<BaseRep<List<ApplyMoviePage>>> askVideoQueryPage(@Body BasePageReq basePageReq);

    @POST("/api/app/video/cmt/askvideo/batchAskDel")
    Observable<BaseRep<Integer>> batchAskDel(@Body BaseReq<List<Integer>> baseReq);

    @POST("/api/app/video/cmt/posts/batchPostsDel")
    Observable<BaseRep<Integer>> batchPostsDel(@Body BaseReq<List<Integer>> baseReq);

    @POST("/api/app/video/cmt/ope/batchRemove")
    Observable<BaseRep<Integer>> batchRemove(@Body BaseReq<List<OperationRep>> baseReq);

    @POST("/api/app/video/cmt/posts/checkPostsUser")
    Observable<BaseRep<Object>> checkPostsUser(@Body BaseReq baseReq);

    @POST("/api/app/video/cmt/comment/commentLike")
    Observable<BaseRep<Integer>> commentLike(@Body BaseReq<CommentLikeq> baseReq);

    @POST("/api/app/video/cmt/comment/queryPage")
    Observable<BaseRep<List<CommentQueryPagep>>> commentQueryPage(@Body BasePageReq<CommentQueryPageq> basePageReq);

    @POST("/api/app/video/cmt/comment/commentRemove")
    Observable<BaseRep<Integer>> commentRemove(@Body BaseReq<List<CommentLikeq>> baseReq);

    @POST("/api/app/video/cmt/comment/commentStatus")
    Observable<BaseRep> commentStatus(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/video/cmt/ope/operationAdd")
    Observable<BaseRep<Integer>> operationAdd(@Body BaseReq<OperationRep> baseReq);

    @POST("/api/app/video/cmt/ope/operationRemove")
    Observable<BaseRep<Integer>> operationRemove(@Body BaseReq<OperationRep> baseReq);

    @POST("/api/app/video/cmt/askvideo/payAskVideo")
    Observable<BaseRep<Integer>> payAskVideo(@Body BaseReq<RewardAppendMoviep> baseReq);

    @POST("/api/app/video/cmt/posts/postSaveOrUpdate")
    Observable<BaseRep<Integer>> postSaveOrUpdate(@Body BaseReq<PostContent> baseReq);

    @POST("/api/app/video/act/apt/queryActUserBetting")
    Observable<BaseRep<ActivityUserInfop>> queryActUserBetting(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/video/cmt/posts/queryActivityArea")
    Observable<BaseRep<List<CmtActivityArea>>> queryActivityArea(@Body BaseReq baseReq);

    @POST("/api/app/video/act/apt/queryActivityHistory")
    Observable<BaseRep<List<ActivityRecordResponse>>> queryActivityHistory(@Body BasePageReq<Integer> basePageReq);

    @POST("/api/app/video/cmt/posts/queryAllTag")
    Observable<BaseRep<List<TagRep>>> queryAllTag(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/video/cmt/posts/queryAppPostsList")
    Observable<BaseRep<List<PageEditRep>>> queryAppPostsList(@Body BasePageReq<Object> basePageReq);

    @POST("/api/app/video/cmt/askvideo/queryAskDetail")
    Observable<BaseRep<ApplyMoviePage>> queryAskDetail(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/video/cmt/askvideo/queryAskStatus")
    Observable<BaseRep<String>> queryAskStatus(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/video/cmt/askvideo/queryAskVideoItemList")
    Observable<BaseRep<List<AskVideoItemp>>> queryAskVideoItemList(@Body BasePageReq<Integer> basePageReq);

    @POST("/api/app/video/cmt/posts/queryBookMenu")
    Observable<BaseRep<PostsMenuRep>> queryBookMenu(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/video/comment/queryCommentStatus")
    Observable<BaseRep<String>> queryCommentStatus(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/video/act/apt/queryCycleThrough")
    Observable<BaseRep<List<ActivityMarqueep>>> queryCycleThrough(@Body BaseReq baseReq);

    @POST("/api/app/video/act/apt/queryExpiredActivity")
    Observable<BaseRep<List<OneDollarResponse>>> queryExpiredActivity(@Body BasePageReq basePageReq);

    @POST("/api/app/video/cmt/posts/queryMenuOrNext")
    Observable<BaseRep<List<PageResponse>>> queryMenuOrNext(@Body BaseReq<Object> baseReq);

    @POST("/api/app/video/act/apt/queryMyBettingActivity")
    Observable<BaseRep<List<OneDollarResponse>>> queryMyBettingActivity(@Body BasePageReq<Integer> basePageReq);

    @POST("/api/app/video/act/apt/queryMyInActivity")
    Observable<BaseRep<List<OneDollarResponse>>> queryMyInActivity(@Body BasePageReq basePageReq);

    @POST("/api/app/video/cmt/askvideo/queryAskVideoList")
    Observable<BaseRep<List<ApplyMoviePage>>> queryNewAppPostsList(@Body BasePageReq<Object> basePageReq);

    @POST("/api/app/video/cmt/posts/queryNewPage")
    Observable<BaseRep<List<PageResponse>>> queryNewPage(@Body BasePageReq basePageReq);

    @POST("/api/app/video/act/apt/queryNotOrIngActivity")
    Observable<BaseRep<List<OneDollarResponse>>> queryNotOrIngActivity(@Body BasePageReq basePageReq);

    @POST("/api/app/video/cmt/posts/queryPage")
    Observable<BaseRep<List<PageResponse>>> queryPage(@Body BasePageReq basePageReq);

    @POST("/api/app/video/cmt/posts/queryPostsByTagId")
    Observable<BaseRep<List<PageResponse>>> queryPostsByTagId(@Body BasePageReq<Object> basePageReq);

    @POST(" /api/app/video/cmt/posts/queryPostsDetail")
    Observable<BaseRep<PageResponse>> queryPostsDetail(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/video/cmt/posts/queryPostsStatus")
    Observable<BaseRep<String>> queryPostsStatus(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/video/cmt/posts/queryTagById")
    Observable<BaseRep<TagDetailRep>> queryTagById(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/video/cmt/posts/queryUpPosts")
    Observable<BaseRep<List<PageResponse>>> queryUpPosts(@Body BasePageReq<Object> basePageReq);

    @POST("/api/app/video/cmt/posts/quickShareSave")
    Observable<BaseRep<Integer>> quickShareSave(@Body BaseReq<PostContent> baseReq);

    @POST("/api/app/video/cmt/comment/saveOrUpdate")
    Observable<BaseRep<CommentErrorData>> saveOrUpdate(@Body BaseReq<SavaPostq> baseReq);

    @POST("/api/app/pay/platform/userReward")
    Observable<BaseRep<String>> userReward(@Body BaseReq<Rewardp> baseReq);
}
