package com.seven.movie.lvideo.mvp.ui.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.FileUtils;
import com.ffmpeg.util.ConcatVideo;
import com.ffmpeg.util.entity.VideoInfo;
import com.ffmpeg.util.entity.VideoSet;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.utils.FileUtil;
import com.seven.movie.commonres.utils.VideoPathUtils;
import com.seven.movie.commonres.utils.data.UploadInfoUtils;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.lvideo.bean.TranscodeBean;
import com.seven.movie.commonservice.lvideo.bean.UploadInfoConfig;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerVideoCutComponent;
import com.seven.movie.lvideo.di.module.VideoCutModule;
import com.seven.movie.lvideo.mvp.contract.VideoCutContract$View;
import com.seven.movie.lvideo.mvp.mgr.LVideoPlayerManager;
import com.seven.movie.lvideo.mvp.model.data.VideoPicManager;
import com.seven.movie.lvideo.mvp.presenter.VideoCutPresenter;
import com.seven.movie.lvideo.mvp.view.CutVideoView;
import com.seven.movie.lvideo.mvp.view.rangeseek.FrameExtractor;
import com.seven.movie.lvideo.mvp.view.rangeseek.RangeSeekBar;
import com.seven.movie.lvideo.mvp.view.rangeseek.RangeSeekBar.OnRangeChangeListener;
import com.seven.movie.lvideo.mvp.view.rangeseek.VideoThumbnailAdapter;
import com.video.editor.VideoHandler;
import java.io.File;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0014H\u0002J\u0010\u0010\u0018\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0014J\b\u0010\u0019\u001a\u00020\u000fH\u0014J\b\u0010\u001a\u001a\u00020\u0016H\u0002J\b\u0010\u001b\u001a\u00020\u0016H\u0002J\b\u0010\u001c\u001a\u00020\u0016H\u0002J\b\u0010\u001d\u001a\u00020\u0016H\u0014J\u0012\u0010\u001e\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u0014H\u0002J\b\u0010 \u001a\u00020\u0016H\u0014J\b\u0010!\u001a\u00020\u0016H\u0016J\b\u0010\"\u001a\u00020\u0016H\u0002J\b\u0010#\u001a\u00020\u0016H\u0002J\b\u0010$\u001a\u00020\u0016H\u0014J\u0010\u0010%\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J \u0010&\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u000fH\u0016J*\u0010)\u001a\u00020\u00162\b\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u000fH\u0016J\u0010\u0010-\u001a\u00020\u00162\u0006\u0010.\u001a\u00020\u0007H\u0002J\u0010\u0010/\u001a\u00020\u00162\u0006\u0010.\u001a\u00020\u0007H\u0002J\u0012\u00100\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u00101\u001a\u00020\u00162\u0006\u00102\u001a\u000203H\u0016J\u0010\u00104\u001a\u00020\u00162\u0006\u00105\u001a\u000206H\u0002J\u0010\u00107\u001a\u00020\u00162\u0006\u00108\u001a\u00020\u0007H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/seven/movie/lvideo/mvp/ui/activity/VideoCutActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/lvideo/mvp/presenter/VideoCutPresenter;", "Lcom/seven/movie/lvideo/mvp/contract/VideoCutContract$View;", "Lcom/seven/movie/lvideo/mvp/view/rangeseek/RangeSeekBar$OnRangeChangeListener;", "()V", "mEndTime", "", "mFrameExtractor", "Lcom/seven/movie/lvideo/mvp/view/rangeseek/FrameExtractor;", "mStartTime", "mThumbnailAdapter", "Lcom/seven/movie/lvideo/mvp/view/rangeseek/VideoThumbnailAdapter;", "mTotalTime", "type", "", "videoInfo", "Lcom/ffmpeg/util/entity/VideoInfo;", "videoTime", "videoUrl", "", "concatVideo", "", "moviePath", "cutNormalVideo", "getLayoutId", "initNewLoading", "initRangeSeekBarListener", "initRecyclerview", "initTitleBarView", "initVideoView", "url", "initWidget", "killMyself", "noCutVideo", "onClipMp4", "onDestroy", "onKeyDown", "onKeyUp", "lThumbIndex", "rThumbIndex1", "onRangeChange", "rangeSeekBar", "Lcom/seven/movie/lvideo/mvp/view/rangeseek/RangeSeekBar;", "rThumbIndex", "setCompleteBtn", "time", "setCutTime", "setVideoUrl", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showCompleteBtn", "enable", "", "videoSeekTo", "position", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/little_video/VideoCutActivity")
public final class VideoCutActivity extends HLWBaseActivity<VideoCutPresenter> implements VideoCutContract$View, OnRangeChangeListener {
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerVideoCutComponent.builder().appComponent(appComponent).videoCutModule(new VideoCutModule(this)).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_video_cut;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    protected void initWidget() {
        LVideoPlayerManager.getInstance().onRelease();
        initRecyclerview();
        initRangeSeekBarListener();
        initNewLoading();
        ((ImageView) _$_findCachedViewById(R.id.ivBack)).setOnClickListener(new VideoCutActivity$initWidget$1(this));
    }

