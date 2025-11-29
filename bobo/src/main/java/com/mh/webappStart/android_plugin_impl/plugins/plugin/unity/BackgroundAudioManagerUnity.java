package com.mh.webappStart.android_plugin_impl.plugins.plugin.unity;

import android.support.annotation.NonNull;
import com.gen.mh.webapps.unity.Unity;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.Wx;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.ZZBMediaPlayer;

public class BackgroundAudioManagerUnity extends InnerAudioContextUnity {
    private static BackgroundAudioManagerUnity instance = new BackgroundAudioManagerUnity();
    private final Unity.Method setCoverMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity.AnonymousClass4 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (BackgroundAudioManagerUnity.this.zzbMediaPlayer != null) {
                BackgroundAudioManagerUnity.this.zzbMediaPlayer.setCoverImgUrl((String) BackgroundAudioManagerUnity.this.getParamFromJs("url", objArr));
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            BackgroundAudioManagerUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setEpnameMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity.AnonymousClass2 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (BackgroundAudioManagerUnity.this.zzbMediaPlayer != null) {
                BackgroundAudioManagerUnity.this.zzbMediaPlayer.setEpname((String) BackgroundAudioManagerUnity.this.getParamFromJs("epname", objArr));
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            BackgroundAudioManagerUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setProtocolMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity.AnonymousClass6 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (BackgroundAudioManagerUnity.this.zzbMediaPlayer != null) {
                BackgroundAudioManagerUnity.this.zzbMediaPlayer.setProtocol((String) BackgroundAudioManagerUnity.this.getParamFromJs("protocol", objArr));
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            BackgroundAudioManagerUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setSingerMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity.AnonymousClass3 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (BackgroundAudioManagerUnity.this.zzbMediaPlayer != null) {
                BackgroundAudioManagerUnity.this.zzbMediaPlayer.setSinger((String) BackgroundAudioManagerUnity.this.getParamFromJs("singer", objArr));
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            BackgroundAudioManagerUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setTitleMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity.AnonymousClass1 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (BackgroundAudioManagerUnity.this.zzbMediaPlayer != null) {
                BackgroundAudioManagerUnity.this.zzbMediaPlayer.setTitle((String) BackgroundAudioManagerUnity.this.getParamFromJs("title", objArr));
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            BackgroundAudioManagerUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setWebUrlMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity.AnonymousClass5 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (BackgroundAudioManagerUnity.this.zzbMediaPlayer != null) {
                BackgroundAudioManagerUnity.this.zzbMediaPlayer.setWebUrl((String) BackgroundAudioManagerUnity.this.getParamFromJs("url", objArr));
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

    /* access modifiers changed from: protected */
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

    /* access modifiers changed from: protected */
    @Override // com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity
    @NonNull
    public ZZBMediaPlayer getMediaPlayer() {
        return Wx.getBackgroundAudioManager();
    }
}
