package com.seven.movie.community.mvp.presenter;

import android.content.Intent;
import android.text.TextUtils;
import com.common.use.util.GsonUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.Transformer;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonres.utils.HLWurlUtils;
import com.seven.movie.commonres.utils.ShareUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.community.bean.OperationRep;
import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.commonservice.community.bean.rep.RefreshPageResponse;
import com.seven.movie.commonservice.community.bean.rep.UserInfo;
import com.seven.movie.commonservice.community.listener.RewardListener;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.FileCacheService;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.lvideo.service.OnInputCallBack;
import com.seven.movie.commonservice.operation.bean.PlayLog;
import com.seven.movie.commonservice.p069ad.bean.PVideoDetail;
import com.seven.movie.commonservice.p069ad.bean.ResourceEntity;
import com.seven.movie.commonservice.p069ad.bean.VideoType;
import com.seven.movie.commonservice.pay.listener.PayPwListener;
import com.seven.movie.commonservice.pay.service.PayPwService;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.community.app.service.PostsSessionSingleton;
import com.seven.movie.community.mvp.contract.CommunityDetailContract;
import com.seven.movie.community.mvp.model.entity.rep.PostsMenuRep;
import com.seven.movie.community.mvp.p073ui.widget.CommunityItemView;
import com.seven.movie.community.mvp.p073ui.widget.CommunityMovieItemView;
import com.seven.movie.community.mvp.p073ui.widget.CommunityVideoView;
import com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesAdapter;
import com.seven.movie.player.mvp.p099ui.widget.player.FinishScreenListener;
import com.seven.movie.player.mvp.p099ui.widget.player.VideoOperationListener;
import com.seven.movie.player.mvp.uitls.ResolutionUtils;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import io.reactivex.ObservableTransformer;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\b\u00109\u001a\u00020:H\u0002J\u0006\u0010;\u001a\u00020:J\u0006\u0010<\u001a\u00020:J\u0016\u0010=\u001a\u00020:2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020?J\u001e\u0010A\u001a\u00020:2\u0006\u0010B\u001a\u0002042\u0006\u0010\u0004\u001a\u00020\u00142\u0006\u0010C\u001a\u00020DJ\u0016\u0010E\u001a\u00020:2\u0006\u0010\u0004\u001a\u00020\u00142\u0006\u0010C\u001a\u00020DJ\u0016\u0010F\u001a\u00020:2\u0006\u0010\u0004\u001a\u00020\u00142\u0006\u0010C\u001a\u00020DJ\u0006\u0010G\u001a\u00020:J\b\u0010H\u001a\u00020:H\u0002J\u0010\u0010I\u001a\u00020:2\u0006\u0010J\u001a\u00020KH\u0014J\u0006\u0010L\u001a\u00020:J\u000e\u0010M\u001a\u00020:2\u0006\u0010N\u001a\u00020\u001cJ\u0006\u0010O\u001a\u00020:J\u001e\u0010P\u001a\u00020:2\u0006\u0010Q\u001a\u00020\b2\u0006\u0010R\u001a\u00020\b2\u0006\u0010C\u001a\u00020DJ\u0010\u0010S\u001a\u00020:2\u0006\u0010T\u001a\u00020\u001cH\u0002J\u0006\u0010U\u001a\u00020:J\u0010\u0010V\u001a\u00020:2\u0006\u0010Q\u001a\u00020\bH\u0002J\u0006\u0010W\u001a\u00020:J\u0010\u0010X\u001a\u00020:2\u0006\u0010Q\u001a\u00020\bH\u0002J\u000e\u0010Y\u001a\u00020:2\u0006\u0010Z\u001a\u00020[J\u0006\u0010\\\u001a\u00020:J\u000e\u0010]\u001a\u00020:2\u0006\u0010^\u001a\u00020_J\u000e\u0010`\u001a\u00020:2\u0006\u0010a\u001a\u00020?J\u001e\u0010b\u001a\u00020:2\u0006\u0010Q\u001a\u00020\b2\u0006\u0010R\u001a\u00020\b2\u0006\u0010C\u001a\u00020DR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010#\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001b\u0010(\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b*\u0010+R\u001a\u0010.\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010%\"\u0004\b0\u0010'R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00103\u001a\u000204X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u0006c"}, m104d2 = {"Lcom/seven/movie/community/mvp/presenter/CommunityDetailPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityDetailContract$Model;", "Lcom/seven/movie/community/mvp/contract/CommunityDetailContract$View;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/CommunityDetailContract$Model;Lcom/seven/movie/community/mvp/contract/CommunityDetailContract$View;)V", "communityId", "", "fileCacheService", "Lcom/seven/movie/commonservice/lvideo/service/FileCacheService;", "lVideoModelService", "Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "m3u8Map", "Lcom/seven/movie/commonservice/ad/bean/VideoType;", "getM3u8Map", "()Lcom/seven/movie/commonservice/ad/bean/VideoType;", "setM3u8Map", "(Lcom/seven/movie/commonservice/ad/bean/VideoType;)V", "mPageResponse", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "getMPageResponse", "()Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "setMPageResponse", "(Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;)V", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mVideoView", "Lcom/seven/movie/community/mvp/ui/widget/CommunityMovieItemView;", "getMVideoView", "()Lcom/seven/movie/community/mvp/ui/widget/CommunityMovieItemView;", "setMVideoView", "(Lcom/seven/movie/community/mvp/ui/widget/CommunityMovieItemView;)V", "operaService", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "pageId", "getPageId", "()I", "setPageId", "(I)V", "payPwService", "Lcom/seven/movie/commonservice/pay/service/PayPwService;", "getPayPwService", "()Lcom/seven/movie/commonservice/pay/service/PayPwService;", "payPwService$delegate", "Lkotlin/Lazy;", "position", "getPosition", "setPosition", "shareUtils", "Lcom/seven/movie/commonres/utils/ShareUtils;", "showPost", "", "getShowPost", "()Z", "setShowPost", "(Z)V", "addPlayRecord", "", "backPressed", "destroy", "dialogInputView", "hintText", "", "inputText", "doFellow", "isFellow", "communityItemView", "Lcom/seven/movie/community/mvp/ui/widget/CommunityItemView;", "doLike", "doShare", "finishPlay", "initListener", "initParameter", "dataBundle", "Landroid/content/Intent;", "initPlay", "initPlayer", "movieView", PlayRecord.FLOW_TAG_PAUSE, "payment", "id", "upUid", "play", "videoPosterView", "queryAllText", "queryAskDetail", "queryBookMenu", "queryDetail", "queryNext", "postsMenuRep", "Lcom/seven/movie/community/mvp/model/entity/rep/PostsMenuRep;", "resume", "setOperaListener", "operationListener", "Lcom/seven/movie/player/mvp/ui/widget/player/VideoOperationListener;", "showPopupWindow", "data", "showRewardView", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes11.dex */
public final class CommunityDetailPresenter extends HLWBasePresenter<CommunityDetailContract.Model, CommunityDetailContract.View> {
    private FileCacheService fileCacheService;
    private LVideoModelService lVideoModelService;
    @Nullable
    private VideoType m3u8Map;
    @Nullable
    private PageResponse mPageResponse;
    private PopupWindowService mPopupWindowService;
    @Nullable
    private CommunityMovieItemView mVideoView;
    private CommunityModelService operaService;
    private final Lazy payPwService$delegate;
    private ShareUtils shareUtils;
    private int communityId = -1;
    private int pageId = -1;
    private int position = -1;
    private boolean showPost = true;

    private final PayPwService getPayPwService() {
        return (PayPwService) this.payPwService$delegate.getValue();
    }

    public static final /* synthetic */ CommunityDetailContract.View access$getMRootView$p(CommunityDetailPresenter communityDetailPresenter) {
        return (CommunityDetailContract.View) communityDetailPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public CommunityDetailPresenter(@NotNull CommunityDetailContract.Model model, @NotNull CommunityDetailContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(CommunityDetailPresenter$payPwService$2.INSTANCE);
        this.payPwService$delegate = lazy;
    }

    @Nullable
    public final PageResponse getMPageResponse() {
        return this.mPageResponse;
    }

    public final void setMPageResponse(@Nullable PageResponse pageResponse) {
        this.mPageResponse = pageResponse;
    }

    @Nullable
    public final CommunityMovieItemView getMVideoView() {
        return this.mVideoView;
    }

    public final void setMVideoView(@Nullable CommunityMovieItemView communityMovieItemView) {
        this.mVideoView = communityMovieItemView;
    }

    @Nullable
    public final VideoType getM3u8Map() {
        return this.m3u8Map;
    }

    public final void setM3u8Map(@Nullable VideoType videoType) {
        this.m3u8Map = videoType;
    }

    public final int getPageId() {
        return this.pageId;
    }

    public final void setPageId(int i) {
        this.pageId = i;
    }

    public final int getPosition() {
        return this.position;
    }

    public final void setPosition(int i) {
        this.position = i;
    }

    public final boolean getShowPost() {
        return this.showPost;
    }

    public final void setShowPost(boolean z) {
        this.showPost = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePresenter
    public void initParameter(@NotNull Intent dataBundle) {
        Intrinsics.checkNotNullParameter(dataBundle, "dataBundle");
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        this.fileCacheService = (FileCacheService) ARouterUtils.convertServiceForUri(RouterHub.SearchComponent.SEARCH_LIKE_SERVICE);
        this.lVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE);
        this.operaService = (CommunityModelService) ARouterUtils.convertServiceForUri(RouterHub.CommunityComponent.COMMUNITY_MODEL_SERVICE);
        this.mPageResponse = (PageResponse) dataBundle.getParcelableExtra(EventBusHub.Community.DETAIL_DATA);
        this.pageId = dataBundle.getIntExtra(EventBusHub.Community.DETAIL_PAGE_ID, -1);
        this.position = dataBundle.getIntExtra(EventBusHub.Community.DETAIL_POSITION, -1);
        this.communityId = dataBundle.getIntExtra(EventBusHub.Community.DETAIL_POSTS_ID, 0);
        this.showPost = dataBundle.getBooleanExtra(EventBusHub.Community.DETAIL_POST, true);
        if (this.showPost) {
            queryDetail(this.communityId);
        } else {
            queryAskDetail(this.communityId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void queryDetail(int i) {
        if (i != 0) {
            ((CommunityDetailContract.Model) this.mModel).queryPostsDetail(i).compose(composeHasLoading(this.mRootView)).subscribe(new ResultHandleSubscriber<PageResponse>() { // from class: com.seven.movie.community.mvp.presenter.CommunityDetailPresenter$queryDetail$1
                public void onSuccessHandler(@NotNull PageResponse pageResponse) {
                    Intrinsics.checkNotNullParameter(pageResponse, "pageResponse");
                    if (CommunityDetailPresenter.this.getMPageResponse() == null) {
                        CommunityDetailPresenter communityDetailPresenter = CommunityDetailPresenter.this;
                        PageResponse mPageResponse = communityDetailPresenter.getMPageResponse();
                        if (mPageResponse == null) {
                            mPageResponse = pageResponse;
                        }
                        communityDetailPresenter.setMPageResponse(mPageResponse);
                        PageResponse mPageResponse2 = CommunityDetailPresenter.this.getMPageResponse();
                        if (mPageResponse2 != null) {
                            mPageResponse2.setLessFlag(1);
                        }
                    }
                    PageResponse mPageResponse3 = CommunityDetailPresenter.this.getMPageResponse();
                    if (mPageResponse3 != null) {
                        mPageResponse3.setM3u8Format(pageResponse.getM3u8Format());
                        mPageResponse3.setCommunityData(pageResponse.getCommunityData());
                    }
                    RefreshPageResponse refreshPageResponse = new RefreshPageResponse();
                    refreshPageResponse.setPageId(CommunityDetailPresenter.this.getPageId());
                    refreshPageResponse.setPosition(CommunityDetailPresenter.this.getPosition());
                    refreshPageResponse.setPageResponse(pageResponse);
                    EventBus.getDefault().post(refreshPageResponse, EventBusHub.REFRESH_COMMUNITY_DATA);
                    CommunityDetailPresenter.this.queryAllText();
                }

                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onErrorHandlerCode(@Nullable String str) {
                    super.onErrorHandlerCode(str);
                    CommunityDetailPresenter.this.queryAllText();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void queryAskDetail(int i) {
        CommunityModelService communityModelService;
        if (i != 0 && (communityModelService = this.operaService) != null) {
            ObservableTransformer<T, T> composeHasLoading = composeHasLoading(this.mRootView);
            Intrinsics.checkNotNullExpressionValue(composeHasLoading, "composeHasLoading(mRootView)");
            communityModelService.queryAskDetail(composeHasLoading, new NetModelCallback<ApplyMoviePage>() { // from class: com.seven.movie.community.mvp.presenter.CommunityDetailPresenter$queryAskDetail$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable ApplyMoviePage applyMoviePage) {
                }
            }, i);
        }
    }

    public final void queryAllText() {
        final PageResponse pageResponse = this.mPageResponse;
        if (pageResponse == null) {
            return;
        }
        if (pageResponse.getLessFlag() != 1) {
            CommunityDetailContract.View view = (CommunityDetailContract.View) this.mRootView;
            if (view != null) {
                view.setDetailData(pageResponse);
            }
        } else if (!TextUtils.isEmpty(pageResponse.getPostsPath())) {
            CommunityDetailContract.View view2 = (CommunityDetailContract.View) this.mRootView;
            if (view2 != null) {
                view2.showLoadingView();
            }
            FileCacheService fileCacheService = this.fileCacheService;
            if (fileCacheService != null) {
                int id = pageResponse.getId();
                String postsPath = pageResponse.getPostsPath();
                if (postsPath == null) {
                    postsPath = "";
                }
                ObservableTransformer composeHasLoading = composeHasLoading(this.mApplication, this.mRootView);
                Intrinsics.checkNotNullExpressionValue(composeHasLoading, "composeHasLoading(mApplication, mRootView)");
                fileCacheService.searchPostsContent(id, postsPath, composeHasLoading, new NetModelCallback<String>() { // from class: com.seven.movie.community.mvp.presenter.CommunityDetailPresenter$queryAllText$$inlined$let$lambda$1
                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public /* synthetic */ void onError(Throwable th) {
                        NetModelCallback.CC.$default$onError(this, th);
                    }

                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public /* synthetic */ void onFail(String str, String str2) {
                        NetModelCallback.CC.$default$onFail(this, str, str2);
                    }

                    public void onSuccess(@Nullable String str) {
                        CommunityDetailContract.View access$getMRootView$p = CommunityDetailPresenter.access$getMRootView$p(this);
                        if (access$getMRootView$p != null) {
                            access$getMRootView$p.hiddenLoading();
                        }
                        PageResponse pageResponse2 = PageResponse.this;
                        if (pageResponse2 != null) {
                            pageResponse2.setPostsLess(str);
                        }
                        PageResponse pageResponse3 = PageResponse.this;
                        if (pageResponse3 != null) {
                            pageResponse3.setLessFlag(0);
                        }
                        CommunityDetailContract.View access$getMRootView$p2 = CommunityDetailPresenter.access$getMRootView$p(this);
                        if (access$getMRootView$p2 != null) {
                            access$getMRootView$p2.setDetailData(PageResponse.this);
                        }
                    }

                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public void onFail(@Nullable String str) {
                        CommunityDetailContract.View access$getMRootView$p = CommunityDetailPresenter.access$getMRootView$p(this);
                        if (access$getMRootView$p != null) {
                            access$getMRootView$p.hiddenLoading();
                        }
                        CommunityDetailContract.View access$getMRootView$p2 = CommunityDetailPresenter.access$getMRootView$p(this);
                        if (access$getMRootView$p2 != null) {
                            if (str == null) {
                                str = "请求帖子内文失败，请重新进入";
                            }
                            access$getMRootView$p2.showMessage(str);
                        }
                        CommunityDetailContract.View access$getMRootView$p3 = CommunityDetailPresenter.access$getMRootView$p(this);
                        if (access$getMRootView$p3 != null) {
                            access$getMRootView$p3.setDetailData(PageResponse.this);
                        }
                    }
                });
            }
        } else {
            CommunityDetailContract.View view3 = (CommunityDetailContract.View) this.mRootView;
            if (view3 != null) {
                view3.setDetailData(pageResponse);
            }
        }
    }

    public final void queryBookMenu() {
        PageResponse pageResponse = this.mPageResponse;
        if (pageResponse != null) {
            ((CommunityDetailContract.Model) this.mModel).queryBookMenu(pageResponse.getId()).compose(composeHasLoading(this.mRootView)).subscribe(new ResultHandleSubscriber<PostsMenuRep>() { // from class: com.seven.movie.community.mvp.presenter.CommunityDetailPresenter$queryBookMenu$$inlined$let$lambda$1
                public void onSuccessHandler(@NotNull PostsMenuRep postsMenuRep) {
                    Intrinsics.checkNotNullParameter(postsMenuRep, "postsMenuRep");
                    CommunityDetailContract.View access$getMRootView$p = CommunityDetailPresenter.access$getMRootView$p(CommunityDetailPresenter.this);
                    if (access$getMRootView$p != null) {
                        access$getMRootView$p.setBookMenu(postsMenuRep);
                    }
                }
            });
        }
    }

    public final void queryNext(@NotNull PostsMenuRep postsMenuRep) {
        Intrinsics.checkNotNullParameter(postsMenuRep, "postsMenuRep");
        ((CommunityDetailContract.Model) this.mModel).queryNext(postsMenuRep.getId()).compose(composeHasLoading(this.mRootView)).subscribe(new ResultHandleSubscriber<List<? extends PageResponse>>() { // from class: com.seven.movie.community.mvp.presenter.CommunityDetailPresenter$queryNext$1
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public /* bridge */ /* synthetic */ void onSuccessHandler(List<? extends PageResponse> list) {
                onSuccessHandler2((List<PageResponse>) list);
            }

            /* renamed from: onSuccessHandler  reason: avoid collision after fix types in other method */
            public void onSuccessHandler2(@Nullable List<PageResponse> list) {
                if (list != null && (!list.isEmpty())) {
                    CommunityDetailPresenter.this.setMPageResponse(list.get(0));
                    CommunityDetailPresenter.this.queryAllText();
                }
            }
        });
    }

    public final void initPlayer(@NotNull CommunityMovieItemView movieView) {
        Intrinsics.checkNotNullParameter(movieView, "movieView");
        if (this.mVideoView != null) {
            finishPlay();
        }
        this.mVideoView = movieView;
        initListener();
        PageResponse pageResponse = this.mPageResponse;
        if (pageResponse == null || pageResponse.getPostsMsgType() != 3) {
            PageResponse pageResponse2 = this.mPageResponse;
            if (pageResponse2 == null || pageResponse2.getPostsMsgType() != 4) {
                play(movieView);
            }
        }
    }

    public final void initPlay() {
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (communityMovieItemView != null) {
            finishPlay();
            initListener();
            play(communityMovieItemView);
        }
    }

    public final void setOperaListener(@NotNull VideoOperationListener operationListener) {
        Intrinsics.checkNotNullParameter(operationListener, "operationListener");
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (communityMovieItemView != null) {
            communityMovieItemView.setOperationListener(operationListener);
        }
    }

    public final void finishPlay() {
        CommunityVideoView videoView;
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (!(communityMovieItemView == null || (videoView = communityMovieItemView.getVideoView()) == null || !Intrinsics.areEqual(videoView.getParent(), this.mVideoView))) {
            videoView.release();
            videoView.setVisibility(8);
        }
        this.mVideoView = null;
    }

    private final void play(CommunityMovieItemView communityMovieItemView) {
        String str;
        String str2;
        String postsLess;
        String postsLess2;
        PageResponse pageResponse = this.mPageResponse;
        if (pageResponse != null) {
            if (((pageResponse == null || (postsLess2 = pageResponse.getPostsLess()) == null) ? 0 : postsLess2.length()) > 8) {
                PageResponse pageResponse2 = this.mPageResponse;
                if (pageResponse2 == null || (postsLess = pageResponse2.getPostsLess()) == null) {
                    str2 = null;
                } else if (postsLess != null) {
                    str2 = postsLess.substring(0, 8);
                    Intrinsics.checkNotNullExpressionValue(str2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                str = str2 + "...";
            } else {
                PageResponse pageResponse3 = this.mPageResponse;
                if (pageResponse3 == null || (str = pageResponse3.getPostsLess()) == null) {
                    str = "";
                }
            }
            try {
                this.m3u8Map = (VideoType) GsonUtils.fromJson(pageResponse.getM3u8Format(), (Class<Object>) VideoType.class);
                VideoType videoType = this.m3u8Map;
                Intrinsics.checkNotNull(videoType);
                List<ResourceEntity> createVideoList = videoType.createVideoList(null);
                Intrinsics.checkNotNullExpressionValue(createVideoList, "m3u8Map!!.createVideoList(null)");
                communityMovieItemView.startPlay(createVideoList, str);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void backPressed() {
        CommunityVideoView videoView;
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (communityMovieItemView != null && (videoView = communityMovieItemView.getVideoView()) != null && !videoView.isLockLand() && videoView.isIfCurrentIsFullscreen()) {
            videoView.getBackButton().callOnClick();
        }
    }

    private final void initListener() {
        final CommunityVideoView videoView;
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (communityMovieItemView != null && (videoView = communityMovieItemView.getVideoView()) != null) {
            videoView.setStatusListener(new PlayerStatesAdapter() { // from class: com.seven.movie.community.mvp.presenter.CommunityDetailPresenter$initListener$$inlined$apply$lambda$1
                @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
                public boolean checkPlayerStateCanPlay() {
                    return true;
                }

                @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesAdapter
                public boolean doCheckDoubleSpeed() {
                    return true;
                }

                @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesAdapter
                @Nullable
                public PlayLog getPlayLog() {
                    return null;
                }

                @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesAdapter
                @Nullable
                public PVideoDetail getPlayerVideoDetail() {
                    return null;
                }

                @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
                public boolean isCanPlay() {
                    return false;
                }

                @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
                public boolean onCheckClarity(@Nullable ResourceEntity resourceEntity) {
                    return true;
                }

                @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
                @NotNull
                public String provideResource(int i) {
                    VideoType m3u8Map = this.getM3u8Map();
                    if (m3u8Map != null) {
                        this.addPlayRecord();
                        String videoHost = SessionManager.getDefault().getVideoHost(ResolutionUtils.getM3u8FormatByClarity(m3u8Map, i));
                        if (videoHost != null) {
                            return videoHost;
                        }
                    }
                    return "";
                }

                @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
                @NotNull
                public String fetchVideoInfo() {
                    String videoType;
                    VideoType m3u8Map = this.getM3u8Map();
                    return (m3u8Map == null || (videoType = m3u8Map.toString()) == null) ? "" : videoType;
                }

                @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesAdapter, com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
                public void onBackClick(boolean z, boolean z2) {
                    CommunityVideoView videoView2;
                    CommunityDetailContract.View access$getMRootView$p;
                    super.onBackClick(z, z2);
                    if (!z2 && z) {
                        CommunityVideoView.this.setFinishScreen(new FinishScreenListener() { // from class: com.seven.movie.community.mvp.presenter.CommunityDetailPresenter$initListener$$inlined$apply$lambda$1.1
                            @Override // com.seven.movie.player.mvp.p099ui.widget.player.FinishScreenListener
                            public void finishScreen() {
                                CommunityMovieItemView mVideoView = this.getMVideoView();
                                if (mVideoView != null) {
                                    mVideoView.addPlayerView();
                                }
                            }
                        });
                        CommunityMovieItemView mVideoView = this.getMVideoView();
                        if (mVideoView != null && (videoView2 = mVideoView.getVideoView()) != null && (access$getMRootView$p = CommunityDetailPresenter.access$getMRootView$p(this)) != null) {
                            access$getMRootView$p.backViewToListView(videoView2);
                        }
                    }
                }

                @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesAdapter, com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
                public void onRefresh() {
                    int i;
                    int i2;
                    super.onRefresh();
                    if (this.getShowPost()) {
                        CommunityDetailPresenter communityDetailPresenter = this;
                        i2 = communityDetailPresenter.communityId;
                        communityDetailPresenter.queryDetail(i2);
                        return;
                    }
                    CommunityDetailPresenter communityDetailPresenter2 = this;
                    i = communityDetailPresenter2.communityId;
                    communityDetailPresenter2.queryAskDetail(i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addPlayRecord() {
        PageResponse pageResponse = this.mPageResponse;
        OperationRep operationRep = new OperationRep(pageResponse != null ? pageResponse.getId() : 0, 0, 2);
        CommunityModelService communityModelService = this.operaService;
        if (communityModelService != null) {
            ObservableTransformer<T, T> composeNoLoading = composeNoLoading();
            Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading<BaseRep<Int>>()");
            communityModelService.operation(false, composeNoLoading, new NetModelCallback<Integer>() { // from class: com.seven.movie.community.mvp.presenter.CommunityDetailPresenter$addPlayRecord$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable Integer num) {
                }
            }, operationRep);
        }
    }

    public final void pause() {
        CommunityVideoView videoView;
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (communityMovieItemView != null && (videoView = communityMovieItemView.getVideoView()) != null) {
            videoView.onVideoPause();
        }
    }

    public final void resume() {
        CommunityVideoView videoView;
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (communityMovieItemView != null && (videoView = communityMovieItemView.getVideoView()) != null) {
            videoView.onVideoResume();
        }
    }

    public final void destroy() {
        CommunityVideoView videoView;
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (communityMovieItemView != null && (videoView = communityMovieItemView.getVideoView()) != null) {
            videoView.release();
        }
    }

    public final void dialogInputView(@NotNull String hintText, @NotNull String inputText) {
        boolean isBlank;
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        Intrinsics.checkNotNullParameter(inputText, "inputText");
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        if (sessionUser == null || sessionUser.getForbiddenState() != 1) {
            isBlank = StringsKt__StringsJVMKt.isBlank(inputText);
            if (isBlank) {
                ((CommunityDetailContract.View) this.mRootView).setInputHint(hintText);
            } else {
                hintText = "";
            }
            PopupWindowService popupWindowService = this.mPopupWindowService;
            Intrinsics.checkNotNull(popupWindowService);
            V mRootView = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            popupWindowService.commentInput(((CommunityDetailContract.View) mRootView).getHActivity(), inputText, hintText, new OnInputCallBack() { // from class: com.seven.movie.community.mvp.presenter.CommunityDetailPresenter$dialogInputView$1
                @Override // com.seven.movie.commonservice.lvideo.service.OnInputCallBack
                public /* synthetic */ void onAddFile() {
                    OnInputCallBack.CC.$default$onAddFile(this);
                }

                @Override // com.seven.movie.commonservice.lvideo.service.OnInputCallBack
                public void onConfirm(@NotNull String content) {
                    Intrinsics.checkNotNullParameter(content, "content");
                    CommunityDetailContract.View access$getMRootView$p = CommunityDetailPresenter.access$getMRootView$p(CommunityDetailPresenter.this);
                    if (access$getMRootView$p != null) {
                        access$getMRootView$p.clickSendComment(content);
                    }
                }

                @Override // com.seven.movie.commonservice.lvideo.service.OnInputCallBack
                public void onCancel(@NotNull String content) {
                    Intrinsics.checkNotNullParameter(content, "content");
                    CommunityDetailContract.View access$getMRootView$p = CommunityDetailPresenter.access$getMRootView$p(CommunityDetailPresenter.this);
                    if (access$getMRootView$p != null) {
                        access$getMRootView$p.onCancel(content);
                    }
                }
            });
            return;
        }
        ToastUtils.showShort("已禁言，无法发表评论");
    }

    public final void payment(final int i, final int i2, @NotNull final CommunityItemView communityItemView) {
        Intrinsics.checkNotNullParameter(communityItemView, "communityItemView");
        getPayPwService().onPwOnClick(new PayPwListener() { // from class: com.seven.movie.community.mvp.presenter.CommunityDetailPresenter$payment$1
            @Override // com.seven.movie.commonservice.pay.listener.PayPwListener
            public void pay() {
                CommunityDetailPresenter.this.showRewardView(i, i2, communityItemView);
            }
        });
    }

    public final void showRewardView(int i, int i2, @NotNull final CommunityItemView communityItemView) {
        Intrinsics.checkNotNullParameter(communityItemView, "communityItemView");
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService != null) {
            V mRootView = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            popupWindowService.rewardView(((CommunityDetailContract.View) mRootView).getHActivity(), i2, i, new RewardListener() { // from class: com.seven.movie.community.mvp.presenter.CommunityDetailPresenter$showRewardView$1
                @Override // com.seven.movie.commonservice.community.listener.RewardListener
                public void rewardFailed(@NotNull String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // com.seven.movie.commonservice.community.listener.RewardListener
                public void rewardSuccess(int i3) {
                    CommunityItemView.this.addReward(i3 * 100);
                }
            });
        }
    }

    public final void doFellow(final boolean z, @NotNull PageResponse model, @NotNull final CommunityItemView communityItemView) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(communityItemView, "communityItemView");
        final UserInfo userVo = model.getUserVo();
        if (userVo != null) {
            String avatarUrl = userVo.getAvatarUrl();
            Integer upUid = userVo.getUpUid();
            int i = 0;
            ShortAuthorRep shortAuthorRep = new ShortAuthorRep(avatarUrl, upUid != null ? upUid.intValue() : 0, userVo.getNickName());
            Integer relation = userVo.getRelation();
            if (relation != null) {
                i = relation.intValue();
            }
            shortAuthorRep.setRelation(i);
            LVideoModelService lVideoModelService = this.lVideoModelService;
            if (lVideoModelService != null) {
                lVideoModelService.subscribeUpUser(Transformer.getInstance().composeNoLoading(), shortAuthorRep, new NetModelCallback<ShortAuthorRep>() { // from class: com.seven.movie.community.mvp.presenter.CommunityDetailPresenter$doFellow$$inlined$let$lambda$1
                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public /* synthetic */ void onError(Throwable th) {
                        NetModelCallback.CC.$default$onError(this, th);
                    }

                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public /* synthetic */ void onFail(String str, String str2) {
                        NetModelCallback.CC.$default$onFail(this, str, str2);
                    }

                    public void onSuccess(@Nullable ShortAuthorRep shortAuthorRep2) {
                        String str = z ? "已取消关注" : "关注成功";
                        UserInfo.this.setRelation(Integer.valueOf(z ? 0 : 1));
                        ToastUtils.showShort(str);
                        communityItemView.changeFellow();
                    }

                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public void onFail(@Nullable String str) {
                        if (str == null) {
                            str = "关注失败";
                        }
                        ToastUtils.showShort(str);
                    }
                });
            }
        }
    }

    public final void doLike(@NotNull final PageResponse model, @NotNull final CommunityItemView communityItemView) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(communityItemView, "communityItemView");
        Integer isLike = model.isLike();
        final boolean z = true;
        if (isLike == null || isLike.intValue() != 1) {
            z = false;
        }
        OperationRep operationRep = new OperationRep(model.getId(), 0, 0);
        CommunityModelService communityModelService = this.operaService;
        if (communityModelService != null) {
            ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> composeNoLoading = Transformer.getInstance().composeNoLoading();
            Intrinsics.checkNotNullExpressionValue(composeNoLoading, "Transformer.getInstance(…NoLoading<BaseRep<Int>>()");
            communityModelService.operation(z, composeNoLoading, new NetModelCallback<Integer>() { // from class: com.seven.movie.community.mvp.presenter.CommunityDetailPresenter$doLike$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable Integer num) {
                    PageResponse.this.setLike(z ? 0 : 1);
                    PageResponse pageResponse = PageResponse.this;
                    List<Integer> list = null;
                    int intValue = (pageResponse != null ? pageResponse.getCommunityData() : null).get(0).intValue();
                    int i = z ? intValue - 1 : intValue + 1;
                    if (i <= 0) {
                        i = 0;
                    }
                    PageResponse pageResponse2 = PageResponse.this;
                    if (pageResponse2 != null) {
                        list = pageResponse2.getCommunityData();
                    }
                    list.set(0, Integer.valueOf(i));
                    PostsSessionSingleton.INSTANCE.putSessionData(PageResponse.this);
                    communityItemView.changeLike();
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                    ToastUtils.showShort(str);
                }
            }, operationRep);
        }
    }

    public final void doShare(@NotNull PageResponse model, @NotNull CommunityItemView communityItemView) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(communityItemView, "communityItemView");
        String shareCommunityContent = ShareUtils.getShareCommunityContent(model.getPostsLess(), HLWurlUtils.getCommunityWebSiteUrl(model.getId()));
        if (this.shareUtils == null) {
            this.shareUtils = new ShareUtils();
        }
        ShareUtils shareUtils = this.shareUtils;
        if (shareUtils != null) {
            shareUtils.Share(communityItemView.getContext(), shareCommunityContent);
        }
        if (this.operaService == null) {
            this.operaService = (CommunityModelService) ARouterUtils.convertServiceForUri(RouterHub.CommunityComponent.COMMUNITY_MODEL_SERVICE);
        }
        OperationRep operationRep = new OperationRep(model.getId(), 0, 1);
        CommunityModelService communityModelService = this.operaService;
        if (communityModelService != null) {
            ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> composeNoLoading = Transformer.getInstance().composeNoLoading();
            Intrinsics.checkNotNullExpressionValue(composeNoLoading, "Transformer.getInstance(…NoLoading<BaseRep<Int>>()");
            communityModelService.operation(false, composeNoLoading, new NetModelCallback<Integer>() { // from class: com.seven.movie.community.mvp.presenter.CommunityDetailPresenter$doShare$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable Integer num) {
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                    ToastUtils.showShort(str);
                }
            }, operationRep);
        }
    }

    public final void showPopupWindow(@NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.mPopupWindowService == null) {
            this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        }
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService != null) {
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            popupWindowService.centerPopupChoose(appManager.getTopActivity(), data, "去购买", CommunityDetailPresenter$showPopupWindow$1.INSTANCE, "取消", null);
        }
    }
}