    public void killMyself() {
        finish();
    }

    private final void initRecyclerview() {
        this.mFrameExtractor = new FrameExtractor();
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rlList);
        String str = "rlList";
        Intrinsics.checkNotNullExpressionValue(recyclerView, str);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 0, false));
        this.mThumbnailAdapter = new VideoThumbnailAdapter(this, this.mFrameExtractor);
        recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rlList);
        Intrinsics.checkNotNullExpressionValue(recyclerView, str);
        recyclerView.setAdapter(this.mThumbnailAdapter);
        ((RangeSeekBar) _$_findCachedViewById(R.id.rsbVideo)).setOnRangeChangeListener(this);
    }

    private final void initNewLoading() {
        this.mLoadingDialog = new LoadingDialog(this, 2);
        this.mLoadingDialog.setText("视频处理中...");
    }

    private final void initVideoView(String str) {
        concatVideo(str);
    }

    private final void initRangeSeekBarListener() {
        ((RangeSeekBar) _$_findCachedViewById(R.id.rsbVideo)).setOnRangeChangeListener(this);
        ((TextView) _$_findCachedViewById(R.id.tvComplete)).setOnClickListener(new VideoCutActivity$initRangeSeekBarListener$1(this));
        ((CutVideoView) _$_findCachedViewById(R.id.videoView)).setGSYVideoProgressListener(new VideoCutActivity$initRangeSeekBarListener$2(this));
    }

    public void onKeyDown(int i) {
        ((CutVideoView) _$_findCachedViewById(R.id.videoView)).onVideoPause();
    }

    public void onKeyUp(int i, int i2, int i3) {
        videoSeekTo(this.mStartTime);
    }

    public void onRangeChange(@Nullable RangeSeekBar rangeSeekBar, int i, int i2, int i3) {
        rangeSeekBar = (float) i2;
        i2 = (float) 100;
        rangeSeekBar /= i2;
        long j = this.mTotalTime;
        this.mStartTime = (long) (rangeSeekBar * ((float) j));
        this.mEndTime = (long) ((((float) i3) / i2) * ((float) j));
        i2 = (this.mEndTime - this.mStartTime) / ((long) 1000);
        setCompleteBtn(i2);
        setCutTime(i2);
        if (i == 1) {
            videoSeekTo(this.mStartTime);
        } else if (i == 2) {
            videoSeekTo(this.mEndTime);
        }
    }

    public void setVideoUrl(@Nullable String str) {
        this.videoUrl = str;
        this.mTotalTime = VideoPicManager.getInstance().getTotalDuration(str);
        this.mEndTime = this.mTotalTime;
        FrameExtractor frameExtractor = this.mFrameExtractor;
        Intrinsics.checkNotNull(frameExtractor);
        frameExtractor.setDataSource(str);
        frameExtractor = this.mFrameExtractor;
        Intrinsics.checkNotNull(frameExtractor);
        this.videoTime = frameExtractor.getVideoDuration();
        VideoThumbnailAdapter videoThumbnailAdapter = this.mThumbnailAdapter;
        if (videoThumbnailAdapter != null) {
            videoThumbnailAdapter.fetchDuration();
        }
        initVideoView(str);
        long j = (long) 1000;
        setCompleteBtn(this.mTotalTime / j);
        setCutTime(this.mTotalTime / j);
    }

    private final void setCompleteBtn(long j) {
        UploadInfoConfig uploadConfig = UploadInfoUtils.getUploadConfig();
        Intrinsics.checkNotNullExpressionValue(uploadConfig, "UploadInfoUtils.getUploadConfig()");
        showCompleteBtn(j <= ((long) uploadConfig.getMaxDuration()) ? 1 : null);
    }

    private final void setCutTime(long j) {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvCutTime);
        Intrinsics.checkNotNullExpressionValue(textView, "tvCutTime");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("已选取 ");
        stringBuilder.append(j);
        stringBuilder.append("s / ");
        j = UploadInfoUtils.getUploadConfig();
        Intrinsics.checkNotNullExpressionValue(j, "UploadInfoUtils.getUploadConfig()");
        stringBuilder.append(j.getLongMaxDuration());
        stringBuilder.append("s");
        textView.setText(stringBuilder.toString());
    }

    private final void showCompleteBtn(boolean z) {
        ((TextView) _$_findCachedViewById(R.id.tvComplete)).setTextColor(ContextCompat.getColor(this, z ? R.color.text_title : R.color.public_white));
        ((TextView) _$_findCachedViewById(R.id.tvComplete)).setBackgroundResource(z ? R.drawable.tv_complete_bg : R.drawable.tv_complete_unselect_bg);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvComplete);
        Intrinsics.checkNotNullExpressionValue(textView, "tvComplete");
        textView.setEnabled(z);
    }

    private final void onClipMp4() {
        String str = this.videoUrl;
        String str2 = null;
        if (str != null) {
            Integer valueOf;
            if (str != null) {
                valueOf = Integer.valueOf(StringsKt.lastIndexOf$default(str, ".", 0, false, 6, null));
            }
            Intrinsics.checkNotNull(valueOf);
            int intValue = valueOf.intValue();
            if (str != null) {
                str2 = str.substring(intValue);
                Intrinsics.checkNotNullExpressionValue(str2, "(this as java.lang.String).substring(startIndex)");
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(VideoPathUtils.getVideoOrImageName(this.videoUrl));
        if (str2 == null) {
            str2 = ".mp4";
        }
        stringBuilder.append(str2);
        String stringBuilder2 = stringBuilder.toString();
        VideoHandler videoHandler = new VideoHandler();
        this.mLoadingDialog.showDialog();
        long j = (long) 1000;
        videoHandler.clipShotMp4(this.videoUrl, stringBuilder2, this.mStartTime / j, this.mEndTime / j, new VideoCutActivity$onClipMp4$1(this));
    }

    private final void noCutVideo() {
        String str = this.videoUrl;
        String str2 = null;
        if (str != null) {
            Integer valueOf;
            if (str != null) {
                valueOf = Integer.valueOf(StringsKt.lastIndexOf$default(str, ".", 0, false, 6, null));
            }
            Intrinsics.checkNotNull(valueOf);
            int intValue = valueOf.intValue();
            if (str != null) {
                str2 = str.substring(intValue);
                Intrinsics.checkNotNullExpressionValue(str2, "(this as java.lang.String).substring(startIndex)");
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(VideoPathUtils.getVideoOrImageName(this.videoUrl));
        if (str2 == null) {
            str2 = ".mp4";
        }
        stringBuilder.append(str2);
        str2 = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(new File(this.videoUrl).getParent());
        stringBuilder.append("/");
        stringBuilder.append(str2);
        str2 = stringBuilder.toString();
        FileUtils.copyFile(this.videoUrl, str2);
        cutNormalVideo(str2);
    }

    public final void cutNormalVideo(@Nullable String str) {
        UploadInfoConfig uploadConfig;
        String str2 = "M";
        String str3 = "UploadInfoUtils.getUploadConfig()";
        if (this.type == 2) {
            long fileSize = FileUtil.getFileSize(str);
            uploadConfig = UploadInfoUtils.getUploadConfig();
            Intrinsics.checkNotNullExpressionValue(uploadConfig, str3);
            if (fileSize > ((long) (uploadConfig.getMaxSize() * 1048576))) {
                str = new StringBuilder();
                str.append("短视频大小不能大于");
                uploadConfig = UploadInfoUtils.getUploadConfig();
                Intrinsics.checkNotNullExpressionValue(uploadConfig, str3);
                str.append(uploadConfig.getMaxSize());
                str.append(str2);
                showMessage(str.toString());
                return;
            }
        }
        if (this.type == 1) {
            long fileSize2 = FileUtil.getFileSize(str);
            uploadConfig = UploadInfoUtils.getUploadConfig();
            Intrinsics.checkNotNullExpressionValue(uploadConfig, str3);
            if (fileSize2 > ((long) (uploadConfig.getLongMaxSize() * 1048576))) {
                str = new StringBuilder();
                str.append("长视频大小不能大于");
                uploadConfig = UploadInfoUtils.getUploadConfig();
                Intrinsics.checkNotNullExpressionValue(uploadConfig, str3);
                str.append(uploadConfig.getLongMaxSize());
                str.append(str2);
                showMessage(str.toString());
                return;
            }
        }
        VideoInfo videoInfo = this.videoInfo;
        Object obj = null;
        CharSequence codec = videoInfo != null ? videoInfo.getCodec() : null;
        TranscodeBean transcodeBean = new TranscodeBean();
        transcodeBean.setType(this.type);
        VideoInfo videoInfo2 = this.videoInfo;
        Integer valueOf = videoInfo2 != null ? Integer.valueOf(videoInfo2.getRotate()) : null;
        Intrinsics.checkNotNull(valueOf);
        transcodeBean.setRotate(valueOf.intValue());
        transcodeBean.setMoviePath(str);
        if (codec != null) {
            if (codec != null) {
                str = StringsKt.trim(codec).toString();
                if (str != null) {
                    if (str != null) {
                        obj = str.toLowerCase();
                        Intrinsics.checkNotNullExpressionValue(obj, "(this as java.lang.String).toLowerCase()");
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                }
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
        }
        transcodeBean.setTranscode(Intrinsics.areEqual("h264", obj) ^ 1);
        EventBus.getDefault().post(transcodeBean, EventBusHub.CUT_VIDEO);
    }

    private final void concatVideo(String str) {
        VideoSet videoSet = new VideoSet();
        videoSet.setMainVideoPath(str);
        new ConcatVideo(videoSet).getVideoInfo(new VideoCutActivity$concatVideo$1(this, str));
    }

    protected void onDestroy() {
        super.onDestroy();
        ((CutVideoView) _$_findCachedViewById(R.id.videoView)).setLoopPlay(false);
        ((CutVideoView) _$_findCachedViewById(R.id.videoView)).onVideoReset();
        ((CutVideoView) _$_findCachedViewById(R.id.videoView)).release();
    }

    private final void videoSeekTo(long j) {
        CutVideoView cutVideoView = (CutVideoView) _$_findCachedViewById(R.id.videoView);
        if (j == 0) {
            j = 100;
        }
        cutVideoView.seekTo(j);
    }
}
