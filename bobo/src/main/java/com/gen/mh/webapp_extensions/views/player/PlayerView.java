package com.gen.mh.webapp_extensions.views.player;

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
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapp_extensions.adapter.ResolutionAdapter;
import com.gen.mh.webapp_extensions.adapter.SettingViewAdapter;
import com.gen.mh.webapp_extensions.utils.DeviceUtils;
import com.gen.mh.webapp_extensions.views.player.PlayerDialogFrameLayout;
import com.gen.mh.webapp_extensions.views.player.VideoScaleView;
import com.gen.mh.webapp_extensions.views.player.VideoSettingView;
import com.gen.mh.webapp_extensions.views.player.VideoSpeedPlayView;
import com.gen.mh.webapps.listener.BackListener;
import com.gen.mh.webapps.listener.JSResponseListener;
import com.gen.mh.webapps.pugins.NativeViewPlugin;
import com.gen.mh.webapps.utils.Logger;
import com.microsoft.appcenter.ingestion.models.CommonProperties;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kbuild.autoconf;

public class PlayerView extends NativeViewPlugin.NativeView implements PlayerControllerCallBack, BackListener {
    protected int X = 0;
    protected int Y = 0;
    protected boolean _isFullscreen = false;
    protected boolean autoFull;
    protected boolean autoPlay = true;
    protected String cover;
    protected int defaultRequestOrientation = 0;
    private NativeViewPlugin.NativeView.MethodHandler getCurrentTime = new NativeViewPlugin.NativeView.MethodHandler() {
        /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass15 */

        @Override // com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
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
        /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass16 */

        @Override // com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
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
        /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass13 */

        @Override // com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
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
        /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass3 */

        @Override // com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (PlayerView.this.player != null) {
                boolean isPlaying = PlayerView.this.player.isPlaying();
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
        /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass10 */

        @Override // com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (PlayerView.this.player != null) {
                PlayerView.this.player.provideView().post(new Runnable() {
                    /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass10.AnonymousClass1 */

                    public void run() {
                        PlayerView.this.startTime = (long) PlayerView.this.player.getCurrentPositionWhenPlaying();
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
        /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass9 */

        @Override // com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (PlayerView.this.player != null) {
                PlayerView.this.player.provideView().post(new Runnable() {
                    /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass9.AnonymousClass1 */

                    public void run() {
                        PlayerView.this.player.startPlayLogic();
                        PlayerView.this.player.setSeekOnStart(PlayerView.this.startTime);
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
        /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass11 */

        @Override // com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (PlayerView.this.player != null) {
                final long longValue = ((Number) list.get(0)).longValue();
                PlayerView.this.player.provideView().post(new Runnable() {
                    /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass11.AnonymousClass1 */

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
        /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass12 */

        @Override // com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            String str;
            if (PlayerView.this.player != null) {
                final boolean booleanValue = ((Boolean) list.get(0)).booleanValue();
                if (booleanValue && (str = (String) list.get(1)) != null && !"portrait".equals(str)) {
                    "landscape".equals(str);
                }
                Logger.i(list.toString());
                PlayerView.this.player.provideView().post(new Runnable() {
                    /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass12.AnonymousClass1 */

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
        /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass4 */

        @Override // com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(final List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (PlayerView.this.player != null) {
                PlayerView.this.player.provideView().post(new Runnable() {
                    /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass4.AnonymousClass1 */

                    public void run() {
                        PlayerView.this.player.setLogo(String.valueOf(list.get(0)));
                    }
                });
                HashMap hashMap = new HashMap();
                hashMap.put("success", true);
                methodCallback.run(hashMap);
            }
        }
    };
    private NativeViewPlugin.NativeView.MethodHandler setLoop = new NativeViewPlugin.NativeView.MethodHandler() {
        /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass5 */

        @Override // com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(final List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            Logger.i("setPlaySrc" + list.toString());
            if (PlayerView.this.player != null) {
                PlayerView.this.player.provideView().post(new Runnable() {
                    /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass5.AnonymousClass1 */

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
        /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass1 */

        @Override // com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(final List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            Logger.i("setPlaySrc" + list.toString());
            if (PlayerView.this.player != null) {
                PlayerView.this.player.provideView().post(new Runnable() {
                    /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass1.AnonymousClass1 */

                    public void run() {
                        if (PlayerView.this.resolutionMap.get(list.get(0)) != null) {
                            ((Map) PlayerView.this.resolutionMap.get(list.get(0))).put("src", list.get(1));
                        }
                        PlayerView.this.player.setUp(String.valueOf(list.get(1)), true, "");
                        PlayerView.this.player.startPlayLogic();
                        PlayerView.this.player.setSeekOnStart(PlayerView.this.startTime);
                    }
                });
                HashMap hashMap = new HashMap();
                hashMap.put("success", true);
                methodCallback.run(hashMap);
            }
        }
    };
    protected NativeViewPlugin.NativeView.MethodHandler setResolutions = new NativeViewPlugin.NativeView.MethodHandler() {
        /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass6 */

        @Override // com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            Logger.i("setResolutions" + list.toString());
            PlayerView.this.doSetResolutions(list, methodCallback);
        }
    };
    protected int startResolution = 0;
    protected long startTime = 0;
    private NativeViewPlugin.NativeView.MethodHandler volume = new NativeViewPlugin.NativeView.MethodHandler() {
        /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass2 */

        @Override // com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (PlayerView.this.player != null) {
                float volume = PlayerView.this.player.getVolume();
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
                    if (map.get(autoconf.CONFIG_BUILD_CONFIG_NAME) != null && ((Boolean) map.get(autoconf.CONFIG_BUILD_CONFIG_NAME)).booleanValue()) {
                        this.startResolution = i;
                        VideoResolutionView.SELECT_POSITION = this.startResolution;
                    }
                    this.resolution.add(map);
                }
            } else {
                HashMap hashMap = new HashMap();
                hashMap.put("title", "默认");
                hashMap.put("src", "http://103.51.15.118:18060/mahua_adult2/3741/B408A2A01174F062DABA060EDE98002B/B408A2A01174F062DABA060EDE98002B_17c0790c75a343a589c5979e694a32fd.mp4/index.m3u8");
                this.resolution.add(hashMap);
            }
            VideoResolutionView.setMapList(this.resolution);
            this.player.provideView().post(new Runnable() {
                /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass7 */

                public void run() {
                    Map map = (Map) PlayerView.this.resolution.get(PlayerView.this.startResolution);
                    if (map.get("callback") == null || !((Boolean) map.get("callback")).booleanValue()) {
                        PlayerView.this.player.onVideoReset();
                        PlayerView.this.player.setUp((String) map.get("src"), true, "");
                        PlayerView.this.player.setResolution((String) map.get("title"));
                        if (PlayerView.this.autoPlay) {
                            PlayerView.this.player.startPlayLogic();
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
        hashMap2.put(TransferTable.COLUMN_KEY, map.get(TransferTable.COLUMN_KEY));
        hashMap2.put("title", map.get("title"));
        hashMap.put("type", "src");
        hashMap.put(CommonProperties.VALUE, hashMap2);
        Logger.i("start request resolution");
        sendEvent(hashMap, new JSResponseListener() {
            /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass8 */

            @Override // com.gen.mh.webapps.listener.JSResponseListener
            public void onResponse(Object obj) {
                Logger.i("response request resolution" + obj.toString());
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
            this.player.setResolution((String) map.get("title"));
            this.player.startPlayLogic();
            this.player.setSeekOnStart(this.startTime);
            return;
        }
        requestResolution(map);
    }

    public void playEnd() {
        sendEvent("", new JSResponseListener() {
            /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass14 */

            @Override // com.gen.mh.webapps.listener.JSResponseListener
            public void onResponse(Object obj) {
            }
        });
    }

    private void initDialogFrameLayout() {
        this.playerDialogFrameLayout = new PlayerDialogFrameLayout(getContext());
        getWebViewFragment().getNativeLayer().addView(this.playerDialogFrameLayout);
        this.playerDialogFrameLayout.setCallback(new PlayerDialogFrameLayout.Callback() {
            /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass17 */

            @Override // com.gen.mh.webapp_extensions.views.player.PlayerDialogFrameLayout.Callback
            public void showControlWidget() {
                PlayerView.this.player.onClickUiToggle();
            }

            @Override // com.gen.mh.webapp_extensions.views.player.PlayerDialogFrameLayout.Callback
            public void onViewDismiss(int i) {
                if (i == 0) {
                    PlayerView.this.startResolutionUI();
                } else if (i == 1) {
                    PlayerView.this.startSpeedUI();
                } else if (i == 2) {
                    PlayerView.this.startScaleModel();
                }
            }

            @Override // com.gen.mh.webapp_extensions.views.player.PlayerDialogFrameLayout.Callback
            public void onVisibleChange(int i) {
                Logger.i("visible:" + i);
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
            /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass18 */

            @Override // com.gen.mh.webapp_extensions.views.player.VideoScaleView.VideoScalePlayCallback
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
            /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass19 */

            @Override // com.gen.mh.webapp_extensions.adapter.ResolutionAdapter.ClickListener
            public void onCancel() {
                PlayerView.this.playerDialogFrameLayout.dismissView();
            }

            @Override // com.gen.mh.webapp_extensions.adapter.ResolutionAdapter.ClickListener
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
                /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass20 */

                @Override // com.gen.mh.webapp_extensions.views.player.VideoSettingView.SettingClickCallBack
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
        settingData.setImageRes(R.mipmap.icon_player_pop_clarity);
        settingData.setName(getContext().getString(R.string.resolutions) + " · ");
        settingData.setSelectIndex(VideoResolutionView.SELECT_POSITION);
        arrayList.add(settingData);
        SettingViewAdapter.SettingData settingData2 = new SettingViewAdapter.SettingData();
        settingData2.setImageRes(R.mipmap.icon_player_pop_speed);
        settingData2.setName(getContext().getString(R.string.speed) + " · ");
        settingData2.setSelectIndex(VideoSpeedPlayView.videoPlaySpeedType);
        arrayList.add(settingData2);
        SettingViewAdapter.SettingData settingData3 = new SettingViewAdapter.SettingData();
        settingData3.setImageRes(R.mipmap.icon_player_pop_scale);
        settingData3.setName(getContext().getString(R.string.scale) + " · ");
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
                /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass21 */

                @Override // com.gen.mh.webapp_extensions.views.player.VideoSpeedPlayView.VideoSpeedPlayCallback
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

    @Override // com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView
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
        this.X = (int) getX();
        this.Y = (int) getY();
        this.player.setIfCurrentIsFullscreen(false);
        this.player.startClick(new View.OnClickListener() {
            /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass22 */

            public void onClick(View view) {
                PlayerView playerView = PlayerView.this;
                playerView.setFullscreen(!playerView._isFullscreen);
            }
        });
        this.orientationEventListener = new OrientationEventListener(getWebViewFragment().getContext()) {
            /* class com.gen.mh.webapp_extensions.views.player.PlayerView.AnonymousClass23 */

            public void onOrientationChanged(int i) {
                if ((i > 355 || (i > 0 && i < 5)) && ((PlayerView.this.oldOrientation != 1 || PlayerView.this.landscapeLock) && !PlayerView.this.portraitLock)) {
                    Log.e("xxx", "正竖屏");
                    if (PlayerView.this.getWebViewFragment().getActivity().getRequestedOrientation() != 1 || !PlayerView.this.player.getVerticalScreen()) {
                        PlayerView playerView = PlayerView.this;
                        playerView.oldOrientation = 1;
                        playerView.setFullscreen(false);
                        PlayerView.this.landscapeLock = false;
                        return;
                    }
                    PlayerView.this.landscapeLock = false;
                } else if ((i > 85 && i < 95) || (i > 265 && i < 275)) {
                    if ((PlayerView.this.oldOrientation != 2 || PlayerView.this.portraitLock) && !PlayerView.this.landscapeLock) {
                        Log.e("xxx", "90度 270度 横屏");
                        PlayerView playerView2 = PlayerView.this;
                        playerView2.oldOrientation = 2;
                        playerView2.setFullscreen(true);
                        PlayerView.this.portraitLock = false;
                    }
                }
            }
        };
        if (!this.portrait && !this.isLocal) {
            this.orientationEventListener.enable();
        }
    }

    @Override // com.gen.mh.webapps.listener.WebappLifecycleObserver, com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView
    public void onWebPause() {
        super.onWebPause();
        IPlayer iPlayer = this.player;
        if (iPlayer != null) {
            iPlayer.onVideoPause();
        }
    }

    @Override // com.gen.mh.webapps.listener.WebappLifecycleObserver, com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView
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
            layoutParams3.setMargins(this.rect.left, this.rect.top, this.rect.right, this.rect.bottom);
            setLayoutParams(this.layoutParams);
            setXY(this.X, this.Y);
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
        if (Build.VERSION.SDK_INT > 11 && Build.VERSION.SDK_INT < 19) {
            activity.getWindow().getDecorView().setSystemUiVisibility(0);
        } else if (Build.VERSION.SDK_INT >= 19) {
            activity.getWindow().getDecorView().setSystemUiVisibility(4);
        }
    }

    @Override // com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView
    @SuppressLint({"SourceLockedOrientationActivity"})
    public void onDestroy() {
        super.onDestroy();
        this.orientationEventListener.disable();
        IPlayer iPlayer = this.player;
        if (iPlayer != null) {
            iPlayer.release();
        }
    }

    @Override // com.gen.mh.webapp_extensions.views.player.PlayerControllerCallBack
    public void showSetting() {
        startSettingUI();
    }

    @Override // com.gen.mh.webapp_extensions.views.player.PlayerControllerCallBack
    public void reTry() {
        if (this.player != null) {
            startPlay(this.startResolution);
        }
    }

    @Override // com.gen.mh.webapp_extensions.views.player.PlayerControllerCallBack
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

    @Override // com.gen.mh.webapps.listener.BackListener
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
