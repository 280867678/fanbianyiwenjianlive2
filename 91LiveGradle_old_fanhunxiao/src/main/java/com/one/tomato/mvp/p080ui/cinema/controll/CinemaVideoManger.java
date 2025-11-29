package com.one.tomato.mvp.p080ui.cinema.controll;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.dueeeke.videoplayer.player.IjkVideoView;
import com.dueeeke.videoplayer.player.ProgressManager;
import com.one.tomato.entity.PostList;
import com.one.tomato.entity.VideoRateBean;
import com.one.tomato.entity.event.LoginInfoEvent;
import com.one.tomato.entity.p079db.UserInfo;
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
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;
import p114io.reactivex.disposables.Disposable;

/* renamed from: com.one.tomato.mvp.ui.cinema.controll.CinemaVideoManger */
public final class CinemaVideoManger {
    private final Functions<Unit> callBack = new CinemaVideoManger$callBack$1(this);
    private Context context;
    private CinemaVideoController controller;
    private PostVideoIjkPlayView ijkVideoView;
    private boolean isAlreadyUpData;
    private boolean isAlreadyUpVideoCom;
    private boolean isAlreadyUpVideoHalf;
    private boolean isPostPay = true;
    private boolean isReviewPost;
    private boolean isVideoResume = true;
    private Disposable loginAndOutSubscribe;
    private final Functions<Unit> payCallBack = new CinemaVideoManger$payCallBack$1(this);
    private PostList postList;
    private PostVideoLookPayItem postVideoLookPayItem;
    private PostVideoLookPayItem showRewardVideoView;
    private boolean subLookTime = true;

    public static final /* synthetic */ CinemaVideoController access$getController$p(CinemaVideoManger cinemaVideoManger) {
        return cinemaVideoManger.controller;
    }

    public static final /* synthetic */ PostVideoLookPayItem access$getPostVideoLookPayItem$p(CinemaVideoManger cinemaVideoManger) {
        return cinemaVideoManger.postVideoLookPayItem;
    }

    public static final /* synthetic */ PostVideoLookPayItem access$getShowRewardVideoView$p(CinemaVideoManger cinemaVideoManger) {
        return cinemaVideoManger.showRewardVideoView;
    }

    public static final /* synthetic */ boolean access$isVideoResume$p(CinemaVideoManger cinemaVideoManger) {
        return cinemaVideoManger.isVideoResume;
    }

    public static final /* synthetic */ void access$setVideoResume$p(CinemaVideoManger cinemaVideoManger, boolean z) {
        cinemaVideoManger.isVideoResume = z;
    }

    public final void initVideoCommonManger(Context context2) {
        Intrinsics.checkParameterIsNotNull(context2, "context");
        if (this.ijkVideoView == null) {
            this.context = context2;
            new IjkplayProgressManger();
            this.ijkVideoView = new PostVideoIjkPlayView(context2);
            this.controller = new CinemaVideoController(context2);
            PostVideoIjkPlayView postVideoIjkPlayView = this.ijkVideoView;
            if (postVideoIjkPlayView != null) {
                postVideoIjkPlayView.setVideoController(this.controller);
            }
            CinemaVideoController cinemaVideoController = this.controller;
            if (cinemaVideoController != null) {
                cinemaVideoController.setFullScreamCallBack(new CinemaVideoManger$initVideoCommonManger$1(this, context2));
            }
            CinemaVideoController cinemaVideoController2 = this.controller;
            if (cinemaVideoController2 != null) {
                cinemaVideoController2.payCompleteCallBack(new CinemaVideoManger$initVideoCommonManger$2(this));
            }
            CinemaVideoController cinemaVideoController3 = this.controller;
            if (cinemaVideoController3 != null) {
                cinemaVideoController3.setOnCallRateChange(new CinemaVideoManger$initVideoCommonManger$3(this));
            }
            this.postVideoLookPayItem = new PostVideoLookPayItem(context2, this.postList);
            this.showRewardVideoView = new PostVideoLookPayItem(context2, this.postList);
            setListenerCallBack();
            initRxBus();
        }
        release();
    }

