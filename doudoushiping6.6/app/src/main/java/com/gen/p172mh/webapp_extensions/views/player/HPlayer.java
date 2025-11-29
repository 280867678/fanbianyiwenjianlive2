package com.gen.p172mh.webapp_extensions.views.player;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import com.alipay.sdk.widget.C2812j;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.gen.p172mh.webapp_extensions.views.player.custom.AbstractC5658g;
import com.gen.p172mh.webapp_extensions.views.player.custom.C5631d;
import com.gen.p172mh.webapp_extensions.views.player.custom.C5664j;
import com.gen.p172mh.webapp_extensions.views.player.custom.C5665k;
import com.gen.p172mh.webapps.listener.JSResponseListener;
import com.gen.p172mh.webapps.pugins.NativeViewPlugin;
import com.gen.p172mh.webapps.utils.Logger;
import com.google.gson.Gson;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.umeng.socialize.net.dplus.C16398a;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.fourthline.cling.model.UserConstants;

/* renamed from: com.gen.mh.webapp_extensions.views.player.HPlayer */
/* loaded from: classes4.dex */
public class HPlayer extends PlayerView implements AbstractC5658g {

    /* renamed from: b */
    String f16184b;

    /* renamed from: c */
    private int f16185c = 0;

    /* renamed from: a */
    boolean f16183a = false;

