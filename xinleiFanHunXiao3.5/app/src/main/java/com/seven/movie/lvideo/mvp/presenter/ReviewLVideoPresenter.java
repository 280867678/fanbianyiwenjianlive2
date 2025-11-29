package com.seven.movie.lvideo.mvp.presenter;

import com.common.use.util.StringUtils;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.dialog.service.AuditListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.bean.LongVideoReview;
import com.seven.movie.commonservice.p069ad.bean.ResourceEntity;
import com.seven.movie.commonservice.p069ad.bean.VideoType;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.lvideo.app.service.LVideoModelServiceImpl;
import com.seven.movie.lvideo.mvp.contract.ReviewLVideoContract;
import com.seven.movie.lvideo.mvp.model.entity.QReviewVideo;
import com.seven.movie.lvideo.mvp.view.LVideoView;
import com.seven.movie.player.mvp.p099ui.widget.player.LongVideoView;
import io.reactivex.ObservableTransformer;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 %2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001%B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0013H\u0016J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u000e\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u001d\u001a\u00020\u0013J\u000e\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020 J&\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020 2\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u00100\"j\b\u0012\u0004\u0012\u00020\u0010`#J\u0006\u0010$\u001a\u00020\u0013R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/presenter/ReviewLVideoPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/lvideo/mvp/contract/ReviewLVideoContract$Model;", "Lcom/seven/movie/lvideo/mvp/contract/ReviewLVideoContract$View;", "model", "rootView", "(Lcom/seven/movie/lvideo/mvp/contract/ReviewLVideoContract$Model;Lcom/seven/movie/lvideo/mvp/contract/ReviewLVideoContract$View;)V", "lVideoModelService", "Lcom/seven/movie/lvideo/app/service/LVideoModelServiceImpl;", "popupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "popupWindowService$delegate", "Lkotlin/Lazy;", "reviewVideoType", "", "videoId", "drawLongVideoData", "", "longVideoReview", "Lcom/seven/movie/commonservice/lvideo/bean/LongVideoReview;", "drawViewData", "lVideoPage", "Lcom/seven/movie/commonservice/content/bean/LVideoPage;", "init", "loadLongVideoPlayer", "loadPlayer", "loadReviewVideo", "queryReviewVideo", "reviewVideo", "isPass", "", "types", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "reviewVideoDialog", "Companion", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes14.dex */
public final class ReviewLVideoPresenter extends HLWBasePresenter<ReviewLVideoContract.Model, ReviewLVideoContract.View> {
    public static final Companion Companion = new Companion(null);
    public static final int REVIEW_VIDEO_TYPE_LITTLE = 2;
    public static final int REVIEW_VIDEO_TYPE_LONG = 1;
    private final Lazy popupWindowService$delegate;
    private int videoId;
    private LVideoModelServiceImpl lVideoModelService = new LVideoModelServiceImpl();
    private int reviewVideoType = 2;

    private final PopupWindowService getPopupWindowService() {
        return (PopupWindowService) this.popupWindowService$delegate.getValue();
    }

