package com.mh.webappStart.android_plugin_impl.plugins.plugin.unity;

import androidx.annotation.NonNull;
import com.alipay.sdk.widget.j;
import com.gen.mh.webapps.unity.Unity.Method;
import com.gen.mh.webapps.unity.Unity.MethodCallback;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.Wx;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.ZZBMediaPlayer;

public class BackgroundAudioManagerUnity extends InnerAudioContextUnity {
    private static BackgroundAudioManagerUnity instance = new BackgroundAudioManagerUnity();
    private final Method setCoverMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            BaseUnity baseUnity = BackgroundAudioManagerUnity.this;
            ZZBMediaPlayer zZBMediaPlayer = baseUnity.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.setCoverImgUrl((String) baseUnity.getParamFromJs("url", objArr));
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            BackgroundAudioManagerUnity.this.releaseLock(methodCallback);
        }
    };
    private final Method setEpnameMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            BaseUnity baseUnity = BackgroundAudioManagerUnity.this;
            ZZBMediaPlayer zZBMediaPlayer = baseUnity.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.setEpname((String) baseUnity.getParamFromJs("epname", objArr));
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            BackgroundAudioManagerUnity.this.releaseLock(methodCallback);
        }
    };
    private final Method setProtocolMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            BaseUnity baseUnity = BackgroundAudioManagerUnity.this;
            ZZBMediaPlayer zZBMediaPlayer = baseUnity.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.setProtocol((String) baseUnity.getParamFromJs("protocol", objArr));
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            BackgroundAudioManagerUnity.this.releaseLock(methodCallback);
        }
    };
    private final Method setSingerMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            BaseUnity baseUnity = BackgroundAudioManagerUnity.this;
            ZZBMediaPlayer zZBMediaPlayer = baseUnity.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.setSinger((String) baseUnity.getParamFromJs("singer", objArr));
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            BackgroundAudioManagerUnity.this.releaseLock(methodCallback);
        }
    };
    private final Method setTitleMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            BaseUnity baseUnity = BackgroundAudioManagerUnity.this;
            ZZBMediaPlayer zZBMediaPlayer = baseUnity.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.setTitle((String) baseUnity.getParamFromJs("title", objArr));
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            BackgroundAudioManagerUnity.this.releaseLock(methodCallback);
        }
    };
    private final Method setWebUrlMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            BaseUnity baseUnity = BackgroundAudioManagerUnity.this;
            ZZBMediaPlayer zZBMediaPlayer = baseUnity.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.setWebUrl((String) baseUnity.getParamFromJs("url", objArr));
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

    protected void registerMethod() {
        super.registerMethod();
        registerMethod(j.d, this.setTitleMethod);
        registerMethod("setEpname", this.setEpnameMethod);
        registerMethod("setSinger", this.setSingerMethod);
        registerMethod("setCover", this.setCoverMethod);
        registerMethod("setWebUrl", this.setWebUrlMethod);
        registerMethod("setProtocol", this.setProtocolMethod);
    }

    @NonNull
    protected ZZBMediaPlayer getMediaPlayer() {
        return Wx.getBackgroundAudioManager();
    }
}
