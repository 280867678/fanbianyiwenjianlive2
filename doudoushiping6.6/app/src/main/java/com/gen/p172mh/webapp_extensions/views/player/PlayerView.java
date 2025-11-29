package com.gen.p172mh.webapp_extensions.views.player;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.support.annotation.AbstractC0213ak;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.OrientationEventListener;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.alipay.sdk.widget.C2812j;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapp_extensions.adapter.ResolutionAdapter;
import com.gen.p172mh.webapp_extensions.adapter.SettingViewAdapter;
import com.gen.p172mh.webapp_extensions.utils.C5450c;
import com.gen.p172mh.webapp_extensions.views.player.C5669f;
import com.gen.p172mh.webapp_extensions.views.player.C5672g;
import com.gen.p172mh.webapp_extensions.views.player.C5674h;
import com.gen.p172mh.webapp_extensions.views.player.PlayerDialogFrameLayout;
import com.gen.p172mh.webapps.listener.BackListener;
import com.gen.p172mh.webapps.listener.JSResponseListener;
import com.gen.p172mh.webapps.pugins.NativeViewPlugin;
import com.gen.p172mh.webapps.utils.Logger;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.video.WonderfulAreaDetailActivity;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.tencent.bugly.Bugly;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.views.player.PlayerView */
/* loaded from: classes4.dex */
public class PlayerView extends NativeViewPlugin.NativeView implements AbstractC5616c, BackListener {
    protected boolean autoFull;
    protected String cover;
    protected boolean isLocal;
    protected int landHeight;
    protected int landWidth;
    protected FrameLayout.LayoutParams layoutParams;
    protected OrientationEventListener orientationEventListener;
    protected OrientationUtils orientationUtils;
    protected AbstractC5615b player;
    protected PlayerDialogFrameLayout playerDialogFrameLayout;
    protected Rect rect;
    protected List resolution;
    protected boolean _isFullscreen = false;
    protected int oldPortrait = 0;
    protected boolean autoPlay = true;
    protected boolean portrait = true;
    protected boolean isNeedControl = true;
    protected int startResolution = 0;
    protected int defaultRequestOrientation = 0;
    protected long startTime = 0;

    /* renamed from: X */
    protected int f16228X = 0;

    /* renamed from: Y */
    protected int f16229Y = 0;
    protected int oldOrientation = 1;

    /* renamed from: a */
    private boolean f16230a = false;

    /* renamed from: b */
    private boolean f16231b = false;

