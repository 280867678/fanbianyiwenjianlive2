package com.seven.movie.lvideo.mvp.p093ui.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.FileUtils;
import com.ffmpeg.util.ConcatVideo;
import com.ffmpeg.util.ConcatVideoListener;
import com.ffmpeg.util.entity.VideoInfo;
import com.ffmpeg.util.entity.VideoSet;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.utils.FileUtil;
import com.seven.movie.commonres.utils.VideoPathUtils;
import com.seven.movie.commonres.utils.data.UploadInfoUtils;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.lvideo.bean.TranscodeBean;
import com.seven.movie.commonservice.lvideo.bean.UploadInfoConfig;
import com.seven.movie.lvideo.C4721R;
import com.seven.movie.lvideo.mvp.contract.VideoCutContract;
import com.seven.movie.lvideo.mvp.mgr.LVideoPlayerManager;
import com.seven.movie.lvideo.mvp.model.data.VideoPicManager;
import com.seven.movie.lvideo.mvp.presenter.VideoCutPresenter;
import com.seven.movie.lvideo.mvp.view.CutVideoView;
import com.seven.movie.lvideo.mvp.view.rangeseek.FrameExtractor;
import com.seven.movie.lvideo.mvp.view.rangeseek.RangeSeekBar;
import com.seven.movie.lvideo.mvp.view.rangeseek.VideoThumbnailAdapter;
import com.seven.movie.lvideo.p092di.component.DaggerVideoCutComponent;
import com.seven.movie.lvideo.p092di.module.VideoCutModule;
import com.shuyu.gsyvideoplayer.listener.GSYVideoProgressListener;
import com.slzhibo.library.analytics.AopConstants;
import com.video.editor.MovieCallback;
import com.video.editor.VideoHandler;
import java.io.File;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Route(path = RouterHub.LVideo.LVIDEO_SELECT_VIDEO_CUT_ACTIVITY)
@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0014H\u0002J\u0010\u0010\u0018\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0014J\b\u0010\u0019\u001a\u00020\u000fH\u0014J\b\u0010\u001a\u001a\u00020\u0016H\u0002J\b\u0010\u001b\u001a\u00020\u0016H\u0002J\b\u0010\u001c\u001a\u00020\u0016H\u0002J\b\u0010\u001d\u001a\u00020\u0016H\u0014J\u0012\u0010\u001e\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u0014H\u0002J\b\u0010 \u001a\u00020\u0016H\u0014J\b\u0010!\u001a\u00020\u0016H\u0016J\b\u0010\"\u001a\u00020\u0016H\u0002J\b\u0010#\u001a\u00020\u0016H\u0002J\b\u0010$\u001a\u00020\u0016H\u0014J\u0010\u0010%\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J \u0010&\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u000fH\u0016J*\u0010)\u001a\u00020\u00162\b\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u000fH\u0016J\u0010\u0010-\u001a\u00020\u00162\u0006\u0010.\u001a\u00020\u0007H\u0002J\u0010\u0010/\u001a\u00020\u00162\u0006\u0010.\u001a\u00020\u0007H\u0002J\u0012\u00100\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u00101\u001a\u00020\u00162\u0006\u00102\u001a\u000203H\u0016J\u0010\u00104\u001a\u00020\u00162\u0006\u00105\u001a\u000206H\u0002J\u0010\u00107\u001a\u00020\u00162\u0006\u00108\u001a\u00020\u0007H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, m231d2 = {"Lcom/seven/movie/lvideo/mvp/ui/activity/VideoCutActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/lvideo/mvp/presenter/VideoCutPresenter;", "Lcom/seven/movie/lvideo/mvp/contract/VideoCutContract$View;", "Lcom/seven/movie/lvideo/mvp/view/rangeseek/RangeSeekBar$OnRangeChangeListener;", "()V", "mEndTime", "", "mFrameExtractor", "Lcom/seven/movie/lvideo/mvp/view/rangeseek/FrameExtractor;", "mStartTime", "mThumbnailAdapter", "Lcom/seven/movie/lvideo/mvp/view/rangeseek/VideoThumbnailAdapter;", "mTotalTime", "type", "", "videoInfo", "Lcom/ffmpeg/util/entity/VideoInfo;", "videoTime", "videoUrl", "", "concatVideo", "", "moviePath", "cutNormalVideo", "getLayoutId", "initNewLoading", "initRangeSeekBarListener", "initRecyclerview", "initTitleBarView", "initVideoView", "url", "initWidget", "killMyself", "noCutVideo", "onClipMp4", "onDestroy", "onKeyDown", "onKeyUp", "lThumbIndex", "rThumbIndex1", "onRangeChange", "rangeSeekBar", "Lcom/seven/movie/lvideo/mvp/view/rangeseek/RangeSeekBar;", "rThumbIndex", "setCompleteBtn", AopConstants.TIME_KEY, "setCutTime", "setVideoUrl", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showCompleteBtn", "enable", "", "videoSeekTo", "position", "module_little_video_hlwRelease"}, m230k = 1, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.VideoCutActivity */
/* loaded from: classes14.dex */
public final class VideoCutActivity extends HLWBaseActivity<VideoCutPresenter> implements VideoCutContract.View, RangeSeekBar.OnRangeChangeListener {
    private HashMap _$_findViewCache;
    private long mEndTime;
    private FrameExtractor mFrameExtractor;
    private long mStartTime;
    private VideoThumbnailAdapter mThumbnailAdapter;
    private long mTotalTime;
    private int type = 2;
    private VideoInfo videoInfo;
    private long videoTime;
    private String videoUrl;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerVideoCutComponent.builder().appComponent(appComponent).videoCutModule(new VideoCutModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4721R.C4728layout.activity_video_cut;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        LVideoPlayerManager.getInstance().onRelease();
        initRecyclerview();
        initRangeSeekBarListener();
        initNewLoading();
        ((ImageView) _$_findCachedViewById(C4721R.C4726id.ivBack)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.VideoCutActivity$initWidget$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoCutActivity.this.killMyself();
            }
        });
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }

    private final void initRecyclerview() {
        this.mFrameExtractor = new FrameExtractor();
        RecyclerView rlList = (RecyclerView) _$_findCachedViewById(C4721R.C4726id.rlList);
        Intrinsics.checkNotNullExpressionValue(rlList, "rlList");
        rlList.setLayoutManager(new LinearLayoutManager(this, 0, false));
        this.mThumbnailAdapter = new VideoThumbnailAdapter(this, this.mFrameExtractor);
        RecyclerView rlList2 = (RecyclerView) _$_findCachedViewById(C4721R.C4726id.rlList);
        Intrinsics.checkNotNullExpressionValue(rlList2, "rlList");
        rlList2.setAdapter(this.mThumbnailAdapter);
        ((RangeSeekBar) _$_findCachedViewById(C4721R.C4726id.rsbVideo)).setOnRangeChangeListener(this);
    }

    private final void initNewLoading() {
        this.mLoadingDialog = new LoadingDialog(this, 2);
        this.mLoadingDialog.setText("视频处理中...");
    }

    private final void initVideoView(String str) {
        concatVideo(str);
    }

    private final void initRangeSeekBarListener() {
        ((RangeSeekBar) _$_findCachedViewById(C4721R.C4726id.rsbVideo)).setOnRangeChangeListener(this);
        ((TextView) _$_findCachedViewById(C4721R.C4726id.tvComplete)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.VideoCutActivity$initRangeSeekBarListener$1
            /* JADX WARN: Removed duplicated region for block: B:14:0x009e  */
            /* JADX WARN: Removed duplicated region for block: B:15:0x00a4  */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void onClick(android.view.View r10) {
                /*
                    r9 = this;
                    com.seven.movie.commonservice.lvideo.bean.UploadInfoConfig r10 = com.seven.movie.commonres.utils.data.UploadInfoUtils.getUploadConfig()
                    java.lang.String r0 = "UploadInfoUtils.getUploadConfig()"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r0)
                    int r10 = r10.getMinDuration()
                    com.seven.movie.commonservice.lvideo.bean.UploadInfoConfig r1 = com.seven.movie.commonres.utils.data.UploadInfoUtils.getUploadConfig()
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    int r1 = r1.getLongMinDuration()
                    com.seven.movie.commonservice.lvideo.bean.UploadInfoConfig r2 = com.seven.movie.commonres.utils.data.UploadInfoUtils.getUploadConfig()
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
                    int r0 = r2.getLongMaxDuration()
                    com.seven.movie.lvideo.mvp.ui.activity.VideoCutActivity r2 = com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.this
                    long r2 = com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.access$getMEndTime$p(r2)
                    r4 = 1000(0x3e8, float:1.401E-42)
                    long r4 = (long) r4
                    long r2 = r2 / r4
                    com.seven.movie.lvideo.mvp.ui.activity.VideoCutActivity r6 = com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.this
                    long r6 = com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.access$getMStartTime$p(r6)
                    long r6 = r6 / r4
                    long r2 = r2 - r6
                    long r6 = (long) r10
                    int r8 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                    if (r8 < 0) goto L55
                    com.seven.movie.lvideo.mvp.ui.activity.VideoCutActivity r2 = com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.this
                    long r2 = com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.access$getMEndTime$p(r2)
                    long r2 = r2 / r4
                    com.seven.movie.lvideo.mvp.ui.activity.VideoCutActivity r6 = com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.this
                    long r6 = com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.access$getMStartTime$p(r6)
                    long r6 = r6 / r4
                    long r2 = r2 - r6
                    long r6 = (long) r1
                    int r8 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                    if (r8 > 0) goto L55
                    com.seven.movie.lvideo.mvp.ui.activity.VideoCutActivity r10 = com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.this
                    r0 = 2
                    com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.access$setType$p(r10, r0)
                    goto L83
                L55:
                    com.seven.movie.lvideo.mvp.ui.activity.VideoCutActivity r2 = com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.this
                    long r2 = com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.access$getMEndTime$p(r2)
                    long r2 = r2 / r4
                    com.seven.movie.lvideo.mvp.ui.activity.VideoCutActivity r6 = com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.this
                    long r6 = com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.access$getMStartTime$p(r6)
                    long r6 = r6 / r4
                    long r2 = r2 - r6
                    long r6 = (long) r1
                    int r1 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                    if (r1 <= 0) goto Laa
                    com.seven.movie.lvideo.mvp.ui.activity.VideoCutActivity r1 = com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.this
                    long r1 = com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.access$getMEndTime$p(r1)
                    long r1 = r1 / r4
                    com.seven.movie.lvideo.mvp.ui.activity.VideoCutActivity r3 = com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.this
                    long r6 = com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.access$getMStartTime$p(r3)
                    long r6 = r6 / r4
                    long r1 = r1 - r6
                    long r3 = (long) r0
                    int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                    if (r5 >= 0) goto Laa
                    com.seven.movie.lvideo.mvp.ui.activity.VideoCutActivity r10 = com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.this
                    r0 = 1
                    com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.access$setType$p(r10, r0)
                L83:
                    com.seven.movie.lvideo.mvp.ui.activity.VideoCutActivity r10 = com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.this
                    long r0 = com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.access$getVideoTime$p(r10)
                    com.seven.movie.lvideo.mvp.ui.activity.VideoCutActivity r10 = com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.this
                    long r2 = com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.access$getMEndTime$p(r10)
                    com.seven.movie.lvideo.mvp.ui.activity.VideoCutActivity r10 = com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.this
                    long r4 = com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.access$getMStartTime$p(r10)
                    long r2 = r2 - r4
                    long r0 = r0 - r2
                    r10 = 3000(0xbb8, float:4.204E-42)
                    long r2 = (long) r10
                    int r10 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                    if (r10 >= 0) goto La4
                    com.seven.movie.lvideo.mvp.ui.activity.VideoCutActivity r10 = com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.this
                    com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.access$noCutVideo(r10)
                    goto La9
                La4:
                    com.seven.movie.lvideo.mvp.ui.activity.VideoCutActivity r10 = com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.this
                    com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.access$onClipMp4(r10)
                La9:
                    return
                Laa:
                    com.seven.movie.lvideo.mvp.ui.activity.VideoCutActivity r1 = com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity.this
                    java.lang.StringBuilder r2 = new java.lang.StringBuilder
                    r2.<init>()
                    java.lang.String r3 = "视频时长要介于"
                    r2.append(r3)
                    r2.append(r10)
                    java.lang.String r10 = "秒-"
                    r2.append(r10)
                    r2.append(r0)
                    java.lang.String r10 = "秒之间"
                    r2.append(r10)
                    java.lang.String r10 = r2.toString()
                    r1.showMessage(r10)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity$initRangeSeekBarListener$1.onClick(android.view.View):void");
            }
        });
        ((CutVideoView) _$_findCachedViewById(C4721R.C4726id.videoView)).setGSYVideoProgressListener(new GSYVideoProgressListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.VideoCutActivity$initRangeSeekBarListener$2
            @Override // com.shuyu.gsyvideoplayer.listener.GSYVideoProgressListener
            public final void onProgress(int i, int i2, int i3, int i4) {
                long j;
                long j2;
                int i5 = i3 / 1000;
                j = VideoCutActivity.this.mEndTime;
                if (i5 >= ((int) j) / 1000) {
                    VideoCutActivity videoCutActivity = VideoCutActivity.this;
                    j2 = videoCutActivity.mStartTime;
                    videoCutActivity.videoSeekTo(j2);
                }
            }
        });
    }

    @Override // com.seven.movie.lvideo.mvp.view.rangeseek.RangeSeekBar.OnRangeChangeListener
    public void onKeyDown(int i) {
        ((CutVideoView) _$_findCachedViewById(C4721R.C4726id.videoView)).onVideoPause();
    }

    @Override // com.seven.movie.lvideo.mvp.view.rangeseek.RangeSeekBar.OnRangeChangeListener
    public void onKeyUp(int i, int i2, int i3) {
        videoSeekTo(this.mStartTime);
    }

    @Override // com.seven.movie.lvideo.mvp.view.rangeseek.RangeSeekBar.OnRangeChangeListener
    public void onRangeChange(@Nullable RangeSeekBar rangeSeekBar, int i, int i2, int i3) {
        float f = i2;
        float f2 = 100;
        long j = this.mTotalTime;
        this.mStartTime = (f / f2) * ((float) j);
        this.mEndTime = (i3 / f2) * ((float) j);
        long j2 = (this.mEndTime - this.mStartTime) / 1000;
        setCompleteBtn(j2);
        setCutTime(j2);
        if (i == 1) {
            videoSeekTo(this.mStartTime);
        } else if (i == 2) {
            videoSeekTo(this.mEndTime);
        }
    }

    @Override // com.seven.movie.lvideo.mvp.contract.VideoCutContract.View
    public void setVideoUrl(@Nullable String str) {
        this.videoUrl = str;
        this.mTotalTime = VideoPicManager.getInstance().getTotalDuration(str);
        this.mEndTime = this.mTotalTime;
        FrameExtractor frameExtractor = this.mFrameExtractor;
        Intrinsics.checkNotNull(frameExtractor);
        frameExtractor.setDataSource(str);
        FrameExtractor frameExtractor2 = this.mFrameExtractor;
        Intrinsics.checkNotNull(frameExtractor2);
        this.videoTime = frameExtractor2.getVideoDuration();
        VideoThumbnailAdapter videoThumbnailAdapter = this.mThumbnailAdapter;
        if (videoThumbnailAdapter != null) {
            videoThumbnailAdapter.fetchDuration();
        }
        initVideoView(str);
        long j = 1000;
        setCompleteBtn(this.mTotalTime / j);
        setCutTime(this.mTotalTime / j);
    }

    private final void setCompleteBtn(long j) {
        UploadInfoConfig uploadConfig = UploadInfoUtils.getUploadConfig();
        Intrinsics.checkNotNullExpressionValue(uploadConfig, "UploadInfoUtils.getUploadConfig()");
        showCompleteBtn(j <= ((long) uploadConfig.getMaxDuration()));
    }

    private final void setCutTime(long j) {
        TextView tvCutTime = (TextView) _$_findCachedViewById(C4721R.C4726id.tvCutTime);
        Intrinsics.checkNotNullExpressionValue(tvCutTime, "tvCutTime");
        StringBuilder sb = new StringBuilder();
        sb.append("已选取 ");
        sb.append(j);
        sb.append("s / ");
        UploadInfoConfig uploadConfig = UploadInfoUtils.getUploadConfig();
        Intrinsics.checkNotNullExpressionValue(uploadConfig, "UploadInfoUtils.getUploadConfig()");
        sb.append(uploadConfig.getLongMaxDuration());
        sb.append("s");
        tvCutTime.setText(sb.toString());
    }

    private final void showCompleteBtn(boolean z) {
        ((TextView) _$_findCachedViewById(C4721R.C4726id.tvComplete)).setTextColor(ContextCompat.getColor(this, z ? C4721R.C4724color.text_title : C4721R.C4724color.public_white));
        ((TextView) _$_findCachedViewById(C4721R.C4726id.tvComplete)).setBackgroundResource(z ? C4721R.C4725drawable.tv_complete_bg : C4721R.C4725drawable.tv_complete_unselect_bg);
        TextView tvComplete = (TextView) _$_findCachedViewById(C4721R.C4726id.tvComplete);
        Intrinsics.checkNotNullExpressionValue(tvComplete, "tvComplete");
        tvComplete.setEnabled(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onClipMp4() {
        String str = this.videoUrl;
        String str2 = null;
        Integer num = null;
        if (str != null) {
            if (str != null) {
                num = Integer.valueOf(StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null));
            }
            Intrinsics.checkNotNull(num);
            int intValue = num.intValue();
            if (str != null) {
                str2 = str.substring(intValue);
                Intrinsics.checkNotNullExpressionValue(str2, "(this as java.lang.String).substring(startIndex)");
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(VideoPathUtils.getVideoOrImageName(this.videoUrl));
        if (str2 == null) {
            str2 = ".mp4";
        }
        sb.append(str2);
        String sb2 = sb.toString();
        VideoHandler videoHandler = new VideoHandler();
        this.mLoadingDialog.showDialog();
        long j = 1000;
        videoHandler.clipShotMp4(this.videoUrl, sb2, this.mStartTime / j, this.mEndTime / j, new MovieCallback() { // from class: com.seven.movie.lvideo.mvp.ui.activity.VideoCutActivity$onClipMp4$1
            @Override // com.video.editor.MovieCallback
            public void onError(int i, @NotNull String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            }

            @Override // com.video.editor.MovieCallback
            public void onProgress(int i) {
            }

            @Override // com.video.editor.MovieCallback
            public void onSuccess(@NotNull String moviePath) {
                LoadingDialog loadingDialog;
                Intrinsics.checkNotNullParameter(moviePath, "moviePath");
                loadingDialog = ((HLWBaseActivity) VideoCutActivity.this).mLoadingDialog;
                loadingDialog.hiddenDialog();
                VideoCutActivity.this.cutNormalVideo(moviePath);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void noCutVideo() {
        String str = this.videoUrl;
        String str2 = null;
        Integer num = null;
        if (str != null) {
            if (str != null) {
                num = Integer.valueOf(StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null));
            }
            Intrinsics.checkNotNull(num);
            int intValue = num.intValue();
            if (str != null) {
                str2 = str.substring(intValue);
                Intrinsics.checkNotNullExpressionValue(str2, "(this as java.lang.String).substring(startIndex)");
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(VideoPathUtils.getVideoOrImageName(this.videoUrl));
        if (str2 == null) {
            str2 = ".mp4";
        }
        sb.append(str2);
        String str3 = new File(this.videoUrl).getParent() + "/" + sb.toString();
        FileUtils.copyFile(this.videoUrl, str3);
        cutNormalVideo(str3);
    }

    public final void cutNormalVideo(@Nullable String str) {
        CharSequence trim;
        if (this.type == 2) {
            long fileSize = FileUtil.getFileSize(str);
            UploadInfoConfig uploadConfig = UploadInfoUtils.getUploadConfig();
            Intrinsics.checkNotNullExpressionValue(uploadConfig, "UploadInfoUtils.getUploadConfig()");
            if (fileSize > uploadConfig.getMaxSize() * 1048576) {
                StringBuilder sb = new StringBuilder();
                sb.append("短视频大小不能大于");
                UploadInfoConfig uploadConfig2 = UploadInfoUtils.getUploadConfig();
                Intrinsics.checkNotNullExpressionValue(uploadConfig2, "UploadInfoUtils.getUploadConfig()");
                sb.append(uploadConfig2.getMaxSize());
                sb.append("M");
                showMessage(sb.toString());
                return;
            }
        }
        if (this.type == 1) {
            long fileSize2 = FileUtil.getFileSize(str);
            UploadInfoConfig uploadConfig3 = UploadInfoUtils.getUploadConfig();
            Intrinsics.checkNotNullExpressionValue(uploadConfig3, "UploadInfoUtils.getUploadConfig()");
            if (fileSize2 > uploadConfig3.getLongMaxSize() * 1048576) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("长视频大小不能大于");
                UploadInfoConfig uploadConfig4 = UploadInfoUtils.getUploadConfig();
                Intrinsics.checkNotNullExpressionValue(uploadConfig4, "UploadInfoUtils.getUploadConfig()");
                sb2.append(uploadConfig4.getLongMaxSize());
                sb2.append("M");
                showMessage(sb2.toString());
                return;
            }
        }
        VideoInfo videoInfo = this.videoInfo;
        String str2 = null;
        String codec = videoInfo != null ? videoInfo.getCodec() : null;
        TranscodeBean transcodeBean = new TranscodeBean();
        transcodeBean.setType(this.type);
        VideoInfo videoInfo2 = this.videoInfo;
        Integer valueOf = videoInfo2 != null ? Integer.valueOf(videoInfo2.getRotate()) : null;
        Intrinsics.checkNotNull(valueOf);
        transcodeBean.setRotate(valueOf.intValue());
        transcodeBean.setMoviePath(str);
        if (codec != null) {
            if (codec != null) {
                trim = StringsKt__StringsKt.trim((CharSequence) codec);
                String obj = trim.toString();
                if (obj != null) {
                    if (obj != null) {
                        str2 = obj.toLowerCase();
                        Intrinsics.checkNotNullExpressionValue(str2, "(this as java.lang.String).toLowerCase()");
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
            }
        }
        transcodeBean.setTranscode(!Intrinsics.areEqual("h264", str2) ? 1 : 0);
        EventBus.getDefault().post(transcodeBean, EventBusHub.CUT_VIDEO);
    }

    private final void concatVideo(final String str) {
        VideoSet videoSet = new VideoSet();
        videoSet.setMainVideoPath(str);
        new ConcatVideo(videoSet).getVideoInfo(new ConcatVideoListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.VideoCutActivity$concatVideo$1
            @Override // com.ffmpeg.util.ConcatVideoListener
            public void onError(int i) {
            }

            @Override // com.ffmpeg.util.ConcatVideoListener
            public /* synthetic */ void onProgress(int i) {
                ConcatVideoListener.CC.$default$onProgress(this, i);
            }

            @Override // com.ffmpeg.util.ConcatVideoListener
            public void onSuccess(@Nullable String str2) {
            }

            @Override // com.ffmpeg.util.ConcatVideoListener
            public void onInfo(@Nullable VideoInfo videoInfo) {
                ConcatVideoListener.CC.$default$onInfo(this, videoInfo);
                VideoCutActivity.this.videoInfo = videoInfo;
                Integer num = null;
                if ((videoInfo != null ? Integer.valueOf(videoInfo.getRotate()) : null) != null) {
                    CutVideoView cutVideoView = (CutVideoView) VideoCutActivity.this._$_findCachedViewById(C4721R.C4726id.videoView);
                    if (videoInfo != null) {
                        num = Integer.valueOf(videoInfo.getRotate());
                    }
                    Intrinsics.checkNotNull(num);
                    cutVideoView.setRotate(num.intValue());
                }
                ((CutVideoView) VideoCutActivity.this._$_findCachedViewById(C4721R.C4726id.videoView)).playUrl(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((CutVideoView) _$_findCachedViewById(C4721R.C4726id.videoView)).setLoopPlay(false);
        ((CutVideoView) _$_findCachedViewById(C4721R.C4726id.videoView)).onVideoReset();
        ((CutVideoView) _$_findCachedViewById(C4721R.C4726id.videoView)).release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void videoSeekTo(long j) {
        CutVideoView cutVideoView = (CutVideoView) _$_findCachedViewById(C4721R.C4726id.videoView);
        if (j == 0) {
            j = 100;
        }
        cutVideoView.seekTo(j);
    }
}
