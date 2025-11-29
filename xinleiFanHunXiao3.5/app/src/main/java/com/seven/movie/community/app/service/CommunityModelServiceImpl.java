package com.seven.movie.community.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.common.Transformer;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.api.ResultCode;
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

@Route(path = RouterHub.CommunityComponent.COMMUNITY_MODEL_SERVICE)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J>\u0010\u0004\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J>\u0010\u000e\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J>\u0010\u0011\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\u0006\u0010\u000f\u001a\u00020\u0013H\u0016JD\u0010\u0014\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u0016H\u0016JD\u0010\u0017\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u0016H\u0016J\u0018\u0010\u0019\u001a\u00020\u00052\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0016J>\u0010\u001d\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\u000f\u001a\u00020\u001eH\u0016J(\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u00160\b0 2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0016JD\u0010$\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0016H\u0016J>\u0010%\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000b2\u0006\u0010\u000f\u001a\u00020\tH\u0016JF\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020(2\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J>\u0010)\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010*\u001a\u00020+H\u0016J \u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00102\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u001bH\u0016J>\u0010,\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010.\u001a\u00020\u0010H\u0016J>\u0010/\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u0002000\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002000\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002000\u000b2\u0006\u00101\u001a\u00020\tH\u0016J(\u00102\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002030\u00160\b0 2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\t0\"H\u0016JV\u00102\u001a\u00020\u00052*\u0010\u0006\u001a&\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002030\u00160\b\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002030\u00160\b0\u00072\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002030\u00160\u000b2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\t0\"H\u0016JJ\u00105\u001a\u00020\u00052*\u0010\u0006\u001a&\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060\u00160\b\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060\u00160\b0\u00072\u0014\u0010\u001a\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u0002060\u0016\u0018\u00010\u001bH\u0016J(\u00107\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002080\u00160\b0 2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001c0\"H\u0016J>\u00109\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u0002080\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002080\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002080\u000b2\u0006\u00101\u001a\u00020\tH\u0016J>\u0010:\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\u0006\u00101\u001a\u00020\tH\u0016JV\u0010;\u001a\u00020\u00052*\u0010\u0006\u001a&\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0\u00160\b\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0\u00160\b0\u00072\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0\u00160\u000b2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\t0\"H\u0016J>\u0010=\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\u0006\u00101\u001a\u00020\tH\u0016JH\u0010>\u001a\u00020\u00052*\u0010\u0006\u001a&\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u00160\b\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u00160\b0\u00072\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u00160\u000bH\u0016J(\u0010@\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0\u00160\b0 2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001c0\"H\u0016J(\u0010B\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0\u00160\b0 2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\t0\"H\u0016J(\u0010C\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0\u00160\b0 2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001c0\"H\u0016J(\u0010D\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0\u00160\b0 2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001c0\"H\u0016J>\u0010E\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\u0006\u00101\u001a\u00020\tH\u0016J>\u0010F\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J>\u0010G\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J>\u0010H\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020I0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020I0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020I0\u000b2\u0006\u0010\u000f\u001a\u00020JH\u0016J>\u0010K\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\u0006\u0010*\u001a\u00020LH\u0016¨\u0006M"}, m104d2 = {"Lcom/seven/movie/community/app/service/CommunityModelServiceImpl;", "Lcom/seven/movie/commonservice/common/HModelService;", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "()V", "addAction", "", "compose", "Lio/reactivex/ObservableTransformer;", "Lcom/seven/movie/commonservice/api/BaseRep;", "", "netModelCallback", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "request", "Lcom/seven/movie/commonservice/community/bean/OperationRep;", "askSaveOrUpdate", "data", "Lcom/seven/movie/commonservice/community/bean/PostContent;", "askVideoOver", "", "Lcom/seven/movie/commonservice/content/bean/BestVideoq;", "batchAskDel", "ids", "", "batchRemove", "datas", "checkPostsUser", "callback", "Lcom/seven/movie/commonservice/common/BizCallback;", "", "commentLike", "Lcom/seven/movie/commonservice/content/bean/CommentLikeq;", "commentQueryPage", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/content/bean/CommentQueryPagep;", "Lcom/seven/movie/commonservice/api/BasePageReq;", "Lcom/seven/movie/commonservice/content/bean/CommentQueryPageq;", "commentRemove", "commentStatus", "operation", "isRemove", "", "payAskVideo", "rewardp", "Lcom/seven/movie/commonservice/community/bean/RewardAppendMoviep;", "postSaveOrUpdate", "pastContent", "postContent", "queryActUserBetting", "Lcom/seven/movie/commonservice/community/bean/ActivityUserInfop;", "id", "queryActivityHistory", "Lcom/seven/movie/commonservice/community/bean/rep/ActivityRecordResponse;", "basePageReq", "queryAllTag", "Lcom/seven/movie/commonservice/community/bean/TagRep;", "queryAppPostsList", "Lcom/seven/movie/commonservice/community/bean/rep/ApplyMoviePage;", "queryAskDetail", "queryAskStatus", "queryAskVideoItemList", "Lcom/seven/movie/commonservice/community/bean/rep/AskVideoItemp;", "queryCommentStatus", "queryCycleThrough", "Lcom/seven/movie/commonservice/community/bean/ActivityMarqueep;", "queryExpiredActivity", "Lcom/seven/movie/commonservice/community/bean/rep/OneDollarResponse;", "queryMyBettingActivity", "queryMyInActivity", "queryNotOrIngActivity", "queryPostsStatus", "quickShareSave", "removeAction", "saveOrUpdate", "Lcom/seven/movie/commonservice/content/bean/CommentErrorData;", "Lcom/seven/movie/commonservice/content/bean/SavaPostq;", "userReward", "Lcom/seven/movie/commonservice/community/bean/Rewardp;", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class CommunityModelServiceImpl extends HModelService implements CommunityModelService {
    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    public void queryAllTag(@NotNull ObservableTransformer<BaseRep<List<TagRep>>, BaseRep<List<TagRep>>> compose, @Nullable final BizCallback<List<TagRep>> bizCallback) {
        Intrinsics.checkNotNullParameter(compose, "compose");
        ((Api) getApi(Api.class)).queryAllTag(convertBaseReq(2)).compose(compose).subscribe(new ResultHandleSubscriber<List<? extends TagRep>>() { // from class: com.seven.movie.community.app.service.CommunityModelServiceImpl$queryAllTag$1
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public /* bridge */ /* synthetic */ void onSuccessHandler(List<? extends TagRep> list) {
                onSuccessHandler2((List<TagRep>) list);
            }

            /* renamed from: onSuccessHandler  reason: avoid collision after fix types in other method */
            public void onSuccessHandler2(@Nullable List<TagRep> list) {
                BizCallback bizCallback2 = BizCallback.this;
                if (bizCallback2 != null) {
                    bizCallback2.onSuccess(list);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                BizCallback bizCallback2 = BizCallback.this;
                if (bizCallback2 != null) {
                    bizCallback2.onError(str != null ? Integer.parseInt(str) : 0);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    public void postSaveOrUpdate(@NotNull PostContent pastContent, @Nullable final BizCallback<Integer> bizCallback) {
        Intrinsics.checkNotNullParameter(pastContent, "pastContent");
        ((Api) getApi(Api.class)).postSaveOrUpdate(convertBaseReq(pastContent)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<Integer>() { // from class: com.seven.movie.community.app.service.CommunityModelServiceImpl$postSaveOrUpdate$1
            public void onSuccessHandler(@Nullable Integer num) {
                BizCallback bizCallback2 = BizCallback.this;
                if (bizCallback2 != null) {
                    bizCallback2.onSuccess(num);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                BizCallback bizCallback2 = BizCallback.this;
                if (bizCallback2 != null) {
                    bizCallback2.onError(str != null ? Integer.parseInt(str) : 0);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    public void checkPostsUser(@Nullable final BizCallback<Object> bizCallback) {
        ((Api) getApi(Api.class)).checkPostsUser(new BaseReq()).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<Object>() { // from class: com.seven.movie.community.app.service.CommunityModelServiceImpl$checkPostsUser$1
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessHandler(@Nullable Object obj) {
                BizCallback bizCallback2 = BizCallback.this;
                if (bizCallback2 != null) {
                    bizCallback2.onSuccess(obj);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                BizCallback bizCallback2 = BizCallback.this;
                if (bizCallback2 != null) {
                    bizCallback2.onError(str != null ? Integer.parseInt(str) : 0);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    public void operation(boolean z, @NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> compose, @NotNull NetModelCallback<Integer> netModelCallback, @NotNull OperationRep request) {
        Intrinsics.checkNotNullParameter(compose, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(request, "request");
        if (z) {
            removeAction(compose, netModelCallback, request);
        } else {
            addAction(compose, netModelCallback, request);
        }
    }

    private final void addAction(ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> observableTransformer, final NetModelCallback<Integer> netModelCallback, OperationRep operationRep) {
        ((Api) getApi(Api.class)).operationAdd(convertBaseReq(operationRep)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Integer>() { // from class: com.seven.movie.community.app.service.CommunityModelServiceImpl$addAction$1
            public void onSuccessHandler(@Nullable Integer num) {
                NetModelCallback.this.onSuccess(num);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@NotNull String code) {
                Intrinsics.checkNotNullParameter(code, "code");
                NetModelCallback.this.onFail(code);
            }
        });
    }

    private final void removeAction(ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> observableTransformer, final NetModelCallback<Integer> netModelCallback, OperationRep operationRep) {
        ((Api) getApi(Api.class)).operationRemove(convertBaseReq(operationRep)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Integer>() { // from class: com.seven.movie.community.app.service.CommunityModelServiceImpl$removeAction$1
            public void onSuccessHandler(@Nullable Integer num) {
                NetModelCallback.this.onSuccess(num);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@NotNull String code) {
                Intrinsics.checkNotNullParameter(code, "code");
                NetModelCallback.this.onFail(code);
            }
        });
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    public void userReward(@NotNull ObservableTransformer<BaseRep<String>, BaseRep<String>> compose, @NotNull final NetModelCallback<String> netModelCallback, @NotNull Rewardp rewardp) {
        Intrinsics.checkNotNullParameter(compose, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(rewardp, "rewardp");
        ((Api) getApi(Api.class)).userReward(convertBaseReq(rewardp)).compose(compose).subscribe(new ResultHandleSubscriber<String>() { // from class: com.seven.movie.community.app.service.CommunityModelServiceImpl$userReward$1
            public void onSuccessHandler(@Nullable String str) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(str);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                String str2 = "";
                if (!Intrinsics.areEqual(ResultCode.REWARD_NO_BALANCE, str != null ? str : str2)) {
                    if (str != null) {
                        str2 = str;
                    }
                    if (!Intrinsics.areEqual(ResultCode.REWARD_NO_TALK, str2)) {
                        super.onErrorHandlerCode(str);
                    }
                }
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    @NotNull
    public Observable<BaseRep<List<OneDollarResponse>>> queryNotOrIngActivity(@NotNull BasePageReq<Object> basePageReq) {
        Intrinsics.checkNotNullParameter(basePageReq, "basePageReq");
        Observable<BaseRep<List<OneDollarResponse>>> queryNotOrIngActivity = ((Api) getApi(Api.class)).queryNotOrIngActivity(basePageReq);
        Intrinsics.checkNotNullExpressionValue(queryNotOrIngActivity, "getApi(Api::class.java).…rIngActivity(basePageReq)");
        return queryNotOrIngActivity;
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    @NotNull
    public Observable<BaseRep<List<OneDollarResponse>>> queryMyInActivity(@NotNull BasePageReq<Object> basePageReq) {
        Intrinsics.checkNotNullParameter(basePageReq, "basePageReq");
        Observable<BaseRep<List<OneDollarResponse>>> queryMyInActivity = ((Api) getApi(Api.class)).queryMyInActivity(basePageReq);
        Intrinsics.checkNotNullExpressionValue(queryMyInActivity, "getApi(Api::class.java).…MyInActivity(basePageReq)");
        return queryMyInActivity;
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    @NotNull
    public Observable<BaseRep<List<OneDollarResponse>>> queryMyBettingActivity(@NotNull BasePageReq<Integer> basePageReq) {
        Intrinsics.checkNotNullParameter(basePageReq, "basePageReq");
        Observable<BaseRep<List<OneDollarResponse>>> queryMyBettingActivity = ((Api) getApi(Api.class)).queryMyBettingActivity(basePageReq);
        Intrinsics.checkNotNullExpressionValue(queryMyBettingActivity, "getApi(Api::class.java).…tingActivity(basePageReq)");
        return queryMyBettingActivity;
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    @NotNull
    public Observable<BaseRep<List<OneDollarResponse>>> queryExpiredActivity(@NotNull BasePageReq<Object> basePageReq) {
        Intrinsics.checkNotNullParameter(basePageReq, "basePageReq");
        Observable<BaseRep<List<OneDollarResponse>>> queryExpiredActivity = ((Api) getApi(Api.class)).queryExpiredActivity(basePageReq);
        Intrinsics.checkNotNullExpressionValue(queryExpiredActivity, "getApi(Api::class.java).…iredActivity(basePageReq)");
        return queryExpiredActivity;
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    public void queryActivityHistory(@NotNull ObservableTransformer<BaseRep<List<ActivityRecordResponse>>, BaseRep<List<ActivityRecordResponse>>> compose, @NotNull final NetModelCallback<List<ActivityRecordResponse>> netModelCallback, @NotNull BasePageReq<Integer> basePageReq) {
        Intrinsics.checkNotNullParameter(compose, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(basePageReq, "basePageReq");
        ((Api) getApi(Api.class)).queryActivityHistory(basePageReq).compose(compose).subscribe(new ResultHandleSubscriber<List<? extends ActivityRecordResponse>>() { // from class: com.seven.movie.community.app.service.CommunityModelServiceImpl$queryActivityHistory$1
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public /* bridge */ /* synthetic */ void onSuccessHandler(List<? extends ActivityRecordResponse> list) {
                onSuccessHandler2((List<ActivityRecordResponse>) list);
            }

            /* renamed from: onSuccessHandler  reason: avoid collision after fix types in other method */
            public void onSuccessHandler2(@Nullable List<ActivityRecordResponse> list) {
                NetModelCallback.this.onSuccess(list);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback.this.onFail(str);
            }
        });
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    @NotNull
    public Observable<BaseRep<List<ActivityRecordResponse>>> queryActivityHistory(@NotNull BasePageReq<Integer> basePageReq) {
        Intrinsics.checkNotNullParameter(basePageReq, "basePageReq");
        Observable<BaseRep<List<ActivityRecordResponse>>> queryActivityHistory = ((Api) getApi(Api.class)).queryActivityHistory(basePageReq);
        Intrinsics.checkNotNullExpressionValue(queryActivityHistory, "getApi(Api::class.java).…ivityHistory(basePageReq)");
        return queryActivityHistory;
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    public void queryCycleThrough(@NotNull ObservableTransformer<BaseRep<List<ActivityMarqueep>>, BaseRep<List<ActivityMarqueep>>> compose, @NotNull final NetModelCallback<List<ActivityMarqueep>> netModelCallback) {
        Intrinsics.checkNotNullParameter(compose, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        ((Api) getApi(Api.class)).queryCycleThrough(convertBaseReq("")).compose(compose).subscribe(new ResultHandleSubscriber<List<? extends ActivityMarqueep>>() { // from class: com.seven.movie.community.app.service.CommunityModelServiceImpl$queryCycleThrough$1
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public /* bridge */ /* synthetic */ void onSuccessHandler(List<? extends ActivityMarqueep> list) {
                onSuccessHandler2((List<ActivityMarqueep>) list);
            }

            /* renamed from: onSuccessHandler  reason: avoid collision after fix types in other method */
            public void onSuccessHandler2(@Nullable List<ActivityMarqueep> list) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(list);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    public void queryActUserBetting(@NotNull ObservableTransformer<BaseRep<ActivityUserInfop>, BaseRep<ActivityUserInfop>> compose, @NotNull final NetModelCallback<ActivityUserInfop> netModelCallback, int i) {
        Intrinsics.checkNotNullParameter(compose, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        ((Api) getApi(Api.class)).queryActUserBetting(convertBaseReq(Integer.valueOf(i))).compose(compose).subscribe(new ResultHandleSubscriber<ActivityUserInfop>() { // from class: com.seven.movie.community.app.service.CommunityModelServiceImpl$queryActUserBetting$1
            public void onSuccessHandler(@Nullable ActivityUserInfop activityUserInfop) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(activityUserInfop);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    public void payAskVideo(@NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> compose, @NotNull final NetModelCallback<Integer> netModelCallback, @NotNull RewardAppendMoviep rewardp) {
        Intrinsics.checkNotNullParameter(compose, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(rewardp, "rewardp");
        ((Api) getApi(Api.class)).payAskVideo(convertBaseReq(rewardp)).compose(compose).subscribe(new ResultHandleSubscriber<Integer>() { // from class: com.seven.movie.community.app.service.CommunityModelServiceImpl$payAskVideo$1
            public void onSuccessHandler(@Nullable Integer num) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(num);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                if (!Intrinsics.areEqual(ResultCode.REWARD_NO_BALANCE, str != null ? str : "")) {
                    super.onErrorHandlerCode(str);
                }
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    @NotNull
    public Observable<BaseRep<List<ApplyMoviePage>>> queryAppPostsList(@NotNull BasePageReq<Object> basePageReq) {
        Intrinsics.checkNotNullParameter(basePageReq, "basePageReq");
        Observable<BaseRep<List<ApplyMoviePage>>> queryNewAppPostsList = ((Api) getApi(Api.class)).queryNewAppPostsList(basePageReq);
        Intrinsics.checkNotNullExpressionValue(queryNewAppPostsList, "getApi(Api::class.java).…AppPostsList(basePageReq)");
        return queryNewAppPostsList;
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    public void batchAskDel(@NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> compose, @NotNull final NetModelCallback<Integer> netModelCallback, @NotNull List<Integer> ids) {
        Intrinsics.checkNotNullParameter(compose, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(ids, "ids");
        ((Api) getApi(Api.class)).batchAskDel(convertBaseReq(ids)).compose(compose).subscribe(new ResultHandleSubscriber<Integer>() { // from class: com.seven.movie.community.app.service.CommunityModelServiceImpl$batchAskDel$1
            public void onSuccessHandler(@Nullable Integer num) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(num);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    public void askVideoOver(@NotNull ObservableTransformer<BaseRep<String>, BaseRep<String>> compose, @NotNull final NetModelCallback<String> netModelCallback, @NotNull BestVideoq data) {
        Intrinsics.checkNotNullParameter(compose, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(data, "data");
        ((Api) getApi(Api.class)).askVideoOver(convertBaseReq(data)).compose(compose).subscribe(new ResultHandleSubscriber<String>() { // from class: com.seven.movie.community.app.service.CommunityModelServiceImpl$askVideoOver$1
            public void onSuccessHandler(@Nullable String str) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(str);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    public void askSaveOrUpdate(@NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> compose, @NotNull final NetModelCallback<Integer> netModelCallback, @NotNull PostContent data) {
        Intrinsics.checkNotNullParameter(compose, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(data, "data");
        ((Api) getApi(Api.class)).askSaveOrUpdate(convertBaseReq(data)).compose(compose).subscribe(new ResultHandleSubscriber<Integer>() { // from class: com.seven.movie.community.app.service.CommunityModelServiceImpl$askSaveOrUpdate$1
            public void onSuccessHandler(@Nullable Integer num) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(num);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(msg);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    @NotNull
    public Observable<BaseRep<List<CommentQueryPagep>>> commentQueryPage(@NotNull BasePageReq<CommentQueryPageq> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Observable<BaseRep<List<CommentQueryPagep>>> commentQueryPage = ((Api) getApi(Api.class)).commentQueryPage(data);
        Intrinsics.checkNotNullExpressionValue(commentQueryPage, "getApi(Api::class.java).commentQueryPage(data)");
        return commentQueryPage;
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    public void commentLike(@NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> compose, @NotNull final NetModelCallback<Integer> netModelCallback, @NotNull CommentLikeq data) {
        Intrinsics.checkNotNullParameter(compose, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(data, "data");
        ((Api) getApi(Api.class)).commentLike(convertBaseReq(data)).compose(compose).subscribe(new ResultHandleSubscriber<Integer>() { // from class: com.seven.movie.community.app.service.CommunityModelServiceImpl$commentLike$1
            public void onSuccessHandler(@Nullable Integer num) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(num);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    public void commentRemove(@NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> compose, @NotNull final NetModelCallback<Integer> netModelCallback, @NotNull List<CommentLikeq> data) {
        Intrinsics.checkNotNullParameter(compose, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(data, "data");
        ((Api) getApi(Api.class)).commentRemove(convertBaseReq(data)).compose(compose).subscribe(new ResultHandleSubscriber<Integer>() { // from class: com.seven.movie.community.app.service.CommunityModelServiceImpl$commentRemove$1
            public void onSuccessHandler(@Nullable Integer num) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(num);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    public void saveOrUpdate(@NotNull ObservableTransformer<BaseRep<CommentErrorData>, BaseRep<CommentErrorData>> compose, @NotNull final NetModelCallback<CommentErrorData> netModelCallback, @NotNull SavaPostq data) {
        Intrinsics.checkNotNullParameter(compose, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(data, "data");
        ((Api) getApi(Api.class)).saveOrUpdate(convertBaseReq(data)).compose(compose).subscribe(new ResultHandleSubscriber<CommentErrorData>() { // from class: com.seven.movie.community.app.service.CommunityModelServiceImpl$saveOrUpdate$1
            public void onSuccessHandler(@Nullable CommentErrorData commentErrorData) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(commentErrorData);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    public void queryAskDetail(@NotNull ObservableTransformer<BaseRep<ApplyMoviePage>, BaseRep<ApplyMoviePage>> compose, @NotNull final NetModelCallback<ApplyMoviePage> netModelCallback, int i) {
        Intrinsics.checkNotNullParameter(compose, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        ((Api) getApi(Api.class)).queryAskDetail(convertBaseReq(Integer.valueOf(i))).compose(compose).subscribe(new ResultHandleSubscriber<ApplyMoviePage>() { // from class: com.seven.movie.community.app.service.CommunityModelServiceImpl$queryAskDetail$1
            public void onSuccessHandler(@Nullable ApplyMoviePage applyMoviePage) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(applyMoviePage);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    public void quickShareSave(@NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> compose, @NotNull final NetModelCallback<Integer> netModelCallback, @NotNull PostContent data) {
        Intrinsics.checkNotNullParameter(compose, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(data, "data");
        ((Api) getApi(Api.class)).quickShareSave(convertBaseReq(data)).compose(compose).subscribe(new ResultHandleSubscriber<Integer>() { // from class: com.seven.movie.community.app.service.CommunityModelServiceImpl$quickShareSave$1
            public void onSuccessHandler(@Nullable Integer num) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(num);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    public void queryAskVideoItemList(@NotNull ObservableTransformer<BaseRep<List<AskVideoItemp>>, BaseRep<List<AskVideoItemp>>> compose, @NotNull final NetModelCallback<List<AskVideoItemp>> netModelCallback, @NotNull BasePageReq<Integer> basePageReq) {
        Intrinsics.checkNotNullParameter(compose, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(basePageReq, "basePageReq");
        ((Api) getApi(Api.class)).queryAskVideoItemList(basePageReq).compose(compose).subscribe(new ResultHandleSubscriber<List<? extends AskVideoItemp>>() { // from class: com.seven.movie.community.app.service.CommunityModelServiceImpl$queryAskVideoItemList$1
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public /* bridge */ /* synthetic */ void onSuccessHandler(List<? extends AskVideoItemp> list) {
                onSuccessHandler2((List<AskVideoItemp>) list);
            }

            /* renamed from: onSuccessHandler  reason: avoid collision after fix types in other method */
            public void onSuccessHandler2(@Nullable List<AskVideoItemp> list) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(list);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    public void batchRemove(@NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> compose, @NotNull final NetModelCallback<Integer> netModelCallback, @NotNull List<OperationRep> datas) {
        Intrinsics.checkNotNullParameter(compose, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(datas, "datas");
        ((Api) getApi(Api.class)).batchRemove(convertBaseReq(datas)).compose(compose).subscribe(new ResultHandleSubscriber<Integer>() { // from class: com.seven.movie.community.app.service.CommunityModelServiceImpl$batchRemove$1
            public void onSuccessHandler(@Nullable Integer num) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(num);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    public void queryPostsStatus(@NotNull ObservableTransformer<BaseRep<String>, BaseRep<String>> compose, @NotNull final NetModelCallback<String> netModelCallback, int i) {
        Intrinsics.checkNotNullParameter(compose, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        ((Api) getApi(Api.class)).queryPostsStatus(convertBaseReq(Integer.valueOf(i))).compose(compose).subscribe(new ResultHandleSubscriber<String>() { // from class: com.seven.movie.community.app.service.CommunityModelServiceImpl$queryPostsStatus$1
            public void onSuccessHandler(@Nullable String str) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(str);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    public void queryAskStatus(@NotNull ObservableTransformer<BaseRep<String>, BaseRep<String>> compose, @NotNull final NetModelCallback<String> netModelCallback, int i) {
        Intrinsics.checkNotNullParameter(compose, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        ((Api) getApi(Api.class)).queryAskStatus(convertBaseReq(Integer.valueOf(i))).compose(compose).subscribe(new ResultHandleSubscriber<String>() { // from class: com.seven.movie.community.app.service.CommunityModelServiceImpl$queryAskStatus$1
            public void onSuccessHandler(@Nullable String str) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(str);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    public void postSaveOrUpdate(@NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> compose, @NotNull final NetModelCallback<Integer> netModelCallback, @NotNull PostContent postContent) {
        Intrinsics.checkNotNullParameter(compose, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        Intrinsics.checkNotNullParameter(postContent, "postContent");
        ((Api) getApi(Api.class)).postSaveOrUpdate(convertBaseReq(postContent)).compose(compose).subscribe(new ResultHandleSubscriber<Integer>() { // from class: com.seven.movie.community.app.service.CommunityModelServiceImpl$postSaveOrUpdate$2
            public void onSuccessHandler(@Nullable Integer num) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(num);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    public void commentStatus(@NotNull ObservableTransformer<BaseRep<Object>, BaseRep<Object>> compose, @NotNull final NetModelCallback<Object> netModelCallback, int i) {
        Intrinsics.checkNotNullParameter(compose, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        ((Api) getApi(Api.class)).commentStatus(convertBaseReq(Integer.valueOf(i))).compose(compose).subscribe(new ResultHandleSubscriber<Object>() { // from class: com.seven.movie.community.app.service.CommunityModelServiceImpl$commentStatus$1
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessHandler(@Nullable Object obj) throws Exception {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(obj);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@NotNull String code) {
                Intrinsics.checkNotNullParameter(code, "code");
                super.onErrorHandlerCode(code);
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(code);
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.community.service.CommunityModelService
    public void queryCommentStatus(@NotNull ObservableTransformer<BaseRep<String>, BaseRep<String>> compose, @NotNull final NetModelCallback<String> netModelCallback, int i) {
        Intrinsics.checkNotNullParameter(compose, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        ((Api) getApi(Api.class)).queryCommentStatus(convertBaseReq(Integer.valueOf(i))).compose(compose).subscribe(new ResultHandleSubscriber<String>() { // from class: com.seven.movie.community.app.service.CommunityModelServiceImpl$queryCommentStatus$1
            public void onSuccessHandler(@Nullable String str) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(str);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }
}
