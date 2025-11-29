package com.p262mh.webappStart.android_plugin_impl.plugins.plugin.unity;

import android.support.annotation.AbstractC0208af;
import com.alipay.sdk.widget.C2812j;
import com.gen.p172mh.webapps.unity.Unity;
import com.gen.p172mh.webapps.utils.Logger;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.C8188Wx;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.ZZBMediaPlayer;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity */
/* loaded from: classes4.dex */
public class BackgroundAudioManagerUnity extends InnerAudioContextUnity {
    private static BackgroundAudioManagerUnity instance = new BackgroundAudioManagerUnity();
    private final Unity.Method setTitleMethod = new Unity.Method() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity.1
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m51441i(objArr.toString());
            if (BackgroundAudioManagerUnity.this.zzbMediaPlayer != null) {
                BackgroundAudioManagerUnity.this.zzbMediaPlayer.setTitle((String) BackgroundAudioManagerUnity.this.getParamFromJs("title", objArr));
            } else {
                Logger.m51441i("zzbMediaPlayer already destroyed");
            }
            BackgroundAudioManagerUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setEpnameMethod = new Unity.Method() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity.2
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m51441i(objArr.toString());
            if (BackgroundAudioManagerUnity.this.zzbMediaPlayer != null) {
                BackgroundAudioManagerUnity.this.zzbMediaPlayer.setEpname((String) BackgroundAudioManagerUnity.this.getParamFromJs("epname", objArr));
            } else {
                Logger.m51441i("zzbMediaPlayer already destroyed");
            }
            BackgroundAudioManagerUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setSingerMethod = new Unity.Method() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity.3
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m51441i(objArr.toString());
            if (BackgroundAudioManagerUnity.this.zzbMediaPlayer != null) {
                BackgroundAudioManagerUnity.this.zzbMediaPlayer.setSinger((String) BackgroundAudioManagerUnity.this.getParamFromJs("singer", objArr));
            } else {
                Logger.m51441i("zzbMediaPlayer already destroyed");
            }
            BackgroundAudioManagerUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setCoverMethod = new Unity.Method() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity.4
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m51441i(objArr.toString());
            if (BackgroundAudioManagerUnity.this.zzbMediaPlayer != null) {
                BackgroundAudioManagerUnity.this.zzbMediaPlayer.setCoverImgUrl((String) BackgroundAudioManagerUnity.this.getParamFromJs("url", objArr));
            } else {
                Logger.m51441i("zzbMediaPlayer already destroyed");
            }
            BackgroundAudioManagerUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setWebUrlMethod = new Unity.Method() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity.5
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m51441i(objArr.toString());
            if (BackgroundAudioManagerUnity.this.zzbMediaPlayer != null) {
                BackgroundAudioManagerUnity.this.zzbMediaPlayer.setWebUrl((String) BackgroundAudioManagerUnity.this.getParamFromJs("url", objArr));
            } else {
                Logger.m51441i("zzbMediaPlayer already destroyed");
            }
            BackgroundAudioManagerUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setProtocolMethod = new Unity.Method() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity.6
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m51441i(objArr.toString());
            if (BackgroundAudioManagerUnity.this.zzbMediaPlayer != null) {
                BackgroundAudioManagerUnity.this.zzbMediaPlayer.setProtocol((String) BackgroundAudioManagerUnity.this.getParamFromJs("protocol", objArr));
            } else {
                Logger.m51441i("zzbMediaPlayer already destroyed");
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
    @Override // com.p262mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity
    public void registerMethod() {
        super.registerMethod();
        registerMethod(C2812j.f5810d, this.setTitleMethod);
        registerMethod("setEpname", this.setEpnameMethod);
        registerMethod("setSinger", this.setSingerMethod);
        registerMethod("setCover", this.setCoverMethod);
        registerMethod("setWebUrl", this.setWebUrlMethod);
        registerMethod("setProtocol", this.setProtocolMethod);
    }

    @Override // com.p262mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity
    @AbstractC0208af
    protected ZZBMediaPlayer getMediaPlayer() {
        return C8188Wx.getBackgroundAudioManager();
    }
}
