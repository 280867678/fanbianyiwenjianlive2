package com.one.tomato.mvp.p080ui.download.view;

import android.content.Context;
import android.content.Intent;
import android.support.constraint.ConstraintLayout;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.entity.p079db.VideoDownload;
import com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity;
import com.one.tomato.mvp.p080ui.download.adapter.VideoDownloadAdapter;
import com.one.tomato.mvp.p080ui.download.impl.IDownloadContact$IDownloadView;
import com.one.tomato.mvp.p080ui.download.presenter.DownloadPresenter;
import com.one.tomato.mvp.p080ui.download.video.VideoDownloadController;
import com.one.tomato.mvp.p080ui.download.video.VideoDownloadView;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.thirdpart.m3u8.download.M3U8DownloadManager;
import com.one.tomato.thirdpart.m3u8.download.entity.M3U8Task;
import com.one.tomato.thirdpart.m3u8.download.listener.IM3U8DownloadListener;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.LogUtil;
import com.one.tomato.utils.ToastUtil;
import com.one.tomato.utils.ViewUtil;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.download.view.VideoDownloadActivity */
/* compiled from: VideoDownloadActivity.kt */
public final class VideoDownloadActivity extends MvpBaseRecyclerViewActivity<IDownloadContact$IDownloadView, DownloadPresenter, VideoDownloadAdapter, VideoDownload> implements IDownloadContact$IDownloadView {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private IM3U8DownloadListener iM3U8DownloadListener = new VideoDownloadActivity$iM3U8DownloadListener$1(this);
    private VideoDownloadController videoController;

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

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public int createLayoutView() {
        return R.layout.activity_video_download;
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void loadMore() {
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void onEmptyRefresh(View view, int i) {
        Intrinsics.checkParameterIsNotNull(view, "view");
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void refresh() {
    }

    public static final /* synthetic */ DownloadPresenter access$getMPresenter$p(VideoDownloadActivity videoDownloadActivity) {
        return (DownloadPresenter) videoDownloadActivity.getMPresenter();
    }

    /* renamed from: com.one.tomato.mvp.ui.download.view.VideoDownloadActivity$Companion */
    /* compiled from: VideoDownloadActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startActivity(Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent();
            intent.setClass(context, VideoDownloadActivity.class);
            context.startActivity(intent);
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public DownloadPresenter createPresenter() {
        return new DownloadPresenter();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity, com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        super.initView();
        initTitleBar();
        TextView titleTV = getTitleTV();
        if (titleTV != null) {
            titleTV.setText(R.string.common_download_offline);
        }
        TextView rightTV = getRightTV();
        if (rightTV != null) {
            rightTV.setText(R.string.common_cancel);
        }
        TextView rightTV2 = getRightTV();
        if (rightTV2 != null) {
            rightTV2.setTextColor(getResources().getColor(R.color.tip_color));
        }
        ImageView rightIV = getRightIV();
        if (rightIV != null) {
            rightIV.setImageResource(R.drawable.icon_clear_history);
        }
        TextView rightTV3 = getRightTV();
        if (rightTV3 != null) {
            rightTV3.setOnClickListener(new VideoDownloadActivity$initView$1(this));
        }
        ImageView rightIV2 = getRightIV();
        if (rightIV2 != null) {
            rightIV2.setOnClickListener(new VideoDownloadActivity$initView$2(this));
        }
        ((TextView) _$_findCachedViewById(R$id.tv_is_select)).setOnClickListener(new VideoDownloadActivity$initView$3(this));
        ((TextView) _$_findCachedViewById(R$id.tv_delete)).setOnClickListener(new VideoDownloadActivity$initView$4(this));
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        VideoDownloadAdapter videoDownloadAdapter = (VideoDownloadAdapter) getAdapter();
        if (videoDownloadAdapter != null) {
            videoDownloadAdapter.setEmptyViewState(0, null);
        }
        DownloadPresenter downloadPresenter = (DownloadPresenter) getMPresenter();
        if (downloadPresenter != null) {
            downloadPresenter.findDataFromDB();
        }
    }

    @Override // com.one.tomato.mvp.base.view.IBaseView
    public void onError(String str) {
        VideoDownloadAdapter videoDownloadAdapter = (VideoDownloadAdapter) getAdapter();
        if (videoDownloadAdapter != null) {
            videoDownloadAdapter.setEmptyViewState(2, null);
        }
        switchViewWithNoData();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public VideoDownloadAdapter createAdapter() {
        Context mContext = getMContext();
        if (mContext != null) {
            return new VideoDownloadAdapter(mContext, getRecyclerView());
        }
        Intrinsics.throwNpe();
        throw null;
    }

    @Override // com.one.tomato.mvp.p080ui.download.impl.IDownloadContact$IDownloadView
    public void setDataFromDB(ArrayList<VideoDownload> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            VideoDownloadAdapter videoDownloadAdapter = (VideoDownloadAdapter) getAdapter();
            if (videoDownloadAdapter != null) {
                videoDownloadAdapter.setEmptyViewState(2, null);
            }
            switchViewWithNoData();
            return;
        }
        VideoDownloadAdapter videoDownloadAdapter2 = (VideoDownloadAdapter) getAdapter();
        if (videoDownloadAdapter2 != null) {
            videoDownloadAdapter2.setNewData(arrayList);
        }
        VideoDownloadAdapter videoDownloadAdapter3 = (VideoDownloadAdapter) getAdapter();
        if (videoDownloadAdapter3 != null) {
            videoDownloadAdapter3.setEnableLoadMore(false);
        }
        VideoDownloadAdapter videoDownloadAdapter4 = (VideoDownloadAdapter) getAdapter();
        if (videoDownloadAdapter4 != null) {
            videoDownloadAdapter4.loadMoreEnd();
        }
        TextView rightTV = getRightTV();
        if (rightTV != null) {
            rightTV.setVisibility(8);
        }
        ImageView rightIV = getRightIV();
        if (rightIV != null) {
            rightIV.setVisibility(0);
        }
        initPlayer();
        M3U8DownloadManager.getInstance().downloadQueue(arrayList);
        M3U8DownloadManager.getInstance().setIM3U8DownloadListener(this.iM3U8DownloadListener);
        DownloadPresenter downloadPresenter = (DownloadPresenter) getMPresenter();
        if (downloadPresenter != null) {
            downloadPresenter.findCachedSize();
        }
    }

    @Override // com.one.tomato.mvp.p080ui.download.impl.IDownloadContact$IDownloadView
    public void setCachedSize(String[] strArr) {
        TextView textView;
        Intrinsics.checkParameterIsNotNull(strArr, "array");
        ConstraintLayout constraintLayout = (ConstraintLayout) _$_findCachedViewById(R$id.cl_action);
        if ((constraintLayout == null || constraintLayout.getVisibility() != 0) && (textView = (TextView) _$_findCachedViewById(R$id.tv_space)) != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R$id.tv_space);
        if (textView2 != null) {
            ViewUtil.initTextViewWithSpannableString(textView2, new String[]{AppUtil.getString(R.string.video_down_size_used), strArr[0], AppUtil.getString(R.string.video_down_size_free), strArr[1]}, new String[]{String.valueOf(getResources().getColor(R.color.text_light)), String.valueOf(getResources().getColor(R.color.colorAccent)), String.valueOf(getResources().getColor(R.color.text_light)), String.valueOf(getResources().getColor(R.color.colorAccent))}, new String[]{"12", "12", "12", "12"});
        } else {
            Intrinsics.throwNpe();
            throw null;
        }
    }

    /* access modifiers changed from: private */
    public final void clickRightIv() {
        VideoDownloadAdapter videoDownloadAdapter = (VideoDownloadAdapter) getAdapter();
        if (videoDownloadAdapter != null) {
            videoDownloadAdapter.setModel(1);
        }
        VideoDownloadAdapter videoDownloadAdapter2 = (VideoDownloadAdapter) getAdapter();
        if (videoDownloadAdapter2 != null) {
            videoDownloadAdapter2.notifyDataSetChanged();
        }
        switchViewWithSelect();
    }

    /* access modifiers changed from: private */
    public final void clickRightTv() {
        VideoDownloadAdapter videoDownloadAdapter = (VideoDownloadAdapter) getAdapter();
        if (videoDownloadAdapter != null) {
            videoDownloadAdapter.setModel(0);
        }
        VideoDownloadAdapter videoDownloadAdapter2 = (VideoDownloadAdapter) getAdapter();
        if (videoDownloadAdapter2 != null) {
            videoDownloadAdapter2.clearSelect();
        }
        switchViewWithDefault();
    }

    /* access modifiers changed from: private */
    public final void clickSelectTv() {
        VideoDownloadAdapter videoDownloadAdapter = (VideoDownloadAdapter) getAdapter();
        if (videoDownloadAdapter == null || videoDownloadAdapter.getModel() != 2) {
            VideoDownloadAdapter videoDownloadAdapter2 = (VideoDownloadAdapter) getAdapter();
            if (videoDownloadAdapter2 != null) {
                videoDownloadAdapter2.setModel(2);
            }
            VideoDownloadAdapter videoDownloadAdapter3 = (VideoDownloadAdapter) getAdapter();
            if (videoDownloadAdapter3 != null) {
                videoDownloadAdapter3.allSelect();
            }
            switchSelectTV(true);
            return;
        }
        VideoDownloadAdapter videoDownloadAdapter4 = (VideoDownloadAdapter) getAdapter();
        if (videoDownloadAdapter4 != null) {
            videoDownloadAdapter4.setModel(1);
        }
        VideoDownloadAdapter videoDownloadAdapter5 = (VideoDownloadAdapter) getAdapter();
        if (videoDownloadAdapter5 != null) {
            videoDownloadAdapter5.clearSelect();
        }
        switchSelectTV(false);
    }

    /* access modifiers changed from: private */
    public final void clickDeleteTv() {
        List data;
        List data2;
        ArrayList<VideoDownload> selectList;
        VideoDownloadAdapter videoDownloadAdapter = (VideoDownloadAdapter) getAdapter();
        ArrayList<VideoDownload> selectList2 = videoDownloadAdapter != null ? videoDownloadAdapter.getSelectList() : null;
        if (selectList2 == null || selectList2.size() != 0) {
            ArrayList arrayList = new ArrayList();
            if (selectList2 != null) {
                arrayList.addAll(selectList2);
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    VideoDownload videoDownload = (VideoDownload) it.next();
                    VideoDownloadAdapter videoDownloadAdapter2 = (VideoDownloadAdapter) getAdapter();
                    if (!(videoDownloadAdapter2 == null || (selectList = videoDownloadAdapter2.getSelectList()) == null)) {
                        selectList.remove(videoDownload);
                    }
                    VideoDownloadAdapter videoDownloadAdapter3 = (VideoDownloadAdapter) getAdapter();
                    Integer valueOf = (videoDownloadAdapter3 == null || (data2 = videoDownloadAdapter3.getData()) == null) ? null : Integer.valueOf(data2.indexOf(videoDownload));
                    VideoDownloadAdapter videoDownloadAdapter4 = (VideoDownloadAdapter) getAdapter();
                    if (videoDownloadAdapter4 != null) {
                        if (valueOf != null) {
                            videoDownloadAdapter4.remove(valueOf.intValue());
                        } else {
                            Intrinsics.throwNpe();
                            throw null;
                        }
                    }
                    Intrinsics.checkExpressionValueIsNotNull(videoDownload, "item");
                    arrayList2.add(videoDownload.getUrl());
                }
                M3U8DownloadManager.getInstance().cancelAndDelete(arrayList2);
                ToastUtil.showCenterToast(AppUtil.getString(R.string.video_delete_success_size, Integer.valueOf(arrayList2.size())));
                VideoDownloadAdapter videoDownloadAdapter5 = (VideoDownloadAdapter) getAdapter();
                if (videoDownloadAdapter5 != null) {
                    videoDownloadAdapter5.setModel(0);
                }
                VideoDownloadAdapter videoDownloadAdapter6 = (VideoDownloadAdapter) getAdapter();
                if (videoDownloadAdapter6 == null || (data = videoDownloadAdapter6.getData()) == null || data.size() != 0) {
                    VideoDownloadAdapter videoDownloadAdapter7 = (VideoDownloadAdapter) getAdapter();
                    if (videoDownloadAdapter7 != null) {
                        videoDownloadAdapter7.notifyDataSetChanged();
                    }
                    switchViewWithDefault();
                } else {
                    VideoDownloadAdapter videoDownloadAdapter8 = (VideoDownloadAdapter) getAdapter();
                    if (videoDownloadAdapter8 != null) {
                        videoDownloadAdapter8.setEmptyViewState(2, null);
                    }
                    switchViewWithNoData();
                }
                DownloadPresenter downloadPresenter = (DownloadPresenter) getMPresenter();
                if (downloadPresenter != null) {
                    downloadPresenter.findCachedSize();
                    return;
                }
                return;
            }
            Intrinsics.throwNpe();
            throw null;
        }
        ToastUtil.showCenterToast((int) R.string.video_delete_un_check);
    }

    public final void switchSelectTV(boolean z) {
        if (z) {
            TextView textView = (TextView) _$_findCachedViewById(R$id.tv_is_select);
            if (textView != null) {
                textView.setText(AppUtil.getString(R.string.common_cancel_select_all));
                return;
            }
            return;
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R$id.tv_is_select);
        if (textView2 != null) {
            textView2.setText(AppUtil.getString(R.string.common_select_all));
        }
    }

    private final void switchViewWithNoData() {
        TextView rightTV = getRightTV();
        if (rightTV != null) {
            rightTV.setVisibility(8);
        }
        ImageView rightIV = getRightIV();
        if (rightIV != null) {
            rightIV.setVisibility(8);
        }
        TextView textView = (TextView) _$_findCachedViewById(R$id.tv_space);
        if (textView != null) {
            textView.setVisibility(8);
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) _$_findCachedViewById(R$id.cl_action);
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
    }

    private final void switchViewWithDefault() {
        ImageView rightIV = getRightIV();
        if (rightIV != null) {
            rightIV.setVisibility(0);
        }
        TextView rightTV = getRightTV();
        if (rightTV != null) {
            rightTV.setVisibility(8);
        }
        TextView textView = (TextView) _$_findCachedViewById(R$id.tv_space);
        if (textView != null) {
            textView.setVisibility(0);
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) _$_findCachedViewById(R$id.cl_action);
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
    }

    private final void switchViewWithSelect() {
        ImageView rightIV = getRightIV();
        if (rightIV != null) {
            rightIV.setVisibility(8);
        }
        TextView rightTV = getRightTV();
        if (rightTV != null) {
            rightTV.setVisibility(0);
        }
        TextView textView = (TextView) _$_findCachedViewById(R$id.tv_space);
        if (textView != null) {
            textView.setVisibility(8);
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) _$_findCachedViewById(R$id.cl_action);
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
    }

    public final void notifyDataChanged(M3U8Task m3U8Task) {
        List data;
        Integer num = null;
        VideoDownload singleVideoBeanFormFile = M3U8DownloadManager.getInstance().getSingleVideoBeanFormFile(m3U8Task != null ? m3U8Task.getUrl() : null);
        if (singleVideoBeanFormFile == null) {
            return;
        }
        if (m3U8Task != null) {
            singleVideoBeanFormFile.setState(m3U8Task.getState());
            singleVideoBeanFormFile.setSpeed(m3U8Task.getSpeed());
            singleVideoBeanFormFile.setProgress(m3U8Task.getProgress());
            singleVideoBeanFormFile.setSize(m3U8Task.getFormatTotalSize());
            VideoDownloadAdapter videoDownloadAdapter = (VideoDownloadAdapter) getAdapter();
            if (!(videoDownloadAdapter == null || (data = videoDownloadAdapter.getData()) == null)) {
                num = Integer.valueOf(data.indexOf(singleVideoBeanFormFile));
            }
            if (num != null) {
                num.intValue();
                VideoDownloadAdapter videoDownloadAdapter2 = (VideoDownloadAdapter) getAdapter();
                if (videoDownloadAdapter2 != null) {
                    videoDownloadAdapter2.setData(num.intValue(), singleVideoBeanFormFile);
                    return;
                }
                return;
            }
            return;
        }
        Intrinsics.throwNpe();
        throw null;
    }

    private final void initPlayer() {
        Context mContext = getMContext();
        if (mContext != null) {
            this.videoController = new VideoDownloadController(mContext);
            VideoDownloadController videoDownloadController = this.videoController;
            if (videoDownloadController != null) {
                videoDownloadController.showTitle();
            }
            ((VideoDownloadView) _$_findCachedViewById(R$id.ijkVideoView)).setVideoController(this.videoController);
            return;
        }
        Intrinsics.throwNpe();
        throw null;
    }

    public final void startPlay(VideoDownload videoDownload) {
        if (!isDestroyed() && ((VideoDownloadView) _$_findCachedViewById(R$id.ijkVideoView)) != null) {
            onVideoRelease();
            VideoDownloadView videoDownloadView = (VideoDownloadView) _$_findCachedViewById(R$id.ijkVideoView);
            Intrinsics.checkExpressionValueIsNotNull(videoDownloadView, "ijkVideoView");
            videoDownloadView.setVisibility(0);
            StringBuilder sb = new StringBuilder();
            DomainServer instance = DomainServer.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(instance, "DomainServer.getInstance()");
            sb.append(instance.getTtViewVideoView2());
            String str = null;
            sb.append(videoDownload != null ? videoDownload.getUrl() : null);
            String sb2 = sb.toString();
            LogUtil.m2058e("播放的视频Url：" + sb2);
            ((VideoDownloadView) _$_findCachedViewById(R$id.ijkVideoView)).setUrl(sb2);
            ((VideoDownloadView) _$_findCachedViewById(R$id.ijkVideoView)).setOffline(true);
            VideoDownloadController videoDownloadController = this.videoController;
            if (videoDownloadController != null) {
                if (videoDownload != null) {
                    str = videoDownload.getTitle();
                }
                videoDownloadController.setTitle(str);
            }
            ((VideoDownloadView) _$_findCachedViewById(R$id.ijkVideoView)).start();
        }
    }

    private final void onVideoResume() {
        if (((VideoDownloadView) _$_findCachedViewById(R$id.ijkVideoView)) != null) {
            VideoDownloadView videoDownloadView = (VideoDownloadView) _$_findCachedViewById(R$id.ijkVideoView);
            Intrinsics.checkExpressionValueIsNotNull(videoDownloadView, "ijkVideoView");
            if (videoDownloadView.getVisibility() == 0) {
                ((VideoDownloadView) _$_findCachedViewById(R$id.ijkVideoView)).resume();
            }
        }
    }

    private final void onVideoPause() {
        if (((VideoDownloadView) _$_findCachedViewById(R$id.ijkVideoView)) != null) {
            VideoDownloadView videoDownloadView = (VideoDownloadView) _$_findCachedViewById(R$id.ijkVideoView);
            Intrinsics.checkExpressionValueIsNotNull(videoDownloadView, "ijkVideoView");
            if (videoDownloadView.getVisibility() == 0) {
                ((VideoDownloadView) _$_findCachedViewById(R$id.ijkVideoView)).pause();
            }
        }
    }

    private final void onVideoRelease() {
        if (((VideoDownloadView) _$_findCachedViewById(R$id.ijkVideoView)) != null) {
            ((VideoDownloadView) _$_findCachedViewById(R$id.ijkVideoView)).release();
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onResume() {
        super.onResume();
        onVideoResume();
    }

    /* access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onPause() {
        super.onPause();
        onVideoPause();
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onDestroy() {
        super.onDestroy();
        onVideoRelease();
        M3U8DownloadManager.getInstance().setIM3U8DownloadListener(null);
    }

    @Override // android.support.p002v4.app.FragmentActivity
    public void onBackPressed() {
        if (((VideoDownloadView) _$_findCachedViewById(R$id.ijkVideoView)) != null && ((VideoDownloadView) _$_findCachedViewById(R$id.ijkVideoView)).onBackPressed()) {
            VideoDownloadView videoDownloadView = (VideoDownloadView) _$_findCachedViewById(R$id.ijkVideoView);
            Intrinsics.checkExpressionValueIsNotNull(videoDownloadView, "ijkVideoView");
            if (videoDownloadView.getVisibility() == 0) {
                return;
            }
        }
        if (((VideoDownloadView) _$_findCachedViewById(R$id.ijkVideoView)) != null) {
            VideoDownloadView videoDownloadView2 = (VideoDownloadView) _$_findCachedViewById(R$id.ijkVideoView);
            Intrinsics.checkExpressionValueIsNotNull(videoDownloadView2, "ijkVideoView");
            if (videoDownloadView2.getVisibility() == 0) {
                VideoDownloadView videoDownloadView3 = (VideoDownloadView) _$_findCachedViewById(R$id.ijkVideoView);
                Intrinsics.checkExpressionValueIsNotNull(videoDownloadView3, "ijkVideoView");
                videoDownloadView3.setVisibility(8);
                onVideoRelease();
                return;
            }
        }
        super.onBackPressed();
    }
}
