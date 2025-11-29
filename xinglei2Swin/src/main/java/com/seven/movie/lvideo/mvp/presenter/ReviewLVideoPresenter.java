package com.seven.movie.lvideo.mvp.presenter;

import com.common.use.util.StringUtils;
import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.mvp.IView;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonservice.ad.bean.ResourceEntity;
import com.seven.movie.commonservice.ad.bean.VideoType;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.content.bean.LVideoPage.VodTagMapsBean;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.bean.LongVideoReview;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.lvideo.app.service.LVideoModelServiceImpl;
import com.seven.movie.lvideo.mvp.contract.ReviewLVideoContract$Model;
import com.seven.movie.lvideo.mvp.contract.ReviewLVideoContract$View;
import com.seven.movie.lvideo.mvp.model.entity.QReviewVideo;
import com.seven.movie.lvideo.mvp.view.LVideoView;
import com.seven.movie.player.mvp.ui.widget.player.LongVideoView;
import io.reactivex.ObservableTransformer;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@ActivityScope
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 %2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001%B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0013H\u0016J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u000e\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u001d\u001a\u00020\u0013J\u000e\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020 J&\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020 2\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u00100\"j\b\u0012\u0004\u0012\u00020\u0010`#J\u0006\u0010$\u001a\u00020\u0013R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/seven/movie/lvideo/mvp/presenter/ReviewLVideoPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/lvideo/mvp/contract/ReviewLVideoContract$Model;", "Lcom/seven/movie/lvideo/mvp/contract/ReviewLVideoContract$View;", "model", "rootView", "(Lcom/seven/movie/lvideo/mvp/contract/ReviewLVideoContract$Model;Lcom/seven/movie/lvideo/mvp/contract/ReviewLVideoContract$View;)V", "lVideoModelService", "Lcom/seven/movie/lvideo/app/service/LVideoModelServiceImpl;", "popupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "popupWindowService$delegate", "Lkotlin/Lazy;", "reviewVideoType", "", "videoId", "drawLongVideoData", "", "longVideoReview", "Lcom/seven/movie/commonservice/lvideo/bean/LongVideoReview;", "drawViewData", "lVideoPage", "Lcom/seven/movie/commonservice/content/bean/LVideoPage;", "init", "loadLongVideoPlayer", "loadPlayer", "loadReviewVideo", "queryReviewVideo", "reviewVideo", "isPass", "", "types", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "reviewVideoDialog", "Companion", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ReviewLVideoPresenter extends HLWBasePresenter<ReviewLVideoContract$Model, ReviewLVideoContract$View> {
    public static final ReviewLVideoPresenter$Companion Companion = new ReviewLVideoPresenter$Companion(null);
    public static final int REVIEW_VIDEO_TYPE_LITTLE = 2;
    public static final int REVIEW_VIDEO_TYPE_LONG = 1;
    private LVideoModelServiceImpl lVideoModelService = new LVideoModelServiceImpl();
    private final Lazy popupWindowService$delegate = LazyKt.lazy(ReviewLVideoPresenter$popupWindowService$2.INSTANCE);
    private int reviewVideoType = 2;
    private int videoId;

    private final PopupWindowService getPopupWindowService() {
        return (PopupWindowService) this.popupWindowService$delegate.getValue();
    }

    @Inject
    public ReviewLVideoPresenter(@NotNull ReviewLVideoContract$Model reviewLVideoContract$Model, @NotNull ReviewLVideoContract$View reviewLVideoContract$View) {
        Intrinsics.checkNotNullParameter(reviewLVideoContract$Model, "model");
        Intrinsics.checkNotNullParameter(reviewLVideoContract$View, "rootView");
        super(reviewLVideoContract$Model, reviewLVideoContract$View);
    }

    public void init() {
        super.init();
    }

    public final void loadReviewVideo(int i) {
        this.reviewVideoType = i;
        queryReviewVideo();
    }

    public final void queryReviewVideo() {
        ((ReviewLVideoContract$View) this.mRootView).showLoadingView();
        ObservableTransformer composeNoLoading = composeNoLoading();
        int i = this.reviewVideoType;
        if (i == 1) {
            this.lVideoModelService.getReviewLongVideo(composeNoLoading, new ReviewLVideoPresenter$queryReviewVideo$2(this));
        } else if (i == 2) {
            this.lVideoModelService.getReviewVideo(composeNoLoading, new ReviewLVideoPresenter$queryReviewVideo$1(this));
        }
    }

    private final void loadPlayer(LVideoPage lVideoPage) {
        Object playAddr;
        String ipfsPlayAddr;
        Integer num = null;
        this.videoId = (lVideoPage != null ? Integer.valueOf(lVideoPage.getId()) : null).intValue();
        String str = "";
        if (lVideoPage != null) {
            playAddr = lVideoPage.getPlayAddr();
            if (playAddr != null) {
                if (lVideoPage != null) {
                    ipfsPlayAddr = lVideoPage.getIpfsPlayAddr();
                    if (ipfsPlayAddr != null) {
                        str = ipfsPlayAddr;
                    }
                }
                if (lVideoPage != null) {
                    num = Integer.valueOf(lVideoPage.getRotate());
                }
                lVideoPage = num.intValue();
                if (StringUtils.isEmpty(playAddr)) {
                    ((ReviewLVideoContract$View) this.mRootView).playVideo(playAddr, lVideoPage, str, this.videoId);
                } else {
                    ((ReviewLVideoContract$View) this.mRootView).showEmptyView();
                }
            }
        }
        playAddr = str;
        if (lVideoPage != null) {
            ipfsPlayAddr = lVideoPage.getIpfsPlayAddr();
            if (ipfsPlayAddr != null) {
                str = ipfsPlayAddr;
            }
        }
        if (lVideoPage != null) {
            num = Integer.valueOf(lVideoPage.getRotate());
        }
        lVideoPage = num.intValue();
        if (StringUtils.isEmpty(playAddr)) {
            ((ReviewLVideoContract$View) this.mRootView).playVideo(playAddr, lVideoPage, str, this.videoId);
        } else {
            ((ReviewLVideoContract$View) this.mRootView).showEmptyView();
        }
    }

    private final void drawViewData(LVideoPage lVideoPage) {
        String reviewName;
        String str;
        ShortAuthorRep upUser;
        String str2;
        String str3;
        ArrayList arrayList;
        List vodTagMaps;
        StringBuilder stringBuilder;
        String str4;
        loadPlayer(lVideoPage);
        String str5 = "";
        if (lVideoPage != null) {
            reviewName = lVideoPage.getReviewName();
            if (reviewName != null) {
                str = reviewName;
                if (lVideoPage != null) {
                    upUser = lVideoPage.getUpUser();
                    if (upUser != null) {
                        reviewName = upUser.getUpName();
                        if (reviewName != null) {
                            str2 = reviewName;
                            if (lVideoPage != null) {
                                reviewName = lVideoPage.getTitle();
                                if (reviewName != null) {
                                    str3 = reviewName;
                                    arrayList = new ArrayList();
                                    if (lVideoPage != null) {
                                        vodTagMaps = lVideoPage.getVodTagMaps();
                                        if (vodTagMaps != null) {
                                            for (VodTagMapsBean vodTagMapsBean : r1) {
                                                stringBuilder = new StringBuilder();
                                                stringBuilder.append('#');
                                                Intrinsics.checkNotNullExpressionValue(vodTagMapsBean, "tag");
                                                stringBuilder.append(vodTagMapsBean.getName());
                                                arrayList.add(stringBuilder.toString());
                                            }
                                            if (lVideoPage != null) {
                                                reviewName = lVideoPage.getCoverAddr();
                                                if (reviewName != null) {
                                                    str4 = reviewName;
                                                    ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
                                                }
                                            }
                                            str4 = str5;
                                            if (lVideoPage == null) {
                                            }
                                            ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
                                        }
                                    }
                                    vodTagMaps = new ArrayList();
                                    for (VodTagMapsBean vodTagMapsBean2 : r1) {
                                        stringBuilder = new StringBuilder();
                                        stringBuilder.append('#');
                                        Intrinsics.checkNotNullExpressionValue(vodTagMapsBean2, "tag");
                                        stringBuilder.append(vodTagMapsBean2.getName());
                                        arrayList.add(stringBuilder.toString());
                                    }
                                    if (lVideoPage != null) {
                                        reviewName = lVideoPage.getCoverAddr();
                                        if (reviewName != null) {
                                            str4 = reviewName;
                                            if (lVideoPage == null) {
                                            }
                                            ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
                                        }
                                    }
                                    str4 = str5;
                                    if (lVideoPage == null) {
                                    }
                                    ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
                                }
                            }
                            str3 = str5;
                            arrayList = new ArrayList();
                            if (lVideoPage != null) {
                                vodTagMaps = lVideoPage.getVodTagMaps();
                                if (vodTagMaps != null) {
                                    for (VodTagMapsBean vodTagMapsBean22 : r1) {
                                        stringBuilder = new StringBuilder();
                                        stringBuilder.append('#');
                                        Intrinsics.checkNotNullExpressionValue(vodTagMapsBean22, "tag");
                                        stringBuilder.append(vodTagMapsBean22.getName());
                                        arrayList.add(stringBuilder.toString());
                                    }
                                    if (lVideoPage != null) {
                                        reviewName = lVideoPage.getCoverAddr();
                                        if (reviewName != null) {
                                            str4 = reviewName;
                                            if (lVideoPage == null) {
                                            }
                                            ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
                                        }
                                    }
                                    str4 = str5;
                                    if (lVideoPage == null) {
                                    }
                                    ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
                                }
                            }
                            vodTagMaps = new ArrayList();
                            for (VodTagMapsBean vodTagMapsBean222 : r1) {
                                stringBuilder = new StringBuilder();
                                stringBuilder.append('#');
                                Intrinsics.checkNotNullExpressionValue(vodTagMapsBean222, "tag");
                                stringBuilder.append(vodTagMapsBean222.getName());
                                arrayList.add(stringBuilder.toString());
                            }
                            if (lVideoPage != null) {
                                reviewName = lVideoPage.getCoverAddr();
                                if (reviewName != null) {
                                    str4 = reviewName;
                                    if (lVideoPage == null) {
                                    }
                                    ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
                                }
                            }
                            str4 = str5;
                            if (lVideoPage == null) {
                            }
                            ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
                        }
                    }
                }
                str2 = str5;
                if (lVideoPage != null) {
                    reviewName = lVideoPage.getTitle();
                    if (reviewName != null) {
                        str3 = reviewName;
                        arrayList = new ArrayList();
                        if (lVideoPage != null) {
                            vodTagMaps = lVideoPage.getVodTagMaps();
                            if (vodTagMaps != null) {
                                for (VodTagMapsBean vodTagMapsBean2222 : r1) {
                                    stringBuilder = new StringBuilder();
                                    stringBuilder.append('#');
                                    Intrinsics.checkNotNullExpressionValue(vodTagMapsBean2222, "tag");
                                    stringBuilder.append(vodTagMapsBean2222.getName());
                                    arrayList.add(stringBuilder.toString());
                                }
                                if (lVideoPage != null) {
                                    reviewName = lVideoPage.getCoverAddr();
                                    if (reviewName != null) {
                                        str4 = reviewName;
                                        if (lVideoPage == null) {
                                        }
                                        ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
                                    }
                                }
                                str4 = str5;
                                if (lVideoPage == null) {
                                }
                                ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
                            }
                        }
                        vodTagMaps = new ArrayList();
                        for (VodTagMapsBean vodTagMapsBean22222 : r1) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append('#');
                            Intrinsics.checkNotNullExpressionValue(vodTagMapsBean22222, "tag");
                            stringBuilder.append(vodTagMapsBean22222.getName());
                            arrayList.add(stringBuilder.toString());
                        }
                        if (lVideoPage != null) {
                            reviewName = lVideoPage.getCoverAddr();
                            if (reviewName != null) {
                                str4 = reviewName;
                                if (lVideoPage == null) {
                                }
                                ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
                            }
                        }
                        str4 = str5;
                        if (lVideoPage == null) {
                        }
                        ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
                    }
                }
                str3 = str5;
                arrayList = new ArrayList();
                if (lVideoPage != null) {
                    vodTagMaps = lVideoPage.getVodTagMaps();
                    if (vodTagMaps != null) {
                        for (VodTagMapsBean vodTagMapsBean222222 : r1) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append('#');
                            Intrinsics.checkNotNullExpressionValue(vodTagMapsBean222222, "tag");
                            stringBuilder.append(vodTagMapsBean222222.getName());
                            arrayList.add(stringBuilder.toString());
                        }
                        if (lVideoPage != null) {
                            reviewName = lVideoPage.getCoverAddr();
                            if (reviewName != null) {
                                str4 = reviewName;
                                if (lVideoPage == null) {
                                }
                                ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
                            }
                        }
                        str4 = str5;
                        if (lVideoPage == null) {
                        }
                        ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
                    }
                }
                vodTagMaps = new ArrayList();
                for (VodTagMapsBean vodTagMapsBean2222222 : r1) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append('#');
                    Intrinsics.checkNotNullExpressionValue(vodTagMapsBean2222222, "tag");
                    stringBuilder.append(vodTagMapsBean2222222.getName());
                    arrayList.add(stringBuilder.toString());
                }
                if (lVideoPage != null) {
                    reviewName = lVideoPage.getCoverAddr();
                    if (reviewName != null) {
                        str4 = reviewName;
                        if (lVideoPage == null) {
                        }
                        ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
                    }
                }
                str4 = str5;
                if (lVideoPage == null) {
                }
                ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
            }
        }
        str = str5;
        if (lVideoPage != null) {
            upUser = lVideoPage.getUpUser();
            if (upUser != null) {
                reviewName = upUser.getUpName();
                if (reviewName != null) {
                    str2 = reviewName;
                    if (lVideoPage != null) {
                        reviewName = lVideoPage.getTitle();
                        if (reviewName != null) {
                            str3 = reviewName;
                            arrayList = new ArrayList();
                            if (lVideoPage != null) {
                                vodTagMaps = lVideoPage.getVodTagMaps();
                                if (vodTagMaps != null) {
                                    for (VodTagMapsBean vodTagMapsBean22222222 : r1) {
                                        stringBuilder = new StringBuilder();
                                        stringBuilder.append('#');
                                        Intrinsics.checkNotNullExpressionValue(vodTagMapsBean22222222, "tag");
                                        stringBuilder.append(vodTagMapsBean22222222.getName());
                                        arrayList.add(stringBuilder.toString());
                                    }
                                    if (lVideoPage != null) {
                                        reviewName = lVideoPage.getCoverAddr();
                                        if (reviewName != null) {
                                            str4 = reviewName;
                                            if (lVideoPage == null) {
                                            }
                                            ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
                                        }
                                    }
                                    str4 = str5;
                                    if (lVideoPage == null) {
                                    }
                                    ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
                                }
                            }
                            vodTagMaps = new ArrayList();
                            for (VodTagMapsBean vodTagMapsBean222222222 : r1) {
                                stringBuilder = new StringBuilder();
                                stringBuilder.append('#');
                                Intrinsics.checkNotNullExpressionValue(vodTagMapsBean222222222, "tag");
                                stringBuilder.append(vodTagMapsBean222222222.getName());
                                arrayList.add(stringBuilder.toString());
                            }
                            if (lVideoPage != null) {
                                reviewName = lVideoPage.getCoverAddr();
                                if (reviewName != null) {
                                    str4 = reviewName;
                                    if (lVideoPage == null) {
                                    }
                                    ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
                                }
                            }
                            str4 = str5;
                            if (lVideoPage == null) {
                            }
                            ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
                        }
                    }
                    str3 = str5;
                    arrayList = new ArrayList();
                    if (lVideoPage != null) {
                        vodTagMaps = lVideoPage.getVodTagMaps();
                        if (vodTagMaps != null) {
                            for (VodTagMapsBean vodTagMapsBean2222222222 : r1) {
                                stringBuilder = new StringBuilder();
                                stringBuilder.append('#');
                                Intrinsics.checkNotNullExpressionValue(vodTagMapsBean2222222222, "tag");
                                stringBuilder.append(vodTagMapsBean2222222222.getName());
                                arrayList.add(stringBuilder.toString());
                            }
                            if (lVideoPage != null) {
                                reviewName = lVideoPage.getCoverAddr();
                                if (reviewName != null) {
                                    str4 = reviewName;
                                    if (lVideoPage == null) {
                                    }
                                    ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
                                }
                            }
                            str4 = str5;
                            if (lVideoPage == null) {
                            }
                            ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
                        }
                    }
                    vodTagMaps = new ArrayList();
                    for (VodTagMapsBean vodTagMapsBean22222222222 : r1) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append('#');
                        Intrinsics.checkNotNullExpressionValue(vodTagMapsBean22222222222, "tag");
                        stringBuilder.append(vodTagMapsBean22222222222.getName());
                        arrayList.add(stringBuilder.toString());
                    }
                    if (lVideoPage != null) {
                        reviewName = lVideoPage.getCoverAddr();
                        if (reviewName != null) {
                            str4 = reviewName;
                            if (lVideoPage == null) {
                            }
                            ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
                        }
                    }
                    str4 = str5;
                    if (lVideoPage == null) {
                    }
                    ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
                }
            }
        }
        str2 = str5;
        if (lVideoPage != null) {
            reviewName = lVideoPage.getTitle();
            if (reviewName != null) {
                str3 = reviewName;
                arrayList = new ArrayList();
                if (lVideoPage != null) {
                    vodTagMaps = lVideoPage.getVodTagMaps();
                    if (vodTagMaps != null) {
                        for (VodTagMapsBean vodTagMapsBean222222222222 : r1) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append('#');
                            Intrinsics.checkNotNullExpressionValue(vodTagMapsBean222222222222, "tag");
                            stringBuilder.append(vodTagMapsBean222222222222.getName());
                            arrayList.add(stringBuilder.toString());
                        }
                        if (lVideoPage != null) {
                            reviewName = lVideoPage.getCoverAddr();
                            if (reviewName != null) {
                                str4 = reviewName;
                                if (lVideoPage == null) {
                                }
                                ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
                            }
                        }
                        str4 = str5;
                        if (lVideoPage == null) {
                        }
                        ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
                    }
                }
                vodTagMaps = new ArrayList();
                for (VodTagMapsBean vodTagMapsBean2222222222222 : r1) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append('#');
                    Intrinsics.checkNotNullExpressionValue(vodTagMapsBean2222222222222, "tag");
                    stringBuilder.append(vodTagMapsBean2222222222222.getName());
                    arrayList.add(stringBuilder.toString());
                }
                if (lVideoPage != null) {
                    reviewName = lVideoPage.getCoverAddr();
                    if (reviewName != null) {
                        str4 = reviewName;
                        if (lVideoPage == null) {
                        }
                        ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
                    }
                }
                str4 = str5;
                if (lVideoPage == null) {
                }
                ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
            }
        }
        str3 = str5;
        arrayList = new ArrayList();
        if (lVideoPage != null) {
            vodTagMaps = lVideoPage.getVodTagMaps();
            if (vodTagMaps != null) {
                for (VodTagMapsBean vodTagMapsBean22222222222222 : r1) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append('#');
                    Intrinsics.checkNotNullExpressionValue(vodTagMapsBean22222222222222, "tag");
                    stringBuilder.append(vodTagMapsBean22222222222222.getName());
                    arrayList.add(stringBuilder.toString());
                }
                if (lVideoPage != null) {
                    reviewName = lVideoPage.getCoverAddr();
                    if (reviewName != null) {
                        str4 = reviewName;
                        if (lVideoPage == null) {
                        }
                        ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
                    }
                }
                str4 = str5;
                if (lVideoPage == null) {
                }
                ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
            }
        }
        vodTagMaps = new ArrayList();
        for (VodTagMapsBean vodTagMapsBean222222222222222 : r1) {
            stringBuilder = new StringBuilder();
            stringBuilder.append('#');
            Intrinsics.checkNotNullExpressionValue(vodTagMapsBean222222222222222, "tag");
            stringBuilder.append(vodTagMapsBean222222222222222.getName());
            arrayList.add(stringBuilder.toString());
        }
        if (lVideoPage != null) {
            reviewName = lVideoPage.getCoverAddr();
            if (reviewName != null) {
                str4 = reviewName;
                if (lVideoPage == null) {
                }
                ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
            }
        }
        str4 = str5;
        if (lVideoPage == null) {
        }
        ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, str4, (lVideoPage == null ? Integer.valueOf(lVideoPage.getLimitTime()) : null).intValue());
    }

    private final void loadLongVideoPlayer(LongVideoReview longVideoReview) {
        int intValue;
        List list;
        VideoType m3u8FormatMap;
        Object url;
        if (longVideoReview != null) {
            Integer id = longVideoReview.getId();
            if (id != null) {
                intValue = id.intValue();
                this.videoId = intValue;
                list = null;
                if ((longVideoReview == null ? longVideoReview.getM3u8FormatMap() : null) != null) {
                    ((ReviewLVideoContract$View) this.mRootView).showEmptyView();
                }
                longVideoReview.changeUseVideoHost(false);
                if (longVideoReview != null) {
                    m3u8FormatMap = longVideoReview.getM3u8FormatMap();
                    if (m3u8FormatMap != null) {
                        list = m3u8FormatMap.createVideoList(longVideoReview.getSizeMap());
                    }
                }
                if (list != null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.seven.movie.commonservice.ad.bean.ResourceEntity>");
                } else if (list.isEmpty()) {
                    url = ((ResourceEntity) list.get(0)).getUrl();
                    if (longVideoReview != null) {
                        longVideoReview = longVideoReview.getRotate();
                        if (longVideoReview != null) {
                            longVideoReview.intValue();
                        }
                    }
                    if (StringUtils.isEmpty(url) == null) {
                        ((ReviewLVideoContract$View) this.mRootView).showEmptyView();
                        return;
                    }
                    ReviewLVideoContract$View reviewLVideoContract$View = (ReviewLVideoContract$View) this.mRootView;
                    Intrinsics.checkNotNullExpressionValue(url, "videoUrl");
                    reviewLVideoContract$View.playVideo(url, 0, "", this.videoId);
                    return;
                } else {
                    ((ReviewLVideoContract$View) this.mRootView).showEmptyView();
                    return;
                }
            }
        }
        intValue = 0;
        this.videoId = intValue;
        list = null;
        if (longVideoReview == null) {
        }
        if ((longVideoReview == null ? longVideoReview.getM3u8FormatMap() : null) != null) {
            longVideoReview.changeUseVideoHost(false);
            if (longVideoReview != null) {
                m3u8FormatMap = longVideoReview.getM3u8FormatMap();
                if (m3u8FormatMap != null) {
                    list = m3u8FormatMap.createVideoList(longVideoReview.getSizeMap());
                }
            }
            if (list != null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.seven.movie.commonservice.ad.bean.ResourceEntity>");
            } else if (list.isEmpty()) {
                url = ((ResourceEntity) list.get(0)).getUrl();
                if (longVideoReview != null) {
                    longVideoReview = longVideoReview.getRotate();
                    if (longVideoReview != null) {
                        longVideoReview.intValue();
                    }
                }
                if (StringUtils.isEmpty(url) == null) {
                    ReviewLVideoContract$View reviewLVideoContract$View2 = (ReviewLVideoContract$View) this.mRootView;
                    Intrinsics.checkNotNullExpressionValue(url, "videoUrl");
                    reviewLVideoContract$View2.playVideo(url, 0, "", this.videoId);
                    return;
                }
                ((ReviewLVideoContract$View) this.mRootView).showEmptyView();
                return;
            } else {
                ((ReviewLVideoContract$View) this.mRootView).showEmptyView();
                return;
            }
        }
        ((ReviewLVideoContract$View) this.mRootView).showEmptyView();
    }

    private final void drawLongVideoData(LongVideoReview longVideoReview) {
        String reviewName;
        String str;
        String str2;
        String str3;
        ArrayList arrayList;
        int intValue;
        loadLongVideoPlayer(longVideoReview);
        String str4 = "";
        if (longVideoReview != null) {
            reviewName = longVideoReview.getReviewName();
            if (reviewName != null) {
                str = reviewName;
                if (longVideoReview != null) {
                    reviewName = longVideoReview.getUpName();
                    if (reviewName != null) {
                        str2 = reviewName;
                        if (longVideoReview != null) {
                            reviewName = longVideoReview.getVodName();
                            if (reviewName != null) {
                                str3 = reviewName;
                                arrayList = new ArrayList();
                                if (longVideoReview != null) {
                                    longVideoReview = longVideoReview.getLimitTime();
                                    if (longVideoReview != null) {
                                        intValue = longVideoReview.intValue();
                                        ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, "", intValue);
                                    }
                                }
                                intValue = 0;
                                ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, "", intValue);
                            }
                        }
                        str3 = str4;
                        arrayList = new ArrayList();
                        if (longVideoReview != null) {
                            longVideoReview = longVideoReview.getLimitTime();
                            if (longVideoReview != null) {
                                intValue = longVideoReview.intValue();
                                ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, "", intValue);
                            }
                        }
                        intValue = 0;
                        ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, "", intValue);
                    }
                }
                str2 = str4;
                if (longVideoReview != null) {
                    reviewName = longVideoReview.getVodName();
                    if (reviewName != null) {
                        str3 = reviewName;
                        arrayList = new ArrayList();
                        if (longVideoReview != null) {
                            longVideoReview = longVideoReview.getLimitTime();
                            if (longVideoReview != null) {
                                intValue = longVideoReview.intValue();
                                ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, "", intValue);
                            }
                        }
                        intValue = 0;
                        ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, "", intValue);
                    }
                }
                str3 = str4;
                arrayList = new ArrayList();
                if (longVideoReview != null) {
                    longVideoReview = longVideoReview.getLimitTime();
                    if (longVideoReview != null) {
                        intValue = longVideoReview.intValue();
                        ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, "", intValue);
                    }
                }
                intValue = 0;
                ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, "", intValue);
            }
        }
        str = str4;
        if (longVideoReview != null) {
            reviewName = longVideoReview.getUpName();
            if (reviewName != null) {
                str2 = reviewName;
                if (longVideoReview != null) {
                    reviewName = longVideoReview.getVodName();
                    if (reviewName != null) {
                        str3 = reviewName;
                        arrayList = new ArrayList();
                        if (longVideoReview != null) {
                            longVideoReview = longVideoReview.getLimitTime();
                            if (longVideoReview != null) {
                                intValue = longVideoReview.intValue();
                                ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, "", intValue);
                            }
                        }
                        intValue = 0;
                        ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, "", intValue);
                    }
                }
                str3 = str4;
                arrayList = new ArrayList();
                if (longVideoReview != null) {
                    longVideoReview = longVideoReview.getLimitTime();
                    if (longVideoReview != null) {
                        intValue = longVideoReview.intValue();
                        ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, "", intValue);
                    }
                }
                intValue = 0;
                ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, "", intValue);
            }
        }
        str2 = str4;
        if (longVideoReview != null) {
            reviewName = longVideoReview.getVodName();
            if (reviewName != null) {
                str3 = reviewName;
                arrayList = new ArrayList();
                if (longVideoReview != null) {
                    longVideoReview = longVideoReview.getLimitTime();
                    if (longVideoReview != null) {
                        intValue = longVideoReview.intValue();
                        ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, "", intValue);
                    }
                }
                intValue = 0;
                ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, "", intValue);
            }
        }
        str3 = str4;
        arrayList = new ArrayList();
        if (longVideoReview != null) {
            longVideoReview = longVideoReview.getLimitTime();
            if (longVideoReview != null) {
                intValue = longVideoReview.intValue();
                ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, "", intValue);
            }
        }
        intValue = 0;
        ((ReviewLVideoContract$View) this.mRootView).showVideoInfo(str, str2, str3, arrayList, "", intValue);
    }

    public final void reviewVideoDialog() {
        int i = this.reviewVideoType;
        if (i == 1) {
            ((ReviewLVideoContract$View) this.mRootView).showReviewBtn(false);
            LongVideoView longVideoView = ((ReviewLVideoContract$View) this.mRootView).getLongVideoView();
            if (longVideoView != null) {
                longVideoView.reviewReasonView(this.reviewVideoType, new ReviewLVideoPresenter$reviewVideoDialog$2(this));
            }
        } else if (i == 2) {
            LVideoView videView = ((ReviewLVideoContract$View) this.mRootView).getVideView();
            if (videView != null) {
                IView iView = this.mRootView;
                Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
                videView.reviewReasonView(((ReviewLVideoContract$View) iView).getHActivity(), this.reviewVideoType, new ReviewLVideoPresenter$reviewVideoDialog$1(this));
            }
        }
    }

    public final void reviewVideo(boolean z) {
        reviewVideo(z, new ArrayList());
    }

    public final void reviewVideo(boolean z, @NotNull ArrayList<Integer> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "types");
        QReviewVideo qReviewVideo = new QReviewVideo();
        qReviewVideo.setPass(z);
        qReviewVideo.setVid(this.videoId);
        qReviewVideo.setReviewFailedList(arrayList);
        z = composeNoLoading();
        arrayList = this.reviewVideoType;
        if (arrayList == 1) {
            this.lVideoModelService.reviewLongVideo(z, qReviewVideo, new ReviewLVideoPresenter$reviewVideo$2(this));
        } else if (arrayList == 2) {
            this.lVideoModelService.reviewVideo(z, qReviewVideo, new ReviewLVideoPresenter$reviewVideo$1(this));
        }
    }
}