    /* renamed from: d */
    private NativeViewPlugin.NativeView.MethodHandler f16186d = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.player.HPlayer.1
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            Logger.m51440i("setCanPlay", list.get(0).toString());
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, true);
            methodCallback.run(hashMap);
        }
    };

    /* renamed from: e */
    private NativeViewPlugin.NativeView.MethodHandler f16187e = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.player.HPlayer.3
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (list != null) {
                HPlayer.this.f16185c = ((Number) list.get(0)).intValue();
                HPlayer.this.player.mo51765b().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.player.HPlayer.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AbstractC5615b bVar = HPlayer.this.player;
                        boolean z = true;
                        if (HPlayer.this.f16185c != 1) {
                            z = false;
                        }
                        bVar.setCollection(z);
                    }
                });
            }
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, true);
            methodCallback.run(hashMap);
        }
    };

    /* renamed from: f */
    private NativeViewPlugin.NativeView.MethodHandler f16188f = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.player.HPlayer.4
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            final String str;
            if (list != null) {
                final int i = 0;
                Map map = (Map) list.get(0);
                final String str2 = "";
                if (!map.containsKey("insertAD") || !map.containsKey("showAdTime")) {
                    str = str2;
                } else {
                    str = URLDecoder.decode((String) map.get("insertAD"));
                    i = ((Number) map.get("showAdTime")).intValue();
                }
                if (map.containsKey("pauseAd")) {
                    str2 = URLDecoder.decode((String) map.get("pauseAd"));
                }
                if (HPlayer.this.player != null) {
                    HPlayer.this.player.mo51765b().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.player.HPlayer.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            String str3 = "http://" + HPlayer.this.getWebViewFragment().getHostStart();
                            if (!TextUtils.isEmpty(str2)) {
                                HPlayer.this.player.setAdsUrl(str3 + str2);
                            }
                            if (!TextUtils.isEmpty(str)) {
                                HPlayer.this.player.setOtherAdsUrl(str3 + str, i);
                            }
                        }
                    });
                }
            }
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, true);
            methodCallback.run(hashMap);
        }
    };

    /* renamed from: g */
    private NativeViewPlugin.NativeView.MethodHandler f16189g = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.player.HPlayer.5
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            int curPosition = HPlayer.this.player != null ? HPlayer.this.player.getCurPosition() / 1000 : 0;
            HashMap hashMap = new HashMap();
            hashMap.put(AopConstants.TIME_KEY, Integer.valueOf(curPosition));
            methodCallback.run(hashMap);
        }
    };

    /* renamed from: h */
    private NativeViewPlugin.NativeView.MethodHandler f16190h = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.player.HPlayer.6
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, true);
            methodCallback.run(hashMap);
        }
    };

    public boolean checkPlayerStateCanPlay() {
        return false;
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.custom.AbstractC5658g
    public boolean isCanPlay() {
        return true;
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.custom.AbstractC5658g
    public void jumpToVip() {
    }

    public boolean onCheckUserPermission(int i) {
        return false;
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.custom.AbstractC5658g
    public void onClarityChange(int i) {
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.custom.AbstractC5658g
    public void onShareClick() {
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.custom.AbstractC5658g
    public void setStatus(int i) {
    }

    public HPlayer(Context context) {
        super(context);
        registerMethod("setCanPlay", this.f16186d);
        registerMethod("setCollection", this.f16187e);
        registerMethod("setAd", this.f16188f);
        registerMethod("getCurrentTime", this.f16189g);
        registerMethod("setThumbnailBg", this.f16190h);
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.PlayerView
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
                    }
                    this.resolution.add(new C5665k((String) map.get("title"), (String) map.get("src"), map.get(TransferTable.f7663g) == null ? 1 : C5664j.m51700a((String) map.get(TransferTable.f7663g)), map.get("callback") == null ? false : ((Boolean) map.get("callback")).booleanValue()));
                }
                this.player.mo51765b().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.player.HPlayer.7
                    @Override // java.lang.Runnable
                    public void run() {
                        if (HPlayer.this.autoPlay) {
                            HPlayer.this.player.setResolutions(HPlayer.this.resolution, HPlayer.this.f16184b, null);
                        }
                    }
                });
            }
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, true);
            methodCallback.run(hashMap);
            return;
        }
        Toast.makeText(getContext(), "请使用播放器版本sdk", 0).show();
        Log.e("MethodHandler", "请使用播放器版本sdk");
        methodCallback.run(null);
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.PlayerView
    public void initPlayer() {
        try {
            this.player = new C5631d(getContext());
            this.player.setStatusListener(this);
        } catch (NoClassDefFoundError unused) {
            Log.e("onInitialize", "请加入播放器版本sdk");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.gen.p172mh.webapp_extensions.views.player.PlayerView
    public void initParams(Object obj) {
        String str;
        super.initParams(obj);
        if (obj != null) {
            Map map = (Map) obj;
            if (map.containsKey("autoFullscreen")) {
                this.autoFull = ((Boolean) map.get("autoFullscreen")).booleanValue();
                getWebViewFragment().setRequestedOrientation(this.autoFull ? 4 : 1);
                this.defaultRequestOrientation = getWebViewFragment().getActivity().getRequestedOrientation();
            }
            if (map.containsKey("title")) {
                this.f16184b = String.valueOf(map.get("title"));
            }
            if (map.containsKey("videoType")) {
                ((Number) map.get("videoType")).intValue();
            }
            if (map.containsKey("jumpSwitch")) {
                ((Boolean) map.get("jumpSwitch")).booleanValue();
            }
            if (map.containsKey("continueSwitch")) {
                ((Boolean) map.get("continueSwitch")).booleanValue();
            }
            if (map.containsKey("starter")) {
                str = String.valueOf(map.get("starter"));
                this.player.setHeaderVodUrl(str);
            }
        }
        str = "";
        this.player.setHeaderVodUrl(str);
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.custom.AbstractC5658g
    public void onBackClick(boolean z, boolean z2) {
        if (z && z2) {
            this.player.mo51785a();
        } else if (!z || this.isLocal) {
            HashMap hashMap = new HashMap();
            hashMap.put("type", C2812j.f5816j);
            hashMap.put(C16398a.f51290X, true);
            sendEvent(hashMap, null);
        } else {
            setFullscreen(!this._isFullscreen);
        }
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.custom.AbstractC5658g
    public void onPrepared(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("duration", Integer.valueOf(i / 1000));
        hashMap.put(AopConstants.TIME_KEY, 1);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("type", "thumbnails");
        hashMap2.put("value", hashMap);
        Logger.m51440i("onPrepared", new Gson().toJson(hashMap2));
        sendEvent(hashMap2, new JSResponseListener() { // from class: com.gen.mh.webapp_extensions.views.player.HPlayer.8
            @Override // com.gen.p172mh.webapps.listener.JSResponseListener
            public void onResponse(Object obj) {
                boolean z = false;
                HPlayer hPlayer = HPlayer.this;
                if (((List) ((List) obj).get(0)).size() > 0) {
                    z = true;
                }
                hPlayer.f16183a = z;
            }
        });
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.custom.AbstractC5658g
    public String provideResource(int i) {
        C5665k a = C5664j.m51699a(this.resolution, i);
        if (a == null || a.m51695d()) {
            return null;
        }
        return a.m51697b();
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.custom.AbstractC5658g
    public void onRefresh(long j) {
        if (this.autoPlay) {
            this.player.setResolutions(this.resolution, this.f16184b, null);
            this.player.setSeekOnStart(j);
        }
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.custom.AbstractC5658g
    public void onAdsCLick() {
        HashMap hashMap = new HashMap();
        hashMap.put("type", "clickAD");
        HashMap hashMap2 = new HashMap();
        hashMap2.put("adType", 1);
        hashMap.put("value", hashMap2);
        sendEvent(hashMap, null);
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.custom.AbstractC5658g
    public void onOtherAdsCLick() {
        HashMap hashMap = new HashMap();
        hashMap.put("type", "clickAD");
        HashMap hashMap2 = new HashMap();
        hashMap2.put("adType", 2);
        hashMap.put("value", hashMap2);
        sendEvent(hashMap, null);
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.custom.AbstractC5658g
    public void onErrorClick() {
        HashMap hashMap = new HashMap();
        hashMap.put("type", "alert");
        hashMap.put(C16398a.f51290X, true);
        sendEvent(hashMap, null);
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.custom.AbstractC5658g
    public void onCollectClick(boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("collectionState", Boolean.valueOf(z));
        HashMap hashMap2 = new HashMap();
        hashMap2.put("type", "collection");
        hashMap2.put("value", hashMap);
        sendEvent(hashMap2, null);
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.custom.AbstractC5658g
    public void requestPreview(final int i, int i2) {
        HashMap hashMap = new HashMap();
        hashMap.put("duration", Integer.valueOf(i2 / 1000));
        hashMap.put(AopConstants.TIME_KEY, Integer.valueOf(i / 1000));
        HashMap hashMap2 = new HashMap();
        hashMap2.put("type", "thumbnails");
        hashMap2.put("value", hashMap);
        sendEvent(hashMap2, new JSResponseListener() { // from class: com.gen.mh.webapp_extensions.views.player.HPlayer.9
            @Override // com.gen.p172mh.webapps.listener.JSResponseListener
            public void onResponse(Object obj) {
                final List list = (List) ((List) obj).get(0);
                HPlayer.this.player.mo51765b().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.player.HPlayer.9.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AbstractC5615b bVar = HPlayer.this.player;
                        bVar.setPreViewList("http://" + HPlayer.this.getWebViewFragment().getHostStart(), list, i);
                    }
                });
            }
        });
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.custom.AbstractC5658g
    public void onSpeedClick() {
        HashMap hashMap = new HashMap();
        hashMap.put("type", TransferTable.f7676t);
        sendEvent(hashMap, new JSResponseListener() { // from class: com.gen.mh.webapp_extensions.views.player.HPlayer.10
            @Override // com.gen.p172mh.webapps.listener.JSResponseListener
            public void onResponse(Object obj) {
                if (((Boolean) ((List) obj).get(0)).booleanValue()) {
                    HPlayer.this.player.mo51765b().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.player.HPlayer.10.1
                        @Override // java.lang.Runnable
                        public void run() {
                            HPlayer.this.player.mo51759c();
                        }
                    });
                }
            }
        });
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.custom.AbstractC5658g
    public void onSpeedChange(int i) {
        String str = "1.0";
        if (i == 1) {
            str = "0.5";
        } else if (i != 2) {
            if (i == 3) {
                str = "1.5";
            } else if (i == 4) {
                str = UserConstants.PRODUCT_TOKEN_VERSION;
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.put("description", str);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("type", "rate");
        hashMap2.put("value", hashMap);
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.custom.AbstractC5658g
    public void onClarityClick(final C5665k kVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(TransferTable.f7663g, C5664j.m51701a(kVar.m51694e()));
        HashMap hashMap2 = new HashMap();
        hashMap2.put("type", "src");
        hashMap2.put("value", hashMap);
        sendEvent(hashMap2, kVar.m51695d() ? new JSResponseListener() { // from class: com.gen.mh.webapp_extensions.views.player.HPlayer.2
            @Override // com.gen.p172mh.webapps.listener.JSResponseListener
            public void onResponse(Object obj) {
                Logger.m51440i("onClarityClick", obj);
                List list = (List) obj;
                if (list.size() > 0 && !(list.get(0) instanceof Number) && (list.get(0) instanceof String)) {
                    HPlayer.this.player.mo51765b().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.player.HPlayer.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            HPlayer.this.player.mo51779a(kVar.m51694e());
                        }
                    });
                }
            }
        } : null);
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.custom.AbstractC5658g
    public void sendVideoScreen(boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("type", "orientation");
        hashMap.put("value", z ? "portrait" : "auto");
        sendEvent(hashMap, null);
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.custom.AbstractC5658g
    public boolean isCanPreview() {
        return this.f16183a;
    }
}
