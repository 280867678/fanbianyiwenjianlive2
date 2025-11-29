package com.gen.mh.webapp_extensions.views.player;

import android.content.Context;
import android.util.Log;
import android.widget.Toast;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.gen.mh.webapp_extensions.views.player.custom.PlayerStatesListener;
import com.gen.mh.webapp_extensions.views.player.custom.ResolutionUtils;
import com.gen.mh.webapp_extensions.views.player.custom.ResourceEntity;
import com.gen.mh.webapps.listener.JSResponseListener;
import com.gen.mh.webapps.listener.NativeMethod;
import com.gen.mh.webapps.pugins.NativeViewPlugin$NativeView$MethodCallback;
import com.gen.mh.webapps.pugins.NativeViewPlugin$NativeView$MethodHandler;
import com.gen.mh.webapps.utils.Logger;
import com.google.gson.Gson;
import com.mh.video.cipher.BuildConfig;
import com.seven.movie.hotfix.pack.axmleditor.utils.NodeValue.Application;
import com.slzhibo.library.analytics.AopConstants;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.DebugKt;
import org.fourthline.cling.model.UserConstants;

public class HPlayer extends PlayerView implements PlayerStatesListener {
    private int collectStatus = 0;
    private NativeViewPlugin$NativeView$MethodHandler getCurrentPosition = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            list = HPlayer.this.player;
            list = list != null ? list.getCurPosition() / 1000 : null;
            Map hashMap = new HashMap();
            hashMap.put(AopConstants.TIME_KEY, Integer.valueOf(list));
            nativeViewPlugin$NativeView$MethodCallback.run(hashMap);
        }
    };
    boolean mOpenPreView = false;
    private NativeViewPlugin$NativeView$MethodHandler setAd = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            if (list != null) {
                String str;
                int i = 0;
                Map map = (Map) list.get(0);
                String str2 = "insertAD";
                String str3 = "";
                if (map.containsKey(str2)) {
                    str = "showAdTime";
                    if (map.containsKey(str)) {
                        String decode = URLDecoder.decode((String) map.get(str2));
                        str2 = decode;
                        i = ((Number) map.get(str)).intValue();
                        str = "pauseAd";
                        if (map.containsKey(str)) {
                            str3 = URLDecoder.decode((String) map.get(str));
                        }
                        list = HPlayer.this.player;
                        if (list != null) {
                            list.provideView().post(new HPlayer$3$1(this, str3, str2, i));
                        }
                    }
                }
                str2 = str3;
                str = "pauseAd";
                if (map.containsKey(str)) {
                    str3 = URLDecoder.decode((String) map.get(str));
                }
                list = HPlayer.this.player;
                if (list != null) {
                    list.provideView().post(new HPlayer$3$1(this, str3, str2, i));
                }
            }
            list = new HashMap();
            list.put("success", Boolean.valueOf(true));
            nativeViewPlugin$NativeView$MethodCallback.run(list);
        }
    };
    private NativeViewPlugin$NativeView$MethodHandler setCanPlay = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            Logger.i("setCanPlay", list.get(0).toString());
            list = new HashMap();
            list.put("success", Boolean.valueOf(true));
            nativeViewPlugin$NativeView$MethodCallback.run(list);
        }
    };
    private NativeViewPlugin$NativeView$MethodHandler setCollection = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            if (list != null) {
                HPlayer.this.collectStatus = ((Number) list.get(0)).intValue();
                HPlayer.this.player.provideView().post(new HPlayer$2$1(this));
            }
            list = new HashMap();
            list.put("success", Boolean.valueOf(true));
            nativeViewPlugin$NativeView$MethodCallback.run(list);
        }
    };
    private NativeViewPlugin$NativeView$MethodHandler setThumbnailBg = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            list = new HashMap();
            list.put("success", Boolean.valueOf(true));
            nativeViewPlugin$NativeView$MethodCallback.run(list);
        }
    };
    String videoTitle;

    public boolean checkPlayerStateCanPlay() {
        return false;
    }

    public boolean isCanPlay() {
        return true;
    }

    public void jumpToVip() {
    }

    public boolean onCheckUserPermission(int i) {
        return false;
    }

    public void onClarityChange(int i) {
    }

    public void onShareClick() {
    }

    public void setStatus(int i) {
    }

    public HPlayer(Context context) {
        super(context);
        registerMethod("setCanPlay", this.setCanPlay);
        registerMethod("setCollection", this.setCollection);
        registerMethod("setAd", this.setAd);
        registerMethod("getCurrentTime", this.getCurrentPosition);
        registerMethod("setThumbnailBg", this.setThumbnailBg);
    }

    @NativeMethod("getVersion")
    public static void getVersion(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
        nativeViewPlugin$NativeView$MethodCallback.run(BuildConfig.VERSION_NAME);
    }

    public void doSetResolutions(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
        if (this.player != null) {
            list = (List) list.get(0);
            this.resolution = new ArrayList();
            this.startResolution = 0;
            if (list.size() > 0) {
                for (int i = 0; i < list.size(); i++) {
                    Map map = (Map) list.get(i);
                    String str = "default";
                    if (map.get(str) != null && ((Boolean) map.get(str)).booleanValue()) {
                        this.startResolution = i;
                    }
                    str = "callback";
                    String str2 = "key";
                    this.resolution.add(new ResourceEntity((String) map.get("title"), (String) map.get("src"), map.get(str2) == null ? 1 : ResolutionUtils.getResolutionByKey((String) map.get(str2)), map.get(str) == null ? false : ((Boolean) map.get(str)).booleanValue()));
                }
                this.player.provideView().post(new HPlayer$6(this));
            }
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

    public void initPlayer() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = new com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView;	 Catch:{ NoClassDefFoundError -> 0x0011 }
        r1 = r2.getContext();	 Catch:{ NoClassDefFoundError -> 0x0011 }
        r0.<init>(r1);	 Catch:{ NoClassDefFoundError -> 0x0011 }
        r2.player = r0;	 Catch:{ NoClassDefFoundError -> 0x0011 }
        r0 = r2.player;
        r0.setStatusListener(r2);
        return;
    L_0x0011:
        r0 = "onInitialize";
        r1 = "请加入播放器版本sdk";
        android.util.Log.e(r0, r1);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gen.mh.webapp_extensions.views.player.HPlayer.initPlayer():void");
    }

    protected void initParams(Object obj) {
        super.initParams(obj);
        if (obj != null) {
            Map map = (Map) obj;
            String str = "autoFullscreen";
            if (map.containsKey(str)) {
                this.autoFull = ((Boolean) map.get(str)).booleanValue();
                getWebViewFragment().setRequestedOrientation(this.autoFull ? 4 : 1);
                this.defaultRequestOrientation = getWebViewFragment().getActivity().getRequestedOrientation();
            }
            str = "title";
            if (map.containsKey(str)) {
                this.videoTitle = String.valueOf(map.get(str));
            }
            str = "videoType";
            if (map.containsKey(str)) {
                ((Number) map.get(str)).intValue();
            }
            str = "jumpSwitch";
            if (map.containsKey(str)) {
                ((Boolean) map.get(str)).booleanValue();
            }
            str = "continueSwitch";
            if (map.containsKey(str)) {
                ((Boolean) map.get(str)).booleanValue();
            }
            str = "starter";
            if (map.containsKey(str)) {
                obj = String.valueOf(map.get(str));
                this.player.setHeaderVodUrl(obj);
            }
        }
        obj = "";
        this.player.setHeaderVodUrl(obj);
    }

    public void onBackClick(boolean z, boolean z2) {
        if (z && z2) {
            this.player.toggleLock();
        } else if (!z || this.isLocal) {
            z = new HashMap();
            z.put("type", "back");
            z.put("success", Boolean.valueOf(true));
            sendEvent(z, false);
        } else {
            setFullscreen(this._isFullscreen ^ true);
        }
    }

    public void onPrepared(int i) {
        Map hashMap = new HashMap();
        hashMap.put("duration", Integer.valueOf(i / 1000));
        hashMap.put(AopConstants.TIME_KEY, Integer.valueOf(1));
        i = new HashMap();
        i.put("type", "thumbnails");
        i.put("value", hashMap);
        Logger.i("onPrepared", new Gson().toJson(i));
        sendEvent(i, new JSResponseListener() {
            public void onResponse(Object obj) {
                boolean z = false;
                List list = (List) ((List) obj).get(0);
                HPlayer hPlayer = HPlayer.this;
                if (list.size() > null) {
                    z = true;
                }
                hPlayer.mOpenPreView = z;
            }
        });
    }

    public String provideResource(int i) {
        i = ResolutionUtils.getResourceByResolution(this.resolution, i);
        if (i != 0) {
            if (!i.isCallback()) {
                return i.getUrl();
            }
        }
        return 0;
    }

    public void onRefresh(long j) {
        if (this.autoPlay) {
            this.player.setResolutions(this.resolution, this.videoTitle, null);
            this.player.setSeekOnStart(j);
        }
    }

    public void onAdsCLick() {
        Map hashMap = new HashMap();
        hashMap.put("type", "clickAD");
        Map hashMap2 = new HashMap();
        hashMap2.put("adType", Integer.valueOf(1));
        hashMap.put("value", hashMap2);
        sendEvent(hashMap, null);
    }

    public void onOtherAdsCLick() {
        Map hashMap = new HashMap();
        hashMap.put("type", "clickAD");
        Map hashMap2 = new HashMap();
        hashMap2.put("adType", Integer.valueOf(2));
        hashMap.put("value", hashMap2);
        sendEvent(hashMap, null);
    }

    public void onErrorClick() {
        Map hashMap = new HashMap();
        hashMap.put("type", "alert");
        hashMap.put("success", Boolean.valueOf(true));
        sendEvent(hashMap, null);
    }

    public void onCollectClick(boolean z) {
        Map hashMap = new HashMap();
        hashMap.put("collectionState", Boolean.valueOf(z));
        z = new HashMap();
        z.put("type", "collection");
        z.put("value", hashMap);
        sendEvent(z, null);
    }

    public void requestPreview(final int i, int i2) {
        Map hashMap = new HashMap();
        hashMap.put("duration", Integer.valueOf(i2 / 1000));
        hashMap.put(AopConstants.TIME_KEY, Integer.valueOf(i / 1000));
        i2 = new HashMap();
        i2.put("type", "thumbnails");
        i2.put("value", hashMap);
        sendEvent(i2, new JSResponseListener() {
            public void onResponse(Object obj) {
                HPlayer.this.player.provideView().post(new HPlayer$8$1(this, (List) ((List) obj).get(0)));
            }
        });
    }

    public void onSpeedClick() {
        Map hashMap = new HashMap();
        hashMap.put("type", TransferTable.COLUMN_SPEED);
        sendEvent(hashMap, new JSResponseListener() {
            public void onResponse(Object obj) {
                if (((Boolean) ((List) obj).get(0)).booleanValue() != null) {
                    HPlayer.this.player.provideView().post(new HPlayer$9$1(this));
                }
            }
        });
    }

    public void onSpeedChange(int i) {
        Object obj = "1.0";
        if (i == 1) {
            obj = "0.5";
        } else if (i != 2) {
            if (i == 3) {
                obj = "1.5";
            } else if (i == 4) {
                obj = UserConstants.PRODUCT_TOKEN_VERSION;
            }
        }
        i = new HashMap();
        i.put(Application.description, obj);
        Map hashMap = new HashMap();
        hashMap.put("type", "rate");
        hashMap.put("value", i);
    }

    public void onClarityClick(final ResourceEntity resourceEntity) {
        Map hashMap = new HashMap();
        hashMap.put("key", ResolutionUtils.getKeyByResource(resourceEntity.getResolution()));
        Map hashMap2 = new HashMap();
        hashMap2.put("type", "src");
        hashMap2.put("value", hashMap);
        sendEvent(hashMap2, resourceEntity.isCallback() ? new JSResponseListener() {
            public void onResponse(Object obj) {
                Logger.i("onClarityClick", obj);
                List list = (List) obj;
                if (list.size() <= 0) {
                    return;
                }
                if (!(list.get(0) instanceof Number)) {
                    if ((list.get(0) instanceof String) != null) {
                        HPlayer.this.player.provideView().post(new HPlayer$10$1(this));
                    }
                }
            }
        } : null);
    }

    public void sendVideoScreen(boolean z) {
        Map hashMap = new HashMap();
        hashMap.put("type", "orientation");
        hashMap.put("value", z ? "portrait" : DebugKt.DEBUG_PROPERTY_VALUE_AUTO);
        sendEvent(hashMap, false);
    }

    public boolean isCanPreview() {
        return this.mOpenPreView;
    }
}
