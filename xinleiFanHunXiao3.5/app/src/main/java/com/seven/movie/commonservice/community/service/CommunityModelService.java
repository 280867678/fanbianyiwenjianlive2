package com.seven.movie.commonservice.community.service;

import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.ModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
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
import com.seven.movie.commonservice.content.bean.BestVideoq;
import com.seven.movie.commonservice.content.bean.CommentErrorData;
import com.seven.movie.commonservice.content.bean.CommentLikeq;
import com.seven.movie.commonservice.content.bean.CommentQueryPagep;
import com.seven.movie.commonservice.content.bean.CommentQueryPageq;
import com.seven.movie.commonservice.content.bean.SavaPostq;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J>\u0010\u0002\u001a\u00020\u00032\u001e\u0010\u0004\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\n\u001a\u00020\u000bH&J>\u0010\f\u001a\u00020\u00032\u001e\u0010\u0004\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\r0\t2\u0006\u0010\n\u001a\u00020\u000eH&JD\u0010\u000f\u001a\u00020\u00032\u001e\u0010\u0004\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0011H&JD\u0010\u0012\u001a\u00020\u00032\u001e\u0010\u0004\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011H&J\u0018\u0010\u0015\u001a\u00020\u00032\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H&J>\u0010\u0019\u001a\u00020\u00032\u001e\u0010\u0004\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\n\u001a\u00020\u001aH&J(\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u00110\u00060\u001c2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH&JD\u0010 \u001a\u00020\u00032\u001e\u0010\u0004\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0011H&J>\u0010!\u001a\u00020\u00032\u001e\u0010\u0004\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00180\t2\u0006\u0010\n\u001a\u00020\u0007H&JH\u0010\"\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020$2\u001e\u0010\u0004\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010%\u001a\u00020\u0014H&J>\u0010&\u001a\u00020\u00032\u001e\u0010\u0004\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010'\u001a\u00020(H&J \u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u000b2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0017H&J>\u0010)\u001a\u00020\u00032\u001e\u0010\u0004\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010+\u001a\u00020\u000bH&J>\u0010,\u001a\u00020\u00032\u001e\u0010\u0004\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020-0\t2\u0006\u0010.\u001a\u00020\u0007H&J(\u0010/\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000\u00110\u00060\u001c2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00070\u001eH&JV\u0010/\u001a\u00020\u00032*\u0010\u0004\u001a&\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000\u00110\u0006\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000\u00110\u00060\u00052\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000\u00110\t2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00070\u001eH&JJ\u00103\u001a\u00020\u00032*\u0010\u0004\u001a&\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040\u00110\u0006\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040\u00110\u00060\u00052\u0014\u0010\u0016\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u0002040\u0011\u0018\u00010\u0017H&J(\u00105\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060\u00110\u00060\u001c2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00180\u001eH&J>\u00107\u001a\u00020\u00032\u001e\u0010\u0004\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u0002060\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u0002060\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002060\t2\u0006\u0010.\u001a\u00020\u0007H&J>\u00108\u001a\u00020\u00032\u001e\u0010\u0004\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\r0\t2\u0006\u0010.\u001a\u00020\u0007H&JV\u00109\u001a\u00020\u00032*\u0010\u0004\u001a&\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0\u00110\u0006\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0\u00110\u00060\u00052\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0\u00110\t2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00070\u001eH&J>\u0010;\u001a\u00020\u00032\u001e\u0010\u0004\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\r0\t2\u0006\u0010.\u001a\u00020\u0007H&JH\u0010<\u001a\u00020\u00032*\u0010\u0004\u001a&\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0\u00110\u0006\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0\u00110\u00060\u00052\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0\u00110\tH&J(\u0010>\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u00110\u00060\u001c2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00180\u001eH&J(\u0010@\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u00110\u00060\u001c2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00070\u001eH&J(\u0010A\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u00110\u00060\u001c2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00180\u001eH&J(\u0010B\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u00110\u00060\u001c2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00180\u001eH&J>\u0010C\u001a\u00020\u00032\u001e\u0010\u0004\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\r0\t2\u0006\u0010.\u001a\u00020\u0007H&J>\u0010D\u001a\u00020\u00032\u001e\u0010\u0004\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\n\u001a\u00020\u000bH&J>\u0010E\u001a\u00020\u00032\u001e\u0010\u0004\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020F0\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020F0\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020F0\t2\u0006\u0010\n\u001a\u00020GH&J>\u0010H\u001a\u00020\u00032\u001e\u0010\u0004\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\r0\t2\u0006\u0010'\u001a\u00020IH&¨\u0006J"}, m104d2 = {"Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "Lcom/seven/movie/commonservice/common/ModelService;", "askSaveOrUpdate", "", "compose", "Lio/reactivex/ObservableTransformer;", "Lcom/seven/movie/commonservice/api/BaseRep;", "", "netModelCallback", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "data", "Lcom/seven/movie/commonservice/community/bean/PostContent;", "askVideoOver", "", "Lcom/seven/movie/commonservice/content/bean/BestVideoq;", "batchAskDel", "ids", "", "batchRemove", "datas", "Lcom/seven/movie/commonservice/community/bean/OperationRep;", "checkPostsUser", "callback", "Lcom/seven/movie/commonservice/common/BizCallback;", "", "commentLike", "Lcom/seven/movie/commonservice/content/bean/CommentLikeq;", "commentQueryPage", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/content/bean/CommentQueryPagep;", "Lcom/seven/movie/commonservice/api/BasePageReq;", "Lcom/seven/movie/commonservice/content/bean/CommentQueryPageq;", "commentRemove", "commentStatus", "operation", "isRemove", "", "request", "payAskVideo", "rewardp", "Lcom/seven/movie/commonservice/community/bean/RewardAppendMoviep;", "postSaveOrUpdate", "pastContent", "postContent", "queryActUserBetting", "Lcom/seven/movie/commonservice/community/bean/ActivityUserInfop;", "id", "queryActivityHistory", "Lcom/seven/movie/commonservice/community/bean/rep/ActivityRecordResponse;", "basePageReq", "type", "queryAllTag", "Lcom/seven/movie/commonservice/community/bean/TagRep;", "queryAppPostsList", "Lcom/seven/movie/commonservice/community/bean/rep/ApplyMoviePage;", "queryAskDetail", "queryAskStatus", "queryAskVideoItemList", "Lcom/seven/movie/commonservice/community/bean/rep/AskVideoItemp;", "queryCommentStatus", "queryCycleThrough", "Lcom/seven/movie/commonservice/community/bean/ActivityMarqueep;", "queryExpiredActivity", "Lcom/seven/movie/commonservice/community/bean/rep/OneDollarResponse;", "queryMyBettingActivity", "queryMyInActivity", "queryNotOrIngActivity", "queryPostsStatus", "quickShareSave", "saveOrUpdate", "Lcom/seven/movie/commonservice/content/bean/CommentErrorData;", "Lcom/seven/movie/commonservice/content/bean/SavaPostq;", "userReward", "Lcom/seven/movie/commonservice/community/bean/Rewardp;", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public interface CommunityModelService extends ModelService {
    void askSaveOrUpdate(@NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> observableTransformer, @NotNull NetModelCallback<Integer> netModelCallback, @NotNull PostContent postContent);

    void askVideoOver(@NotNull ObservableTransformer<BaseRep<String>, BaseRep<String>> observableTransformer, @NotNull NetModelCallback<String> netModelCallback, @NotNull BestVideoq bestVideoq);

    void batchAskDel(@NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> observableTransformer, @NotNull NetModelCallback<Integer> netModelCallback, @NotNull List<Integer> list);

    void batchRemove(@NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> observableTransformer, @NotNull NetModelCallback<Integer> netModelCallback, @NotNull List<OperationRep> list);

    void checkPostsUser(@Nullable BizCallback<Object> bizCallback);

    void commentLike(@NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> observableTransformer, @NotNull NetModelCallback<Integer> netModelCallback, @NotNull CommentLikeq commentLikeq);

    @NotNull
    Observable<BaseRep<List<CommentQueryPagep>>> commentQueryPage(@NotNull BasePageReq<CommentQueryPageq> basePageReq);

    void commentRemove(@NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> observableTransformer, @NotNull NetModelCallback<Integer> netModelCallback, @NotNull List<CommentLikeq> list);

    void commentStatus(@NotNull ObservableTransformer<BaseRep<Object>, BaseRep<Object>> observableTransformer, @NotNull NetModelCallback<Object> netModelCallback, int i);

    void operation(boolean z, @NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> observableTransformer, @NotNull NetModelCallback<Integer> netModelCallback, @NotNull OperationRep operationRep);

    void payAskVideo(@NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> observableTransformer, @NotNull NetModelCallback<Integer> netModelCallback, @NotNull RewardAppendMoviep rewardAppendMoviep);

    void postSaveOrUpdate(@NotNull PostContent postContent, @Nullable BizCallback<Integer> bizCallback);

    void postSaveOrUpdate(@NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> observableTransformer, @NotNull NetModelCallback<Integer> netModelCallback, @NotNull PostContent postContent);

    void queryActUserBetting(@NotNull ObservableTransformer<BaseRep<ActivityUserInfop>, BaseRep<ActivityUserInfop>> observableTransformer, @NotNull NetModelCallback<ActivityUserInfop> netModelCallback, int i);

    @NotNull
    Observable<BaseRep<List<ActivityRecordResponse>>> queryActivityHistory(@NotNull BasePageReq<Integer> basePageReq);

    void queryActivityHistory(@NotNull ObservableTransformer<BaseRep<List<ActivityRecordResponse>>, BaseRep<List<ActivityRecordResponse>>> observableTransformer, @NotNull NetModelCallback<List<ActivityRecordResponse>> netModelCallback, @NotNull BasePageReq<Integer> basePageReq);

    void queryAllTag(@NotNull ObservableTransformer<BaseRep<List<TagRep>>, BaseRep<List<TagRep>>> observableTransformer, @Nullable BizCallback<List<TagRep>> bizCallback);

    @NotNull
    Observable<BaseRep<List<ApplyMoviePage>>> queryAppPostsList(@NotNull BasePageReq<Object> basePageReq);

    void queryAskDetail(@NotNull ObservableTransformer<BaseRep<ApplyMoviePage>, BaseRep<ApplyMoviePage>> observableTransformer, @NotNull NetModelCallback<ApplyMoviePage> netModelCallback, int i);

    void queryAskStatus(@NotNull ObservableTransformer<BaseRep<String>, BaseRep<String>> observableTransformer, @NotNull NetModelCallback<String> netModelCallback, int i);

    void queryAskVideoItemList(@NotNull ObservableTransformer<BaseRep<List<AskVideoItemp>>, BaseRep<List<AskVideoItemp>>> observableTransformer, @NotNull NetModelCallback<List<AskVideoItemp>> netModelCallback, @NotNull BasePageReq<Integer> basePageReq);

    void queryCommentStatus(@NotNull ObservableTransformer<BaseRep<String>, BaseRep<String>> observableTransformer, @NotNull NetModelCallback<String> netModelCallback, int i);

    void queryCycleThrough(@NotNull ObservableTransformer<BaseRep<List<ActivityMarqueep>>, BaseRep<List<ActivityMarqueep>>> observableTransformer, @NotNull NetModelCallback<List<ActivityMarqueep>> netModelCallback);

    @NotNull
    Observable<BaseRep<List<OneDollarResponse>>> queryExpiredActivity(@NotNull BasePageReq<Object> basePageReq);

    @NotNull
    Observable<BaseRep<List<OneDollarResponse>>> queryMyBettingActivity(@NotNull BasePageReq<Integer> basePageReq);

    @NotNull
    Observable<BaseRep<List<OneDollarResponse>>> queryMyInActivity(@NotNull BasePageReq<Object> basePageReq);

    @NotNull
    Observable<BaseRep<List<OneDollarResponse>>> queryNotOrIngActivity(@NotNull BasePageReq<Object> basePageReq);

    void queryPostsStatus(@NotNull ObservableTransformer<BaseRep<String>, BaseRep<String>> observableTransformer, @NotNull NetModelCallback<String> netModelCallback, int i);

    void quickShareSave(@NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> observableTransformer, @NotNull NetModelCallback<Integer> netModelCallback, @NotNull PostContent postContent);

    void saveOrUpdate(@NotNull ObservableTransformer<BaseRep<CommentErrorData>, BaseRep<CommentErrorData>> observableTransformer, @NotNull NetModelCallback<CommentErrorData> netModelCallback, @NotNull SavaPostq savaPostq);

    void userReward(@NotNull ObservableTransformer<BaseRep<String>, BaseRep<String>> observableTransformer, @NotNull NetModelCallback<String> netModelCallback, @NotNull Rewardp rewardp);

    @Metadata(m106bv = {1, 0, 3}, m103k = 3, m102mv = {1, 4, 0})
    /* loaded from: classes10.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void operation$default(CommunityModelService communityModelService, boolean z, ObservableTransformer observableTransformer, NetModelCallback netModelCallback, OperationRep operationRep, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    z = false;
                }
                communityModelService.operation(z, observableTransformer, netModelCallback, operationRep);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: operation");
        }
    }
}
