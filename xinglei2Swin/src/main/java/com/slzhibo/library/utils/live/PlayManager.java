package com.slzhibo.library.utils.live;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.slzhibo.library.R;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.ui.view.ijkplayer.IjkVideoView;
import com.slzhibo.library.ui.view.ijkplayer.IjkVideoView.OnPlayStateListener;
import com.slzhibo.library.ui.view.widget.RoundRelativeLayout;
import com.slzhibo.library.utils.AnimUtils;
import com.slzhibo.library.utils.LogManager;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.tomato.ijk.media.player.IMediaPlayer;
import com.tomato.ijk.media.player.IjkMediaPlayer;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class PlayManager {
    private static final int IJK_ERROR = -10000;
    private int currentPlayIndex = 0;
    private AtomicInteger ijkOnErrorCount = new AtomicInteger(0);
    private AtomicBoolean ijkOnPlaySuccessFlag = new AtomicBoolean(false);
    private boolean isFromRecyclerView;
    private ImageView ivCover;
    private OnPlayListener listener;
    private Context mContext;
    private RoundRelativeLayout mCurrentPlayView;
    private IjkVideoView mIjkplayerView;
    private OnPlayStateListener onPlayStateListener = new OnPlayStateListener() {
        public boolean onInfo(IMediaPlayer iMediaPlayer, int i, int i2) {
            iMediaPlayer = new StringBuilder();
            iMediaPlayer.append("ijk 拉流监听 :");
            iMediaPlayer.append(i);
            iMediaPlayer.append(",extra = ");
            iMediaPlayer.append(i2);
            LogManager.t(iMediaPlayer.toString());
            if (i == 3 || i == 10002) {
                PlayManager.this.ijkOnErrorCount.set(0);
                if (PlayManager.this.ijkOnPlaySuccessFlag.get() == null) {
                    PlayManager.this.showPlayerView();
                    if (!(PlayManager.this.isFromRecyclerView == null || PlayManager.this.ivCover == null)) {
                        AnimUtils.playHideAnimation(PlayManager.this.ivCover, 800);
                    }
                    if (PlayManager.this.listener != null) {
                        PlayManager.this.listener.onPlaySuccess();
                    }
                    PlayManager.this.ijkOnPlaySuccessFlag.set(true);
                }
            } else if (i == 701) {
                if (PlayManager.this.isFromRecyclerView != null) {
                    PlayManager.this.hidePlayerView();
                }
                if (PlayManager.this.listener != null) {
                    PlayManager.this.listener.onStartBuffering();
                }
            } else if (i == 702) {
                PlayManager.this.showPlayerView();
                if (!(PlayManager.this.isFromRecyclerView == null || PlayManager.this.ivCover == null)) {
                    AnimUtils.playHideAnimation(PlayManager.this.ivCover, 800);
                }
                if (PlayManager.this.listener != null) {
                    PlayManager.this.listener.onEndBuffering();
                }
            }
            return true;
        }

        public boolean onError(IMediaPlayer iMediaPlayer, int i, int i2) {
            iMediaPlayer = new StringBuilder();
            iMediaPlayer.append("ijk onError ===> what = ");
            iMediaPlayer.append(i);
            iMediaPlayer.append(",extra = ");
            iMediaPlayer.append(i2);
            LogManager.t(iMediaPlayer.toString());
            if (PlayManager.this.isFromRecyclerView == null || PlayManager.this.mIjkplayerView == null) {
                if (PlayManager.this.ijkOnErrorCount.get() > 3) {
                    if (PlayManager.this.listener != null) {
                        PlayManager.this.listener.onNetError();
                    }
                } else if (PlayManager.this.listener != null) {
                    PlayManager.this.listener.resetPlay();
                }
                PlayManager.this.ijkOnErrorCount.incrementAndGet();
                return true;
            }
            PlayManager.this.mIjkplayerView.release(false);
            return false;
        }
    };
    private int playPosition = -1;
    private RecyclerView recyclerView;
    private AtomicInteger slowCount = new AtomicInteger(0);
    private ArrayList<Integer> videoPositionList = new ArrayList();

    public interface OnPlayListener {
        void onEndBuffering();

        void onNetError();

        void onPlayError();

        void onPlaySuccess();

        void onScreenshot(Bitmap bitmap);

        void onStartBuffering();

        void resetPlay();
    }

    public PlayManager(Context context) {
        this.mContext = context;
    }

    public void initRoomPlayManager(ViewGroup viewGroup, String str) {
        this.isFromRecyclerView = false;
        if (viewGroup != null) {
            initIjkVideoView();
            viewGroup.addView(this.mIjkplayerView, 0, new LayoutParams(-1, -1));
            if (TextUtils.isEmpty(str) == null) {
                startPlayWithListener(str);
            }
        }
    }

    public void playVideoCallOut(ViewGroup viewGroup, String str) {
        this.isFromRecyclerView = false;
        if (viewGroup != null) {
            initIjkVideoView();
            this.mIjkplayerView.setVideoFitParent();
            viewGroup.addView(this.mIjkplayerView, 0, new LayoutParams(-1, -1));
            setLoop(true);
            setMute(true);
            startPlayWithListener(str);
        }
    }

    public void setLoop(boolean z) {
        IjkVideoView ijkVideoView = this.mIjkplayerView;
        if (ijkVideoView != null) {
            ijkVideoView.setLoop(z);
        }
    }

    public void setMute(boolean z) {
        IjkVideoView ijkVideoView = this.mIjkplayerView;
        if (ijkVideoView != null) {
            ijkVideoView.setMute(z);
        }
    }

    public void initRecyclerViewPlayManager(RecyclerView recyclerView) {
        this.recyclerView = recyclerView;
        this.isFromRecyclerView = true;
        initIjkVideoView();
    }

    private void initIjkVideoView() {
        Observable.just(Boolean.valueOf(true)).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new Consumer<Boolean>() {
            public void accept(Boolean bool) throws Exception {
                try {
                    IjkMediaPlayer.loadLibrariesOnce(null);
                    IjkMediaPlayer.native_profileBegin("libfqplayer.so");
                } catch (Boolean bool2) {
                    bool2.printStackTrace();
                }
            }
        });
        this.mIjkplayerView = new IjkVideoView(this.mContext);
        setUsingMediaCodec(SysConfigInfoManager.getInstance().isDecodingTypeHardware());
        this.mIjkplayerView.setUsingMediaCodecAutoRotate(true);
        if (!this.isFromRecyclerView) {
            setMute(false);
        }
    }

    public void setOnPlayListener(OnPlayListener onPlayListener) {
        this.listener = onPlayListener;
    }

    public OnPlayListener getListener() {
        return this.listener;
    }

    public void startPlayWithListener(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ijk rtmpUrl :");
        stringBuilder.append(str);
        LogManager.t(stringBuilder.toString());
        IjkVideoView ijkVideoView = this.mIjkplayerView;
        if (ijkVideoView != null) {
            ijkVideoView.setOnPlayStateListener(this.onPlayStateListener);
            this.mIjkplayerView.setVideoPath(str);
            this.mIjkplayerView.start();
        }
    }

    public void switchStream(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ijk rtmpUrl :");
        stringBuilder.append(str);
        LogManager.t(stringBuilder.toString());
        this.ijkOnPlaySuccessFlag.set(false);
        IjkVideoView ijkVideoView = this.mIjkplayerView;
        if (ijkVideoView != null) {
            if (ijkVideoView.getOnPlayStateListener() == null) {
                this.mIjkplayerView.setOnPlayStateListener(this.onPlayStateListener);
            }
            this.mIjkplayerView.switchStream(str);
        }
    }

    public void onScreenshot() {
        IjkVideoView ijkVideoView = this.mIjkplayerView;
        if (ijkVideoView != null) {
            OnPlayListener onPlayListener = this.listener;
            if (onPlayListener != null) {
                onPlayListener.onScreenshot(ijkVideoView.getShortcut());
            }
        }
    }

    public void resumePlay(boolean z) {
        IjkVideoView ijkVideoView = this.mIjkplayerView;
        if (ijkVideoView != null && z) {
            ijkVideoView.start();
        }
    }

    public void pausePlay() {
        IjkVideoView ijkVideoView = this.mIjkplayerView;
        if (ijkVideoView != null && ijkVideoView.isPlaying()) {
            this.mIjkplayerView.pause();
        }
    }

    public void stopPlayByLiveMode() {
        this.ijkOnPlaySuccessFlag.set(false);
        IjkVideoView ijkVideoView = this.mIjkplayerView;
        if (ijkVideoView != null) {
            ijkVideoView.stopPlayback();
        }
    }

    private void clearAnimationAndSetVisible(View view) {
        if (view != null) {
            if (view.getAnimation() != null) {
                view.getAnimation().setAnimationListener(null);
            }
            view.clearAnimation();
            view.setVisibility(0);
        }
    }

    public void stopPlayByRecyclerMode() {
        this.ijkOnPlaySuccessFlag.set(false);
        View view = this.ivCover;
        if (view != null) {
            clearAnimationAndSetVisible(view);
        }
        FrameLayout frameLayout = this.mIjkplayerView;
        if (frameLayout != null && this.isFromRecyclerView) {
            ViewParent parent = frameLayout.getParent();
            if (parent != null && (parent instanceof RelativeLayout)) {
                ((RelativeLayout) parent).removeView(this.mIjkplayerView);
                if (this.mIjkplayerView.isPlaying()) {
                    LogManager.t("stopPlayByRecyclerMode >>>release  ");
                    this.mIjkplayerView.stopPlayback();
                }
            }
        }
        this.listener = null;
        this.mCurrentPlayView = null;
        this.playPosition = -1;
    }

    public void onDestroyPlay() {
        if (this.isFromRecyclerView) {
            stopPlayByRecyclerMode();
        } else {
            releaseLivePlay();
        }
        if (this.mIjkplayerView != null) {
            Observable.just(Boolean.valueOf(true)).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new Consumer<Boolean>() {
                public void accept(Boolean bool) throws Exception {
                    try {
                        IjkMediaPlayer.native_profileEnd();
                    } catch (Boolean bool2) {
                        bool2.printStackTrace();
                    }
                }
            });
        }
    }

    private void hidePlayerView() {
        if (this.isFromRecyclerView) {
            View view = this.ivCover;
            if (view != null) {
                clearAnimationAndSetVisible(view);
            }
        }
        FrameLayout frameLayout = this.mIjkplayerView;
        if (frameLayout != null) {
            frameLayout.setVisibility(4);
        }
    }

    private void showPlayerView() {
        FrameLayout frameLayout = this.mIjkplayerView;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
    }

    public void releaseLivePlay() {
        stopPlayByLiveMode();
        this.listener = null;
    }

    public void onRecyclerViewResume() {
        View view = this.ivCover;
        if (view != null) {
            clearAnimationAndSetVisible(view);
        }
        refreshVideo();
    }

    public void onRecyclerViewPause() {
        stopPlayByRecyclerMode();
    }

    private void refreshVideo() {
        checkPlayVideo();
        playVideoByPosition();
    }

    public void onScrolled() {
        if (this.mCurrentPlayView != null) {
            ArrayList arrayList = this.videoPositionList;
            if (arrayList == null) {
                return;
            }
            if (!arrayList.isEmpty()) {
                if (!isPlayRange(getRecyclerViewAdapterChildView(getRecyclerViewAdapter(), ((Integer) this.videoPositionList.get(this.currentPlayIndex)).intValue()), this.recyclerView)) {
                    stopPlayByRecyclerMode();
                }
            }
        }
    }

    public void onScrollStateChanged() {
        if (this.mCurrentPlayView == null) {
            checkPlayVideo();
            playVideoByPosition();
        }
    }

    private boolean isPlayRange(View view, View view2) {
        if (view == null) {
            return false;
        }
        if (view2 == null) {
            return false;
        }
        view2 = view.getHeight();
        Rect rect = new Rect();
        view.getLocalVisibleRect(rect);
        if (rect.top == null && rect.bottom == view2) {
            return true;
        }
        return false;
    }

    private void checkPlayVideo() {
        int i = 0;
        this.currentPlayIndex = 0;
        this.videoPositionList.clear();
        BaseQuickAdapter recyclerViewAdapter = getRecyclerViewAdapter();
        if (recyclerViewAdapter != null) {
            int itemCount = recyclerViewAdapter.getItemCount();
            while (i < itemCount) {
                LiveEntity recyclerViewAdapterItem = getRecyclerViewAdapterItem(recyclerViewAdapter, i);
                if (recyclerViewAdapterItem != null) {
                    if (recyclerViewAdapterItem.isCoverPreview()) {
                        if (isPlayRange(getRecyclerViewAdapterChildView(recyclerViewAdapter, i), this.recyclerView) && i >= 0 && !this.videoPositionList.contains(Integer.valueOf(i))) {
                            this.videoPositionList.add(Integer.valueOf(i));
                        }
                    }
                }
                i++;
            }
            if (this.videoPositionList.size() > 1) {
                this.currentPlayIndex = NumberUtils.getIntRandom(this.videoPositionList.size());
            }
        }
    }

    private void playVideoByPosition() {
        ArrayList arrayList = this.videoPositionList;
        if (arrayList == null) {
            return;
        }
        if (!arrayList.isEmpty()) {
            playVideoByPosition(((Integer) this.videoPositionList.get(this.currentPlayIndex)).intValue());
        }
    }

    private BaseQuickAdapter getRecyclerViewAdapter() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            return null;
        }
        Adapter adapter = recyclerView.getAdapter();
        if (adapter instanceof BaseQuickAdapter) {
            return (BaseQuickAdapter) adapter;
        }
        return null;
    }

    private com.slzhibo.library.model.LiveEntity getRecyclerViewAdapterItem(com.slzhibo.library.utils.adapter.BaseQuickAdapter r3, int r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = this;
        r0 = 0;
        if (r3 != 0) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r1 = r3.getHeaderLayoutCount();	 Catch:{ Exception -> 0x0010 }
        r4 = r4 - r1;	 Catch:{ Exception -> 0x0010 }
        r3 = r3.getItem(r4);	 Catch:{ Exception -> 0x0010 }
        r3 = (com.slzhibo.library.model.LiveEntity) r3;	 Catch:{ Exception -> 0x0010 }
        return r3;
    L_0x0010:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.live.PlayManager.getRecyclerViewAdapterItem(com.slzhibo.library.utils.adapter.BaseQuickAdapter, int):com.slzhibo.library.model.LiveEntity");
    }

    private View getRecyclerViewAdapterChildView(BaseQuickAdapter baseQuickAdapter, int i) {
        return baseQuickAdapter == null ? null : baseQuickAdapter.getViewByPosition(i, R.id.sq_root);
    }

    public void playVideoByPosition(int i) {
        if (this.playPosition != i) {
            stopPlayByRecyclerMode();
            BaseViewHolder baseViewHolder = (BaseViewHolder) this.recyclerView.findViewHolderForAdapterPosition(i);
            if (baseViewHolder != null) {
                LiveEntity recyclerViewAdapterItem = getRecyclerViewAdapterItem(getRecyclerViewAdapter(), i);
                if (recyclerViewAdapterItem != null) {
                    this.playPosition = i;
                    if (recyclerViewAdapterItem.isCoverPreview() == 0) {
                        refreshVideo();
                    } else {
                        this.mCurrentPlayView = (RoundRelativeLayout) baseViewHolder.getView(R.id.sq_root);
                        this.ivCover = (ImageView) baseViewHolder.getView(R.id.iv_cover);
                        i = this.mIjkplayerView;
                        if (!(i == 0 || this.mCurrentPlayView == null)) {
                            i.setMute(true);
                            this.mCurrentPlayView.addView(this.mIjkplayerView, 0, new LayoutParams(-1, -1));
                            startPlayWithListener(recyclerViewAdapterItem.getDefPullStreamUrlStr());
                        }
                    }
                }
            }
        }
    }

    public void stopRTMPStream() {
        this.ijkOnPlaySuccessFlag.set(false);
        this.mIjkplayerView.setVisibility(8);
        this.mIjkplayerView.stopPlayback();
    }

    public void startRTMPStream(String str) {
        this.mIjkplayerView.setVisibility(0);
        switchStream(str);
    }

    public void setUsingMediaCodec(boolean z) {
        if (this.mIjkplayerView != null) {
            if ((SysConfigInfoManager.getInstance().isPlayH265Video() ^ 1) != 0) {
                this.mIjkplayerView.setUsingMediaCodec(false);
                return;
            }
            this.mIjkplayerView.setUsingMediaCodec(z);
        }
    }
}