    public static final /* synthetic */ ReviewLVideoContract.View access$getMRootView$p(ReviewLVideoPresenter reviewLVideoPresenter) {
        return (ReviewLVideoContract.View) reviewLVideoPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public ReviewLVideoPresenter(@NotNull ReviewLVideoContract.Model model, @NotNull ReviewLVideoContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(ReviewLVideoPresenter$popupWindowService$2.INSTANCE);
        this.popupWindowService$delegate = lazy;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/presenter/ReviewLVideoPresenter$Companion;", "", "()V", "REVIEW_VIDEO_TYPE_LITTLE", "", "REVIEW_VIDEO_TYPE_LONG", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes14.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init() {
        super.init();
    }

    public final void loadReviewVideo(int i) {
        this.reviewVideoType = i;
        queryReviewVideo();
    }

    public final void queryReviewVideo() {
        ((ReviewLVideoContract.View) this.mRootView).showLoadingView();
        ObservableTransformer composeNoLoading = composeNoLoading();
        int i = this.reviewVideoType;
        if (i == 1) {
            this.lVideoModelService.getReviewLongVideo(composeNoLoading, new NetModelCallback<LongVideoReview>() { // from class: com.seven.movie.lvideo.mvp.presenter.ReviewLVideoPresenter$queryReviewVideo$2
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable LongVideoReview longVideoReview) {
                    ReviewLVideoPresenter.access$getMRootView$p(ReviewLVideoPresenter.this).hiddenLoading();
                    ReviewLVideoPresenter reviewLVideoPresenter = ReviewLVideoPresenter.this;
                    Intrinsics.checkNotNull(longVideoReview);
                    reviewLVideoPresenter.drawLongVideoData(longVideoReview);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                    ReviewLVideoPresenter.access$getMRootView$p(ReviewLVideoPresenter.this).showErrorView();
                }
            });
        } else if (i == 2) {
            this.lVideoModelService.getReviewVideo(composeNoLoading, new NetModelCallback<LVideoPage>() { // from class: com.seven.movie.lvideo.mvp.presenter.ReviewLVideoPresenter$queryReviewVideo$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable LVideoPage lVideoPage) {
                    ReviewLVideoPresenter.access$getMRootView$p(ReviewLVideoPresenter.this).hiddenLoading();
                    ReviewLVideoPresenter reviewLVideoPresenter = ReviewLVideoPresenter.this;
                    Intrinsics.checkNotNull(lVideoPage);
                    reviewLVideoPresenter.drawViewData(lVideoPage);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                    ReviewLVideoPresenter.access$getMRootView$p(ReviewLVideoPresenter.this).showErrorView();
                }
            });
        }
    }

    private final void loadPlayer(LVideoPage lVideoPage) {
        String str;
        String ipfsPlayAddr;
        Integer num = null;
        this.videoId = (lVideoPage != null ? Integer.valueOf(lVideoPage.getId()) : null).intValue();
        String str2 = "";
        if (lVideoPage == null || (str = lVideoPage.getPlayAddr()) == null) {
            str = str2;
        }
        if (!(lVideoPage == null || (ipfsPlayAddr = lVideoPage.getIpfsPlayAddr()) == null)) {
            str2 = ipfsPlayAddr;
        }
        if (lVideoPage != null) {
            num = Integer.valueOf(lVideoPage.getRotate());
        }
        int intValue = num.intValue();
        if (StringUtils.isEmpty(str)) {
            ((ReviewLVideoContract.View) this.mRootView).showEmptyView();
        } else {
            ((ReviewLVideoContract.View) this.mRootView).playVideo(str, intValue, str2, this.videoId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void drawViewData(LVideoPage lVideoPage) {
        List<LVideoPage.VodTagMapsBean> list;
        String coverAddr;
        String title;
        ShortAuthorRep upUser;
        String upName;
        String reviewName;
        loadPlayer(lVideoPage);
        String str = (lVideoPage == null || (reviewName = lVideoPage.getReviewName()) == null) ? "" : reviewName;
        String str2 = (lVideoPage == null || (upUser = lVideoPage.getUpUser()) == null || (upName = upUser.getUpName()) == null) ? "" : upName;
        String str3 = (lVideoPage == null || (title = lVideoPage.getTitle()) == null) ? "" : title;
        ArrayList<String> arrayList = new ArrayList<>();
        if (lVideoPage == null || (list = lVideoPage.getVodTagMaps()) == null) {
            list = new ArrayList<>();
        }
        for (LVideoPage.VodTagMapsBean tag : list) {
            StringBuilder sb = new StringBuilder();
            sb.append('#');
            Intrinsics.checkNotNullExpressionValue(tag, "tag");
            sb.append(tag.getName());
            arrayList.add(sb.toString());
        }
        ((ReviewLVideoContract.View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, (lVideoPage == null || (coverAddr = lVideoPage.getCoverAddr()) == null) ? "" : coverAddr, (lVideoPage != null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
    }

    private final void loadLongVideoPlayer(LongVideoReview longVideoReview) {
        Integer rotate;
        VideoType m3u8FormatMap;
        Integer id;
        this.videoId = (longVideoReview == null || (id = longVideoReview.getId()) == null) ? 0 : id.intValue();
        List<ResourceEntity> list = null;
        if ((longVideoReview != null ? longVideoReview.getM3u8FormatMap() : null) == null) {
            ((ReviewLVideoContract.View) this.mRootView).showEmptyView();
            return;
        }
        longVideoReview.changeUseVideoHost(false);
        if (!(longVideoReview == null || (m3u8FormatMap = longVideoReview.getM3u8FormatMap()) == null)) {
            list = m3u8FormatMap.createVideoList(longVideoReview.getSizeMap());
        }
        if (list == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.seven.movie.commonservice.ad.bean.ResourceEntity>");
        } else if (list.isEmpty()) {
            ((ReviewLVideoContract.View) this.mRootView).showEmptyView();
        } else {
            String videoUrl = list.get(0).getUrl();
            if (!(longVideoReview == null || (rotate = longVideoReview.getRotate()) == null)) {
                rotate.intValue();
            }
            if (StringUtils.isEmpty(videoUrl)) {
                ((ReviewLVideoContract.View) this.mRootView).showEmptyView();
                return;
            }
            Intrinsics.checkNotNullExpressionValue(videoUrl, "videoUrl");
            ((ReviewLVideoContract.View) this.mRootView).playVideo(videoUrl, 0, "", this.videoId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void drawLongVideoData(LongVideoReview longVideoReview) {
        Integer limitTime;
        String vodName;
        String upName;
        String reviewName;
        loadLongVideoPlayer(longVideoReview);
        ((ReviewLVideoContract.View) this.mRootView).showVideoInfo((longVideoReview == null || (reviewName = longVideoReview.getReviewName()) == null) ? "" : reviewName, (longVideoReview == null || (upName = longVideoReview.getUpName()) == null) ? "" : upName, (longVideoReview == null || (vodName = longVideoReview.getVodName()) == null) ? "" : vodName, new ArrayList<>(), "", (longVideoReview == null || (limitTime = longVideoReview.getLimitTime()) == null) ? 0 : limitTime.intValue());
    }

    public final void reviewVideoDialog() {
        LVideoView videView;
        int i = this.reviewVideoType;
        if (i == 1) {
            ((ReviewLVideoContract.View) this.mRootView).showReviewBtn(false);
            LongVideoView longVideoView = ((ReviewLVideoContract.View) this.mRootView).getLongVideoView();
            if (longVideoView != null) {
                longVideoView.reviewReasonView(this.reviewVideoType, new AuditListener() { // from class: com.seven.movie.lvideo.mvp.presenter.ReviewLVideoPresenter$reviewVideoDialog$2
                    @Override // com.seven.movie.commonservice.dialog.service.AuditListener
                    public void isSelectData(boolean z) {
                    }

                    @Override // com.seven.movie.commonservice.dialog.service.AuditListener
                    public void getAuditData(@NotNull ArrayList<Integer> types) {
                        Intrinsics.checkNotNullParameter(types, "types");
                        ReviewLVideoPresenter.this.reviewVideo(false, types);
                    }

                    @Override // com.seven.movie.commonservice.dialog.service.AuditListener
                    public void dismiss() {
                        ReviewLVideoPresenter.access$getMRootView$p(ReviewLVideoPresenter.this).showReviewBtn(true);
                    }
                });
            }
        } else if (i == 2 && (videView = ((ReviewLVideoContract.View) this.mRootView).getVideView()) != null) {
            V mRootView = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            videView.reviewReasonView(((ReviewLVideoContract.View) mRootView).getHActivity(), this.reviewVideoType, new AuditListener() { // from class: com.seven.movie.lvideo.mvp.presenter.ReviewLVideoPresenter$reviewVideoDialog$1
                @Override // com.seven.movie.commonservice.dialog.service.AuditListener
                public void dismiss() {
                }

                @Override // com.seven.movie.commonservice.dialog.service.AuditListener
                public void isSelectData(boolean z) {
                }

                @Override // com.seven.movie.commonservice.dialog.service.AuditListener
                public void getAuditData(@NotNull ArrayList<Integer> types) {
                    Intrinsics.checkNotNullParameter(types, "types");
                    ReviewLVideoPresenter.this.reviewVideo(false, types);
                }
            });
        }
    }

    public final void reviewVideo(boolean z) {
        reviewVideo(z, new ArrayList<>());
    }

    public final void reviewVideo(boolean z, @NotNull ArrayList<Integer> types) {
        Intrinsics.checkNotNullParameter(types, "types");
        QReviewVideo qReviewVideo = new QReviewVideo();
        qReviewVideo.setPass(z);
        qReviewVideo.setVid(this.videoId);
        qReviewVideo.setReviewFailedList(types);
        ObservableTransformer composeNoLoading = composeNoLoading();
        int i = this.reviewVideoType;
        if (i == 1) {
            this.lVideoModelService.reviewLongVideo(composeNoLoading, qReviewVideo, new NetModelCallback<Boolean>() { // from class: com.seven.movie.lvideo.mvp.presenter.ReviewLVideoPresenter$reviewVideo$2
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable Boolean bool) {
                    ReviewLVideoPresenter.access$getMRootView$p(ReviewLVideoPresenter.this).showMessage("审核成功");
                    ReviewLVideoPresenter.access$getMRootView$p(ReviewLVideoPresenter.this).releasePlayer();
                    ReviewLVideoPresenter.this.queryReviewVideo();
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                    ReviewLVideoPresenter.access$getMRootView$p(ReviewLVideoPresenter.this).releasePlayer();
                    ReviewLVideoPresenter.access$getMRootView$p(ReviewLVideoPresenter.this).showErrorView();
                }
            });
        } else if (i == 2) {
            this.lVideoModelService.reviewVideo(composeNoLoading, qReviewVideo, new NetModelCallback<Boolean>() { // from class: com.seven.movie.lvideo.mvp.presenter.ReviewLVideoPresenter$reviewVideo$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable Boolean bool) {
                    ReviewLVideoPresenter.access$getMRootView$p(ReviewLVideoPresenter.this).showMessage("审核成功");
                    ReviewLVideoPresenter.access$getMRootView$p(ReviewLVideoPresenter.this).releasePlayer();
                    ReviewLVideoPresenter.this.queryReviewVideo();
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                    ReviewLVideoPresenter.access$getMRootView$p(ReviewLVideoPresenter.this).releasePlayer();
                    ReviewLVideoPresenter.access$getMRootView$p(ReviewLVideoPresenter.this).showErrorView();
                }
            });
        }
    }
}
