package com.slzhibo.library.utils.live.vod.widget;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.media.AudioManager;
import android.os.Handler;
import android.text.TextUtils;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.MotionEvent;
import android.view.OrientationEventListener;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.WindowManager.LayoutParams;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.SeekBar.OnSeekBarChangeListener;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.model.HJProductUrlEntity;
import com.slzhibo.library.model.ReportTypeEntity;
import com.slzhibo.library.ui.adapter.VodReportTypeAdapter;
import com.slzhibo.library.ui.view.dialog.StreamResolutionDialog;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.vod.adapter.StreamSelectAdapter;
import com.slzhibo.library.utils.live.vod.listener.OnPlayVodListener;
import com.slzhibo.library.utils.live.vod.utils.NetworkUtils;
import com.tomato.ijk.media.player.IMediaPlayer.OnInfoListener;
import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.DebugKt;
import org.slf4j.Marker;

public class PlayerView {
    private static final int MESSAGE_HIDE_CENTER_BOX = 4;
    private static final int MESSAGE_RESTART_PLAY = 5;
    private static final int MESSAGE_SEEK_NEW_POSITION = 3;
    private static final int MESSAGE_SHOW_PROGRESS = 1;
    public static final int MODE_PREVIEW = 0;
    public static final int MODE_RELEASE = 1;
    private final AudioManager audioManager;
    private int autoConnectTime = 5000;
    private int bgState;
    private float brightness;
    private final SeekBar brightnessController;
    private int currentPosition;
    private int currentSelect;
    private int currentShowType = 0;
    private String currentUrl;
    private long duration;
    private final int initHeight;
    private boolean isAutoReConnect;
    private boolean isDragging;
    private boolean isErrorStop;
    private boolean isGNetWork;
    private boolean isHasSwitchStream;
    private boolean isPlay;
    private boolean isPortrait;
    private boolean isShowControlPanel;
    private final ImageView ivBigPlayer;
    private final ImageView ivInfo;
    private final ImageView ivSmallplayer;
    private final ImageView iv_back;
    private final ImageView iv_rotation;
    private final ImageView iv_trumb;
    private List<HJProductUrlEntity> listVideos = new ArrayList();
    private final View ll_bottombar;
    private final View ll_topbar;
    private final Activity mActivity;
    private VodReportTypeAdapter mAdapter;
    private final Context mContext;
    private Handler mHandler;
    private final int mMaxVolume;
    private OnPlayVodListener mOnPlayVodListener;
    private final OnSeekBarChangeListener mSeekListener;
    private int mode;
    private long newPosition = -1;
    private final OnSeekBarChangeListener onBrightnessControllerChangeListener;
    private final OnClickListener onClickListener;
    private OnInfoListener onInfoListener;
    private final OnSeekBarChangeListener onVolumeControllerChangeListener;
    private final OrientationEventListener orientationEventListener;
    private final LayoutQuery query;
    private String reportTypeCode;
    private final RelativeLayout rl_box;
    private RecyclerView rvReport;
    private final RecyclerView rvStreamSelect;
    private final int screenWidthPixels;
    private final View settingsContainer;
    private int status = 330;
    private StreamResolutionDialog streamResolutionDialog;
    private final StreamSelectAdapter streamSelectAdapter;
    private final RelativeLayout streamSelectView;
    private final View submitRoot;
    private final TextView tvBottomTitle;
    private final TextView tvResolutionName;
    private final TextView tvSubmit;
    private final SeekBar videoPlaySeekBar;
    private IjkVideoView videoView;
    private int volume;
    private final SeekBar volumeController;

    private class AutoPlayRunnable implements Runnable {
        private int AUTO_PLAY_INTERVAL = 5000;
        private boolean mShouldAutoPlay = null;

        public void start() {
            if (!this.mShouldAutoPlay) {
                this.mShouldAutoPlay = true;
                PlayerView.this.mHandler.removeCallbacks(this);
                PlayerView.this.mHandler.postDelayed(this, (long) this.AUTO_PLAY_INTERVAL);
            }
        }

        public void stop() {
            if (this.mShouldAutoPlay) {
                PlayerView.this.mHandler.removeCallbacks(this);
                this.mShouldAutoPlay = false;
            }
        }

        public void run() {
            if (this.mShouldAutoPlay) {
                PlayerView.this.mHandler.removeCallbacks(this);
                if (PlayerView.this.isShowControlPanel && PlayerView.this.status != PlayStateParams.STATE_COMPLETED && PlayerView.this.submitRoot.getVisibility() != 0 && PlayerView.this.streamResolutionDialog != null && PlayerView.this.streamResolutionDialog.isShowing() && PlayerView.this.settingsContainer.getVisibility() != 0 && PlayerView.this.streamSelectView.getVisibility() != 0) {
                    PlayerView.this.operatorPanel();
                }
            }
        }
    }

    public class PlayerGestureListener extends SimpleOnGestureListener {
        private boolean isDownTouch;
        private boolean isLandscape;
        private boolean isVolume;

        public boolean onDoubleTap(MotionEvent motionEvent) {
            if (PlayerView.this.videoView.isPlaying() != null) {
                PlayerView.this.pausePlay();
            }
            PlayerView.this.isShowControlPanel = false;
            PlayerView.this.isPlay = false;
            PlayerView.this.hideStatusUI();
            PlayerView.this.operatorPanel();
            return true;
        }

        public boolean onDown(MotionEvent motionEvent) {
            this.isDownTouch = true;
            return super.onDown(motionEvent);
        }

        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            float x = motionEvent.getX();
            float y = motionEvent.getY() - motionEvent2.getY();
            motionEvent2.getX();
            if (this.isDownTouch) {
                boolean z = true;
                this.isLandscape = Math.abs(f) >= Math.abs(f2);
                if (x <= ((float) PlayerView.this.screenWidthPixels) * 0.5f) {
                    z = false;
                }
                this.isVolume = z;
                this.isDownTouch = false;
            }
            if (!this.isLandscape) {
                y /= (float) PlayerView.this.videoView.getHeight();
                if (this.isVolume) {
                    PlayerView.this.onVolumeSlide(y);
                } else {
                    PlayerView.this.onBrightnessSlide(y);
                }
            }
            return super.onScroll(motionEvent, motionEvent2, f, f2);
        }

