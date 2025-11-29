package com.one.tomato.mvp.ui.cinema.controll;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.dueeeke.videoplayer.controller.BaseVideoController;
import com.dueeeke.videoplayer.player.IjkVideoView;
import com.dueeeke.videoplayer.player.ProgressManager;
import com.one.tomato.entity.PostList;
import com.one.tomato.entity.VideoRateBean;
import com.one.tomato.entity.db.UserInfo;
import com.one.tomato.entity.event.LoginInfoEvent;
import com.one.tomato.mvp.base.bus.RxBus;
import com.one.tomato.mvp.base.bus.RxSubscriptions;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.thirdpart.ipfs.IpfsUtil;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.LogUtil;
import com.one.tomato.utils.PostRewardPayUtils;
import com.one.tomato.utils.PostUtils;
import com.one.tomato.utils.ToastUtil;
import com.one.tomato.utils.post.VideoPlayCountUtils;
import com.totfq.liverr.R;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CinemaVideoManger.kt */
/* loaded from: classes3.dex */
public final class CinemaVideoManger {
    private Context context;
    private CinemaVideoController controller;
    private PostVideoIjkPlayView ijkVideoView;
    private boolean isAlreadyUpData;
    private boolean isAlreadyUpVideoCom;
    private boolean isAlreadyUpVideoHalf;
    private boolean isReviewPost;
    private Disposable loginAndOutSubscribe;
    private PostList postList;
    private PostVideoLookPayItem postVideoLookPayItem;
    private PostVideoLookPayItem showRewardVideoView;
    private boolean isVideoResume = true;
    private boolean subLookTime = true;
    private boolean isPostPay = true;
    private final Function0<Unit> callBack = new CinemaVideoManger$callBack$1(this);
    private final Function0<Unit> payCallBack = new CinemaVideoManger$payCallBack$1(this);

    public final void initVideoCommonManger(final Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (this.ijkVideoView == null) {
            this.context = context;
            new IjkplayProgressManger();
            this.ijkVideoView = new PostVideoIjkPlayView(context);
            this.controller = new CinemaVideoController(context);
            PostVideoIjkPlayView postVideoIjkPlayView = this.ijkVideoView;
            if (postVideoIjkPlayView != null) {
                postVideoIjkPlayView.setVideoController(this.controller);
            }
            CinemaVideoController cinemaVideoController = this.controller;
            if (cinemaVideoController != null) {
                cinemaVideoController.setFullScreamCallBack(new BaseVideoController.FullScreamCallBack() { // from class: com.one.tomato.mvp.ui.cinema.controll.CinemaVideoManger$initVideoCommonManger$1
                    @Override // com.dueeeke.videoplayer.controller.BaseVideoController.FullScreamCallBack
                    public final void fullCallBack(boolean z) {
                        PostVideoIjkPlayView postVideoIjkPlayView2;
                        PostVideoIjkPlayView postVideoIjkPlayView3;
                        if (z) {
                            postVideoIjkPlayView3 = CinemaVideoManger.this.ijkVideoView;
                            if (postVideoIjkPlayView3 != null) {
                                postVideoIjkPlayView3.setmPlayerContainerBackGraoundColor(ContextCompat.getColor(context, R.color.black));
                                return;
                            }
                            return;
                        }
                        postVideoIjkPlayView2 = CinemaVideoManger.this.ijkVideoView;
                        if (postVideoIjkPlayView2 != null) {
                            postVideoIjkPlayView2.setmPlayerContainerBackGraoundColor(ContextCompat.getColor(context, R.color.transparent));
                        }
                    }
                });
            }
            CinemaVideoController cinemaVideoController2 = this.controller;
            if (cinemaVideoController2 != null) {
                cinemaVideoController2.payCompleteCallBack(new CinemaVideoManger$initVideoCommonManger$2(this));
            }
            CinemaVideoController cinemaVideoController3 = this.controller;
            if (cinemaVideoController3 != null) {
                cinemaVideoController3.setOnCallRateChange(new CinemaVideoManger$initVideoCommonManger$3(this));
            }
            this.postVideoLookPayItem = new PostVideoLookPayItem(context, this.postList);
            this.showRewardVideoView = new PostVideoLookPayItem(context, this.postList);
            setListenerCallBack();
            initRxBus();
        }
        release();
    }

    public final void recoverInitPlay(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        onReleaseVideoManger();
        initVideoCommonManger(context);
    }

    public final IjkVideoView getIjkPlayInstance() {
        return this.ijkVideoView;
    }

