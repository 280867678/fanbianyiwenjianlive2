package com.gen.p060mh.webapp_extensions.views.player;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.support.annotation.RequiresApi;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.OrientationEventListener;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.gen.p060mh.webapp_extensions.R$mipmap;
import com.gen.p060mh.webapp_extensions.R$string;
import com.gen.p060mh.webapp_extensions.adapter.ResolutionAdapter;
import com.gen.p060mh.webapp_extensions.adapter.SettingViewAdapter;
import com.gen.p060mh.webapp_extensions.utils.DeviceUtils;
import com.gen.p060mh.webapp_extensions.views.player.PlayerDialogFrameLayout;
import com.gen.p060mh.webapp_extensions.views.player.VideoScaleView;
import com.gen.p060mh.webapp_extensions.views.player.VideoSettingView;
import com.gen.p060mh.webapp_extensions.views.player.VideoSpeedPlayView;
import com.gen.p060mh.webapps.listener.BackListener;
import com.gen.p060mh.webapps.listener.JSResponseListener;
import com.gen.p060mh.webapps.pugins.NativeViewPlugin;
import com.gen.p060mh.webapps.utils.Logger;
import com.gen.p060mh.webapps.utils.ResourcesLoader;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.views.player.PlayerView */
public class PlayerView extends NativeViewPlugin.NativeView implements PlayerControllerCallBack, BackListener {

    /* renamed from: X */
    protected int f1361X = 0;