        public boolean onSingleTapUp(MotionEvent motionEvent) {
            PlayerView.this.operatorPanel();
            return true;
        }
    }

    private void showReportUI() {
        hideStatusUI();
        this.submitRoot.setVisibility(0);
    }

    public void setBrightness(int i) {
        LayoutParams attributes = this.mActivity.getWindow().getAttributes();
        if (this.brightness < 0.0f) {
            this.brightness = this.mActivity.getWindow().getAttributes().screenBrightness;
            float f = this.brightness;
            if (f <= 0.0f) {
                this.brightness = 0.5f;
            } else if (f < 0.01f) {
                this.brightness = 0.01f;
            }
        }
        if (i < 1) {
            i = 1;
        }
        if (i > 100) {
            i = 100;
        }
        attributes.screenBrightness = (((float) i) * 1065353216) / 1120403456;
        i = attributes.screenBrightness;
        if (i > 1065353216) {
            attributes.screenBrightness = 1.0f;
        } else if (i < 1008981770) {
            attributes.screenBrightness = 0.01f;
        }
        this.mActivity.getWindow().setAttributes(attributes);
    }

    public PlayerView(android.app.Activity r5, android.view.View r6, int r7, boolean r8) {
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
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r4 = this;
        r4.<init>();
        r0 = new java.util.ArrayList;
        r0.<init>();
        r4.listVideos = r0;
        r0 = 330; // 0x14a float:4.62E-43 double:1.63E-321;
        r4.status = r0;
        r0 = -1;
        r4.newPosition = r0;
        r0 = 0;
        r4.currentShowType = r0;
        r1 = 5000; // 0x1388 float:7.006E-42 double:2.4703E-320;
        r4.autoConnectTime = r1;
        r1 = 1;
        r4.isGNetWork = r1;
        r4.isErrorStop = r1;
        r4.isPortrait = r1;
        r4.isAutoReConnect = r1;
        r2 = new com.slzhibo.library.utils.live.vod.widget.PlayerView$1;
        r3 = android.os.Looper.getMainLooper();
        r2.<init>(r3);
        r4.mHandler = r2;
        r2 = new com.slzhibo.library.utils.live.vod.widget.PlayerView$2;
        r2.<init>();
        r4.onClickListener = r2;
        r2 = new com.slzhibo.library.utils.live.vod.widget.PlayerView$3;
        r2.<init>();
        r4.mSeekListener = r2;
        r2 = new com.slzhibo.library.utils.live.vod.widget.PlayerView$4;
        r2.<init>();
        r4.onBrightnessControllerChangeListener = r2;
        r2 = new com.slzhibo.library.utils.live.vod.widget.PlayerView$5;
        r2.<init>();
        r4.onVolumeControllerChangeListener = r2;
        r4.mActivity = r5;
        r4.mContext = r5;
        r4.mode = r7;
        r5 = com.slzhibo.library.R.id.app_video_box;
        r5 = r6.findViewById(r5);
        r5 = (android.widget.RelativeLayout) r5;
        r4.rl_box = r5;
        r5 = 0;
        com.tomato.ijk.media.player.IjkMediaPlayer.loadLibrariesOnce(r5);	 Catch:{ all -> 0x0078 }
        r5 = "libfqplayer.so";	 Catch:{ all -> 0x0078 }
        com.tomato.ijk.media.player.IjkMediaPlayer.native_profileBegin(r5);	 Catch:{ all -> 0x0078 }
        r5 = new com.slzhibo.library.utils.live.vod.widget.IjkVideoView;	 Catch:{ all -> 0x0078 }
        r7 = r4.mActivity;	 Catch:{ all -> 0x0078 }
        r5.<init>(r7);	 Catch:{ all -> 0x0078 }
        r4.videoView = r5;	 Catch:{ all -> 0x0078 }
        r5 = r4.rl_box;	 Catch:{ all -> 0x0078 }
        r7 = r4.videoView;	 Catch:{ all -> 0x0078 }
        r2 = new android.widget.RelativeLayout$LayoutParams;	 Catch:{ all -> 0x0078 }
        r3 = -1;	 Catch:{ all -> 0x0078 }
        r2.<init>(r3, r3);	 Catch:{ all -> 0x0078 }
        r5.addView(r7, r0, r2);	 Catch:{ all -> 0x0078 }
    L_0x0078:
        r5 = r4.mContext;
        r5 = r5.getResources();
        r5 = r5.getDisplayMetrics();
        r5 = r5.widthPixels;
        r4.screenWidthPixels = r5;
        r5 = r4.mContext;
        r7 = "audio";
        r5 = r5.getSystemService(r7);
        r5 = (android.media.AudioManager) r5;
        r4.audioManager = r5;
        r5 = r4.audioManager;
        r7 = 3;
        r5 = r5.getStreamMaxVolume(r7);
        r4.mMaxVolume = r5;
        r5 = new com.slzhibo.library.utils.live.vod.widget.LayoutQuery;
        r7 = r4.mActivity;
        r5.<init>(r7, r6);
        r4.query = r5;
        r5 = com.slzhibo.library.R.id.simple_player_settings_container;
        r5 = r6.findViewById(r5);
        r4.settingsContainer = r5;
        r5 = r4.settingsContainer;
        r7 = 8;
        r5.setVisibility(r7);
        r5 = com.slzhibo.library.R.id.simple_player_volume_controller;
        r5 = r6.findViewById(r5);
        r5 = (android.widget.SeekBar) r5;
        r4.volumeController = r5;
        r5 = r4.volumeController;
        r2 = 100;
        r5.setMax(r2);
        r5 = r4.volumeController;
        r3 = r4.onVolumeControllerChangeListener;
        r5.setOnSeekBarChangeListener(r3);
        r5 = com.slzhibo.library.R.id.simple_player_brightness_controller;
        r5 = r6.findViewById(r5);
        r5 = (android.widget.SeekBar) r5;
        r4.brightnessController = r5;
        r5 = r4.brightnessController;
        r5.setMax(r2);
        r5 = r4.mContext;	 Catch:{ SettingNotFoundException -> 0x0104 }
        r5 = r5.getContentResolver();	 Catch:{ SettingNotFoundException -> 0x0104 }
        r2 = "screen_brightness";	 Catch:{ SettingNotFoundException -> 0x0104 }
        r5 = android.provider.Settings.System.getInt(r5, r2);	 Catch:{ SettingNotFoundException -> 0x0104 }
        r2 = 1065353216; // 0x3f800000 float:1.0 double:5.263544247E-315;	 Catch:{ SettingNotFoundException -> 0x0104 }
        r5 = (float) r5;	 Catch:{ SettingNotFoundException -> 0x0104 }
        r5 = r5 * r2;	 Catch:{ SettingNotFoundException -> 0x0104 }
        r2 = 1132396544; // 0x437f0000 float:255.0 double:5.5947823E-315;	 Catch:{ SettingNotFoundException -> 0x0104 }
        r5 = r5 / r2;	 Catch:{ SettingNotFoundException -> 0x0104 }
        r2 = r4.mActivity;	 Catch:{ SettingNotFoundException -> 0x0104 }
        r2 = r2.getWindow();	 Catch:{ SettingNotFoundException -> 0x0104 }
        r2 = r2.getAttributes();	 Catch:{ SettingNotFoundException -> 0x0104 }
        r2.screenBrightness = r5;	 Catch:{ SettingNotFoundException -> 0x0104 }
        r5 = r4.mActivity;	 Catch:{ SettingNotFoundException -> 0x0104 }
        r5 = r5.getWindow();	 Catch:{ SettingNotFoundException -> 0x0104 }
        r5.setAttributes(r2);	 Catch:{ SettingNotFoundException -> 0x0104 }
        goto L_0x0108;
    L_0x0104:
        r5 = move-exception;
        r5.printStackTrace();
    L_0x0108:
        r5 = r4.brightnessController;
        r2 = r4.onBrightnessControllerChangeListener;
        r5.setOnSeekBarChangeListener(r2);
        r5 = com.slzhibo.library.R.id.simple_player_select_stream_container;
        r5 = r6.findViewById(r5);
        r5 = (android.widget.RelativeLayout) r5;
        r4.streamSelectView = r5;
        r5 = com.slzhibo.library.R.id.simple_player_select_streams_list;
        r5 = r6.findViewById(r5);
        r5 = (androidx.recyclerview.widget.RecyclerView) r5;
        r4.rvStreamSelect = r5;
        r5 = com.slzhibo.library.R.id.app_video_top_box;
        r5 = r6.findViewById(r5);
        r4.ll_topbar = r5;
        r5 = com.slzhibo.library.R.id.ll_bottom_bar;
        r5 = r6.findViewById(r5);
        r4.ll_bottombar = r5;
        r5 = com.slzhibo.library.R.id.iv_trumb;
        r5 = r6.findViewById(r5);
        r5 = (android.widget.ImageView) r5;
        r4.iv_trumb = r5;
        r5 = com.slzhibo.library.R.id.app_video_finish;
        r5 = r6.findViewById(r5);
        r5 = (android.widget.ImageView) r5;
        r4.iv_back = r5;
        r5 = com.slzhibo.library.R.id.app_video_menu;
        r5 = r6.findViewById(r5);
        r5 = (android.widget.ImageView) r5;
        r4.ivInfo = r5;
        r5 = com.slzhibo.library.R.id.app_video_play;
        r5 = r6.findViewById(r5);
        r5 = (android.widget.ImageView) r5;
        r4.ivSmallplayer = r5;
        r5 = r4.ivSmallplayer;
        r5.setVisibility(r7);
        r5 = com.slzhibo.library.R.id.play_icon;
        r5 = r6.findViewById(r5);
        r5 = (android.widget.ImageView) r5;
        r4.ivBigPlayer = r5;
        r5 = com.slzhibo.library.R.id.ijk_iv_rotation;
        r5 = r6.findViewById(r5);
        r5 = (android.widget.ImageView) r5;
        r4.iv_rotation = r5;
        r5 = com.slzhibo.library.R.id.app_video_stream;
        r5 = r6.findViewById(r5);
        r5 = (android.widget.TextView) r5;
        r4.tvResolutionName = r5;
        r5 = com.slzhibo.library.R.id.app_video_seekBar;
        r5 = r6.findViewById(r5);
        r5 = (android.widget.SeekBar) r5;
        r4.videoPlaySeekBar = r5;
        r5 = com.slzhibo.library.R.id.app_video_title_bottom;
        r5 = r6.findViewById(r5);
        r5 = (android.widget.TextView) r5;
        r4.tvBottomTitle = r5;
        r5 = com.slzhibo.library.R.id.tv_submit_top;
        r5 = r6.findViewById(r5);
        if (r8 == 0) goto L_0x019c;
    L_0x019a:
        r8 = 4;
        goto L_0x019d;
    L_0x019c:
        r8 = 0;
    L_0x019d:
        r5.setVisibility(r8);
        r5 = com.slzhibo.library.R.id.tv_submit_top;
        r5 = r6.findViewById(r5);
        r8 = r4.onClickListener;
        r5.setOnClickListener(r8);
        r5 = r4.query;
        r8 = com.slzhibo.library.R.id.ll_more_bg;
        r5 = r5.id(r8);
        r5.gone();
        r5 = com.slzhibo.library.R.id.rl_report;
        r5 = r6.findViewById(r5);
        r4.submitRoot = r5;
        r5 = r4.submitRoot;
        r5.setVisibility(r7);
        r5 = com.slzhibo.library.R.id.tv_submit_report;
        r5 = r6.findViewById(r5);
        r5 = (android.widget.TextView) r5;
        r4.tvSubmit = r5;
        r5 = r4.videoPlaySeekBar;
        r8 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;
        r5.setMax(r8);
        r5 = r4.videoPlaySeekBar;
        r8 = r4.mSeekListener;
        r5.setOnSeekBarChangeListener(r8);
        r5 = r4.ivSmallplayer;
        r8 = r4.onClickListener;
        r5.setOnClickListener(r8);
        r5 = r4.ivBigPlayer;
        r8 = r4.onClickListener;
        r5.setOnClickListener(r8);
        r5 = r4.iv_rotation;
        r8 = r4.onClickListener;
        r5.setOnClickListener(r8);
        r5 = r4.tvResolutionName;
        r8 = r4.onClickListener;
        r5.setOnClickListener(r8);
        r5 = r4.iv_back;
        r8 = r4.onClickListener;
        r5.setOnClickListener(r8);
        r5 = r4.ivInfo;
        r8 = r4.onClickListener;
        r5.setOnClickListener(r8);
        r5 = r4.query;
        r8 = com.slzhibo.library.R.id.app_video_netTie_icon;
        r5 = r5.id(r8);
        r8 = r4.onClickListener;
        r5.clicked(r8);
        r5 = r4.query;
        r8 = com.slzhibo.library.R.id.app_video_title;
        r5 = r5.id(r8);
        r5.gone();
        r5 = r4.videoView;
        r8 = new com.slzhibo.library.utils.live.vod.widget.PlayerView$6;
        r8.<init>();
        r5.setOnInfoListener(r8);
        r5 = new com.slzhibo.library.utils.live.vod.adapter.StreamSelectAdapter;
        r8 = com.slzhibo.library.R.layout.fq_hj_simple_player_list_item;
        r5.<init>(r8);
        r4.streamSelectAdapter = r5;
        r5 = r4.rvStreamSelect;
        r8 = r4.streamSelectAdapter;
        r5.setAdapter(r8);
        r5 = r4.rvStreamSelect;
        r8 = new androidx.recyclerview.widget.LinearLayoutManager;
        r2 = r4.mActivity;
        r8.<init>(r2, r1, r0);
        r5.setLayoutManager(r8);
        r5 = r4.rvStreamSelect;
        r8 = new com.slzhibo.library.ui.view.divider.RVDividerLinear;
        r2 = r4.mContext;
        r3 = com.slzhibo.library.R.color.fq_color_transparent;
        r8.<init>(r2, r3);
        r5.addItemDecoration(r8);
        r5 = r4.streamSelectAdapter;
        r8 = new com.slzhibo.library.utils.live.vod.widget.PlayerView$7;
        r8.<init>();
        r5.setOnItemClickListener(r8);
        r5 = new android.view.GestureDetector;
        r8 = r4.mContext;
        r2 = new com.slzhibo.library.utils.live.vod.widget.PlayerView$PlayerGestureListener;
        r2.<init>();
        r5.<init>(r8, r2);
        r8 = r4.rl_box;
        r8.setClickable(r1);
        r8 = r4.rl_box;
        r2 = new com.slzhibo.library.utils.live.vod.widget.PlayerView$8;
        r2.<init>(r5);
        r8.setOnTouchListener(r2);
        r5 = new com.slzhibo.library.utils.live.vod.widget.PlayerView$9;
        r8 = r4.mActivity;
        r5.<init>(r8);
        r4.orientationEventListener = r5;
        r5 = r4.getScreenOrientation();
        if (r5 != r1) goto L_0x0286;
    L_0x0285:
        goto L_0x0287;
    L_0x0286:
        r1 = 0;
    L_0x0287:
        r4.isPortrait = r1;
        r5 = r4.rl_box;
        r5 = r5.getLayoutParams();
        r5 = r5.height;
        r4.initHeight = r5;
        r4.hideAll();
        r5 = r4.query;
        r8 = com.slzhibo.library.R.id.iv_trumb;
        r5 = r5.id(r8);
        r5.visible();
        r5 = com.slzhibo.library.R.id.ry_report_content;
        r5 = r6.findViewById(r5);
        r5 = (androidx.recyclerview.widget.RecyclerView) r5;
        r4.rvReport = r5;
        r5 = r4.isPreViewMode();
        if (r5 == 0) goto L_0x0302;
    L_0x02b1:
        r5 = r4.iv_rotation;
        r5.setVisibility(r7);
        r5 = r4.ll_topbar;
        r5.setVisibility(r7);
        r5 = r4.query;
        r6 = com.slzhibo.library.R.id.app_video_currentTime_full;
        r5 = r5.id(r6);
        r5.gone();
        r5 = r4.query;
        r6 = com.slzhibo.library.R.id.app_video_endTime_full;
        r5 = r5.id(r6);
        r5.gone();
        r5 = r4.query;
        r6 = com.slzhibo.library.R.id.app_video_lift;
        r5 = r5.id(r6);
        r5.visible();
        r5 = new com.slzhibo.library.ui.view.dialog.StreamResolutionDialog;
        r6 = r4.mContext;
        r5.<init>(r6);
        r4.streamResolutionDialog = r5;
        r5 = r4.streamResolutionDialog;
        r6 = 48;
        r5 = r5.setPopupGravity(r6);
        r6 = -20;
        r5.setOffsetY(r6);
        r5 = r4.streamResolutionDialog;
        r6 = new com.slzhibo.library.utils.live.vod.widget.-$$Lambda$PlayerView$T0bCqUVlyCoKKUBazDJ09QS3qY0;
        r6.<init>(r4);
        r5.setOnSpinnerItemClickListener(r6);
        r5 = r4.tvResolutionName;
        r5.setVisibility(r0);
        goto L_0x0332;
    L_0x0302:
        r5 = r4.tvResolutionName;
        r5.setVisibility(r7);
        r5 = r4.iv_rotation;
        r5.setVisibility(r0);
        r5 = r4.ll_topbar;
        r5.setVisibility(r0);
        r5 = r4.query;
        r6 = com.slzhibo.library.R.id.app_video_currentTime_full;
        r5 = r5.id(r6);
        r5.visible();
        r5 = r4.query;
        r6 = com.slzhibo.library.R.id.app_video_endTime_full;
        r5 = r5.id(r6);
        r5.visible();
        r5 = r4.query;
        r6 = com.slzhibo.library.R.id.app_video_lift;
        r5 = r5.id(r6);
        r5.gone();
    L_0x0332:
        r4.initAdapter();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.live.vod.widget.PlayerView.<init>(android.app.Activity, android.view.View, int, boolean):void");
    }

    public /* synthetic */ void lambda$new$0$PlayerView(int i) {
        changeStream(i);
    }

    public PlayerView setBottomTitle(String str) {
        this.tvBottomTitle.setVisibility(0);
        this.tvBottomTitle.setText(str);
        return this;
    }

    private void changeStream(int i) {
        if (this.currentSelect != i) {
            this.currentSelect = i;
            switchStream(i);
            int i2 = 0;
            while (i2 < this.listVideos.size()) {
                ((HJProductUrlEntity) this.listVideos.get(i2)).select = i2 == i;
                i2++;
            }
            i = this.streamResolutionDialog;
            if (i != 0) {
                i.notifyAdapter();
            }
            i = this.streamSelectAdapter;
            if (i != 0) {
                i.notifyDataSetChanged();
            }
            startPlay();
        }
    }

    private void initAdapter() {
        this.mAdapter = new VodReportTypeAdapter(R.layout.fq_hj_item_report_type);
        this.rvReport.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.rvReport.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.rvReport);
        this.mAdapter.setOnItemClickListener(new -$$Lambda$PlayerView$2tSDw3IWKQB0rJLQT1X0gIEmXOE());
        this.tvSubmit.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (PlayerView.this.tvSubmit.isSelected()) {
                    PlayerView.this.mOnPlayVodListener.onSubmitReport(view, PlayerView.this.reportTypeCode);
                }
            }
        });
    }

    public /* synthetic */ void lambda$initAdapter$1$PlayerView(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ReportTypeEntity reportTypeEntity = (ReportTypeEntity) baseQuickAdapter.getItem(i);
        if (reportTypeEntity == null) {
            return;
        }
        if (this.tvSubmit.isEnabled() != null) {
            this.reportTypeCode = reportTypeEntity.code;
            this.mAdapter.setSelectedPosition(i);
            this.tvSubmit.setSelected(true);
        }
    }

    public void setReportData(List<ReportTypeEntity> list) {
        this.mAdapter.setNewData(list);
    }

    public PlayerView onPause() {
        this.bgState = this.videoView.isPlaying() ^ 1;
        getCurrentPosition();
        this.videoView.onPause();
        return this;
    }

    public PlayerView onResume() {
        this.videoView.onResume();
        this.videoView.seekTo(this.currentPosition);
        if (this.bgState != 0) {
            pausePlay();
        }
        return this;
    }

    public PlayerView onDestroy() {
        this.orientationEventListener.disable();
        this.mHandler.removeCallbacksAndMessages(null);
        this.mHandler = null;
        this.videoView.stopPlayback();
        return this;
    }

    public PlayerView onConfigurationChanged(Configuration configuration) {
        boolean z = true;
        if (configuration.orientation != 1) {
            z = false;
        }
        this.isPortrait = z;
        doOnConfigurationChanged(this.isPortrait);
        return this;
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    public boolean onBackPressed() {
        if (getScreenOrientation() != 0) {
            return false;
        }
        this.mActivity.setRequestedOrientation(1);
        return true;
    }

    public PlayerView showThumbnail(OnPlayVodListener onPlayVodListener) {
        this.mOnPlayVodListener = onPlayVodListener;
        onPlayVodListener = this.mOnPlayVodListener;
        if (onPlayVodListener != null) {
            ImageView imageView = this.iv_trumb;
            if (imageView != null) {
                onPlayVodListener.onShowThumbnail(imageView);
            }
        }
        return this;
    }

    public PlayerView setScaleType(int i) {
        this.currentShowType = i;
        this.videoView.setAspectRatio(this.currentShowType);
        return this;
    }

    public PlayerView setPlaySource(String str) {
        this.currentUrl = str;
        if (this.videoView.isPlaying() != null) {
            getCurrentPosition();
            this.videoView.release(false);
        }
        this.isHasSwitchStream = true;
        return this;
    }

    public PlayerView setPlaySource(List<HJProductUrlEntity> list) {
        if (isPreViewMode()) {
            StreamResolutionDialog streamResolutionDialog = this.streamResolutionDialog;
            if (streamResolutionDialog != null) {
                streamResolutionDialog.updateAdapter(list);
            }
        }
        this.listVideos.clear();
        if (list != null && list.size() > 0) {
            this.listVideos.addAll(list);
            switchStream(null);
        }
        this.streamSelectAdapter.setNewData(this.listVideos);
        return this;
    }

    public PlayerView startPlay() {
        hideStatusUI();
        this.query.id(R.id.app_video_loading).visible();
        if (TextUtils.isEmpty(this.currentUrl)) {
            this.status = 331;
            this.isPlay = false;
            updatePausePlay();
            OnPlayVodListener onPlayVodListener = this.mOnPlayVodListener;
            if (onPlayVodListener != null) {
                onPlayVodListener.onLineUrlError();
                this.query.id(R.id.app_video_loading).gone();
            }
        } else {
            if (this.isHasSwitchStream || this.status == 331) {
                this.videoView.setRender(2);
                this.videoView.setVideoPath(this.currentUrl);
                this.videoView.seekTo(this.currentPosition);
                this.isHasSwitchStream = false;
            }
            this.videoView.start();
        }
        return this;
    }

    public PlayerView setTitle(String str) {
        this.query.id(R.id.app_video_title).text(str);
        return this;
    }

    public PlayerView switchStream(int i) {
        if (this.listVideos.size() > i) {
            this.tvResolutionName.setText(((HJProductUrlEntity) this.listVideos.get(i)).getStreamName());
            this.currentUrl = ((HJProductUrlEntity) this.listVideos.get(i)).addr;
            ((HJProductUrlEntity) this.listVideos.get(i)).select = true;
            if (this.videoView.isPlaying() != 0) {
                getCurrentPosition();
                this.videoView.release(false);
            }
            this.isHasSwitchStream = true;
        }
        return this;
    }

    public PlayerView pausePlay() {
        this.status = PlayStateParams.STATE_PAUSED;
        getCurrentPosition();
        this.videoView.pause();
        return this;
    }

    public PlayerView stopPlay() {
        this.isPlay = false;
        updatePausePlay();
        this.query.id(R.id.app_video_loading).gone();
        this.videoView.stopPlayback();
        this.isErrorStop = true;
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeMessages(5);
        }
        return this;
    }

    public PlayerView seekTo(int i) {
        this.videoView.seekTo(i);
        return this;
    }

    public int getCurrentPosition() {
        this.currentPosition = this.videoView.getCurrentPosition();
        return this.currentPosition;
    }

    public long getDuration() {
        this.duration = (long) this.videoView.getDuration();
        return this.duration;
    }

    public PlayerView operatorPanel() {
        this.isShowControlPanel ^= true;
        int i = 8;
        this.settingsContainer.setVisibility(8);
        this.streamSelectView.setVisibility(8);
        this.submitRoot.setVisibility(8);
        if (this.isShowControlPanel) {
            View view = this.ll_topbar;
            if (!isPreViewMode()) {
                i = 0;
            }
            view.setVisibility(i);
            this.ll_bottombar.setVisibility(0);
            this.query.id(R.id.app_video_process_panel).visible();
            this.ivBigPlayer.setVisibility(0);
            updatePausePlay();
            this.mHandler.sendEmptyMessage(1);
        } else {
            this.ll_topbar.setVisibility(8);
            this.ll_bottombar.setVisibility(8);
            BasePopupWindow basePopupWindow = this.streamResolutionDialog;
            if (basePopupWindow != null) {
                basePopupWindow.dismiss();
            }
            if (this.isPlay) {
                this.ivBigPlayer.setVisibility(8);
            } else {
                this.ivBigPlayer.setVisibility(0);
            }
        }
        return this;
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    public PlayerView toggleFullScreen() {
        if (getScreenOrientation() == 0) {
            this.mActivity.setRequestedOrientation(1);
        } else {
            this.mActivity.setRequestedOrientation(0);
        }
        updateFullScreenButton();
        return this;
    }

    public PlayerView showMenu() {
        this.ivBigPlayer.setVisibility(8);
        this.volumeController.setProgress((this.audioManager.getStreamVolume(3) * 100) / this.mMaxVolume);
        this.brightnessController.setProgress((int) (this.mActivity.getWindow().getAttributes().screenBrightness * 100.0f));
        this.settingsContainer.setVisibility(0);
        int size = this.listVideos.size();
        int i = this.currentSelect;
        if (size > i) {
            setFileSize(((HJProductUrlEntity) this.listVideos.get(i)).size);
        }
        this.ll_topbar.setVisibility(8);
        this.ll_bottombar.setVisibility(8);
        return this;
    }

    public PlayerView toggleProcessDurationOrientation(boolean z) {
        setProcessDurationOrientation(z ? true : true);
        return this;
    }

    public PlayerView setProcessDurationOrientation(int i) {
        if (i == 2) {
            this.query.id(R.id.app_video_currentTime_full).visible();
            this.query.id(R.id.app_video_endTime_full).visible();
            this.query.id(R.id.app_video_center).gone();
            this.query.id(R.id.app_video_lift).gone();
        } else if (i == 1) {
            this.query.id(R.id.app_video_currentTime_full).visible();
            this.query.id(R.id.app_video_endTime_full).visible();
            this.query.id(R.id.app_video_center).gone();
            this.query.id(R.id.app_video_lift).gone();
        } else {
            this.query.id(R.id.app_video_currentTime_full).gone();
            this.query.id(R.id.app_video_endTime_full).gone();
            this.query.id(R.id.app_video_center).visible();
            this.query.id(R.id.app_video_lift).gone();
        }
        return this;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int getScreenOrientation() {
        /*
        r9 = this;
        r0 = r9.mActivity;
        r0 = r0.getWindowManager();
        r0 = r0.getDefaultDisplay();
        r0 = r0.getRotation();
        r1 = new android.util.DisplayMetrics;
        r1.<init>();
        r2 = r9.mActivity;
        r2 = r2.getWindowManager();
        r2 = r2.getDefaultDisplay();
        r2.getMetrics(r1);
        r2 = r1.widthPixels;
        r1 = r1.heightPixels;
        r3 = 8;
        r4 = 9;
        r5 = 0;
        r6 = 3;
        r7 = 2;
        r8 = 1;
        if (r0 == 0) goto L_0x0030;
    L_0x002e:
        if (r0 != r7) goto L_0x0032;
    L_0x0030:
        if (r1 > r2) goto L_0x0042;
    L_0x0032:
        if (r0 == r8) goto L_0x0036;
    L_0x0034:
        if (r0 != r6) goto L_0x0039;
    L_0x0036:
        if (r2 <= r1) goto L_0x0039;
    L_0x0038:
        goto L_0x0042;
    L_0x0039:
        if (r0 == 0) goto L_0x0051;
    L_0x003b:
        if (r0 == r8) goto L_0x004a;
    L_0x003d:
        if (r0 == r7) goto L_0x004c;
    L_0x003f:
        if (r0 == r6) goto L_0x004f;
    L_0x0041:
        goto L_0x0051;
    L_0x0042:
        if (r0 == 0) goto L_0x004a;
    L_0x0044:
        if (r0 == r8) goto L_0x0051;
    L_0x0046:
        if (r0 == r7) goto L_0x004f;
    L_0x0048:
        if (r0 == r6) goto L_0x004c;
    L_0x004a:
        r5 = 1;
        goto L_0x0051;
    L_0x004c:
        r5 = 8;
        goto L_0x0051;
    L_0x004f:
        r5 = 9;
    L_0x0051:
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.live.vod.widget.PlayerView.getScreenOrientation():int");
    }

    private void statusChange(int i) {
        if (i == PlayStateParams.STATE_COMPLETED) {
            this.status = PlayStateParams.STATE_COMPLETED;
            this.ivBigPlayer.setVisibility(0);
            this.isShowControlPanel = false;
            this.isPlay = false;
            updatePausePlay();
            this.currentPosition = 0;
            if (this.submitRoot.getVisibility() != 0 && this.streamSelectView.getVisibility() != 0 && this.settingsContainer.getVisibility() != 0) {
                hideAll();
                return;
            }
            return;
        }
        if (i != PlayStateParams.STATE_PREPARING) {
            if (i != 701) {
                if (!(i == 3 || i == PlayStateParams.STATE_PLAYING || i == PlayStateParams.STATE_PREPARED || i == 702)) {
                    if (i != PlayStateParams.STATE_PAUSED) {
                        if (i == -10000) {
                            this.status = 331;
                            if (this.isGNetWork != 0) {
                                if (NetworkUtils.getNetworkType(this.mContext) == 4 || NetworkUtils.getNetworkType(this.mContext) == 5 || NetworkUtils.getNetworkType(this.mContext) == 6) {
                                    this.query.id(R.id.app_video_netTie).visible();
                                    return;
                                }
                            }
                            hideAll();
                            if (this.isErrorStop == 0 && this.isAutoReConnect != 0) {
                                this.mHandler.sendEmptyMessageDelayed(5, (long) this.autoConnectTime);
                                return;
                            }
                            return;
                        } else if (i == 331 || i == 1 || i == -1004 || i == -1007 || i == -1010 || i == -110 || i == 100) {
                            this.status = 331;
                            if (this.isGNetWork != 0) {
                                if (NetworkUtils.getNetworkType(this.mContext) == 4 || NetworkUtils.getNetworkType(this.mContext) == 5 || NetworkUtils.getNetworkType(this.mContext) == 6) {
                                    this.query.id(R.id.app_video_netTie).visible();
                                    return;
                                }
                            }
                            hideStatusUI();
                            if (this.isErrorStop == 0 && this.isAutoReConnect != 0) {
                                this.mHandler.sendEmptyMessageDelayed(5, (long) this.autoConnectTime);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                }
                if (this.status == PlayStateParams.STATE_PAUSED) {
                    this.status = PlayStateParams.STATE_PAUSED;
                } else {
                    this.status = PlayStateParams.STATE_PLAYING;
                }
                this.mHandler.postDelayed(new Runnable() {
                    public void run() {
                        PlayerView.this.hideStatusUI();
                        PlayerView.this.isShowControlPanel = false;
                        PlayerView.this.operatorPanel();
                        PlayerView.this.query.id(R.id.iv_trumb).gone();
                    }
                }, 500);
                return;
            }
        }
        this.status = PlayStateParams.STATE_PREPARING;
        this.ivBigPlayer.setVisibility(8);
        this.query.id(R.id.app_video_loading).visible();
    }

    private void doOnConfigurationChanged(final boolean z) {
        if (this.videoView != null) {
            this.mHandler.post(new Runnable() {
                public void run() {
                    if (!z) {
                        PlayerView.this.query.id(R.id.app_video_title).visible();
                        PlayerView.this.query.id(R.id.app_video_stream).visible();
                        PlayerView.this.ivSmallplayer.setVisibility(0);
                        PlayerView.this.query.id(R.id.ll_more_bg).visible();
                        PlayerView.this.query.id(R.id.app_video_box).height(Math.min(PlayerView.this.mActivity.getResources().getDisplayMetrics().heightPixels, PlayerView.this.mActivity.getResources().getDisplayMetrics().widthPixels), false);
                    } else if (!PlayerView.this.isPreViewMode()) {
                        PlayerView.this.query.id(R.id.app_video_currentTime_full).visible();
                        PlayerView.this.query.id(R.id.app_video_endTime_full).visible();
                        PlayerView.this.query.id(R.id.ll_more_bg).gone();
                        PlayerView.this.query.id(R.id.app_video_title).gone();
                        PlayerView.this.query.id(R.id.app_video_box).height(PlayerView.this.initHeight, false);
                        PlayerView.this.ivSmallplayer.setVisibility(8);
                        PlayerView.this.query.id(R.id.app_video_stream).gone();
                        PlayerView.this.settingsContainer.setVisibility(8);
                        PlayerView.this.streamSelectView.setVisibility(8);
                        PlayerView.this.submitRoot.setVisibility(8);
                    }
                    PlayerView.this.updateFullScreenButton();
                }
            });
            this.orientationEventListener.enable();
        }
    }

    private void setFullScreen(boolean z) {
        toggleProcessDurationOrientation(z);
    }

    private void tryFullScreen(boolean z) {
        setFullScreen(z);
    }

    private void hideStatusUI() {
        this.settingsContainer.setVisibility(8);
        this.streamSelectView.setVisibility(8);
        this.submitRoot.setVisibility(8);
        this.query.id(R.id.app_video_netTie).gone();
        this.query.id(R.id.app_video_loading).gone();
    }

    private void hideAll() {
        this.ll_topbar.setVisibility(8);
        this.ll_bottombar.setVisibility(8);
        hideStatusUI();
    }

    private void showStreamSelectView() {
        this.streamSelectView.setVisibility(0);
        this.ll_topbar.setVisibility(8);
        this.ll_bottombar.setVisibility(8);
    }

    private void hideStreamSelectView() {
        this.streamSelectView.setVisibility(8);
    }

    private void endGesture() {
        this.volume = -1;
        this.brightness = -1.0f;
        if (this.newPosition >= 0) {
            this.mHandler.removeMessages(3);
            this.mHandler.sendEmptyMessage(3);
        }
        this.mHandler.removeMessages(4);
        this.mHandler.sendEmptyMessageDelayed(4, 500);
    }

    private long syncProgress() {
        if (this.isDragging) {
            return 0;
        }
        long currentPosition = (long) this.videoView.getCurrentPosition();
        long duration = (long) this.videoView.getDuration();
        SeekBar seekBar = this.videoPlaySeekBar;
        if (seekBar != null) {
            if (duration > 0) {
                long j = (1000 * currentPosition) / duration;
                if (this.status == PlayStateParams.STATE_COMPLETED) {
                    seekBar.setProgress(1000);
                } else {
                    seekBar.setProgress((int) j);
                }
            }
            this.videoPlaySeekBar.setSecondaryProgress(this.videoView.getBufferPercentage() * 10);
        }
        this.query.id(R.id.app_video_currentTime).text(generateTime(currentPosition));
        this.query.id(R.id.app_video_currentTime_full).text(generateTime(currentPosition));
        this.query.id(R.id.app_video_currentTime_left).text(generateTime(currentPosition));
        this.query.id(R.id.app_video_endTime).text(generateTime(duration));
        this.query.id(R.id.app_video_endTime_full).text(generateTime(duration));
        this.query.id(R.id.app_video_endTime_left).text(generateTime(duration));
        return currentPosition;
    }

    private String generateTime(long j) {
        int i = (int) (j / 1000);
        j = i % 60;
        int i2 = (i / 60) % 60;
        if (i / 3600 > 0) {
            return String.format("%02d:%02d:%02d", new Object[]{Integer.valueOf(i / 3600), Integer.valueOf(i2), Integer.valueOf(j)});
        }
        return String.format("%02d:%02d", new Object[]{Integer.valueOf(i2), Integer.valueOf(j)});
    }

    private void updatePausePlay() {
        if (this.isPlay) {
            this.ivSmallplayer.setImageResource(R.drawable.fq_hj_simple_player_icon_media_pause);
            this.ivBigPlayer.setImageResource(R.drawable.fq_hj_icon_player_pause_big);
            return;
        }
        this.ivSmallplayer.setImageResource(R.drawable.fq_hj_icon_player_play_small);
        this.ivBigPlayer.setImageResource(R.drawable.fq_hj_icon_player_play);
    }

    private void updateFullScreenButton() {
        if (getScreenOrientation() == 0) {
            this.iv_rotation.setVisibility(8);
        } else {
            this.iv_rotation.setVisibility(0);
        }
    }

    private void onVolumeSlide(float f) {
        if (this.volume == -1) {
            this.volume = this.audioManager.getStreamVolume(3);
            if (this.volume < 0) {
                this.volume = 0;
            }
        }
        int i = this.mMaxVolume;
        f = ((int) (f * ((float) i))) + this.volume;
        if (f > i) {
            f = i;
        } else if (f < 0) {
            f = 0.0f;
        }
        this.audioManager.setStreamVolume(3, f, 0);
        double d = (double) f;
        Double.isNaN(d);
        d *= 1.0d;
        double d2 = (double) this.mMaxVolume;
        Double.isNaN(d2);
        f = (int) ((d / d2) * 100.0d);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(f);
        stringBuilder.append("%");
        CharSequence stringBuilder2 = stringBuilder.toString();
        if (f == null) {
            stringBuilder2 = DebugKt.DEBUG_PROPERTY_VALUE_OFF;
        }
        this.query.id(R.id.app_video_volume_icon).image(f == null ? R.drawable.fq_hj_icon_player_volume_off : R.drawable.fq_hj_icon_player_volume_on);
        this.query.id(R.id.app_video_brightness_box).gone();
        this.query.id(R.id.app_video_volume_box).visible();
        this.query.id(R.id.app_video_volume_box).visible();
        this.query.id(R.id.app_video_volume).text(stringBuilder2).visible();
    }

    private void onProgressSlide(float f) {
        int currentPosition = this.videoView.getCurrentPosition();
        long duration = (long) this.videoView.getDuration();
        long j = (long) currentPosition;
        long min = (long) (((float) Math.min(100000, duration - j)) * f);
        this.newPosition = j + min;
        j = this.newPosition;
        if (j > duration) {
            this.newPosition = duration;
        } else if (j <= 0) {
            this.newPosition = 0;
            min = (long) (-currentPosition);
        }
        f = ((int) min) / 1000;
        if (f != null) {
            StringBuilder stringBuilder;
            String str;
            this.query.id(R.id.app_video_fastForward_box).visible();
            if (f > null) {
                stringBuilder = new StringBuilder();
                str = Marker.ANY_NON_NULL_MARKER;
            } else {
                stringBuilder = new StringBuilder();
                str = "";
            }
            stringBuilder.append(str);
            stringBuilder.append(f);
            f = stringBuilder.toString();
            LayoutQuery id = this.query.id(R.id.app_video_fastForward);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(f);
            stringBuilder2.append("s");
            id.text(stringBuilder2.toString());
            f = this.query.id(R.id.app_video_fastForward_target);
            stringBuilder = new StringBuilder();
            stringBuilder.append(generateTime(this.newPosition));
            stringBuilder.append("/");
            f.text(stringBuilder.toString());
            this.query.id(R.id.app_video_fastForward_all).text(generateTime(duration));
        }
    }

    private void onBrightnessSlide(float f) {
        if (this.brightness < 0.0f) {
            this.brightness = this.mActivity.getWindow().getAttributes().screenBrightness;
            float f2 = this.brightness;
            if (f2 <= 0.0f) {
                this.brightness = 0.5f;
            } else if (f2 < 0.01f) {
                this.brightness = 0.01f;
            }
        }
        this.query.id(R.id.app_video_brightness_box).visible();
        LayoutParams attributes = this.mActivity.getWindow().getAttributes();
        attributes.screenBrightness = this.brightness + f;
        f = attributes.screenBrightness;
        if (f > 1.0f) {
            attributes.screenBrightness = 1.0f;
        } else if (f < 0.01f) {
            attributes.screenBrightness = 0.01f;
        }
        f = this.query.id(R.id.app_video_brightness);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((int) (attributes.screenBrightness * 100.0f));
        stringBuilder.append("%");
        f.text(stringBuilder.toString());
        this.mActivity.getWindow().setAttributes(attributes);
    }

    public PlayerView setFileSize(String str) {
        this.query.id(R.id.tv_video_size).text(byte2FitMemorySize(NumberUtils.string2long(str)));
        return this;
    }

    public static String byte2FitMemorySize(long j) {
        if (j < 0) {
            return "shouldn't be less than zero!";
        }
        if (j < 1024) {
            return String.format("%.3fB", new Object[]{Double.valueOf((double) j)});
        } else if (j < 1048576) {
            r0 = new Object[1];
            j = (double) j;
            Double.isNaN(j);
            r0[0] = Double.valueOf(j / 4652218415073722368L);
            return String.format("%.1fK", r0);
        } else if (j < 1073741824) {
            r0 = new Object[1];
            j = (double) j;
            Double.isNaN(j);
            r0[0] = Double.valueOf(j / 4697254411347427328L);
            return String.format("%.1fM", r0);
        } else {
            r0 = new Object[1];
            j = (double) j;
            Double.isNaN(j);
            r0[0] = Double.valueOf(j / 4742290407621132288L);
            return String.format("%.1fG", r0);
        }
    }

    public void setReportEnable(boolean z) {
        TextView textView = this.tvSubmit;
        if (textView != null) {
            textView.setEnabled(z);
            this.tvSubmit.setText(R.string.fq_hj_submitted_report);
            this.tvSubmit.setTextColor(ContextCompat.getColor(this.mContext, R.color.fq_msg_C7C7C7));
        }
    }

    public boolean isPreViewMode() {
        return this.mode == 0;
    }
}
