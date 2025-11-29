package com.seven.movie.community.mvp.presenter;

import android.content.Intent;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.common.use.util.GsonUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.IView;
import com.seven.movie.common.Transformer;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonres.utils.HLWurlUtils;
import com.seven.movie.commonres.utils.ShareUtils;
import com.seven.movie.commonsdk.core.EventBusHub.Community;
import com.seven.movie.commonsdk.core.RouterHub.CommunityComponent;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonsdk.core.RouterHub.SearchComponent;
import com.seven.movie.commonservice.ad.bean.VideoType;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.community.bean.OperationRep;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.FileCacheService;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.community.mvp.contract.CommunityDetailContract$Model;
import com.seven.movie.community.mvp.contract.CommunityDetailContract$View;
import com.seven.movie.community.mvp.model.entity.rep.PostsMenuRep;
import com.seven.movie.community.mvp.ui.widget.CommunityItemView;
import com.seven.movie.community.mvp.ui.widget.CommunityMovieItemView;
import com.seven.movie.player.mvp.ui.widget.player.HVideoView;
import com.seven.movie.player.mvp.ui.widget.player.VideoOperationListener;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import io.reactivex.ObservableTransformer;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ActivityScope
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\b\u00102\u001a\u000203H\u0002J\u0006\u00104\u001a\u000203J\u0006\u00105\u001a\u000203J\u0016\u00106\u001a\u0002032\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u000208J\u001e\u0010:\u001a\u0002032\u0006\u0010;\u001a\u00020-2\u0006\u0010\u0004\u001a\u00020\u00122\u0006\u0010<\u001a\u00020=J\u0016\u0010>\u001a\u0002032\u0006\u0010\u0004\u001a\u00020\u00122\u0006\u0010<\u001a\u00020=J\u0016\u0010?\u001a\u0002032\u0006\u0010\u0004\u001a\u00020\u00122\u0006\u0010<\u001a\u00020=J\u0006\u0010@\u001a\u000203J\b\u0010A\u001a\u000203H\u0002J\u0010\u0010B\u001a\u0002032\u0006\u0010C\u001a\u00020DH\u0014J\u0006\u0010E\u001a\u000203J\u000e\u0010F\u001a\u0002032\u0006\u0010G\u001a\u00020\u001aJ\u0006\u0010H\u001a\u000203J\u0010\u0010I\u001a\u0002032\u0006\u0010J\u001a\u00020\u001aH\u0002J\u0006\u0010K\u001a\u000203J\u0010\u0010L\u001a\u0002032\u0006\u0010M\u001a\u00020\"H\u0002J\u0006\u0010N\u001a\u000203J\u0010\u0010O\u001a\u0002032\u0006\u0010M\u001a\u00020\"H\u0002J\u000e\u0010P\u001a\u0002032\u0006\u0010Q\u001a\u00020RJ\u0006\u0010S\u001a\u000203J\u000e\u0010T\u001a\u0002032\u0006\u0010U\u001a\u00020VJ\u000e\u0010W\u001a\u0002032\u0006\u0010X\u001a\u000208J\u001e\u0010Y\u001a\u0002032\u0006\u0010M\u001a\u00020\"2\u0006\u0010Z\u001a\u00020\"2\u0006\u0010<\u001a\u00020=R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u00020\"X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020\"X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010,\u001a\u00020-X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u0006["}, d2 = {"Lcom/seven/movie/community/mvp/presenter/CommunityDetailPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityDetailContract$Model;", "Lcom/seven/movie/community/mvp/contract/CommunityDetailContract$View;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/CommunityDetailContract$Model;Lcom/seven/movie/community/mvp/contract/CommunityDetailContract$View;)V", "fileCacheService", "Lcom/seven/movie/commonservice/lvideo/service/FileCacheService;", "lVideoModelService", "Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "m3u8Map", "Lcom/seven/movie/commonservice/ad/bean/VideoType;", "getM3u8Map", "()Lcom/seven/movie/commonservice/ad/bean/VideoType;", "setM3u8Map", "(Lcom/seven/movie/commonservice/ad/bean/VideoType;)V", "mPageResponse", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "getMPageResponse", "()Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "setMPageResponse", "(Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;)V", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mVideoView", "Lcom/seven/movie/community/mvp/ui/widget/CommunityMovieItemView;", "getMVideoView", "()Lcom/seven/movie/community/mvp/ui/widget/CommunityMovieItemView;", "setMVideoView", "(Lcom/seven/movie/community/mvp/ui/widget/CommunityMovieItemView;)V", "operaService", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "pageId", "", "getPageId", "()I", "setPageId", "(I)V", "position", "getPosition", "setPosition", "shareUtils", "Lcom/seven/movie/commonres/utils/ShareUtils;", "showPost", "", "getShowPost", "()Z", "setShowPost", "(Z)V", "addPlayRecord", "", "backPressed", "destroy", "dialogInputView", "hintText", "", "inputText", "doFellow", "isFellow", "communityItemView", "Lcom/seven/movie/community/mvp/ui/widget/CommunityItemView;", "doLike", "doShare", "finishPlay", "initListener", "initParameter", "dataBundle", "Landroid/content/Intent;", "initPlay", "initPlayer", "movieView", "pause", "play", "videoPosterView", "queryAllText", "queryAskDetail", "id", "queryBookMenu", "queryDetail", "queryNext", "postsMenuRep", "Lcom/seven/movie/community/mvp/model/entity/rep/PostsMenuRep;", "resume", "setOperaListener", "operationListener", "Lcom/seven/movie/player/mvp/ui/widget/player/VideoOperationListener;", "showPopupWindow", "data", "showRewardView", "upUid", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityDetailPresenter extends HLWBasePresenter<CommunityDetailContract$Model, CommunityDetailContract$View> {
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
    private int pageId = -1;
    private int position = -1;
    private ShareUtils shareUtils;
    private boolean showPost = true;

    @Inject
    public CommunityDetailPresenter(@NotNull CommunityDetailContract$Model communityDetailContract$Model, @NotNull CommunityDetailContract$View communityDetailContract$View) {
        Intrinsics.checkNotNullParameter(communityDetailContract$Model, "model");
        Intrinsics.checkNotNullParameter(communityDetailContract$View, "rootView");
        super(communityDetailContract$Model, communityDetailContract$View);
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

    protected void initParameter(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "dataBundle");
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        this.fileCacheService = (FileCacheService) ARouterUtils.convertServiceForUri(SearchComponent.SEARCH_LIKE_SERVICE);
        this.lVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_MODEL_SERVICE);
        this.operaService = (CommunityModelService) ARouterUtils.convertServiceForUri(CommunityComponent.COMMUNITY_MODEL_SERVICE);
        this.mPageResponse = (PageResponse) intent.getParcelableExtra(Community.DETAIL_DATA);
        this.pageId = intent.getIntExtra(Community.DETAIL_PAGE_ID, -1);
        this.position = intent.getIntExtra(Community.DETAIL_POSITION, -1);
        int intExtra = intent.getIntExtra(Community.DETAIL_POSTS_ID, 0);
        this.showPost = intent.getBooleanExtra(Community.DETAIL_POST, true);
        if (this.showPost != null) {
            queryDetail(intExtra);
        } else {
            queryAskDetail(intExtra);
        }
    }

    private final void queryDetail(int i) {
        if (i != 0) {
            ((CommunityDetailContract$Model) this.mModel).queryPostsDetail(i).compose(composeHasLoading(this.mRootView)).subscribe(new CommunityDetailPresenter$queryDetail$1(this));
        }
    }

    private final void queryAskDetail(int i) {
        if (i != 0) {
            CommunityModelService communityModelService = this.operaService;
            if (communityModelService != null) {
                ObservableTransformer composeHasLoading = composeHasLoading(this.mRootView);
                Intrinsics.checkNotNullExpressionValue(composeHasLoading, "composeHasLoading(mRootView)");
                communityModelService.queryAskDetail(composeHasLoading, new CommunityDetailPresenter$queryAskDetail$1(), i);
            }
        }
    }

    public final void queryAllText() {
        PageResponse pageResponse = this.mPageResponse;
        if (pageResponse == null) {
            return;
        }
        CommunityDetailContract$View communityDetailContract$View;
        if (pageResponse.getLessFlag() != 1) {
            communityDetailContract$View = (CommunityDetailContract$View) this.mRootView;
            if (communityDetailContract$View != null) {
                communityDetailContract$View.setDetailData(pageResponse);
            }
        } else if (TextUtils.isEmpty(pageResponse.getPostsPath())) {
            communityDetailContract$View = (CommunityDetailContract$View) this.mRootView;
            if (communityDetailContract$View != null) {
                communityDetailContract$View.setDetailData(pageResponse);
            }
        } else {
            communityDetailContract$View = (CommunityDetailContract$View) this.mRootView;
            if (communityDetailContract$View != null) {
                communityDetailContract$View.showLoadingView();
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
                fileCacheService.searchPostsContent(id, postsPath, composeHasLoading, new CommunityDetailPresenter$queryAllText$$inlined$let$lambda$1(pageResponse, this));
            }
        }
    }

    public final void queryBookMenu() {
        PageResponse pageResponse = this.mPageResponse;
        if (pageResponse != null) {
            ((CommunityDetailContract$Model) this.mModel).queryBookMenu(pageResponse.getId()).compose(composeHasLoading(this.mRootView)).subscribe(new CommunityDetailPresenter$queryBookMenu$$inlined$let$lambda$1(this));
        }
    }

    public final void queryNext(@NotNull PostsMenuRep postsMenuRep) {
        Intrinsics.checkNotNullParameter(postsMenuRep, "postsMenuRep");
        ((CommunityDetailContract$Model) this.mModel).queryNext(postsMenuRep.getId()).compose(composeHasLoading(this.mRootView)).subscribe(new CommunityDetailPresenter$queryNext$1(this));
    }

    public final void initPlayer(@NotNull CommunityMovieItemView communityMovieItemView) {
        Intrinsics.checkNotNullParameter(communityMovieItemView, "movieView");
        if (this.mVideoView != null) {
            finishPlay();
        }
        this.mVideoView = communityMovieItemView;
        initListener();
        PageResponse pageResponse = this.mPageResponse;
        if (pageResponse == null || pageResponse.getPostsMsgType() != 3) {
            pageResponse = this.mPageResponse;
            if (pageResponse == null || pageResponse.getPostsMsgType() != 4) {
                play(communityMovieItemView);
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

    public final void setOperaListener(@NotNull VideoOperationListener videoOperationListener) {
        Intrinsics.checkNotNullParameter(videoOperationListener, "operationListener");
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (communityMovieItemView != null) {
            communityMovieItemView.setOperationListener(videoOperationListener);
        }
    }

    public final void finishPlay() {
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (communityMovieItemView != null) {
            FrameLayout videoView = communityMovieItemView.getVideoView();
            if (videoView != null && Intrinsics.areEqual(videoView.getParent(), this.mVideoView)) {
                videoView.release();
                videoView.setVisibility(8);
            }
        }
        this.mVideoView = null;
    }

    private final void play(CommunityMovieItemView communityMovieItemView) {
        PageResponse pageResponse = this.mPageResponse;
        if (pageResponse != null) {
            String postsLess;
            int length;
            PageResponse pageResponse2;
            String substring;
            StringBuilder stringBuilder;
            PageResponse pageResponse3;
            VideoType videoType;
            List createVideoList;
            if (pageResponse != null) {
                postsLess = pageResponse.getPostsLess();
                if (postsLess != null) {
                    length = postsLess.length();
                    if (length <= 8) {
                        pageResponse2 = this.mPageResponse;
                        if (pageResponse2 != null) {
                            postsLess = pageResponse2.getPostsLess();
                            if (postsLess != null) {
                                if (postsLess == null) {
                                    substring = postsLess.substring(0, 8);
                                    Intrinsics.checkNotNullExpressionValue(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                    stringBuilder = new StringBuilder();
                                    stringBuilder.append(substring);
                                    stringBuilder.append("...");
                                    substring = stringBuilder.toString();
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                                }
                            }
                        }
                        substring = null;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(substring);
                        stringBuilder.append("...");
                        substring = stringBuilder.toString();
                    } else {
                        pageResponse3 = this.mPageResponse;
                        if (pageResponse3 != null) {
                            substring = pageResponse3.getPostsLess();
                            if (substring != null) {
                            }
                        }
                        substring = "";
                    }
                    this.m3u8Map = (VideoType) GsonUtils.fromJson(pageResponse.getM3u8Format(), VideoType.class);
                    videoType = this.m3u8Map;
                    Intrinsics.checkNotNull(videoType);
                    createVideoList = videoType.createVideoList(null);
                    Intrinsics.checkNotNullExpressionValue(createVideoList, "m3u8Map!!.createVideoList(null)");
                    communityMovieItemView.startPlay(createVideoList, substring);
                }
            }
            length = 0;
            if (length <= 8) {
                pageResponse3 = this.mPageResponse;
                if (pageResponse3 != null) {
                    substring = pageResponse3.getPostsLess();
                    if (substring != null) {
                    }
                }
                substring = "";
            } else {
                pageResponse2 = this.mPageResponse;
                if (pageResponse2 != null) {
                    postsLess = pageResponse2.getPostsLess();
                    if (postsLess != null) {
                        if (postsLess == null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        substring = postsLess.substring(0, 8);
                        Intrinsics.checkNotNullExpressionValue(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(substring);
                        stringBuilder.append("...");
                        substring = stringBuilder.toString();
                    }
                }
                substring = null;
                stringBuilder = new StringBuilder();
                stringBuilder.append(substring);
                stringBuilder.append("...");
                substring = stringBuilder.toString();
            }
            try {
                this.m3u8Map = (VideoType) GsonUtils.fromJson(pageResponse.getM3u8Format(), VideoType.class);
                videoType = this.m3u8Map;
                Intrinsics.checkNotNull(videoType);
                createVideoList = videoType.createVideoList(null);
                Intrinsics.checkNotNullExpressionValue(createVideoList, "m3u8Map!!.createVideoList(null)");
                communityMovieItemView.startPlay(createVideoList, substring);
            } catch (CommunityMovieItemView communityMovieItemView2) {
                communityMovieItemView2.printStackTrace();
            }
        }
    }

    public final void backPressed() {
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (communityMovieItemView != null) {
            GSYVideoView videoView = communityMovieItemView.getVideoView();
            if (videoView != null && !videoView.isLockLand() && videoView.isIfCurrentIsFullscreen()) {
                videoView.getBackButton().callOnClick();
            }
        }
    }

    private final void initListener() {
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (communityMovieItemView != null) {
            HVideoView videoView = communityMovieItemView.getVideoView();
            if (videoView != null) {
                videoView.setStatusListener(new CommunityDetailPresenter$initListener$$inlined$apply$lambda$1(videoView, this));
            }
        }
    }

    private final void addPlayRecord() {
        PageResponse pageResponse = this.mPageResponse;
        OperationRep operationRep = new OperationRep(pageResponse != null ? pageResponse.getId() : 0, 0, 2);
        CommunityModelService communityModelService = this.operaService;
        if (communityModelService != null) {
            ObservableTransformer composeNoLoading = composeNoLoading();
            Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading<BaseRep<Int>>()");
            communityModelService.operation(false, composeNoLoading, new CommunityDetailPresenter$addPlayRecord$1(), operationRep);
        }
    }

    public final void pause() {
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (communityMovieItemView != null) {
            HVideoView videoView = communityMovieItemView.getVideoView();
            if (videoView != null) {
                videoView.onVideoPause();
            }
        }
    }

    public final void resume() {
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (communityMovieItemView != null) {
            HVideoView videoView = communityMovieItemView.getVideoView();
            if (videoView != null) {
                videoView.onVideoResume();
            }
        }
    }

    public final void destroy() {
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (communityMovieItemView != null) {
            HVideoView videoView = communityMovieItemView.getVideoView();
            if (videoView != null) {
                videoView.release();
            }
        }
    }

    public final void dialogInputView(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "hintText");
        Intrinsics.checkNotNullParameter(str2, "inputText");
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = iSessionUser.getSessionUser();
        if (sessionUser == null || sessionUser.getForbiddenState() != 1) {
            if (StringsKt.isBlank(str2)) {
                ((CommunityDetailContract$View) this.mRootView).setInputHint(str);
            } else {
                str = "";
            }
            PopupWindowService popupWindowService = this.mPopupWindowService;
            Intrinsics.checkNotNull(popupWindowService);
            IView iView = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
            popupWindowService.commentInput(((CommunityDetailContract$View) iView).getHActivity(), str2, str, new CommunityDetailPresenter$dialogInputView$1(this));
            return;
        }
        ToastUtils.showShort("已禁言，无法发表评论");
    }

    public final void showRewardView(int i, int i2, @NotNull CommunityItemView communityItemView) {
        Intrinsics.checkNotNullParameter(communityItemView, "communityItemView");
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService != null) {
            IView iView = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
            popupWindowService.rewardView(((CommunityDetailContract$View) iView).getHActivity(), i2, i, new CommunityDetailPresenter$showRewardView$1(communityItemView));
        }
    }

    public final void doFellow(boolean z, @NotNull PageResponse pageResponse, @NotNull CommunityItemView communityItemView) {
        Intrinsics.checkNotNullParameter(pageResponse, "model");
        Intrinsics.checkNotNullParameter(communityItemView, "communityItemView");
        pageResponse = pageResponse.getUserVo();
        if (pageResponse != null) {
            String avatarUrl = pageResponse.getAvatarUrl();
            Integer upUid = pageResponse.getUpUid();
            int i = 0;
            ShortAuthorRep shortAuthorRep = new ShortAuthorRep(avatarUrl, upUid != null ? upUid.intValue() : 0, pageResponse.getNickName());
            Integer relation = pageResponse.getRelation();
            if (relation != null) {
                i = relation.intValue();
            }
            shortAuthorRep.setRelation(i);
            LVideoModelService lVideoModelService = this.lVideoModelService;
            if (lVideoModelService != null) {
                lVideoModelService.subscribeUpUser(Transformer.getInstance().composeNoLoading(), shortAuthorRep, new CommunityDetailPresenter$doFellow$$inlined$let$lambda$1(pageResponse, this, z, communityItemView));
            }
        }
    }

    public final void doLike(@NotNull PageResponse pageResponse, @NotNull CommunityItemView communityItemView) {
        OperationRep operationRep;
        CommunityModelService communityModelService;
        Intrinsics.checkNotNullParameter(pageResponse, "model");
        Intrinsics.checkNotNullParameter(communityItemView, "communityItemView");
        Integer isLike = pageResponse.isLike();
        boolean z = true;
        if (isLike != null) {
            if (isLike.intValue() == 1) {
                operationRep = new OperationRep(pageResponse.getId(), 0, 0);
                communityModelService = this.operaService;
                if (communityModelService != null) {
                    ObservableTransformer composeNoLoading = Transformer.getInstance().composeNoLoading();
                    Intrinsics.checkNotNullExpressionValue(composeNoLoading, "Transformer.getInstance(…NoLoading<BaseRep<Int>>()");
                    communityModelService.operation(z, composeNoLoading, new CommunityDetailPresenter$doLike$1(pageResponse, z, communityItemView), operationRep);
                }
            }
        }
        z = false;
        operationRep = new OperationRep(pageResponse.getId(), 0, 0);
        communityModelService = this.operaService;
        if (communityModelService != null) {
            ObservableTransformer composeNoLoading2 = Transformer.getInstance().composeNoLoading();
            Intrinsics.checkNotNullExpressionValue(composeNoLoading2, "Transformer.getInstance(…NoLoading<BaseRep<Int>>()");
            communityModelService.operation(z, composeNoLoading2, new CommunityDetailPresenter$doLike$1(pageResponse, z, communityItemView), operationRep);
        }
    }

    public final void doShare(@NotNull PageResponse pageResponse, @NotNull CommunityItemView communityItemView) {
        Intrinsics.checkNotNullParameter(pageResponse, "model");
        Intrinsics.checkNotNullParameter(communityItemView, "communityItemView");
        String shareCommunityContent = ShareUtils.getShareCommunityContent(pageResponse.getPostsLess(), HLWurlUtils.getCommunityWebSiteUrl(pageResponse.getId()));
        if (this.shareUtils == null) {
            this.shareUtils = new ShareUtils();
        }
        ShareUtils shareUtils = this.shareUtils;
        if (shareUtils != null) {
            shareUtils.Share(communityItemView.getContext(), shareCommunityContent);
        }
        if (this.operaService == null) {
            this.operaService = (CommunityModelService) ARouterUtils.convertServiceForUri(CommunityComponent.COMMUNITY_MODEL_SERVICE);
        }
        communityItemView = new OperationRep(pageResponse.getId(), 0, 1);
        pageResponse = this.operaService;
        if (pageResponse != null) {
            ObservableTransformer composeNoLoading = Transformer.getInstance().composeNoLoading();
            Intrinsics.checkNotNullExpressionValue(composeNoLoading, "Transformer.getInstance(…NoLoading<BaseRep<Int>>()");
            pageResponse.operation(false, composeNoLoading, new CommunityDetailPresenter$doShare$1(), communityItemView);
        }
    }

    public final void showPopupWindow(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "data");
        if (this.mPopupWindowService == null) {
            this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        }
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService != null) {
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            String str2 = str;
            popupWindowService.centerPopupChoose(appManager.getTopActivity(), str2, "去购买", CommunityDetailPresenter$showPopupWindow$1.INSTANCE, "取消", null);
        }
    }
}
