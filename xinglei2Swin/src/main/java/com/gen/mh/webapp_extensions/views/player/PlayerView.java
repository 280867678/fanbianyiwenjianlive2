package com.gen.mh.webapp_extensions.views.player;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.OrientationEventListener;
import android.widget.FrameLayout.LayoutParams;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.annotation.RequiresApi;
import com.alipay.sdk.util.l;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapp_extensions.adapter.ResolutionAdapter.ClickListener;
import com.gen.mh.webapp_extensions.adapter.SettingViewAdapter.SettingData;
import com.gen.mh.webapp_extensions.utils.DeviceUtils;
import com.gen.mh.webapp_extensions.views.player.PlayerDialogFrameLayout.Callback;
import com.gen.mh.webapp_extensions.views.player.VideoScaleView.VideoScalePlayCallback;
import com.gen.mh.webapp_extensions.views.player.VideoSpeedPlayView.VideoSpeedPlayCallback;
import com.gen.mh.webapps.listener.BackListener;
import com.gen.mh.webapps.listener.JSResponseListener;
import com.gen.mh.webapps.pugins.NativeViewPlugin$NativeView$MethodCallback;
import com.gen.mh.webapps.pugins.NativeViewPlugin$NativeView$MethodHandler;
import com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView;
import com.gen.mh.webapps.utils.Logger;
import com.seven.movie.hotfix.pack.signing.ApkSignerV2;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.slzhibo.library.analytics.AopConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PlayerView extends NativeView implements PlayerControllerCallBack, BackListener {
    protected int X = 0;
    protected int Y = 0;
    protected boolean _isFullscreen = false;
    protected boolean autoFull;
    protected boolean autoPlay = true;
    protected String cover;
    protected int defaultRequestOrientation = 0;
    private NativeViewPlugin$NativeView$MethodHandler getCurrentTime = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            list = new HashMap();
            list.put(AopConstants.TIME_KEY, Integer.valueOf(PlayerView.this.player.getCurrentPositionWhenPlaying() / 1000));
            if (PlayerView.this.player == null) {
                list = null;
            }
            nativeViewPlugin$NativeView$MethodCallback.run(list);
        }
    };
    private NativeViewPlugin$NativeView$MethodHandler getDuration = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            list = new HashMap();
            list.put(l.c, Integer.valueOf(PlayerView.this.player.getDuration() / 1000));
            if (PlayerView.this.player == null) {
                list = null;
            }
            nativeViewPlugin$NativeView$MethodCallback.run(list);
        }
    };
    private NativeViewPlugin$NativeView$MethodHandler isFullscreen = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            if (PlayerView.this.player != null) {
                list = new HashMap();
                list.put(l.c, Boolean.valueOf(PlayerView.this._isFullscreen));
                nativeViewPlugin$NativeView$MethodCallback.run(list);
            }
        }
    };
    protected boolean isLocal;
    protected boolean isNeedControl = true;
    private NativeViewPlugin$NativeView$MethodHandler isPlaying = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            list = PlayerView.this.player;
            if (list != null) {
                list = list.isPlaying();
                Map hashMap = new HashMap();
                hashMap.put(l.c, Boolean.valueOf(list));
                nativeViewPlugin$NativeView$MethodCallback.run(hashMap);
            }
        }
    };
    protected int landHeight;
    protected int landWidth;
    private boolean landscapeLock = false;
    protected LayoutParams layoutParams;
    protected int oldOrientation = 1;
    protected int oldPortrait = 0;
    protected OrientationEventListener orientationEventListener;
    protected OrientationUtils orientationUtils;
    private NativeViewPlugin$NativeView$MethodHandler pause = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            list = PlayerView.this.player;
            if (list != null) {
                list.provideView().post(new PlayerView$10$1(this));
                list = new HashMap();
                list.put("success", Boolean.valueOf(true));
                nativeViewPlugin$NativeView$MethodCallback.run(list);
            }
        }
    };
    private NativeViewPlugin$NativeView$MethodHandler play = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            list = PlayerView.this.player;
            if (list != null) {
                list.provideView().post(new PlayerView$9$1(this));
                list = new HashMap();
                list.put("success", Boolean.valueOf(true));
                nativeViewPlugin$NativeView$MethodCallback.run(list);
            }
        }
    };
    protected IPlayer player;
    protected PlayerDialogFrameLayout playerDialogFrameLayout;
    protected boolean portrait = true;
    private boolean portraitLock = false;
    protected Rect rect;
    protected List resolution;
    private Map<Object, Object> resolutionMap = new HashMap();
    private NativeViewPlugin$NativeView$MethodHandler seek = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            if (PlayerView.this.player != null) {
                PlayerView.this.player.provideView().post(new PlayerView$11$1(this, ((Number) list.get(0)).longValue()));
                list = new HashMap();
                list.put("success", Boolean.valueOf(true));
                nativeViewPlugin$NativeView$MethodCallback.run(list);
            }
        }
    };
    private NativeViewPlugin$NativeView$MethodHandler setFullscreen = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            if (PlayerView.this.player != null) {
                boolean booleanValue = ((Boolean) list.get(0)).booleanValue();
                if (booleanValue) {
                    String str = (String) list.get(1);
                    if (str != null) {
                        if (!"portrait".equals(str)) {
                            "landscape".equals(str);
                        }
                    }
                }
                Logger.i(list.toString());
                PlayerView.this.player.provideView().post(new PlayerView$12$1(this, booleanValue));
                list = new HashMap();
                list.put("success", Boolean.valueOf(true));
                nativeViewPlugin$NativeView$MethodCallback.run(list);
            }
        }
    };
    private NativeViewPlugin$NativeView$MethodHandler setLogo = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            IPlayer iPlayer = PlayerView.this.player;
            if (iPlayer != null) {
                iPlayer.provideView().post(new PlayerView$4$1(this, list));
                list = new HashMap();
                list.put("success", Boolean.valueOf(true));
                nativeViewPlugin$NativeView$MethodCallback.run(list);
            }
        }
    };
    private NativeViewPlugin$NativeView$MethodHandler setLoop = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("setPlaySrc");
            stringBuilder.append(list.toString());
            Logger.i(stringBuilder.toString());
            IPlayer iPlayer = PlayerView.this.player;
            if (iPlayer != null) {
                iPlayer.provideView().post(new PlayerView$5$1(this, list));
            }
            list = new HashMap();
            list.put("success", Boolean.valueOf(true));
            nativeViewPlugin$NativeView$MethodCallback.run(list);
        }
    };
    private NativeViewPlugin$NativeView$MethodHandler setPlaySrc = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("setPlaySrc");
            stringBuilder.append(list.toString());
            Logger.i(stringBuilder.toString());
            IPlayer iPlayer = PlayerView.this.player;
            if (iPlayer != null) {
                iPlayer.provideView().post(new PlayerView$1$1(this, list));
                list = new HashMap();
                list.put("success", Boolean.valueOf(true));
                nativeViewPlugin$NativeView$MethodCallback.run(list);
            }
        }
    };
    protected NativeViewPlugin$NativeView$MethodHandler setResolutions = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("setResolutions");
            stringBuilder.append(list.toString());
            Logger.i(stringBuilder.toString());
            PlayerView.this.doSetResolutions(list, nativeViewPlugin$NativeView$MethodCallback);
        }
    };
    protected int startResolution = 0;
    protected long startTime = 0;
    private NativeViewPlugin$NativeView$MethodHandler volume = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            list = PlayerView.this.player;
            if (list != null) {
                list = list.getVolume();
                Map hashMap = new HashMap();
                hashMap.put(l.c, Float.valueOf(list));
                nativeViewPlugin$NativeView$MethodCallback.run(hashMap);
            }
        }
    };

    public IPlayer getPlayer() {
        return this.player;
    }

    public PlayerView(Context context) {
        super(context);
        registerMethod("setResolutions", this.setResolutions);
        registerMethod("play", this.play);
        registerMethod(PlayRecord.FLOW_TAG_PAUSE, this.pause);
        registerMethod(PlayRecord.FLOW_TAG_SEEK, this.seek);
        registerMethod("getCurrentTime", this.getCurrentTime);
        registerMethod("setLogo", this.setLogo);
        registerMethod("setPlaySrc", this.setPlaySrc);
        registerMethod("setFullscreen", this.setFullscreen);
        registerMethod("isFullscreen", this.isFullscreen);
        registerMethod("isPlaying", this.isPlaying);
        registerMethod("volume", this.volume);
        registerMethod("setLoop", this.setLoop);
        registerMethod("getDuration", this.getDuration);
    }

    public void doSetResolutions(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
        int i = 0;
        if (this.player != null) {
            list = (List) list.get(0);
            this.resolution = new ArrayList();
            this.startResolution = 0;
            if (list.size() > 0) {
                while (i < list.size()) {
                    Map map = (Map) list.get(i);
                    String str = "default";
                    if (map.get(str) != null && ((Boolean) map.get(str)).booleanValue()) {
                        this.startResolution = i;
                        VideoResolutionView.SELECT_POSITION = this.startResolution;
                    }
                    this.resolution.add(map);
                    i++;
                }
            } else {
                list = new HashMap();
                list.put("title", "默认");
                list.put("src", "http://103.51.15.118:18060/mahua_adult2/3741/B408A2A01174F062DABA060EDE98002B/B408A2A01174F062DABA060EDE98002B_17c0790c75a343a589c5979e694a32fd.mp4/index.m3u8");
                this.resolution.add(list);
            }
            VideoResolutionView.setMapList(this.resolution);
            this.player.provideView().post(new PlayerView$7(this));
            list = new HashMap();
            list.put("success", Boolean.valueOf(true));
            nativeViewPlugin$NativeView$MethodCallback.run(list);
            return;
        }
        Object obj = "请使用播放器版本sdk";
        Toast.makeText(getContext(), obj, 0).show();
        Log.e("MethodHandler", obj);
        nativeViewPlugin$NativeView$MethodCallback.run(null);
    }

    public void requestResolution(final Map map) {
        Map hashMap = new HashMap();
        Map hashMap2 = new HashMap();
        String str = "key";
        hashMap2.put(str, map.get(str));
        str = "title";
        hashMap2.put(str, map.get(str));
        hashMap.put("type", "src");
        hashMap.put("value", hashMap2);
        Logger.i("start request resolution");
        sendEvent(hashMap, new JSResponseListener() {
            public void onResponse(Object obj) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("response request resolution");
                stringBuilder.append(obj.toString());
                Logger.i(stringBuilder.toString());
                PlayerView.this.resolutionMap.put(obj, map);
            }
        });
    }

    public void startPlay(int i) {
        this.startResolution = i;
        Map map = (Map) this.resolution.get(i);
        String str = "callback";
        if (map.get(str) == null || !((Boolean) map.get(str)).booleanValue()) {
            this.player.onVideoReset();
            this.player.setUp((String) map.get("src"), true, "");
            this.player.setResolution((String) map.get("title"));
            this.player.startPlayLogic();
            this.player.setSeekOnStart(this.startTime);
            return;
        }
        requestResolution(map);
    }

    public void playEnd() {
        sendEvent("", new JSResponseListener() {
            public void onResponse(Object obj) {
            }
        });
    }

    private void initDialogFrameLayout() {
        this.playerDialogFrameLayout = new PlayerDialogFrameLayout(getContext());
        getWebViewFragment().getNativeLayer().addView(this.playerDialogFrameLayout);
        this.playerDialogFrameLayout.setCallback(new Callback() {
            public void showControlWidget() {
                PlayerView.this.player.onClickUiToggle();
            }

            public void onViewDismiss(int i) {
                if (i == 0) {
                    PlayerView.this.startResolutionUI();
                } else if (i == 1) {
                    PlayerView.this.startSpeedUI();
                } else if (i == 2) {
                    PlayerView.this.startScaleModel();
                }
            }

            public void onVisibleChange(int i) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("visible:");
                stringBuilder.append(i);
                Logger.i(stringBuilder.toString());
            }
        });
    }

    private void startScaleModel() {
        if (this.playerDialogFrameLayout == null) {
            initDialogFrameLayout();
        }
        this.player.hideAllWidget();
        BasePlayerDialogView videoScaleView = new VideoScaleView(getContext());
        videoScaleView.setPlayerDialogCallback(new VideoScalePlayCallback() {
            public void scaleChange(int i, int i2, String str) {
                if (PlayerView.this.player != 0) {
                    GSYVideoType.setShowType(i);
                    PlayerView.this.player.changeTextureViewShowType();
                }
                PlayerView.this.playerDialogFrameLayout.dismissView();
            }
        });
        this.playerDialogFrameLayout.addContentView(videoScaleView);
        this.playerDialogFrameLayout.setCanceledOnTouchOutside(true);
        this.playerDialogFrameLayout.show();
    }

    private void startResolutionUI() {
        if (this.playerDialogFrameLayout == null) {
            initDialogFrameLayout();
        }
        this.player.hideAllWidget();
        BasePlayerDialogView videoResolutionView = new VideoResolutionView(getContext());
        videoResolutionView.refresh(this.resolution);
        videoResolutionView.setClickListener(new ClickListener() {
            public void onCancel() {
                PlayerView.this.playerDialogFrameLayout.dismissView();
            }

            public void onSelected(int i) {
                int currentPositionWhenPlaying = PlayerView.this.player.getCurrentPositionWhenPlaying();
                PlayerView.this.startPlay(i);
                PlayerView.this.player.setSeekOnStart((long) currentPositionWhenPlaying);
                PlayerView.this.playerDialogFrameLayout.dismissView();
            }
        });
        this.playerDialogFrameLayout.addContentView(videoResolutionView);
        this.playerDialogFrameLayout.setCanceledOnTouchOutside(true);
        this.playerDialogFrameLayout.show();
    }

    public void startSettingUI() {
        if (this.player != null) {
            if (this.playerDialogFrameLayout == null) {
                initDialogFrameLayout();
            }
            this.player.hideAllWidget();
            BasePlayerDialogView videoSettingView = new VideoSettingView(getContext());
            videoSettingView.refreshData(initSettingData());
            videoSettingView.setSettingClickCallBack(new VideoSettingView$SettingClickCallBack() {
                public void onSettingCallBack(int i) {
                    PlayerView.this.playerDialogFrameLayout.dismissView(i);
                }
            });
            this.playerDialogFrameLayout.addContentView(videoSettingView);
            this.playerDialogFrameLayout.setCanceledOnTouchOutside(true);
            this.playerDialogFrameLayout.show();
        }
    }

    private List<SettingData> initSettingData() {
        List<SettingData> arrayList = new ArrayList();
        SettingData settingData = new SettingData();
        settingData.setImageRes(R.mipmap.icon_player_pop_clarity);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getContext().getString(R.string.resolutions));
        String str = " · ";
        stringBuilder.append(str);
        settingData.setName(stringBuilder.toString());
        settingData.setSelectIndex(VideoResolutionView.SELECT_POSITION);
        arrayList.add(settingData);
        settingData = new SettingData();
        settingData.setImageRes(R.mipmap.icon_player_pop_speed);
        stringBuilder = new StringBuilder();
        stringBuilder.append(getContext().getString(R.string.speed));
        stringBuilder.append(str);
        settingData.setName(stringBuilder.toString());
        settingData.setSelectIndex(VideoSpeedPlayView.videoPlaySpeedType);
        arrayList.add(settingData);
        settingData = new SettingData();
        settingData.setImageRes(R.mipmap.icon_player_pop_scale);
        stringBuilder = new StringBuilder();
        stringBuilder.append(getContext().getString(R.string.scale));
        stringBuilder.append(str);
        settingData.setName(stringBuilder.toString());
        settingData.setSelectIndex(VideoSpeedPlayView.videoPlaySpeedType);
        arrayList.add(settingData);
        return arrayList;
    }

    private void startSpeedUI() {
        if (this.player != null) {
            if (this.playerDialogFrameLayout == null) {
                initDialogFrameLayout();
            }
            this.player.hideAllWidget();
            BasePlayerDialogView videoSpeedPlayView = new VideoSpeedPlayView(getContext());
            videoSpeedPlayView.setPlayerDialogCallback(new VideoSpeedPlayCallback() {
                public void speedPlay(float f, float f2, String str) {
                    PlayerView.this.player.onVideoSpeedPlay(f, f2, str);
                    PlayerView.this.playerDialogFrameLayout.dismissView();
                }
            });
            this.playerDialogFrameLayout.addContentView(videoSpeedPlayView);
            this.playerDialogFrameLayout.setCanceledOnTouchOutside(true);
            this.playerDialogFrameLayout.show();
        }
    }

    @RequiresApi(api = 17)
    @SuppressLint({"SourceLockedOrientationActivity"})
    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        try {
            Logger.i("initialize", obj.toString());
            initPlayer();
            getWebViewFragment().addListener(this);
            getWebViewFragment().setRequestedOrientation(1);
            this.defaultRequestOrientation = getWebViewFragment().getActivity().getRequestedOrientation();
            try {
                if (this.player != null) {
                    initParams(obj);
                    initLayout();
                }
            } catch (Object obj2) {
                obj2.printStackTrace();
            }
        } catch (Object obj22) {
            obj22.printStackTrace();
            Log.w("onInitialize", "请加入播放器版本sdk");
        }
    }

    protected void initParams(Object obj) {
        if (obj != null) {
            Map map = (Map) obj;
            String str = "autoplay";
            if (map.get(str) != null) {
                this.autoPlay = ((Boolean) map.get(str)).booleanValue();
            }
            str = "portrait";
            if (map.containsKey(str)) {
                this.portrait = ((Boolean) map.get(str)).booleanValue();
            }
            str = "localPlay";
            if (map.containsKey(str)) {
                this.isLocal = ((Boolean) map.get(str)).booleanValue();
            }
            str = "cover";
            if (map.get(str) != null) {
                this.cover = String.valueOf(map.get(str));
            }
            str = "control";
            if (map.get(str) != null) {
                this.isNeedControl = ((Boolean) map.get(str)).booleanValue();
                this.player.setControl(this.isNeedControl);
            }
            map.containsKey("collectSelectImg");
            map.containsKey("mainColor");
            str = "startTime";
            this.startTime = map.get(str) == null ? 0 : ((Number) map.get(str)).longValue() * 1000;
        }
    }

    public void initPlayer() {
        this.player = new CommonPlayerView(getContext());
    }

    private void initLayout() {
        this.player.provideView().setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(this.player.provideView());
        String str = this.cover;
        if (str != null) {
            this.player.setCover(str);
        }
        this.player.setPlayerControllerCallBack(this);
        this.orientationUtils = new OrientationUtils(getWebViewFragment().getActivity(), this.player.provideView());
        this.orientationUtils.setEnable(false);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.layoutParams = (LayoutParams) getLayoutParams();
        this.landWidth = this.layoutParams.width;
        this.landHeight = this.layoutParams.height;
        this.rect = new Rect();
        this.rect.left = this.layoutParams.leftMargin;
        this.rect.right = this.layoutParams.rightMargin;
        this.rect.top = this.layoutParams.topMargin;
        this.rect.bottom = this.layoutParams.bottomMargin;
        this.X = (int) getX();
        this.Y = (int) getY();
        this.player.setIfCurrentIsFullscreen(false);
        this.player.startClick(new PlayerView$22(this));
        this.orientationEventListener = new PlayerView$23(this, getWebViewFragment().getContext());
        if (!this.portrait && !this.isLocal) {
            this.orientationEventListener.enable();
        }
    }

    public void onWebPause() {
        super.onWebPause();
        IPlayer iPlayer = this.player;
        if (iPlayer != null) {
            iPlayer.onVideoPause();
        }
    }

    public void onWebResume() {
        super.onWebResume();
        IPlayer iPlayer = this.player;
        if (iPlayer != null) {
            iPlayer.onVideoResume();
        }
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    public void setFullscreen(boolean z) {
        if (this._isFullscreen != z) {
            this._isFullscreen = z;
            if (z) {
                this.portraitLock = true;
                this.landscapeLock = false;
                z = getWebViewFragment().getActivity().getRequestedOrientation();
                if (z) {
                    this.oldPortrait = 1;
                    if (this.player.getVerticalScreen()) {
                        getWebViewFragment().setRequestedOrientation(1);
                    } else {
                        getWebViewFragment().setRequestedOrientation(0);
                    }
                } else if (!z) {
                    this.oldPortrait = 0;
                } else if (z) {
                    this.oldPortrait = 1;
                    if (this.player.getVerticalScreen()) {
                        getWebViewFragment().setRequestedOrientation(1);
                    } else {
                        getWebViewFragment().setRequestedOrientation(11);
                    }
                }
                getWebViewFragment().getActivity().getWindow().setFlags(1024, 1024);
                DeviceUtils.setFullScreen(getWebViewFragment().getActivity());
                hideNavKey(getWebViewFragment().getActivity());
                z = this.layoutParams;
                z.width = -1;
                z.height = -1;
                z.setMargins(0, 0, 0, 0);
                setLayoutParams(this.layoutParams);
                setXY(0, 0);
                getWebViewFragment().closeButtonHidden(false);
                this.player.setIfCurrentIsFullscreen(true);
                this.player.onFullScreen();
            } else {
                this.landscapeLock = true;
                this.portraitLock = false;
                getWebViewFragment().setRequestedOrientation(1);
                getWebViewFragment().getActivity().getWindow().clearFlags(1024);
                DeviceUtils.cancelFullScreen(getWebViewFragment().getActivity());
                showNavKey(getWebViewFragment().getActivity());
                getWebViewFragment().setNavigationBarTextStyle();
                z = this.layoutParams;
                z.width = this.landWidth;
                z.height = this.landHeight;
                Rect rect = this.rect;
                z.setMargins(rect.left, rect.top, rect.right, rect.bottom);
                setLayoutParams(this.layoutParams);
                setXY(this.X, this.Y);
                getWebViewFragment().closeButtonHidden(true);
                this.player.setIfCurrentIsFullscreen(false);
                this.player.quiteFullScreen();
                if (this.oldOrientation) {
                    this.oldOrientation = 1;
                }
            }
        }
    }

    public static void hideNavKey(Context context) {
        if (VERSION.SDK_INT >= 19) {
            ((Activity) context).getWindow().getDecorView().setSystemUiVisibility(2562);
        } else {
            ((Activity) context).getWindow().getDecorView().setSystemUiVisibility(ApkSignerV2.SIGNATURE_ECDSA_WITH_SHA512);
        }
    }

    public static void showNavKey(Activity activity) {
        int i = VERSION.SDK_INT;
        if (i > 11 && i < 19) {
            activity.getWindow().getDecorView().setSystemUiVisibility(0);
        } else if (VERSION.SDK_INT >= 19) {
            activity.getWindow().getDecorView().setSystemUiVisibility(4);
        }
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    public void onDestroy() {
        super.onDestroy();
        this.orientationEventListener.disable();
        IPlayer iPlayer = this.player;
        if (iPlayer != null) {
            iPlayer.release();
        }
    }

    public void showSetting() {
        startSettingUI();
    }

    public void reTry() {
        if (this.player != null) {
            startPlay(this.startResolution);
        }
    }

    public void onBackClick(boolean z) {
        Log.e("on back is full", z ? "true" : "false");
        if (z) {
            setFullscreen(this._isFullscreen ^ true);
            return;
        }
        z = new HashMap();
        z.put("type", "back");
        z.put("success", Boolean.valueOf(true));
        sendEvent(z, null);
    }

    public boolean onBackPressed() {
        if (this.player == null) {
            return false;
        }
        PlayerDialogFrameLayout playerDialogFrameLayout = this.playerDialogFrameLayout;
        if (playerDialogFrameLayout != null && playerDialogFrameLayout.isShowing()) {
            this.playerDialogFrameLayout.dismissView();
            return true;
        } else if (!this.player.isIfCurrentIsFullscreen()) {
            return false;
        } else {
            this.player.getFullscreenButton().callOnClick();
            return true;
        }
    }
}