    /* renamed from: Y */
    protected int f1362Y = 0;
    protected boolean _isFullscreen = false;
    protected boolean autoFull;
    protected boolean autoPlay = true;
    protected String cover;
    protected int defaultRequestOrientation = 0;
    private NativeViewPlugin.NativeView.MethodHandler getCurrentTime = new NativeViewPlugin.NativeView.MethodHandler() {
        /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.C171515 */

        @Override // com.gen.p060mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            HashMap hashMap = new HashMap();
            hashMap.put("time", Integer.valueOf(PlayerView.this.player.getCurrentPositionWhenPlaying() / 1000));
            if (PlayerView.this.player == null) {
                hashMap = null;
            }
            methodCallback.run(hashMap);
        }
    };
    private NativeViewPlugin.NativeView.MethodHandler getDuration = new NativeViewPlugin.NativeView.MethodHandler() {
        /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.C171616 */

        @Override // com.gen.p060mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            HashMap hashMap = new HashMap();
            hashMap.put("result", Integer.valueOf(PlayerView.this.player.getDuration() / 1000));
            if (PlayerView.this.player == null) {
                hashMap = null;
            }
            methodCallback.run(hashMap);
        }
    };
    private NativeViewPlugin.NativeView.MethodHandler isFullscreen = new NativeViewPlugin.NativeView.MethodHandler() {
        /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.C171313 */

        @Override // com.gen.p060mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (PlayerView.this.player != null) {
                HashMap hashMap = new HashMap();
                hashMap.put("result", Boolean.valueOf(PlayerView.this._isFullscreen));
                methodCallback.run(hashMap);
            }
        }
    };
    protected boolean isLocal;
    protected boolean isNeedControl = true;
    private NativeViewPlugin.NativeView.MethodHandler isPlaying = new NativeViewPlugin.NativeView.MethodHandler() {
        /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.C17253 */

        @Override // com.gen.p060mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            IPlayer iPlayer = PlayerView.this.player;
            if (iPlayer != null) {
                boolean isPlaying = iPlayer.isPlaying();
                HashMap hashMap = new HashMap();
                hashMap.put("result", Boolean.valueOf(isPlaying));
                methodCallback.run(hashMap);
            }
        }
    };
    protected int landHeight;
    protected int landWidth;
    private boolean landscapeLock = false;
    protected FrameLayout.LayoutParams layoutParams;
    protected int oldOrientation = 1;
    protected int oldPortrait = 0;
    protected OrientationEventListener orientationEventListener;
    protected OrientationUtils orientationUtils;
    private NativeViewPlugin.NativeView.MethodHandler pause = new NativeViewPlugin.NativeView.MethodHandler() {
        /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.C170710 */

        @Override // com.gen.p060mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            IPlayer iPlayer = PlayerView.this.player;
            if (iPlayer != null) {
                iPlayer.provideView().post(new Runnable() {
                    /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.C170710.RunnableC17081 */

                    public void run() {
                        PlayerView playerView = PlayerView.this;
                        playerView.startTime = (long) playerView.player.getCurrentPositionWhenPlaying();
                        PlayerView.this.player.onVideoPause();
                    }
                });
                HashMap hashMap = new HashMap();
                hashMap.put("success", true);
                methodCallback.run(hashMap);
            }
        }
    };
    private NativeViewPlugin.NativeView.MethodHandler play = new NativeViewPlugin.NativeView.MethodHandler() {
        /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.C17339 */

        @Override // com.gen.p060mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            IPlayer iPlayer = PlayerView.this.player;
            if (iPlayer != null) {
                iPlayer.provideView().post(new Runnable() {
                    /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.C17339.RunnableC17341 */

                    public void run() {
                        PlayerView.this.player.startPlayLogic();
                        PlayerView playerView = PlayerView.this;
                        playerView.player.setSeekOnStart(playerView.startTime);
                    }
                });
                HashMap hashMap = new HashMap();
                hashMap.put("success", true);
                methodCallback.run(hashMap);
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
    private NativeViewPlugin.NativeView.MethodHandler seek = new NativeViewPlugin.NativeView.MethodHandler() {
        /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.C170911 */

        @Override // com.gen.p060mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (PlayerView.this.player != null) {
                final long longValue = ((Number) list.get(0)).longValue();
                PlayerView.this.player.provideView().post(new Runnable() {
                    /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.C170911.RunnableC17101 */

                    public void run() {
                        PlayerView.this.player.seekTo(longValue * 1000);
                    }
                });
                HashMap hashMap = new HashMap();
                hashMap.put("success", true);
                methodCallback.run(hashMap);
            }
        }
    };
    private NativeViewPlugin.NativeView.MethodHandler setFullscreen = new NativeViewPlugin.NativeView.MethodHandler() {
        /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.C171112 */

        @Override // com.gen.p060mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            String str;
            if (PlayerView.this.player != null) {
                final boolean booleanValue = ((Boolean) list.get(0)).booleanValue();
                if (booleanValue && (str = (String) list.get(1)) != null && !"portrait".equals(str)) {
                    "landscape".equals(str);
                }
                Logger.m1711i(list.toString());
                PlayerView.this.player.provideView().post(new Runnable() {
                    /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.C171112.RunnableC17121 */

                    public void run() {
                        PlayerView.this.setFullscreen(booleanValue);
                    }
                });
                HashMap hashMap = new HashMap();
                hashMap.put("success", true);
                methodCallback.run(hashMap);
            }
        }
    };
    private NativeViewPlugin.NativeView.MethodHandler setLogo = new NativeViewPlugin.NativeView.MethodHandler() {
        /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.C17264 */

        @Override // com.gen.p060mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(final List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            IPlayer iPlayer = PlayerView.this.player;
            if (iPlayer != null) {
                iPlayer.provideView().post(new Runnable() {
                    /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.C17264.RunnableC17271 */

                    public void run() {
                        String valueOf = String.valueOf(list.get(0));
                        if (valueOf.startsWith("/wocker_div")) {
                            valueOf = "http://" + ResourcesLoader.WORK_HOST + valueOf;
                        }
                        PlayerView.this.player.setLogo(valueOf);
                    }
                });
                HashMap hashMap = new HashMap();
                hashMap.put("success", true);
                methodCallback.run(hashMap);
            }
        }
    };
    private NativeViewPlugin.NativeView.MethodHandler setLoop = new NativeViewPlugin.NativeView.MethodHandler() {
        /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.C17285 */

        @Override // com.gen.p060mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(final List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            Logger.m1711i("setPlaySrc" + list.toString());
            IPlayer iPlayer = PlayerView.this.player;
            if (iPlayer != null) {
                iPlayer.provideView().post(new Runnable() {
                    /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.C17285.RunnableC17291 */

                    public void run() {
                        PlayerView.this.player.setLoopPlay(Boolean.valueOf(String.valueOf(list.get(0))).booleanValue());
                    }
                });
            }
            HashMap hashMap = new HashMap();
            hashMap.put("success", true);
            methodCallback.run(hashMap);
        }
    };
    private NativeViewPlugin.NativeView.MethodHandler setPlaySrc = new NativeViewPlugin.NativeView.MethodHandler() {
        /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.C17051 */

        @Override // com.gen.p060mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(final List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            Logger.m1711i("setPlaySrc" + list.toString());
            IPlayer iPlayer = PlayerView.this.player;
            if (iPlayer != null) {
                iPlayer.provideView().post(new Runnable() {
                    /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.C17051.RunnableC17061 */

                    public void run() {
                        if (PlayerView.this.resolutionMap.get(list.get(0)) != null) {
                            ((Map) PlayerView.this.resolutionMap.get(list.get(0))).put("src", list.get(1));
                        }
                        PlayerView.this.player.setUp(String.valueOf(list.get(1)), true, "");
                        PlayerView.this.player.startPlayLogic();
                        PlayerView playerView = PlayerView.this;
                        playerView.player.setSeekOnStart(playerView.startTime);
                    }
                });
                HashMap hashMap = new HashMap();
                hashMap.put("success", true);
                methodCallback.run(hashMap);
            }
        }
    };
    protected NativeViewPlugin.NativeView.MethodHandler setResolutions = new NativeViewPlugin.NativeView.MethodHandler() {
        /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.C17306 */

        @Override // com.gen.p060mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            Logger.m1711i("setResolutions" + list.toString());
            PlayerView.this.doSetResolutions(list, methodCallback);
        }
    };
    protected int startResolution = 0;
    protected long startTime = 0;
    private NativeViewPlugin.NativeView.MethodHandler volume = new NativeViewPlugin.NativeView.MethodHandler() {
        /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.C17202 */

        @Override // com.gen.p060mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            IPlayer iPlayer = PlayerView.this.player;
            if (iPlayer != null) {
                float volume = iPlayer.getVolume();
                HashMap hashMap = new HashMap();
                hashMap.put("result", Float.valueOf(volume));
                methodCallback.run(hashMap);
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
        registerMethod("pause", this.pause);
        registerMethod("seek", this.seek);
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

    public void doSetResolutions(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
        if (this.player != null) {
            List list2 = (List) list.get(0);
            this.resolution = new ArrayList();
            this.startResolution = 0;
            if (list2.size() > 0) {
                for (int i = 0; i < list2.size(); i++) {
                    Map map = (Map) list2.get(i);
                    if (map.get("default") != null && ((Boolean) map.get("default")).booleanValue()) {
                        this.startResolution = i;
                        VideoResolutionView.SELECT_POSITION = this.startResolution;
                    }
                    this.resolution.add(map);
                }
            } else {
                HashMap hashMap = new HashMap();
                hashMap.put(ConstantUtils.WEB_VIEW_TITLE, "默认");
                hashMap.put("src", "http://103.51.15.118:18060/mahua_adult2/3741/B408A2A01174F062DABA060EDE98002B/B408A2A01174F062DABA060EDE98002B_17c0790c75a343a589c5979e694a32fd.mp4/index.m3u8");
                this.resolution.add(hashMap);
            }
            VideoResolutionView.setMapList(this.resolution);
            this.player.provideView().post(new Runnable() {
                /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.RunnableC17317 */

                public void run() {
                    PlayerView playerView = PlayerView.this;
                    Map map = (Map) playerView.resolution.get(playerView.startResolution);
                    if (map.get("callback") == null || !((Boolean) map.get("callback")).booleanValue()) {
                        PlayerView.this.player.onVideoReset();
                        PlayerView.this.player.setUp((String) map.get("src"), true, "");
                        PlayerView.this.player.setResolution((String) map.get(ConstantUtils.WEB_VIEW_TITLE));
                        PlayerView playerView2 = PlayerView.this;
                        if (playerView2.autoPlay) {
                            playerView2.player.startPlayLogic();
                            return;
                        }
                        return;
                    }
                    PlayerView.this.requestResolution(map);
                }
            });
            HashMap hashMap2 = new HashMap();
            hashMap2.put("success", true);
            methodCallback.run(hashMap2);
            return;
        }
        Toast.makeText(getContext(), "请使用播放器版本sdk", 0).show();
        Log.e("MethodHandler", "请使用播放器版本sdk");
        methodCallback.run(null);
    }

    public void requestResolution(final Map map) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("key", map.get("key"));
        hashMap2.put(ConstantUtils.WEB_VIEW_TITLE, map.get(ConstantUtils.WEB_VIEW_TITLE));
        hashMap.put("type", "src");
        hashMap.put("value", hashMap2);
        Logger.m1711i("start request resolution");
        sendEvent(hashMap, new JSResponseListener() {
            /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.C17328 */

            @Override // com.gen.p060mh.webapps.listener.JSResponseListener
            public void onResponse(Object obj) {
                Logger.m1711i("response request resolution" + obj.toString());
                PlayerView.this.resolutionMap.put(obj, map);
            }
        });
    }

    public void startPlay(int i) {
        this.startResolution = i;
        Map map = (Map) this.resolution.get(i);
        if (map.get("callback") == null || !((Boolean) map.get("callback")).booleanValue()) {
            this.player.onVideoReset();
            this.player.setUp((String) map.get("src"), true, "");
            this.player.setResolution((String) map.get(ConstantUtils.WEB_VIEW_TITLE));
            this.player.startPlayLogic();
            this.player.setSeekOnStart(this.startTime);
            return;
        }
        requestResolution(map);
    }

    public void playEnd() {
        sendEvent("", new JSResponseListener(this) {
            /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.C171414 */

            @Override // com.gen.p060mh.webapps.listener.JSResponseListener
            public void onResponse(Object obj) {
            }
        });
    }

    private void initDialogFrameLayout() {
        this.playerDialogFrameLayout = new PlayerDialogFrameLayout(getContext());
        getWebViewFragment().getNativeLayer().addView(this.playerDialogFrameLayout);
        this.playerDialogFrameLayout.setCallback(new PlayerDialogFrameLayout.Callback() {
            /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.C171717 */

            @Override // com.gen.p060mh.webapp_extensions.views.player.PlayerDialogFrameLayout.Callback
            public void showControlWidget() {
                PlayerView.this.player.onClickUiToggle();
            }

            @Override // com.gen.p060mh.webapp_extensions.views.player.PlayerDialogFrameLayout.Callback
            public void onViewDismiss(int i) {
                if (i == 0) {
                    PlayerView.this.startResolutionUI();
                } else if (i == 1) {
                    PlayerView.this.startSpeedUI();
                } else if (i == 2) {
                    PlayerView.this.startScaleModel();
                }
            }

            @Override // com.gen.p060mh.webapp_extensions.views.player.PlayerDialogFrameLayout.Callback
            public void onVisibleChange(int i) {
                Logger.m1711i("visible:" + i);
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void startScaleModel() {
        if (this.playerDialogFrameLayout == null) {
            initDialogFrameLayout();
        }
        this.player.hideAllWidget();
        VideoScaleView videoScaleView = new VideoScaleView(getContext());
        videoScaleView.setPlayerDialogCallback(new VideoScaleView.VideoScalePlayCallback() {
            /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.C171818 */

            @Override // com.gen.p060mh.webapp_extensions.views.player.VideoScaleView.VideoScalePlayCallback
            public void scaleChange(int i, int i2, String str) {
                if (PlayerView.this.player != null) {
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

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void startResolutionUI() {
        if (this.playerDialogFrameLayout == null) {
            initDialogFrameLayout();
        }
        this.player.hideAllWidget();
        VideoResolutionView videoResolutionView = new VideoResolutionView(getContext());
        videoResolutionView.refresh(this.resolution);
        videoResolutionView.setClickListener(new ResolutionAdapter.ClickListener() {
            /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.C171919 */

            @Override // com.gen.p060mh.webapp_extensions.adapter.ResolutionAdapter.ClickListener
            public void onCancel() {
                PlayerView.this.playerDialogFrameLayout.dismissView();
            }

            @Override // com.gen.p060mh.webapp_extensions.adapter.ResolutionAdapter.ClickListener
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
            VideoSettingView videoSettingView = new VideoSettingView(getContext());
            videoSettingView.refreshData(initSettingData());
            videoSettingView.setSettingClickCallBack(new VideoSettingView.SettingClickCallBack() {
                /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.C172120 */

                @Override // com.gen.p060mh.webapp_extensions.views.player.VideoSettingView.SettingClickCallBack
                public void onSettingCallBack(int i) {
                    PlayerView.this.playerDialogFrameLayout.dismissView(i);
                }
            });
            this.playerDialogFrameLayout.addContentView(videoSettingView);
            this.playerDialogFrameLayout.setCanceledOnTouchOutside(true);
            this.playerDialogFrameLayout.show();
        }
    }

    private List<SettingViewAdapter.SettingData> initSettingData() {
        ArrayList arrayList = new ArrayList();
        SettingViewAdapter.SettingData settingData = new SettingViewAdapter.SettingData();
        settingData.setImageRes(R$mipmap.icon_player_pop_clarity);
        settingData.setName(getContext().getString(R$string.resolutions) + " · ");
        settingData.setSelectIndex(VideoResolutionView.SELECT_POSITION);
        arrayList.add(settingData);
        SettingViewAdapter.SettingData settingData2 = new SettingViewAdapter.SettingData();
        settingData2.setImageRes(R$mipmap.icon_player_pop_speed);
        settingData2.setName(getContext().getString(R$string.speed) + " · ");
        settingData2.setSelectIndex(VideoSpeedPlayView.videoPlaySpeedType);
        arrayList.add(settingData2);
        SettingViewAdapter.SettingData settingData3 = new SettingViewAdapter.SettingData();
        settingData3.setImageRes(R$mipmap.icon_player_pop_scale);
        settingData3.setName(getContext().getString(R$string.scale) + " · ");
        settingData3.setSelectIndex(VideoSpeedPlayView.videoPlaySpeedType);
        arrayList.add(settingData3);
        return arrayList;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void startSpeedUI() {
        if (this.player != null) {
            if (this.playerDialogFrameLayout == null) {
                initDialogFrameLayout();
            }
            this.player.hideAllWidget();
            VideoSpeedPlayView videoSpeedPlayView = new VideoSpeedPlayView(getContext());
            videoSpeedPlayView.setPlayerDialogCallback(new VideoSpeedPlayView.VideoSpeedPlayCallback() {
                /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.C172221 */

                @Override // com.gen.p060mh.webapp_extensions.views.player.VideoSpeedPlayView.VideoSpeedPlayCallback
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

    @Override // com.gen.p060mh.webapps.pugins.NativeViewPlugin.NativeView
    @RequiresApi(api = 17)
    @SuppressLint({"SourceLockedOrientationActivity"})
    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        try {
            Logger.m1712i("initialize", obj.toString());
            initPlayer();
            getWebViewFragment().addListener(this);
            getWebViewFragment().setRequestedOrientation(1);
            this.defaultRequestOrientation = getWebViewFragment().getActivity().getRequestedOrientation();
            try {
                if (this.player != null) {
                    initParams(obj);
                    initLayout();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (NoClassDefFoundError e2) {
            e2.printStackTrace();
            Log.w("onInitialize", "请加入播放器版本sdk");
        }
    }

    /* access modifiers changed from: protected */
    public void initParams(Object obj) {
        if (obj != null) {
            Map map = (Map) obj;
            if (map.get("autoplay") != null) {
                this.autoPlay = ((Boolean) map.get("autoplay")).booleanValue();
            }
            if (map.containsKey("portrait")) {
                this.portrait = ((Boolean) map.get("portrait")).booleanValue();
            }
            if (map.containsKey("localPlay")) {
                this.isLocal = ((Boolean) map.get("localPlay")).booleanValue();
            }
            if (map.get("cover") != null) {
                this.cover = String.valueOf(map.get("cover"));
            }
            if (map.get("control") != null) {
                this.isNeedControl = ((Boolean) map.get("control")).booleanValue();
                this.player.setControl(this.isNeedControl);
            }
            map.containsKey("collectSelectImg");
            map.containsKey("mainColor");
            this.startTime = map.get("startTime") == null ? 0 : ((Number) map.get("startTime")).longValue() * 1000;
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
        new DisplayMetrics();
        this.layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        this.landWidth = this.layoutParams.width;
        this.landHeight = this.layoutParams.height;
        this.rect = new Rect();
        this.rect.left = this.layoutParams.leftMargin;
        this.rect.right = this.layoutParams.rightMargin;
        this.rect.top = this.layoutParams.topMargin;
        this.rect.bottom = this.layoutParams.bottomMargin;
        this.f1361X = (int) getX();
        this.f1362Y = (int) getY();
        this.player.setIfCurrentIsFullscreen(false);
        this.player.startClick(new View.OnClickListener() {
            /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.View$OnClickListenerC172322 */

            public void onClick(View view) {
                PlayerView playerView = PlayerView.this;
                playerView.setFullscreen(!playerView._isFullscreen);
            }
        });
        this.orientationEventListener = new OrientationEventListener(getWebViewFragment().getContext()) {
            /* class com.gen.p060mh.webapp_extensions.views.player.PlayerView.C172423 */

            public void onOrientationChanged(int i) {
                if (i > 355 || (i > 0 && i < 5)) {
                    PlayerView playerView = PlayerView.this;
                    if ((playerView.oldOrientation != 1 || playerView.landscapeLock) && !PlayerView.this.portraitLock) {
                        Log.e("xxx", "正竖屏");
                        if (PlayerView.this.getWebViewFragment().getActivity().getRequestedOrientation() != 1 || !PlayerView.this.player.getVerticalScreen()) {
                            PlayerView playerView2 = PlayerView.this;
                            playerView2.oldOrientation = 1;
                            playerView2.setFullscreen(false);
                            PlayerView.this.landscapeLock = false;
                            return;
                        }
                        PlayerView.this.landscapeLock = false;
                        return;
                    }
                }
                if ((i > 85 && i < 95) || (i > 265 && i < 275)) {
                    PlayerView playerView3 = PlayerView.this;
                    if ((playerView3.oldOrientation != 2 || playerView3.portraitLock) && !PlayerView.this.landscapeLock) {
                        Log.e("xxx", "90度 270度 横屏");
                        PlayerView playerView4 = PlayerView.this;
                        playerView4.oldOrientation = 2;
                        playerView4.setFullscreen(true);
                        PlayerView.this.portraitLock = false;
                    }
                }
            }
        };
        if (!this.portrait && !this.isLocal) {
            this.orientationEventListener.enable();
        }
    }

    @Override // com.gen.p060mh.webapps.listener.WebappLifecycleObserver, com.gen.p060mh.webapps.pugins.NativeViewPlugin.NativeView
    public void onWebPause() {
        super.onWebPause();
        IPlayer iPlayer = this.player;
        if (iPlayer != null) {
            iPlayer.onVideoPause();
        }
    }

    @Override // com.gen.p060mh.webapps.listener.WebappLifecycleObserver, com.gen.p060mh.webapps.pugins.NativeViewPlugin.NativeView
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
                int requestedOrientation = getWebViewFragment().getActivity().getRequestedOrientation();
                if (requestedOrientation == 1) {
                    this.oldPortrait = 1;
                    if (this.player.getVerticalScreen()) {
                        getWebViewFragment().setRequestedOrientation(1);
                    } else {
                        getWebViewFragment().setRequestedOrientation(0);
                    }
                } else if (requestedOrientation == 0) {
                    this.oldPortrait = 0;
                } else if (requestedOrientation == 4) {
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
                FrameLayout.LayoutParams layoutParams2 = this.layoutParams;
                layoutParams2.width = -1;
                layoutParams2.height = -1;
                layoutParams2.setMargins(0, 0, 0, 0);
                setLayoutParams(this.layoutParams);
                setXY(0, 0);
                getWebViewFragment().closeButtonHidden(false);
                this.player.setIfCurrentIsFullscreen(true);
                this.player.onFullScreen();
                return;
            }
            this.landscapeLock = true;
            this.portraitLock = false;
            getWebViewFragment().setRequestedOrientation(1);
            getWebViewFragment().getActivity().getWindow().clearFlags(1024);
            DeviceUtils.cancelFullScreen(getWebViewFragment().getActivity());
            showNavKey(getWebViewFragment().getActivity());
            getWebViewFragment().setNavigationBarTextStyle();
            FrameLayout.LayoutParams layoutParams3 = this.layoutParams;
            layoutParams3.width = this.landWidth;
            layoutParams3.height = this.landHeight;
            Rect rect2 = this.rect;
            layoutParams3.setMargins(rect2.left, rect2.top, rect2.right, rect2.bottom);
            setLayoutParams(this.layoutParams);
            setXY(this.f1361X, this.f1362Y);
            getWebViewFragment().closeButtonHidden(true);
            this.player.setIfCurrentIsFullscreen(false);
            this.player.quiteFullScreen();
            if (this.oldOrientation == 2) {
                this.oldOrientation = 1;
            }
        }
    }

    public static void hideNavKey(Context context) {
        if (Build.VERSION.SDK_INT >= 19) {
            ((Activity) context).getWindow().getDecorView().setSystemUiVisibility(2562);
        } else {
            ((Activity) context).getWindow().getDecorView().setSystemUiVisibility(514);
        }
    }

    public static void showNavKey(Activity activity) {
        int i = Build.VERSION.SDK_INT;
        if (i > 11 && i < 19) {
            activity.getWindow().getDecorView().setSystemUiVisibility(0);
        } else if (Build.VERSION.SDK_INT >= 19) {
            activity.getWindow().getDecorView().setSystemUiVisibility(4);
        }
    }

    @Override // com.gen.p060mh.webapps.pugins.NativeViewPlugin.NativeView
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
            setFullscreen(!this._isFullscreen);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("type", "back");
        hashMap.put("success", true);
        sendEvent(hashMap, null);
    }

    @Override // com.gen.p060mh.webapps.listener.BackListener
    public boolean onBackPressed() {
        if (this.player == null) {
            return false;
        }
        PlayerDialogFrameLayout playerDialogFrameLayout2 = this.playerDialogFrameLayout;
        if (playerDialogFrameLayout2 != null && playerDialogFrameLayout2.isShowing()) {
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