    /* compiled from: CinemaVideoManger.kt */
    /* loaded from: classes3.dex */
    public static final class IjkplayProgressManger extends ProgressManager {
        private Map<String, Long> mutableMap = new LinkedHashMap();

        @Override // com.dueeeke.videoplayer.player.ProgressManager
        public void saveProgress(String str, long j) {
            this.mutableMap.put(str, Long.valueOf(j));
        }

        @Override // com.dueeeke.videoplayer.player.ProgressManager
        public long getSavedProgress(String str) {
            Long l = this.mutableMap.get(str);
            if (l != null) {
                return l.longValue();
            }
            return 0L;
        }
    }

    private final void startVideo(PostList postList, String str) {
        String str2;
        if (!TextUtils.isEmpty(postList.getSecVideoUrl())) {
            this.subLookTime = true;
            this.isPostPay = true;
            this.isAlreadyUpData = false;
            this.isAlreadyUpVideoHalf = false;
            this.isAlreadyUpVideoCom = false;
            this.postList = postList;
            CinemaVideoController cinemaVideoController = this.controller;
            if (cinemaVideoController != null) {
                cinemaVideoController.setVideoPlayType(str);
            }
            DomainServer domainServer = DomainServer.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(domainServer, "DomainServer.getInstance()");
            String ttViewVideoView2 = domainServer.getTtViewVideoView2();
            ArrayList<VideoRateBean> movieResolutionVos = postList.getMovieResolutionVos();
            if (movieResolutionVos == null || movieResolutionVos.isEmpty()) {
                str2 = postList.getSecVideoUrl();
                Intrinsics.checkExpressionValueIsNotNull(str2, "postList.secVideoUrl");
            } else if (movieResolutionVos.size() > 2) {
                VideoRateBean videoRateBean = movieResolutionVos.get(1);
                Intrinsics.checkExpressionValueIsNotNull(videoRateBean, "videoRateBean");
                str2 = videoRateBean.getVideoUrl();
                Intrinsics.checkExpressionValueIsNotNull(str2, "videoRateBean.videoUrl");
                videoRateBean.setSelect(true);
            } else {
                VideoRateBean videoRateBean2 = movieResolutionVos.get(0);
                Intrinsics.checkExpressionValueIsNotNull(videoRateBean2, "videoRateBean");
                str2 = videoRateBean2.getVideoUrl();
                Intrinsics.checkExpressionValueIsNotNull(str2, "videoRateBean.videoUrl");
                videoRateBean2.setSelect(true);
            }
            CinemaVideoController cinemaVideoController2 = this.controller;
            if (cinemaVideoController2 != null) {
                cinemaVideoController2.setPost(postList, this.isReviewPost);
            }
            String str3 = ttViewVideoView2 + str2;
            String syncProxyUrl = IpfsUtil.getSyncProxyUrl(String.valueOf(postList.getId()), str3);
            PostVideoIjkPlayView postVideoIjkPlayView = this.ijkVideoView;
            if (postVideoIjkPlayView != null) {
                postVideoIjkPlayView.setUrl(str3);
            }
            PostVideoIjkPlayView postVideoIjkPlayView2 = this.ijkVideoView;
            if (postVideoIjkPlayView2 != null) {
                postVideoIjkPlayView2.setIpfsUrl(syncProxyUrl);
            }
            PostVideoIjkPlayView postVideoIjkPlayView3 = this.ijkVideoView;
            if (postVideoIjkPlayView3 != null) {
                postVideoIjkPlayView3.setPlayState(0);
            }
            resumeVideo();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void exChangeVideoUrl(String str) {
        DomainServer domainServer = DomainServer.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(domainServer, "DomainServer.getInstance()");
        String str2 = domainServer.getTtViewVideoView2() + str;
        PostList postList = this.postList;
        String syncProxyUrl = IpfsUtil.getSyncProxyUrl(String.valueOf(postList != null ? Integer.valueOf(postList.getId()) : null), str2);
        PostVideoIjkPlayView postVideoIjkPlayView = this.ijkVideoView;
        if (postVideoIjkPlayView != null) {
            postVideoIjkPlayView.setUrl(str2);
        }
        PostVideoIjkPlayView postVideoIjkPlayView2 = this.ijkVideoView;
        if (postVideoIjkPlayView2 != null) {
            postVideoIjkPlayView2.setIpfsUrl(syncProxyUrl);
        }
        PostVideoIjkPlayView postVideoIjkPlayView3 = this.ijkVideoView;
        if (postVideoIjkPlayView3 != null) {
            postVideoIjkPlayView3.switchDefinition();
        }
    }

    public final void pauseVideo() {
        PostVideoIjkPlayView postVideoIjkPlayView = this.ijkVideoView;
        if (postVideoIjkPlayView != null) {
            postVideoIjkPlayView.stopPlayback();
        }
    }

    public final void activityOnStop() {
        PostVideoIjkPlayView postVideoIjkPlayView = this.ijkVideoView;
        if (postVideoIjkPlayView != null) {
            postVideoIjkPlayView.pause();
        }
    }

    public final void activityOnResume() {
        PostVideoIjkPlayView postVideoIjkPlayView = this.ijkVideoView;
        if (postVideoIjkPlayView != null) {
            postVideoIjkPlayView.resume();
        }
    }

    public final void resumeVideo() {
        PostList postList = this.postList;
        if (postList == null || !postList.isAd()) {
            PostList postList2 = this.postList;
            if ((postList2 != null ? postList2.getPrice() : 0) > 0) {
                this.isVideoResume = true;
            } else {
                VideoPlayCountUtils videoPlayCountUtils = VideoPlayCountUtils.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(videoPlayCountUtils, "VideoPlayCountUtils.getInstance()");
                if (videoPlayCountUtils.isFreePlay()) {
                    this.isVideoResume = true;
                } else if (VideoPlayCountUtils.getInstance().isVideoPlay(this.postList)) {
                    this.isVideoResume = true;
                } else {
                    VideoPlayCountUtils videoPlayCountUtils2 = VideoPlayCountUtils.getInstance();
                    Intrinsics.checkExpressionValueIsNotNull(videoPlayCountUtils2, "VideoPlayCountUtils.getInstance()");
                    if (videoPlayCountUtils2.getRemainTimes() > 0) {
                        this.isVideoResume = true;
                    }
                }
            }
        } else {
            this.isVideoResume = true;
        }
        if (this.isVideoResume) {
            try {
                CinemaVideoController cinemaVideoController = this.controller;
                if (cinemaVideoController != null) {
                    cinemaVideoController.removeView(this.postVideoLookPayItem);
                }
                CinemaVideoController cinemaVideoController2 = this.controller;
                if (cinemaVideoController2 != null) {
                    cinemaVideoController2.removeView(this.showRewardVideoView);
                }
            } catch (Exception unused) {
            }
            this.isPostPay = true;
            PostVideoIjkPlayView postVideoIjkPlayView = this.ijkVideoView;
            if (postVideoIjkPlayView != null) {
                postVideoIjkPlayView.start();
            }
            LogUtil.d("yan2", "開始播放");
        }
    }

    public final void showNeedPayView() {
        PostList postList = this.postList;
        if (postList != null) {
            if (postList == null || !postList.isAd()) {
                PostList postList2 = this.postList;
                if (postList2 == null || postList2.getMemberId() != DBUtil.getMemberId()) {
                    PostRewardPayUtils postRewardPayUtils = PostRewardPayUtils.INSTANCE;
                    PostList postList3 = this.postList;
                    if (postList3 == null) {
                        Intrinsics.throwNpe();
                        throw null;
                    } else if (!postRewardPayUtils.isAreadlyPay(postList3.getId())) {
                        PostList postList4 = this.postList;
                        if (postList4 == null) {
                            Intrinsics.throwNpe();
                            throw null;
                        } else if (postList4.isAlreadyPaid()) {
                            ToastUtil.showCenterToast(AppUtil.getString(R.string.post_isareadly_pay));
                        } else {
                            PostVideoLookPayItem postVideoLookPayItem = this.showRewardVideoView;
                            if (postVideoLookPayItem != null) {
                                postVideoLookPayItem.setPostListData(this.postList);
                            }
                            pauseVideo();
                            PostUtils.INSTANCE.requestBalance(this.context, new CinemaVideoManger$showNeedPayView$1(this), CinemaVideoManger$showNeedPayView$2.INSTANCE);
                        }
                    }
                }
            }
        }
    }

    public final void checkLookTimeIsEnd() {
        PostList postList;
        CinemaVideoController cinemaVideoController;
        PostList postList2 = this.postList;
        if (postList2 != null && (postList2 == null || !postList2.isAd())) {
            VideoPlayCountUtils videoPlayCountUtils = VideoPlayCountUtils.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(videoPlayCountUtils, "VideoPlayCountUtils.getInstance()");
            if (!videoPlayCountUtils.isFreePlay() && !VideoPlayCountUtils.getInstance().isVideoPlay(this.postList)) {
                UserInfo userInfo = DBUtil.getUserInfo();
                Intrinsics.checkExpressionValueIsNotNull(userInfo, "DBUtil.getUserInfo()");
                if (userInfo.getVipType() <= 0 && ((postList = this.postList) == null || postList.getFreeLookFlag() != 1)) {
                    VideoPlayCountUtils videoPlayCountUtils2 = VideoPlayCountUtils.getInstance();
                    Intrinsics.checkExpressionValueIsNotNull(videoPlayCountUtils2, "VideoPlayCountUtils.getInstance()");
                    if (videoPlayCountUtils2.getRemainTimes() == 0) {
                        PostVideoLookPayItem postVideoLookPayItem = this.postVideoLookPayItem;
                        if (postVideoLookPayItem != null) {
                            postVideoLookPayItem.setPostListData(this.postList);
                        }
                        PostVideoLookPayItem postVideoLookPayItem2 = this.postVideoLookPayItem;
                        if (postVideoLookPayItem2 != null) {
                            postVideoLookPayItem2.setLookTimes();
                        }
                        if (this.isVideoResume && (cinemaVideoController = this.controller) != null) {
                            cinemaVideoController.addView(this.postVideoLookPayItem);
                        }
                        pauseVideo();
                        this.isVideoResume = false;
                        return;
                    }
                    VideoPlayCountUtils.getInstance().addVideoPlayList(this.postList);
                    if (!this.isAlreadyUpData) {
                        PostUtils.INSTANCE.updatePostBrowse(this.postList);
                        this.isAlreadyUpData = true;
                        return;
                    }
                    return;
                }
            }
        }
        if (!this.isAlreadyUpData) {
            PostUtils.INSTANCE.updatePostBrowse(this.postList);
            this.isAlreadyUpData = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void payPostDeductionLookTime() {
        VideoPlayCountUtils videoPlayCountUtils = VideoPlayCountUtils.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(videoPlayCountUtils, "VideoPlayCountUtils.getInstance()");
        if (!videoPlayCountUtils.isFreePlay() && !VideoPlayCountUtils.getInstance().isVideoPlay(this.postList)) {
            VideoPlayCountUtils.getInstance().addVideoPlayList(this.postList);
        }
    }

    private final void setListenerCallBack() {
        PostVideoLookPayItem postVideoLookPayItem = this.postVideoLookPayItem;
        if (postVideoLookPayItem != null) {
            postVideoLookPayItem.setCallBackComplete(this.callBack);
        }
        PostVideoLookPayItem postVideoLookPayItem2 = this.showRewardVideoView;
        if (postVideoLookPayItem2 != null) {
            postVideoLookPayItem2.setPayCallBackComplete(this.payCallBack);
        }
        CinemaVideoController cinemaVideoController = this.controller;
        if (cinemaVideoController != null) {
            cinemaVideoController.setonProgressListener(new CinemaVideoManger$setListenerCallBack$1(this));
        }
    }

    private final void initRxBus() {
        this.loginAndOutSubscribe = RxBus.getDefault().toObservable(LoginInfoEvent.class).subscribe(new Consumer<LoginInfoEvent>() { // from class: com.one.tomato.mvp.ui.cinema.controll.CinemaVideoManger$initRxBus$1
            /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
                r5 = r4.this$0.controller;
             */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x004e, code lost:
                r5 = r4.this$0.controller;
             */
            /* JADX WARN: Code restructure failed: missing block: B:34:0x0082, code lost:
                r5 = r4.this$0.controller;
             */
            /* JADX WARN: Code restructure failed: missing block: B:41:0x00a1, code lost:
                r5 = r4.this$0.controller;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void accept(LoginInfoEvent loginInfoEvent) {
                boolean z;
                PostVideoLookPayItem postVideoLookPayItem;
                PostVideoLookPayItem postVideoLookPayItem2;
                CinemaVideoController cinemaVideoController;
                CinemaVideoController cinemaVideoController2;
                PostVideoLookPayItem postVideoLookPayItem3;
                CinemaVideoController cinemaVideoController3;
                PostVideoLookPayItem postVideoLookPayItem4;
                boolean z2;
                PostVideoLookPayItem postVideoLookPayItem5;
                PostVideoLookPayItem postVideoLookPayItem6;
                CinemaVideoController cinemaVideoController4;
                PostVideoLookPayItem postVideoLookPayItem7;
                CinemaVideoController cinemaVideoController5;
                PostVideoLookPayItem postVideoLookPayItem8;
                if (loginInfoEvent instanceof LoginInfoEvent) {
                    int i = loginInfoEvent.loginType;
                    ViewParent viewParent = null;
                    if (i == 1) {
                        try {
                            z = CinemaVideoManger.this.isVideoResume;
                            if (!z) {
                                CinemaVideoManger.this.isVideoResume = true;
                                postVideoLookPayItem = CinemaVideoManger.this.postVideoLookPayItem;
                                if (!((postVideoLookPayItem != null ? postVideoLookPayItem.getParent() : null) == null || cinemaVideoController3 == null)) {
                                    postVideoLookPayItem4 = CinemaVideoManger.this.postVideoLookPayItem;
                                    cinemaVideoController3.removeView(postVideoLookPayItem4);
                                }
                                postVideoLookPayItem2 = CinemaVideoManger.this.showRewardVideoView;
                                if (postVideoLookPayItem2 != null) {
                                    viewParent = postVideoLookPayItem2.getParent();
                                }
                                if (!(viewParent == null || cinemaVideoController2 == null)) {
                                    postVideoLookPayItem3 = CinemaVideoManger.this.showRewardVideoView;
                                    cinemaVideoController2.removeView(postVideoLookPayItem3);
                                }
                                cinemaVideoController = CinemaVideoManger.this.controller;
                                if (cinemaVideoController != null) {
                                    cinemaVideoController.postDelayed(new Runnable() { // from class: com.one.tomato.mvp.ui.cinema.controll.CinemaVideoManger$initRxBus$1.1
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            CinemaVideoController cinemaVideoController6;
                                            CinemaVideoController cinemaVideoController7;
                                            cinemaVideoController6 = CinemaVideoManger.this.controller;
                                            Boolean bool = null;
                                            Boolean valueOf = cinemaVideoController6 != null ? Boolean.valueOf(cinemaVideoController6.isShown()) : null;
                                            Rect rect = new Rect();
                                            cinemaVideoController7 = CinemaVideoManger.this.controller;
                                            if (cinemaVideoController7 != null) {
                                                bool = Boolean.valueOf(cinemaVideoController7.getGlobalVisibleRect(rect));
                                            }
                                            if (Intrinsics.areEqual(valueOf, true) && Intrinsics.areEqual(bool, true)) {
                                                CinemaVideoManger.this.resumeVideo();
                                            }
                                        }
                                    }, 1000L);
                                }
                            }
                        } catch (Exception e) {
                            LogUtil.e("", e);
                        }
                    } else if (i == 3) {
                        try {
                            z2 = CinemaVideoManger.this.isVideoResume;
                            if (!z2) {
                                CinemaVideoManger.this.isVideoResume = true;
                                postVideoLookPayItem5 = CinemaVideoManger.this.postVideoLookPayItem;
                                if (!((postVideoLookPayItem5 != null ? postVideoLookPayItem5.getParent() : null) == null || cinemaVideoController5 == null)) {
                                    postVideoLookPayItem8 = CinemaVideoManger.this.postVideoLookPayItem;
                                    cinemaVideoController5.removeView(postVideoLookPayItem8);
                                }
                                postVideoLookPayItem6 = CinemaVideoManger.this.showRewardVideoView;
                                if (postVideoLookPayItem6 != null) {
                                    viewParent = postVideoLookPayItem6.getParent();
                                }
                                if (viewParent != null && cinemaVideoController4 != null) {
                                    postVideoLookPayItem7 = CinemaVideoManger.this.showRewardVideoView;
                                    cinemaVideoController4.removeView(postVideoLookPayItem7);
                                }
                            }
                        } catch (Exception e2) {
                            LogUtil.e("", e2);
                        }
                    }
                }
            }
        });
        RxSubscriptions.add(this.loginAndOutSubscribe);
    }

    public final void release() {
        ImageView thumb;
        PostVideoIjkPlayView postVideoIjkPlayView = this.ijkVideoView;
        if (postVideoIjkPlayView != null) {
            ViewParent parent = postVideoIjkPlayView != null ? postVideoIjkPlayView.getParent() : null;
            if (parent != null && (parent instanceof FrameLayout)) {
                PostVideoIjkPlayView postVideoIjkPlayView2 = this.ijkVideoView;
                if (postVideoIjkPlayView2 != null && postVideoIjkPlayView2.getCurrentPlayState() == 5) {
                    PostVideoIjkPlayView postVideoIjkPlayView3 = this.ijkVideoView;
                    String currentUrl = postVideoIjkPlayView3 != null ? postVideoIjkPlayView3.getCurrentUrl() : null;
                    PostVideoIjkPlayView postVideoIjkPlayView4 = this.ijkVideoView;
                    ProgressManager progressManger = postVideoIjkPlayView4 != null ? postVideoIjkPlayView4.getProgressManger() : null;
                    if (!(currentUrl == null || progressManger == null)) {
                        progressManger.saveProgress(currentUrl, 0L);
                    }
                }
                PostVideoIjkPlayView postVideoIjkPlayView5 = this.ijkVideoView;
                if (postVideoIjkPlayView5 != null) {
                    postVideoIjkPlayView5.stopPlayback();
                }
                CinemaVideoController cinemaVideoController = this.controller;
                if (!(cinemaVideoController == null || (thumb = cinemaVideoController.getThumb()) == null)) {
                    thumb.setImageBitmap(null);
                }
                FrameLayout frameLayout = (FrameLayout) parent;
                frameLayout.removeAllViews();
                frameLayout.setVisibility(8);
                ViewParent parent2 = frameLayout.getParent();
                if (parent2 != null) {
                    ViewGroup viewGroup = (ViewGroup) parent2;
                    if (viewGroup != null) {
                        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.image_video_cove);
                        ImageView imageView2 = (ImageView) viewGroup.findViewById(R.id.image_video_play);
                        TextView textView = (TextView) viewGroup.findViewById(R.id.tv_video_time);
                        if (imageView != null) {
                            imageView.setVisibility(0);
                        }
                        if (imageView2 != null) {
                            imageView2.setVisibility(0);
                        }
                        if (textView != null) {
                            textView.setVisibility(0);
                        }
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
                }
            }
        }
        IpfsUtil.syncStopAll();
    }

    public final void pressPostVideoPlay(ImageView imageView, FrameLayout frameLayout, ImageView imageView2, TextView textView, String videoPlayType) {
        Context context;
        Intrinsics.checkParameterIsNotNull(videoPlayType, "videoPlayType");
        Drawable drawable = null;
        PostList postList = (PostList) (frameLayout != null ? frameLayout.getTag(R.id.video_list_item_id) : null);
        if (!TextUtils.isEmpty(postList != null ? postList.getSecVideoUrl() : null)) {
            IjkVideoView ijkPlayInstance = getIjkPlayInstance();
            if (!(ijkPlayInstance != null || imageView == null || (context = imageView.getContext()) == null)) {
                recoverInitPlay(context);
            }
            if (ijkPlayInstance != null) {
                release();
                if (imageView != null) {
                    drawable = imageView.getDrawable();
                }
                if (drawable != null) {
                    setThumbImage(imageView.getDrawable());
                }
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                }
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                if (textView != null) {
                    textView.setVisibility(8);
                }
                if (frameLayout != null) {
                    frameLayout.removeAllViews();
                }
                if (frameLayout != null) {
                    frameLayout.addView(ijkPlayInstance);
                }
                if (postList != null) {
                    startVideo(postList, videoPlayType);
                }
            }
        }
    }

    private final void setThumbImage(Drawable drawable) {
        ImageView thumb;
        ImageView thumb2;
        if (drawable != null) {
            CinemaVideoController cinemaVideoController = this.controller;
            if (!(cinemaVideoController == null || (thumb2 = cinemaVideoController.getThumb()) == null)) {
                thumb2.setVisibility(0);
            }
            CinemaVideoController cinemaVideoController2 = this.controller;
            if (cinemaVideoController2 != null && (thumb = cinemaVideoController2.getThumb()) != null) {
                thumb.setImageDrawable(drawable);
            }
        }
    }

    public final void onReleaseVideoManger() {
        release();
        PostVideoIjkPlayView postVideoIjkPlayView = this.ijkVideoView;
        if (postVideoIjkPlayView != null) {
            postVideoIjkPlayView.release();
        }
        this.ijkVideoView = null;
        this.controller = null;
        this.postList = null;
        this.isVideoResume = true;
        this.subLookTime = true;
        this.isPostPay = true;
        this.isAlreadyUpData = false;
        this.isAlreadyUpVideoHalf = false;
        this.isAlreadyUpVideoCom = false;
        RxSubscriptions.remove(this.loginAndOutSubscribe);
    }
}
