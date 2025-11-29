package com.mh.webappStart.android_plugin_impl.plugins.plugin.unity;

import android.support.annotation.NonNull;
import com.gen.mh.webapps.unity.Unity;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.Wx;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.ZZBMediaPlayer;
import com.slzhibo.library.utils.ConstantUtils;

/* loaded from: classes3.dex */
public class BackgroundAudioManagerUnity extends InnerAudioContextUnity {
    private static BackgroundAudioManagerUnity instance = new BackgroundAudioManagerUnity();
    private final Unity.Method setTitleMethod = new Unity.Method() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity.1
        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            BackgroundAudioManagerUnity backgroundAudioManagerUnity = BackgroundAudioManagerUnity.this;
            ZZBMediaPlayer zZBMediaPlayer = backgroundAudioManagerUnity.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.setTitle((String) backgroundAudioManagerUnity.getParamFromJs(ConstantUtils.WEB_VIEW_TITLE, objArr));
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            BackgroundAudioManagerUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setEpnameMethod = new Unity.Method() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity.2
        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            BackgroundAudioManagerUnity backgroundAudioManagerUnity = BackgroundAudioManagerUnity.this;
            ZZBMediaPlayer zZBMediaPlayer = backgroundAudioManagerUnity.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.setEpname((String) backgroundAudioManagerUnity.getParamFromJs("epname", objArr));
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            BackgroundAudioManagerUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setSingerMethod = new Unity.Method() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity.3
        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            BackgroundAudioManagerUnity backgroundAudioManagerUnity = BackgroundAudioManagerUnity.this;
            ZZBMediaPlayer zZBMediaPlayer = backgroundAudioManagerUnity.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.setSinger((String) backgroundAudioManagerUnity.getParamFromJs("singer", objArr));
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            BackgroundAudioManagerUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setCoverMethod = new Unity.Method() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity.4
        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            BackgroundAudioManagerUnity backgroundAudioManagerUnity = BackgroundAudioManagerUnity.this;
            ZZBMediaPlayer zZBMediaPlayer = backgroundAudioManagerUnity.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.setCoverImgUrl((String) backgroundAudioManagerUnity.getParamFromJs("url", objArr));
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            BackgroundAudioManagerUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setWebUrlMethod = new Unity.Method() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity.5
        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            BackgroundAudioManagerUnity backgroundAudioManagerUnity = BackgroundAudioManagerUnity.this;
            ZZBMediaPlayer zZBMediaPlayer = backgroundAudioManagerUnity.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.setWebUrl((String) backgroundAudioManagerUnity.getParamFromJs("url", objArr));
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            BackgroundAudioManagerUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setProtocolMethod = new Unity.Method() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity.6
        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            BackgroundAudioManagerUnity backgroundAudioManagerUnity = BackgroundAudioManagerUnity.this;
            ZZBMediaPlayer zZBMediaPlayer = backgroundAudioManagerUnity.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.setProtocol((String) backgroundAudioManagerUnity.getParamFromJs("protocol", objArr));
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            BackgroundAudioManagerUnity.this.releaseLock(methodCallback);
        }
    };

    private BackgroundAudioManagerUnity() {
    }

    public static BackgroundAudioManagerUnity getInstance() {
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity
    public void registerMethod() {
        super.registerMethod();
        registerMethod("setTitle", this.setTitleMethod);
        registerMethod("setEpname", this.setEpnameMethod);
        registerMethod("setSinger", this.setSingerMethod);
        registerMethod("setCover", this.setCoverMethod);
        registerMethod("setWebUrl", this.setWebUrlMethod);
        registerMethod("setProtocol", this.setProtocolMethod);
    }

    @Override // com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity
    @NonNull
    protected ZZBMediaPlayer getMediaPlayer() {
        return Wx.getBackgroundAudioManager();
    }
}