    /* renamed from: c */
    private NativeViewPlugin.NativeView.MethodHandler f16232c = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.1
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(final List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            Logger.m51441i("setPlaySrc" + list.toString());
            if (PlayerView.this.player != null) {
                PlayerView.this.player.mo51765b().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (PlayerView.this.f16237h.get(list.get(0)) != null) {
                            ((Map) PlayerView.this.f16237h.get(list.get(0))).put("src", list.get(1));
                        }
                        PlayerView.this.player.setUp(String.valueOf(list.get(1)), true, "");
                        PlayerView.this.player.startPlayLogic();
                        PlayerView.this.player.setSeekOnStart(PlayerView.this.startTime);
                    }
                });
                HashMap hashMap = new HashMap();
                hashMap.put(C16398a.f51290X, true);
                methodCallback.run(hashMap);
            }
        }
    };

    /* renamed from: d */
    private NativeViewPlugin.NativeView.MethodHandler f16233d = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.12
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (PlayerView.this.player != null) {
                float volume = PlayerView.this.player.getVolume();
                HashMap hashMap = new HashMap();
                hashMap.put("result", Float.valueOf(volume));
                methodCallback.run(hashMap);
            }
        }
    };

    /* renamed from: e */
    private NativeViewPlugin.NativeView.MethodHandler f16234e = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.17
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (PlayerView.this.player != null) {
                boolean isPlaying = PlayerView.this.player.isPlaying();
                HashMap hashMap = new HashMap();
                hashMap.put("result", Boolean.valueOf(isPlaying));
                methodCallback.run(hashMap);
            }
        }
    };

    /* renamed from: f */
    private NativeViewPlugin.NativeView.MethodHandler f16235f = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.18
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(final List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (PlayerView.this.player != null) {
                PlayerView.this.player.mo51765b().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.18.1
                    @Override // java.lang.Runnable
                    public void run() {
                        PlayerView.this.player.setLogo(String.valueOf(list.get(0)));
                    }
                });
                HashMap hashMap = new HashMap();
                hashMap.put(C16398a.f51290X, true);
                methodCallback.run(hashMap);
            }
        }
    };

    /* renamed from: g */
    private NativeViewPlugin.NativeView.MethodHandler f16236g = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.19
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(final List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            Logger.m51441i("setPlaySrc" + list.toString());
            if (PlayerView.this.player != null) {
                PlayerView.this.player.mo51765b().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.19.1
                    @Override // java.lang.Runnable
                    public void run() {
                        PlayerView.this.player.setLoopPlay(Boolean.valueOf(String.valueOf(list.get(0))).booleanValue());
                    }
                });
            }
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, true);
            methodCallback.run(hashMap);
        }
    };
    protected NativeViewPlugin.NativeView.MethodHandler setResolutions = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.20
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            Logger.m51441i("setResolutions" + list.toString());
            PlayerView.this.doSetResolutions(list, methodCallback);
        }
    };

    /* renamed from: h */
    private Map<Object, Object> f16237h = new HashMap();

    /* renamed from: i */
    private NativeViewPlugin.NativeView.MethodHandler f16238i = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.23
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (PlayerView.this.player != null) {
                PlayerView.this.player.mo51765b().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.23.1
                    @Override // java.lang.Runnable
                    public void run() {
                        PlayerView.this.player.startPlayLogic();
                        PlayerView.this.player.setSeekOnStart(PlayerView.this.startTime);
                    }
                });
                HashMap hashMap = new HashMap();
                hashMap.put(C16398a.f51290X, true);
                methodCallback.run(hashMap);
            }
        }
    };

    /* renamed from: j */
    private NativeViewPlugin.NativeView.MethodHandler f16239j = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.2
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (PlayerView.this.player != null) {
                PlayerView.this.player.mo51765b().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        PlayerView.this.startTime = PlayerView.this.player.getCurrentPositionWhenPlaying();
                        PlayerView.this.player.onVideoPause();
                    }
                });
                HashMap hashMap = new HashMap();
                hashMap.put(C16398a.f51290X, true);
                methodCallback.run(hashMap);
            }
        }
    };

    /* renamed from: k */
    private NativeViewPlugin.NativeView.MethodHandler f16240k = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.3
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (PlayerView.this.player != null) {
                final long longValue = ((Number) list.get(0)).longValue();
                PlayerView.this.player.mo51765b().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        PlayerView.this.player.seekTo(longValue * 1000);
                    }
                });
                HashMap hashMap = new HashMap();
                hashMap.put(C16398a.f51290X, true);
                methodCallback.run(hashMap);
            }
        }
    };

    /* renamed from: l */
    private NativeViewPlugin.NativeView.MethodHandler f16241l = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.4
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            String str;
            if (PlayerView.this.player != null) {
                final boolean booleanValue = ((Boolean) list.get(0)).booleanValue();
                if (booleanValue && (str = (String) list.get(1)) != null && !"portrait".equals(str)) {
                    "landscape".equals(str);
                }
                Logger.m51441i(list.toString());
                PlayerView.this.player.mo51765b().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        PlayerView.this.setFullscreen(booleanValue);
                    }
                });
                HashMap hashMap = new HashMap();
                hashMap.put(C16398a.f51290X, true);
                methodCallback.run(hashMap);
            }
        }
    };

    /* renamed from: m */
    private NativeViewPlugin.NativeView.MethodHandler f16242m = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.5
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (PlayerView.this.player != null) {
                HashMap hashMap = new HashMap();
                hashMap.put("result", Boolean.valueOf(PlayerView.this._isFullscreen));
                methodCallback.run(hashMap);
            }
        }
    };

    /* renamed from: n */
    private NativeViewPlugin.NativeView.MethodHandler f16243n = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.7
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            HashMap hashMap = new HashMap();
            hashMap.put(AopConstants.TIME_KEY, Integer.valueOf(PlayerView.this.player.getCurrentPositionWhenPlaying() / 1000));
            if (PlayerView.this.player == null) {
                hashMap = null;
            }
            methodCallback.run(hashMap);
        }
    };

    /* renamed from: o */
    private NativeViewPlugin.NativeView.MethodHandler f16244o = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.8
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            HashMap hashMap = new HashMap();
            hashMap.put("result", Integer.valueOf(PlayerView.this.player.getDuration() / 1000));
            if (PlayerView.this.player == null) {
                hashMap = null;
            }
            methodCallback.run(hashMap);
        }
    };

    public AbstractC5615b getPlayer() {
        return this.player;
    }

    public PlayerView(Context context) {
        super(context);
        registerMethod("setResolutions", this.setResolutions);
        registerMethod("play", this.f16238i);
        registerMethod("pause", this.f16239j);
        registerMethod("seek", this.f16240k);
        registerMethod("getCurrentTime", this.f16243n);
        registerMethod("setLogo", this.f16235f);
        registerMethod("setPlaySrc", this.f16232c);
        registerMethod("setFullscreen", this.f16241l);
        registerMethod("isFullscreen", this.f16242m);
        registerMethod("isPlaying", this.f16234e);
        registerMethod("volume", this.f16233d);
        registerMethod("setLoop", this.f16236g);
        registerMethod("getDuration", this.f16244o);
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
                        C5668e.f16441h = this.startResolution;
                    }
                    this.resolution.add(map);
                }
            } else {
                HashMap hashMap = new HashMap();
                hashMap.put("title", C9025c.C9089w.C9094e.f30022g);
                hashMap.put("src", "http://103.51.15.118:18060/mahua_adult2/3741/B408A2A01174F062DABA060EDE98002B/B408A2A01174F062DABA060EDE98002B_17c0790c75a343a589c5979e694a32fd.mp4/index.m3u8");
                this.resolution.add(hashMap);
            }
            C5668e.m51689a((List<Map>) this.resolution);
            this.player.mo51765b().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.21
                @Override // java.lang.Runnable
                public void run() {
                    Map map2 = (Map) PlayerView.this.resolution.get(PlayerView.this.startResolution);
                    if (map2.get("callback") == null || !((Boolean) map2.get("callback")).booleanValue()) {
                        PlayerView.this.player.onVideoReset();
                        PlayerView.this.player.setUp((String) map2.get("src"), true, "");
                        PlayerView.this.player.setResolution((String) map2.get("title"));
                        if (PlayerView.this.autoPlay) {
                            PlayerView.this.player.startPlayLogic();
                            return;
                        }
                        return;
                    }
                    PlayerView.this.requestResolution(map2);
                }
            });
            HashMap hashMap2 = new HashMap();
            hashMap2.put(C16398a.f51290X, true);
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
        hashMap2.put(TransferTable.f7663g, map.get(TransferTable.f7663g));
        hashMap2.put("title", map.get("title"));
        hashMap.put("type", "src");
        hashMap.put("value", hashMap2);
        Logger.m51441i("start request resolution");
        sendEvent(hashMap, new JSResponseListener() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.22
            @Override // com.gen.p172mh.webapps.listener.JSResponseListener
            public void onResponse(Object obj) {
                Logger.m51441i("response request resolution" + obj.toString());
                PlayerView.this.f16237h.put(obj, map);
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
        sendEvent("", new JSResponseListener() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.6
            @Override // com.gen.p172mh.webapps.listener.JSResponseListener
            public void onResponse(Object obj) {
            }
        });
    }

    /* renamed from: a */
    private void m51861a() {
        this.playerDialogFrameLayout = new PlayerDialogFrameLayout(getContext());
        getWebViewFragment().getNativeLayer().addView(this.playerDialogFrameLayout);
        this.playerDialogFrameLayout.setCallback(new PlayerDialogFrameLayout.AbstractC5582a() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.9
            @Override // com.gen.p172mh.webapp_extensions.views.player.PlayerDialogFrameLayout.AbstractC5582a
            /* renamed from: a */
            public void mo51845a() {
                PlayerView.this.player.onClickUiToggle();
            }

            @Override // com.gen.p172mh.webapp_extensions.views.player.PlayerDialogFrameLayout.AbstractC5582a
            /* renamed from: a */
            public void mo51844a(int i) {
                if (i == 0) {
                    PlayerView.this.m51855c();
                } else if (i == 1) {
                    PlayerView.this.m51851e();
                } else if (i == 2) {
                    PlayerView.this.m51858b();
                }
            }

            @Override // com.gen.p172mh.webapp_extensions.views.player.PlayerDialogFrameLayout.AbstractC5582a
            /* renamed from: b */
            public void mo51843b(int i) {
                Logger.m51441i("visible:" + i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m51858b() {
        if (this.playerDialogFrameLayout == null) {
            m51861a();
        }
        this.player.hideAllWidget();
        C5669f fVar = new C5669f(getContext());
        fVar.m51841a((AbstractC5667d) new C5669f.AbstractC5671b() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.10
            @Override // com.gen.p172mh.webapp_extensions.views.player.C5669f.AbstractC5671b
            /* renamed from: a */
            public void mo51679a(int i, int i2, String str) {
                if (PlayerView.this.player != null) {
                    GSYVideoType.setShowType(i);
                    PlayerView.this.player.changeTextureViewShowType();
                }
                PlayerView.this.playerDialogFrameLayout.m51866f();
            }
        });
        this.playerDialogFrameLayout.m51877a(fVar);
        this.playerDialogFrameLayout.m51872b(true);
        this.playerDialogFrameLayout.m51871c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m51855c() {
        if (this.playerDialogFrameLayout == null) {
            m51861a();
        }
        this.player.hideAllWidget();
        C5668e eVar = new C5668e(getContext());
        eVar.m51688b(this.resolution);
        eVar.m51690a(new ResolutionAdapter.AbstractC5233a() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.11
            @Override // com.gen.p172mh.webapp_extensions.adapter.ResolutionAdapter.AbstractC5233a
            /* renamed from: a */
            public void mo51847a() {
                PlayerView.this.playerDialogFrameLayout.m51866f();
            }

            @Override // com.gen.p172mh.webapp_extensions.adapter.ResolutionAdapter.AbstractC5233a
            /* renamed from: a */
            public void mo51846a(int i) {
                int currentPositionWhenPlaying = PlayerView.this.player.getCurrentPositionWhenPlaying();
                PlayerView.this.startPlay(i);
                PlayerView.this.player.setSeekOnStart(currentPositionWhenPlaying);
                PlayerView.this.playerDialogFrameLayout.m51866f();
            }
        });
        this.playerDialogFrameLayout.m51877a(eVar);
        this.playerDialogFrameLayout.m51872b(true);
        this.playerDialogFrameLayout.m51871c();
    }

    public void startSettingUI() {
        if (this.player != null) {
            if (this.playerDialogFrameLayout == null) {
                m51861a();
            }
            this.player.hideAllWidget();
            C5672g gVar = new C5672g(getContext());
            gVar.m51677a(m51853d());
            gVar.m51678a(new C5672g.AbstractC5673a() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.13
                @Override // com.gen.p172mh.webapp_extensions.views.player.C5672g.AbstractC5673a
                /* renamed from: a */
                public void mo51676a(int i) {
                    PlayerView.this.playerDialogFrameLayout.m51879a(i);
                }
            });
            this.playerDialogFrameLayout.m51877a(gVar);
            this.playerDialogFrameLayout.m51872b(true);
            this.playerDialogFrameLayout.m51871c();
        }
    }

    /* renamed from: d */
    private List<SettingViewAdapter.C5235a> m51853d() {
        ArrayList arrayList = new ArrayList();
        SettingViewAdapter.C5235a aVar = new SettingViewAdapter.C5235a();
        aVar.m52290b(C5201R.mipmap.icon_player_pop_clarity);
        aVar.m52292a(getContext().getString(C5201R.string.resolutions) + " · ");
        aVar.m52293a(C5668e.f16441h);
        arrayList.add(aVar);
        SettingViewAdapter.C5235a aVar2 = new SettingViewAdapter.C5235a();
        aVar2.m52290b(C5201R.mipmap.icon_player_pop_speed);
        aVar2.m52292a(getContext().getString(C5201R.string.speed) + " · ");
        aVar2.m52293a(C5674h.f16460f);
        arrayList.add(aVar2);
        SettingViewAdapter.C5235a aVar3 = new SettingViewAdapter.C5235a();
        aVar3.m52290b(C5201R.mipmap.icon_player_pop_scale);
        aVar3.m52292a(getContext().getString(C5201R.string.scale) + " · ");
        aVar3.m52293a(C5674h.f16460f);
        arrayList.add(aVar3);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m51851e() {
        if (this.player != null) {
            if (this.playerDialogFrameLayout == null) {
                m51861a();
            }
            this.player.hideAllWidget();
            C5674h hVar = new C5674h(getContext());
            hVar.m51841a((AbstractC5667d) new C5674h.AbstractC5676b() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.14
                @Override // com.gen.p172mh.webapp_extensions.views.player.C5674h.AbstractC5676b
                /* renamed from: a */
                public void mo51665a(float f, float f2, String str) {
                    PlayerView.this.player.mo51782a(f, f2, str);
                    PlayerView.this.playerDialogFrameLayout.m51866f();
                }
            });
            this.playerDialogFrameLayout.m51877a(hVar);
            this.playerDialogFrameLayout.m51872b(true);
            this.playerDialogFrameLayout.m51871c();
        }
    }

    @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView
    @AbstractC0213ak(m72228b = 17)
    @SuppressLint({"SourceLockedOrientationActivity"})
    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        try {
            try {
                Logger.m51440i("initialize", obj.toString());
                initPlayer();
                getWebViewFragment().addListener(this);
                getWebViewFragment().setRequestedOrientation(1);
                this.defaultRequestOrientation = getWebViewFragment().getActivity().getRequestedOrientation();
                if (this.player != null) {
                    initParams(obj);
                    m51849f();
                }
            } catch (NoClassDefFoundError e) {
                e.printStackTrace();
                Log.w("onInitialize", "请加入播放器版本sdk");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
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
            if (map.get(WonderfulAreaDetailActivity.f35707c) != null) {
                this.cover = String.valueOf(map.get(WonderfulAreaDetailActivity.f35707c));
            }
            if (map.get("control") != null) {
                this.isNeedControl = ((Boolean) map.get("control")).booleanValue();
                this.player.setControl(this.isNeedControl);
            }
            this.startTime = map.get("startTime") == null ? 0L : ((Number) map.get("startTime")).longValue() * 1000;
        }
    }

    public void initPlayer() {
        this.player = new CommonPlayerView(getContext());
    }

    /* renamed from: f */
    private void m51849f() {
        this.player.mo51765b().setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(this.player.mo51765b());
        String str = this.cover;
        if (str != null) {
            this.player.setCover(str);
        }
        this.player.setPlayerControllerCallBack(this);
        this.orientationUtils = new OrientationUtils(getWebViewFragment().getActivity(), this.player.mo51765b());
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
        this.f16228X = (int) getX();
        this.f16229Y = (int) getY();
        this.player.setIfCurrentIsFullscreen(false);
        this.player.startClick(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.15
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PlayerView playerView = PlayerView.this;
                playerView.setFullscreen(!playerView._isFullscreen);
            }
        });
        this.orientationEventListener = new OrientationEventListener(getWebViewFragment().getContext()) { // from class: com.gen.mh.webapp_extensions.views.player.PlayerView.16
            @Override // android.view.OrientationEventListener
            public void onOrientationChanged(int i) {
                if ((i > 355 || (i > 0 && i < 5)) && ((PlayerView.this.oldOrientation != 1 || PlayerView.this.f16231b) && !PlayerView.this.f16230a)) {
                    Log.e("xxx", "正竖屏");
                    if (PlayerView.this.getWebViewFragment().getActivity().getRequestedOrientation() != 1 || !PlayerView.this.player.getVerticalScreen()) {
                        PlayerView playerView = PlayerView.this;
                        playerView.oldOrientation = 1;
                        playerView.setFullscreen(false);
                        PlayerView.this.f16231b = false;
                        return;
                    }
                    PlayerView.this.f16231b = false;
                } else if ((i > 85 && i < 95) || (i > 265 && i < 275)) {
                    if ((PlayerView.this.oldOrientation != 2 || PlayerView.this.f16230a) && !PlayerView.this.f16231b) {
                        Log.e("xxx", "90度 270度 横屏");
                        PlayerView playerView2 = PlayerView.this;
                        playerView2.oldOrientation = 2;
                        playerView2.setFullscreen(true);
                        PlayerView.this.f16230a = false;
                    }
                }
            }
        };
        if (!this.portrait && !this.isLocal) {
            this.orientationEventListener.enable();
        }
    }

    @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView, com.gen.p172mh.webapps.listener.WebappLifecycleObserver
    public void onWebPause() {
        super.onWebPause();
        AbstractC5615b bVar = this.player;
        if (bVar != null) {
            bVar.onVideoPause();
        }
    }

    @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView, com.gen.p172mh.webapps.listener.WebappLifecycleObserver
    public void onWebResume() {
        super.onWebResume();
        AbstractC5615b bVar = this.player;
        if (bVar != null) {
            bVar.onVideoResume();
        }
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    public void setFullscreen(boolean z) {
        if (this._isFullscreen != z) {
            this._isFullscreen = z;
            if (z) {
                this.f16230a = true;
                this.f16231b = false;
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
                C5450c.m52107a(getWebViewFragment().getActivity());
                hideNavKey(getWebViewFragment().getActivity());
                FrameLayout.LayoutParams layoutParams = this.layoutParams;
                layoutParams.width = -1;
                layoutParams.height = -1;
                layoutParams.setMargins(0, 0, 0, 0);
                setLayoutParams(this.layoutParams);
                setXY(0, 0);
                getWebViewFragment().closeButtonHidden(false);
                this.player.setIfCurrentIsFullscreen(true);
                this.player.mo51755d();
                return;
            }
            this.f16231b = true;
            this.f16230a = false;
            getWebViewFragment().setRequestedOrientation(1);
            getWebViewFragment().getActivity().getWindow().clearFlags(1024);
            C5450c.m52104b(getWebViewFragment().getActivity());
            showNavKey(getWebViewFragment().getActivity());
            getWebViewFragment().setNavigationBarTextStyle();
            FrameLayout.LayoutParams layoutParams2 = this.layoutParams;
            layoutParams2.width = this.landWidth;
            layoutParams2.height = this.landHeight;
            layoutParams2.setMargins(this.rect.left, this.rect.top, this.rect.right, this.rect.bottom);
            setLayoutParams(this.layoutParams);
            setXY(this.f16228X, this.f16229Y);
            getWebViewFragment().closeButtonHidden(true);
            this.player.setIfCurrentIsFullscreen(false);
            this.player.mo51751e();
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

    @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView
    @SuppressLint({"SourceLockedOrientationActivity"})
    public void onDestroy() {
        super.onDestroy();
        this.orientationEventListener.disable();
        AbstractC5615b bVar = this.player;
        if (bVar != null) {
            bVar.release();
        }
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5616c
    public void showSetting() {
        startSettingUI();
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5616c
    public void reTry() {
        if (this.player != null) {
            startPlay(this.startResolution);
        }
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5616c
    public void onBackClick(boolean z) {
        Log.e("on back is full", z ? "true" : Bugly.SDK_IS_DEV);
        if (z) {
            setFullscreen(!this._isFullscreen);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("type", C2812j.f5816j);
        hashMap.put(C16398a.f51290X, true);
        sendEvent(hashMap, null);
    }

    @Override // com.gen.p172mh.webapps.listener.BackListener
    public boolean onBackPressed() {
        if (this.player == null) {
            return false;
        }
        PlayerDialogFrameLayout playerDialogFrameLayout = this.playerDialogFrameLayout;
        if (playerDialogFrameLayout != null && playerDialogFrameLayout.m51865g()) {
            this.playerDialogFrameLayout.m51866f();
            return true;
        } else if (!this.player.isIfCurrentIsFullscreen()) {
            return false;
        } else {
            this.player.getFullscreenButton().callOnClick();
            return true;
        }
    }
}
