package com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity;

import android.support.annotation.NonNull;
import com.gen.p060mh.webapps.unity.Unity;
import com.gen.p060mh.webapps.utils.Logger;
import com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.C2278Wx;
import com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.ZZBMediaPlayer;
import com.slzhibo.library.utils.ConstantUtils;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity */
public class BackgroundAudioManagerUnity extends InnerAudioContextUnity {
    private static BackgroundAudioManagerUnity instance = new BackgroundAudioManagerUnity();
    private final Unity.Method setCoverMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity.C22204 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            BackgroundAudioManagerUnity backgroundAudioManagerUnity = BackgroundAudioManagerUnity.this;
            ZZBMediaPlayer zZBMediaPlayer = backgroundAudioManagerUnity.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.setCoverImgUrl((String) backgroundAudioManagerUnity.getParamFromJs("url", objArr));
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            BackgroundAudioManagerUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setEpnameMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity.C22182 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            BackgroundAudioManagerUnity backgroundAudioManagerUnity = BackgroundAudioManagerUnity.this;
            ZZBMediaPlayer zZBMediaPlayer = backgroundAudioManagerUnity.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.setEpname((String) backgroundAudioManagerUnity.getParamFromJs("epname", objArr));
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            BackgroundAudioManagerUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setProtocolMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity.C22226 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            BackgroundAudioManagerUnity backgroundAudioManagerUnity = BackgroundAudioManagerUnity.this;
            ZZBMediaPlayer zZBMediaPlayer = backgroundAudioManagerUnity.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.setProtocol((String) backgroundAudioManagerUnity.getParamFromJs("protocol", objArr));
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            BackgroundAudioManagerUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setSingerMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity.C22193 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            BackgroundAudioManagerUnity backgroundAudioManagerUnity = BackgroundAudioManagerUnity.this;
            ZZBMediaPlayer zZBMediaPlayer = backgroundAudioManagerUnity.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.setSinger((String) backgroundAudioManagerUnity.getParamFromJs("singer", objArr));
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            BackgroundAudioManagerUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setTitleMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity.C22171 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            BackgroundAudioManagerUnity backgroundAudioManagerUnity = BackgroundAudioManagerUnity.this;
            ZZBMediaPlayer zZBMediaPlayer = backgroundAudioManagerUnity.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.setTitle((String) backgroundAudioManagerUnity.getParamFromJs(ConstantUtils.WEB_VIEW_TITLE, objArr));
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            BackgroundAudioManagerUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setWebUrlMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity.C22215 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            BackgroundAudioManagerUnity backgroundAudioManagerUnity = BackgroundAudioManagerUnity.this;
            ZZBMediaPlayer zZBMediaPlayer = backgroundAudioManagerUnity.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.setWebUrl((String) backgroundAudioManagerUnity.getParamFromJs("url", objArr));
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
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
    @Override // com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity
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
    @Override // com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity
    @NonNull
    public ZZBMediaPlayer getMediaPlayer() {
        return C2278Wx.getBackgroundAudioManager();
    }
}