    public final void recoverInitPlay(Context context2) {
        Intrinsics.checkParameterIsNotNull(context2, "context");
        onReleaseVideoManger();
        initVideoCommonManger(context2);
    }

    public final IjkVideoView getIjkPlayInstance() {
        return this.ijkVideoView;
    }

    /* renamed from: com.one.tomato.mvp.ui.cinema.controll.CinemaVideoManger$IjkplayProgressManger */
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
            return 0;
        }
    }

    private final void startVideo(PostList postList2, String str) {
        String str2;
        if (!TextUtils.isEmpty(postList2.getSecVideoUrl())) {
            this.subLookTime = true;
            this.isPostPay = true;
            this.isAlreadyUpData = false;
            this.isAlreadyUpVideoHalf = false;
            this.isAlreadyUpVideoCom = false;
            this.postList = postList2;
            CinemaVideoController cinemaVideoController = this.controller;
            if (cinemaVideoController != null) {
                cinemaVideoController.setVideoPlayType(str);
            }
            DomainServer instance = DomainServer.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(instance, "DomainServer.getInstance()");
            String ttViewVideoView2 = instance.getTtViewVideoView2();
            ArrayList<VideoRateBean> movieResolutionVos = postList2.getMovieResolutionVos();
            if (movieResolutionVos == null || movieResolutionVos.isEmpty()) {
                str2 = postList2.getSecVideoUrl();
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
                cinemaVideoController2.setPost(postList2, this.isReviewPost);
            }
            String str3 = ttViewVideoView2 + str2;
            String syncProxyUrl = IpfsUtil.getSyncProxyUrl(String.valueOf(postList2.getId()), str3);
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

    private final void exChangeVideoUrl(String str) {
        DomainServer instance = DomainServer.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(instance, "DomainServer.getInstance()");
        String str2 = instance.getTtViewVideoView2() + str;
        PostList postList2 = this.postList;
        String syncProxyUrl = IpfsUtil.getSyncProxyUrl(String.valueOf(postList2 != null ? Integer.valueOf(postList2.getId()) : null), str2);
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
        PostList postList2 = this.postList;
        if (postList2 == null || !postList2.isAd()) {
            PostList postList3 = this.postList;
            if ((postList3 != null ? postList3.getPrice() : 0) > 0) {
                this.isVideoResume = true;
            } else {
                VideoPlayCountUtils instance = VideoPlayCountUtils.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(instance, "VideoPlayCountUtils.getInstance()");
                if (instance.isFreePlay()) {
                    this.isVideoResume = true;
                } else if (VideoPlayCountUtils.getInstance().isVideoPlay(this.postList)) {
                    this.isVideoResume = true;
                } else {
                    VideoPlayCountUtils instance2 = VideoPlayCountUtils.getInstance();
                    Intrinsics.checkExpressionValueIsNotNull(instance2, "VideoPlayCountUtils.getInstance()");
                    if (instance2.getRemainTimes() > 0) {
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
            LogUtil.m2057d("yan2", "開始播放");
        }
    }

    public final void showNeedPayView() {
        PostList postList2 = this.postList;
        if (postList2 != null) {
            if (postList2 == null || !postList2.isAd()) {
                PostList postList3 = this.postList;
                if (postList3 == null || postList3.getMemberId() != DBUtil.getMemberId()) {
                    PostRewardPayUtils postRewardPayUtils = PostRewardPayUtils.INSTANCE;
                    PostList postList4 = this.postList;
                    if (postList4 == null) {
                        Intrinsics.throwNpe();
                        throw null;
                    } else if (!postRewardPayUtils.isAreadlyPay(postList4.getId())) {
                        PostList postList5 = this.postList;
                        if (postList5 == null) {
                            Intrinsics.throwNpe();
                            throw null;
                        } else if (postList5.isAlreadyPaid()) {
                            ToastUtil.showCenterToast(AppUtil.getString(R.string.post_isareadly_pay));
                        } else {
                            PostVideoLookPayItem postVideoLookPayItem2 = this.showRewardVideoView;
                            if (postVideoLookPayItem2 != null) {
                                postVideoLookPayItem2.setPostListData(this.postList);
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
        PostList postList2;
        CinemaVideoController cinemaVideoController;
        PostList postList3 = this.postList;
        if (postList3 != null && (postList3 == null || !postList3.isAd())) {
            VideoPlayCountUtils instance = VideoPlayCountUtils.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(instance, "VideoPlayCountUtils.getInstance()");
            if (!instance.isFreePlay() && !VideoPlayCountUtils.getInstance().isVideoPlay(this.postList)) {
                UserInfo userInfo = DBUtil.getUserInfo();
                Intrinsics.checkExpressionValueIsNotNull(userInfo, "DBUtil.getUserInfo()");
                if (userInfo.getVipType() <= 0 && ((postList2 = this.postList) == null || postList2.getFreeLookFlag() != 1)) {
                    VideoPlayCountUtils instance2 = VideoPlayCountUtils.getInstance();
                    Intrinsics.checkExpressionValueIsNotNull(instance2, "VideoPlayCountUtils.getInstance()");
                    if (instance2.getRemainTimes() == 0) {
                        PostVideoLookPayItem postVideoLookPayItem2 = this.postVideoLookPayItem;
                        if (postVideoLookPayItem2 != null) {
                            postVideoLookPayItem2.setPostListData(this.postList);
                        }
                        PostVideoLookPayItem postVideoLookPayItem3 = this.postVideoLookPayItem;
                        if (postVideoLookPayItem3 != null) {
                            postVideoLookPayItem3.setLookTimes();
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

    private final void payPostDeductionLookTime() {
        VideoPlayCountUtils instance = VideoPlayCountUtils.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(instance, "VideoPlayCountUtils.getInstance()");
        if (!instance.isFreePlay() && !VideoPlayCountUtils.getInstance().isVideoPlay(this.postList)) {
            VideoPlayCountUtils.getInstance().addVideoPlayList(this.postList);
        }
    }

    private final void setListenerCallBack() {
        PostVideoLookPayItem postVideoLookPayItem2 = this.postVideoLookPayItem;
        if (postVideoLookPayItem2 != null) {
            postVideoLookPayItem2.setCallBackComplete(this.callBack);
        }
        PostVideoLookPayItem postVideoLookPayItem3 = this.showRewardVideoView;
        if (postVideoLookPayItem3 != null) {
            postVideoLookPayItem3.setPayCallBackComplete(this.payCallBack);
        }
        CinemaVideoController cinemaVideoController = this.controller;
        if (cinemaVideoController != null) {
            cinemaVideoController.setonProgressListener(new CinemaVideoManger$setListenerCallBack$1(this));
        }
    }

    private final void initRxBus() {
        this.loginAndOutSubscribe = RxBus.getDefault().toObservable(LoginInfoEvent.class).subscribe(new CinemaVideoManger$initRxBus$1(this));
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
                        progressManger.saveProgress(currentUrl, 0);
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

    public final void pressPostVideoPlay(ImageView imageView, FrameLayout frameLayout, ImageView imageView2, TextView textView, String str) {
        Context context2;
        Intrinsics.checkParameterIsNotNull(str, "videoPlayType");
        Drawable drawable = null;
        PostList postList2 = (PostList) (frameLayout != null ? frameLayout.getTag(R.id.video_list_item_id) : null);
        if (!TextUtils.isEmpty(postList2 != null ? postList2.getSecVideoUrl() : null)) {
            IjkVideoView ijkPlayInstance = getIjkPlayInstance();
            if (!(ijkPlayInstance != null || imageView == null || (context2 = imageView.getContext()) == null)) {
                recoverInitPlay(context2);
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
                if (postList2 != null) {
                    startVideo(postList2, str);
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
