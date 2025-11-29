package com.seven.movie.community.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.common.Transformer;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.HModelService;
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
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.commonservice.content.bean.BestVideoq;
import com.seven.movie.commonservice.content.bean.CommentErrorData;
import com.seven.movie.commonservice.content.bean.CommentLikeq;
import com.seven.movie.commonservice.content.bean.CommentQueryPagep;
import com.seven.movie.commonservice.content.bean.CommentQueryPageq;
import com.seven.movie.commonservice.content.bean.SavaPostq;
import com.seven.movie.community.mvp.model.api.Api;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J>\u0010\u0004\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J>\u0010\u000e\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J>\u0010\u0011\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\u0006\u0010\u000f\u001a\u00020\u0013H\u0016JD\u0010\u0014\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u0016H\u0016JD\u0010\u0017\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u0016H\u0016J\u0018\u0010\u0019\u001a\u00020\u00052\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0016J>\u0010\u001d\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\u000f\u001a\u00020\u001eH\u0016J(\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u00160\b0 2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0016JD\u0010$\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0016H\u0016J>\u0010%\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000b2\u0006\u0010\u000f\u001a\u00020\tH\u0016JF\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020(2\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J>\u0010)\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010*\u001a\u00020+H\u0016J \u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00102\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u001bH\u0016J>\u0010,\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010.\u001a\u00020\u0010H\u0016J>\u0010/\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u0002000\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002000\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002000\u000b2\u0006\u00101\u001a\u00020\tH\u0016J(\u00102\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002030\u00160\b0 2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\t0\"H\u0016JV\u00102\u001a\u00020\u00052*\u0010\u0006\u001a&\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002030\u00160\b\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002030\u00160\b0\u00072\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002030\u00160\u000b2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\t0\"H\u0016JJ\u00105\u001a\u00020\u00052*\u0010\u0006\u001a&\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060\u00160\b\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060\u00160\b0\u00072\u0014\u0010\u001a\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u0002060\u0016\u0018\u00010\u001bH\u0016J(\u00107\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002080\u00160\b0 2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001c0\"H\u0016J>\u00109\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u0002080\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002080\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002080\u000b2\u0006\u00101\u001a\u00020\tH\u0016J>\u0010:\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\u0006\u00101\u001a\u00020\tH\u0016JV\u0010;\u001a\u00020\u00052*\u0010\u0006\u001a&\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0\u00160\b\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0\u00160\b0\u00072\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0\u00160\u000b2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\t0\"H\u0016J>\u0010=\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\u0006\u00101\u001a\u00020\tH\u0016JH\u0010>\u001a\u00020\u00052*\u0010\u0006\u001a&\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u00160\b\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u00160\b0\u00072\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u00160\u000bH\u0016J(\u0010@\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0\u00160\b0 2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001c0\"H\u0016J(\u0010B\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0\u00160\b0 2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\t0\"H\u0016J(\u0010C\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0\u00160\b0 2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001c0\"H\u0016J(\u0010D\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0\u00160\b0 2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001c0\"H\u0016J>\u0010E\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\u0006\u00101\u001a\u00020\tH\u0016J>\u0010F\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J>\u0010G\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J>\u0010H\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020I0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020I0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020I0\u000b2\u0006\u0010\u000f\u001a\u00020JH\u0016J>\u0010K\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\u0006\u0010*\u001a\u00020LH\u0016¨\u0006M"}, d2 = {"Lcom/seven/movie/community/app/service/CommunityModelServiceImpl;", "Lcom/seven/movie/commonservice/common/HModelService;", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "()V", "addAction", "", "compose", "Lio/reactivex/ObservableTransformer;", "Lcom/seven/movie/commonservice/api/BaseRep;", "", "netModelCallback", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "request", "Lcom/seven/movie/commonservice/community/bean/OperationRep;", "askSaveOrUpdate", "data", "Lcom/seven/movie/commonservice/community/bean/PostContent;", "askVideoOver", "", "Lcom/seven/movie/commonservice/content/bean/BestVideoq;", "batchAskDel", "ids", "", "batchRemove", "datas", "checkPostsUser", "callback", "Lcom/seven/movie/commonservice/common/BizCallback;", "", "commentLike", "Lcom/seven/movie/commonservice/content/bean/CommentLikeq;", "commentQueryPage", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/content/bean/CommentQueryPagep;", "Lcom/seven/movie/commonservice/api/BasePageReq;", "Lcom/seven/movie/commonservice/content/bean/CommentQueryPageq;", "commentRemove", "commentStatus", "operation", "isRemove", "", "payAskVideo", "rewardp", "Lcom/seven/movie/commonservice/community/bean/RewardAppendMoviep;", "postSaveOrUpdate", "pastContent", "postContent", "queryActUserBetting", "Lcom/seven/movie/commonservice/community/bean/ActivityUserInfop;", "id", "queryActivityHistory", "Lcom/seven/movie/commonservice/community/bean/rep/ActivityRecordResponse;", "basePageReq", "queryAllTag", "Lcom/seven/movie/commonservice/community/bean/TagRep;", "queryAppPostsList", "Lcom/seven/movie/commonservice/community/bean/rep/ApplyMoviePage;", "queryAskDetail", "queryAskStatus", "queryAskVideoItemList", "Lcom/seven/movie/commonservice/community/bean/rep/AskVideoItemp;", "queryCommentStatus", "queryCycleThrough", "Lcom/seven/movie/commonservice/community/bean/ActivityMarqueep;", "queryExpiredActivity", "Lcom/seven/movie/commonservice/community/bean/rep/OneDollarResponse;", "queryMyBettingActivity", "queryMyInActivity", "queryNotOrIngActivity", "queryPostsStatus", "quickShareSave", "removeAction", "saveOrUpdate", "Lcom/seven/movie/commonservice/content/bean/CommentErrorData;", "Lcom/seven/movie/commonservice/content/bean/SavaPostq;", "userReward", "Lcom/seven/movie/commonservice/community/bean/Rewardp;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/community/CommunityModelServiceImpl")
public final class CommunityModelServiceImpl extends HModelService implements CommunityModelService {
    public void queryAllTag(@NotNull ObservableTransformer<BaseRep<List<TagRep>>, BaseRep<List<TagRep>>> observableTransformer, @Nullable BizCallback<List<TagRep>> bizCallback) {
        Intrinsics.checkNotNullParameter(observableTransformer, "compose");
        ((Api) getApi(Api.class)).queryAllTag(convertBaseReq(Integer.valueOf(2))).compose(observableTransformer).subscribe(new CommunityModelServiceImpl$queryAllTag$1(bizCallback));
    }

    public void postSaveOrUpdate(@NotNull PostContent postContent, @Nullable BizCallback<Integer> bizCallback) {
        Intrinsics.checkNotNullParameter(postContent, "pastContent");
        ((Api) getApi(Api.class)).postSaveOrUpdate(convertBaseReq(postContent)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new CommunityModelServiceImpl$postSaveOrUpdate$1(bizCallback));
    }

    public void checkPostsUser(@Nullable BizCallback<Object> bizCallback) {
        ((Api) getApi(Api.class)).checkPostsUser(new BaseReq()).compose(Transformer.getInstance().composeNoLoading()).subscribe(new CommunityModelServiceImpl$checkPostsUser$1(bizCallback));
    }

    public void operation(boolean z, @NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> observableTransformer, @NotNull NetModelCallback<Integer> netModelCallback, @NotNull OperationRep operationRep) {
        Intrinsics.checkNotNullParameter(observableTransformer, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(operationRep, "request");
        if (z) {
            removeAction(observableTransformer, netModelCallback, operationRep);
        } else {
            addAction(observableTransformer, netModelCallback, operationRep);
        }
    }

    private final void addAction(ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> observableTransformer, NetModelCallback<Integer> netModelCallback, OperationRep operationRep) {
        ((Api) getApi(Api.class)).operationAdd(convertBaseReq(operationRep)).compose(observableTransformer).subscribe(new CommunityModelServiceImpl$addAction$1(netModelCallback));
    }

    private final void removeAction(ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> observableTransformer, NetModelCallback<Integer> netModelCallback, OperationRep operationRep) {
        ((Api) getApi(Api.class)).operationRemove(convertBaseReq(operationRep)).compose(observableTransformer).subscribe(new CommunityModelServiceImpl$removeAction$1(netModelCallback));
    }

    public void userReward(@NotNull ObservableTransformer<BaseRep<String>, BaseRep<String>> observableTransformer, @NotNull NetModelCallback<String> netModelCallback, @NotNull Rewardp rewardp) {
        Intrinsics.checkNotNullParameter(observableTransformer, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(rewardp, "rewardp");
        ((Api) getApi(Api.class)).userReward(convertBaseReq(rewardp)).compose(observableTransformer).subscribe(new CommunityModelServiceImpl$userReward$1(netModelCallback));
    }

    @NotNull
    public Observable<BaseRep<List<OneDollarResponse>>> queryNotOrIngActivity(@NotNull BasePageReq<Object> basePageReq) {
        Intrinsics.checkNotNullParameter(basePageReq, "basePageReq");
        basePageReq = ((Api) getApi(Api.class)).queryNotOrIngActivity(basePageReq);
        Intrinsics.checkNotNullExpressionValue(basePageReq, "getApi(Api::class.java).…rIngActivity(basePageReq)");
        return basePageReq;
    }

    @NotNull
    public Observable<BaseRep<List<OneDollarResponse>>> queryMyInActivity(@NotNull BasePageReq<Object> basePageReq) {
        Intrinsics.checkNotNullParameter(basePageReq, "basePageReq");
        basePageReq = ((Api) getApi(Api.class)).queryMyInActivity(basePageReq);
        Intrinsics.checkNotNullExpressionValue(basePageReq, "getApi(Api::class.java).…MyInActivity(basePageReq)");
        return basePageReq;
    }

    @NotNull
    public Observable<BaseRep<List<OneDollarResponse>>> queryMyBettingActivity(@NotNull BasePageReq<Integer> basePageReq) {
        Intrinsics.checkNotNullParameter(basePageReq, "basePageReq");
        basePageReq = ((Api) getApi(Api.class)).queryMyBettingActivity(basePageReq);
        Intrinsics.checkNotNullExpressionValue(basePageReq, "getApi(Api::class.java).…tingActivity(basePageReq)");
        return basePageReq;
    }

    @NotNull
    public Observable<BaseRep<List<OneDollarResponse>>> queryExpiredActivity(@NotNull BasePageReq<Object> basePageReq) {
        Intrinsics.checkNotNullParameter(basePageReq, "basePageReq");
        basePageReq = ((Api) getApi(Api.class)).queryExpiredActivity(basePageReq);
        Intrinsics.checkNotNullExpressionValue(basePageReq, "getApi(Api::class.java).…iredActivity(basePageReq)");
        return basePageReq;
    }

    public void queryActivityHistory(@NotNull ObservableTransformer<BaseRep<List<ActivityRecordResponse>>, BaseRep<List<ActivityRecordResponse>>> observableTransformer, @NotNull NetModelCallback<List<ActivityRecordResponse>> netModelCallback, @NotNull BasePageReq<Integer> basePageReq) {
        Intrinsics.checkNotNullParameter(observableTransformer, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(basePageReq, "basePageReq");
        ((Api) getApi(Api.class)).queryActivityHistory(basePageReq).compose(observableTransformer).subscribe(new CommunityModelServiceImpl$queryActivityHistory$1(netModelCallback));
    }

    @NotNull
    public Observable<BaseRep<List<ActivityRecordResponse>>> queryActivityHistory(@NotNull BasePageReq<Integer> basePageReq) {
        Intrinsics.checkNotNullParameter(basePageReq, "basePageReq");
        basePageReq = ((Api) getApi(Api.class)).queryActivityHistory(basePageReq);
        Intrinsics.checkNotNullExpressionValue(basePageReq, "getApi(Api::class.java).…ivityHistory(basePageReq)");
        return basePageReq;
    }

    public void queryCycleThrough(@NotNull ObservableTransformer<BaseRep<List<ActivityMarqueep>>, BaseRep<List<ActivityMarqueep>>> observableTransformer, @NotNull NetModelCallback<List<ActivityMarqueep>> netModelCallback) {
        Intrinsics.checkNotNullParameter(observableTransformer, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        ((Api) getApi(Api.class)).queryCycleThrough(convertBaseReq("")).compose(observableTransformer).subscribe(new CommunityModelServiceImpl$queryCycleThrough$1(netModelCallback));
    }

    public void queryActUserBetting(@NotNull ObservableTransformer<BaseRep<ActivityUserInfop>, BaseRep<ActivityUserInfop>> observableTransformer, @NotNull NetModelCallback<ActivityUserInfop> netModelCallback, int i) {
        Intrinsics.checkNotNullParameter(observableTransformer, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        ((Api) getApi(Api.class)).queryActUserBetting(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new CommunityModelServiceImpl$queryActUserBetting$1(netModelCallback));
    }

    public void payAskVideo(@NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> observableTransformer, @NotNull NetModelCallback<Integer> netModelCallback, @NotNull RewardAppendMoviep rewardAppendMoviep) {
        Intrinsics.checkNotNullParameter(observableTransformer, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(rewardAppendMoviep, "rewardp");
        ((Api) getApi(Api.class)).payAskVideo(convertBaseReq(rewardAppendMoviep)).compose(observableTransformer).subscribe(new CommunityModelServiceImpl$payAskVideo$1(netModelCallback));
    }

    @NotNull
    public Observable<BaseRep<List<ApplyMoviePage>>> queryAppPostsList(@NotNull BasePageReq<Object> basePageReq) {
        Intrinsics.checkNotNullParameter(basePageReq, "basePageReq");
        basePageReq = ((Api) getApi(Api.class)).queryNewAppPostsList(basePageReq);
        Intrinsics.checkNotNullExpressionValue(basePageReq, "getApi(Api::class.java).…AppPostsList(basePageReq)");
        return basePageReq;
    }

    public void batchAskDel(@NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> observableTransformer, @NotNull NetModelCallback<Integer> netModelCallback, @NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(observableTransformer, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(list, "ids");
        ((Api) getApi(Api.class)).batchAskDel(convertBaseReq(list)).compose(observableTransformer).subscribe(new CommunityModelServiceImpl$batchAskDel$1(netModelCallback));
    }

    public void askVideoOver(@NotNull ObservableTransformer<BaseRep<String>, BaseRep<String>> observableTransformer, @NotNull NetModelCallback<String> netModelCallback, @NotNull BestVideoq bestVideoq) {
        Intrinsics.checkNotNullParameter(observableTransformer, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(bestVideoq, "data");
        ((Api) getApi(Api.class)).askVideoOver(convertBaseReq(bestVideoq)).compose(observableTransformer).subscribe(new CommunityModelServiceImpl$askVideoOver$1(netModelCallback));
    }

    public void askSaveOrUpdate(@NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> observableTransformer, @NotNull NetModelCallback<Integer> netModelCallback, @NotNull PostContent postContent) {
        Intrinsics.checkNotNullParameter(observableTransformer, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(postContent, "data");
        ((Api) getApi(Api.class)).askSaveOrUpdate(convertBaseReq(postContent)).compose(observableTransformer).subscribe(new CommunityModelServiceImpl$askSaveOrUpdate$1(netModelCallback));
    }

    @NotNull
    public Observable<BaseRep<List<CommentQueryPagep>>> commentQueryPage(@NotNull BasePageReq<CommentQueryPageq> basePageReq) {
        Intrinsics.checkNotNullParameter(basePageReq, "data");
        basePageReq = ((Api) getApi(Api.class)).commentQueryPage(basePageReq);
        Intrinsics.checkNotNullExpressionValue(basePageReq, "getApi(Api::class.java).commentQueryPage(data)");
        return basePageReq;
    }

    public void commentLike(@NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> observableTransformer, @NotNull NetModelCallback<Integer> netModelCallback, @NotNull CommentLikeq commentLikeq) {
        Intrinsics.checkNotNullParameter(observableTransformer, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(commentLikeq, "data");
        ((Api) getApi(Api.class)).commentLike(convertBaseReq(commentLikeq)).compose(observableTransformer).subscribe(new CommunityModelServiceImpl$commentLike$1(netModelCallback));
    }

    public void commentRemove(@NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> observableTransformer, @NotNull NetModelCallback<Integer> netModelCallback, @NotNull List<CommentLikeq> list) {
        Intrinsics.checkNotNullParameter(observableTransformer, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(list, "data");
        ((Api) getApi(Api.class)).commentRemove(convertBaseReq(list)).compose(observableTransformer).subscribe(new CommunityModelServiceImpl$commentRemove$1(netModelCallback));
    }

    public void saveOrUpdate(@NotNull ObservableTransformer<BaseRep<CommentErrorData>, BaseRep<CommentErrorData>> observableTransformer, @NotNull NetModelCallback<CommentErrorData> netModelCallback, @NotNull SavaPostq savaPostq) {
        Intrinsics.checkNotNullParameter(observableTransformer, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(savaPostq, "data");
        ((Api) getApi(Api.class)).saveOrUpdate(convertBaseReq(savaPostq)).compose(observableTransformer).subscribe(new CommunityModelServiceImpl$saveOrUpdate$1(netModelCallback));
    }

    public void queryAskDetail(@NotNull ObservableTransformer<BaseRep<ApplyMoviePage>, BaseRep<ApplyMoviePage>> observableTransformer, @NotNull NetModelCallback<ApplyMoviePage> netModelCallback, int i) {
        Intrinsics.checkNotNullParameter(observableTransformer, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        ((Api) getApi(Api.class)).queryAskDetail(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new CommunityModelServiceImpl$queryAskDetail$1(netModelCallback));
    }

    public void quickShareSave(@NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> observableTransformer, @NotNull NetModelCallback<Integer> netModelCallback, @NotNull PostContent postContent) {
        Intrinsics.checkNotNullParameter(observableTransformer, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(postContent, "data");
        ((Api) getApi(Api.class)).quickShareSave(convertBaseReq(postContent)).compose(observableTransformer).subscribe(new CommunityModelServiceImpl$quickShareSave$1(netModelCallback));
    }

    public void queryAskVideoItemList(@NotNull ObservableTransformer<BaseRep<List<AskVideoItemp>>, BaseRep<List<AskVideoItemp>>> observableTransformer, @NotNull NetModelCallback<List<AskVideoItemp>> netModelCallback, @NotNull BasePageReq<Integer> basePageReq) {
        Intrinsics.checkNotNullParameter(observableTransformer, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(basePageReq, "basePageReq");
        ((Api) getApi(Api.class)).queryAskVideoItemList(basePageReq).compose(observableTransformer).subscribe(new CommunityModelServiceImpl$queryAskVideoItemList$1(netModelCallback));
    }

    public void batchRemove(@NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> observableTransformer, @NotNull NetModelCallback<Integer> netModelCallback, @NotNull List<OperationRep> list) {
        Intrinsics.checkNotNullParameter(observableTransformer, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(list, "datas");
        ((Api) getApi(Api.class)).batchRemove(convertBaseReq(list)).compose(observableTransformer).subscribe(new CommunityModelServiceImpl$batchRemove$1(netModelCallback));
    }

    public void queryPostsStatus(@NotNull ObservableTransformer<BaseRep<String>, BaseRep<String>> observableTransformer, @NotNull NetModelCallback<String> netModelCallback, int i) {
        Intrinsics.checkNotNullParameter(observableTransformer, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        ((Api) getApi(Api.class)).queryPostsStatus(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new CommunityModelServiceImpl$queryPostsStatus$1(netModelCallback));
    }

    public void queryAskStatus(@NotNull ObservableTransformer<BaseRep<String>, BaseRep<String>> observableTransformer, @NotNull NetModelCallback<String> netModelCallback, int i) {
        Intrinsics.checkNotNullParameter(observableTransformer, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        ((Api) getApi(Api.class)).queryAskStatus(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new CommunityModelServiceImpl$queryAskStatus$1(netModelCallback));
    }

    public void postSaveOrUpdate(@NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> observableTransformer, @NotNull NetModelCallback<Integer> netModelCallback, @NotNull PostContent postContent) {
        Intrinsics.checkNotNullParameter(observableTransformer, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(postContent, "postContent");
        ((Api) getApi(Api.class)).postSaveOrUpdate(convertBaseReq(postContent)).compose(observableTransformer).subscribe(new CommunityModelServiceImpl$postSaveOrUpdate$2(netModelCallback));
    }

    public void commentStatus(@NotNull ObservableTransformer<BaseRep<Object>, BaseRep<Object>> observableTransformer, @NotNull NetModelCallback<Object> netModelCallback, int i) {
        Intrinsics.checkNotNullParameter(observableTransformer, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        ((Api) getApi(Api.class)).commentStatus(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new CommunityModelServiceImpl$commentStatus$1(netModelCallback));
    }

    public void queryCommentStatus(@NotNull ObservableTransformer<BaseRep<String>, BaseRep<String>> observableTransformer, @NotNull NetModelCallback<String> netModelCallback, int i) {
        Intrinsics.checkNotNullParameter(observableTransformer, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        ((Api) getApi(Api.class)).queryCommentStatus(convertBaseReq(Integer.valueOf(i))).compose(observableTransformer).subscribe(new CommunityModelServiceImpl$queryCommentStatus$1(netModelCallback));
    }
}
