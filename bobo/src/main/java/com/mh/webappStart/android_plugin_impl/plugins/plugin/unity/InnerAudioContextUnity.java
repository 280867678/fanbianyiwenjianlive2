package com.mh.webappStart.android_plugin_impl.plugins.plugin.unity;

import android.support.annotation.NonNull;
import android.util.Log;
import com.gen.mh.webapps.unity.Unity;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.ResourcesLoader;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.Wx;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.ZZBMediaPlayer;
import com.mh.webappStart.util.TransferUtil;

public class InnerAudioContextUnity extends BaseUnity {
    private final Unity.Method destroyAudioMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass5 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.wx_destroy();
                InnerAudioContextUnity.this.zzbMediaPlayer = null;
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method getBufferedMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass11 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.releaseLockWithCallBackSuccess(methodCallback, Float.valueOf(((float) InnerAudioContextUnity.this.zzbMediaPlayer.wx_getBuffered()) / 1000.0f));
                return;
            }
            Logger.i("zzbMediaPlayer already destroyed");
            InnerAudioContextUnity.this.releaseLockWithCallBackFailure(methodCallback);
        }
    };
    private final Unity.Method getCurrentMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass9 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.releaseLockWithCallBackSuccess(methodCallback, Integer.valueOf(InnerAudioContextUnity.this.zzbMediaPlayer.wx_getCurrent()));
                return;
            }
            Logger.i("zzbMediaPlayer already destroyed");
            InnerAudioContextUnity.this.releaseLockWithCallBackFailure(methodCallback);
        }
    };
    private final Unity.Method getDurationMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass8 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.releaseLockWithCallBackSuccess(methodCallback, Integer.valueOf(InnerAudioContextUnity.this.zzbMediaPlayer.wx_getDuration()));
                return;
            }
            Logger.i("zzbMediaPlayer already destroyed");
            InnerAudioContextUnity.this.releaseLockWithCallBackFailure(methodCallback);
        }
    };
    private final Unity.Method getPausedMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass10 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.releaseLockWithCallBackSuccess(methodCallback, Boolean.valueOf(!InnerAudioContextUnity.this.zzbMediaPlayer.isPlaying()));
                return;
            }
            Logger.i("zzbMediaPlayer already destroyed");
            InnerAudioContextUnity.this.releaseLockWithCallBackFailure(methodCallback);
        }
    };
    boolean isNeedResume = false;
    private final Unity.Method offCanPlayAudioMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass16 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.wx_offCanplay();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method offEndAudioMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass24 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.wx_offEnded();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method offErrAudioMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass28 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.wx_offError();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method offPauseAudioMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass20 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.wx_offPause();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method offPlayAudioMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass18 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.wx_offPlay();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method offSeekAudioMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass32 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.wx_offSeeking();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method offSeekedAudioMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass34 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.wx_offSeeked();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method offStopAudioMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass22 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.wx_offStop();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method offUpdateAudioMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass26 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.wx_offTimeUpdate();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method offWaitAudioMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass30 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.wx_offWaiting();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method onCanPlayAudioStartMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass15 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.wx_onCanplay();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method onEndAudioStartMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass23 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.wx_onEnded();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method onErrAudioStartMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass27 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.wx_onError();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method onPauseAudioStartMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass19 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.wx_onPause();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method onPlayAudioStartMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass17 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.wx_onPlay();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method onSeekAudioStartMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass31 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.wx_onSeeking();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method onSeekedAudioStartMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass33 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.wx_onSeeked();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method onStopAudioStartMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass21 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.wx_onStop();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method onUpdateAudioStartMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass25 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.wx_onTimeUpdate();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method onWaitAudioStartMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass29 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.wx_onWaiting();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method pauseAudioMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass2 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.wx_pause();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method playAudioMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass1 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.wx_play();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method seekAudioMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass3 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.seekTo(TransferUtil.getIntFromDouble(InnerAudioContextUnity.this.getParamFromJs("time", objArr)));
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setAutoPlayMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass12 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.setAutoplay(((Boolean) InnerAudioContextUnity.this.getParamFromJs("isAuto", objArr)).booleanValue());
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setLoopMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass13 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.setWxLoop(((Boolean) InnerAudioContextUnity.this.getParamFromJs("isLoop", objArr)).booleanValue());
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setSrcMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass6 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                String str = (String) InnerAudioContextUnity.this.getParamFromJs("url", objArr);
                if (str.startsWith("/")) {
                    str = "http://" + ResourcesLoader.WORK_HOST + str;
                }
                InnerAudioContextUnity.this.zzbMediaPlayer.setSrc(str);
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setStartTimeMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass7 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.setStartTime(TransferUtil.getIntFromDouble(InnerAudioContextUnity.this.getParamFromJs("time", objArr)));
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setVolumeMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass14 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.setVolume(TransferUtil.getFloatFromDouble(InnerAudioContextUnity.this.getParamFromJs("volume", objArr)));
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method stopAudioMethod = new Unity.Method() {
        /* class com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.AnonymousClass4 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            if (InnerAudioContextUnity.this.zzbMediaPlayer != null) {
                InnerAudioContextUnity.this.zzbMediaPlayer.wx_stop();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    protected ZZBMediaPlayer zzbMediaPlayer = getMediaPlayer();

    @Override // com.gen.mh.webapps.unity.Unity
    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        String str = this.TAG;
        Log.e(str, "onInitialize: " + getWebViewFragment());
        this.zzbMediaPlayer.setWebViewFragment(getWebViewFragment());
        this.zzbMediaPlayer.setUnity(this);
        registerMethod();
    }

    /* access modifiers changed from: protected */
    public void registerMethod() {
        registerMethod("playAudio", this.playAudioMethod);
        registerMethod("pauseAudio", this.pauseAudioMethod);
        registerMethod("seekAudio", this.seekAudioMethod);
        registerMethod("stopAudio", this.stopAudioMethod);
        registerMethod("destroyAudio", this.destroyAudioMethod);
        registerMethod("setSrc", this.setSrcMethod);
        registerMethod("setStartTime", this.setStartTimeMethod);
        registerMethod("getDuration", this.getDurationMethod);
        registerMethod("getCurrent", this.getCurrentMethod);
        registerMethod("getPaused", this.getPausedMethod);
        registerMethod("getBuffered", this.getBufferedMethod);
        registerMethod("setAutoPlay", this.setAutoPlayMethod);
        registerMethod("setLoop", this.setLoopMethod);
        registerMethod("setVolume", this.setVolumeMethod);
        registerMethod("onCanPlayAudioStart", this.onCanPlayAudioStartMethod);
        registerMethod("offCanPlayAudio", this.offCanPlayAudioMethod);
        registerMethod("onPlayAudioStart", this.onPlayAudioStartMethod);
        registerMethod("offPlayAudio", this.offPlayAudioMethod);
        registerMethod("onPauseAudioStart", this.onPauseAudioStartMethod);
        registerMethod("offPauseAudio", this.offPauseAudioMethod);
        registerMethod("onStopAudioStart", this.onStopAudioStartMethod);
        registerMethod("offStopAudio", this.offStopAudioMethod);
        registerMethod("onEndAudioStart", this.onEndAudioStartMethod);
        registerMethod("offEndAudio", this.offEndAudioMethod);
        registerMethod("onUpdateAudioStart", this.onUpdateAudioStartMethod);
        registerMethod("offUpdateAudio", this.offUpdateAudioMethod);
        registerMethod("onErrAudioStart", this.onErrAudioStartMethod);
        registerMethod("offErrAudio", this.offErrAudioMethod);
        registerMethod("onWaitAudioStart", this.onWaitAudioStartMethod);
        registerMethod("offWaitAudio", this.offWaitAudioMethod);
        registerMethod("onSeekAudioStart", this.onSeekAudioStartMethod);
        registerMethod("offSeekAudio", this.offSeekAudioMethod);
        registerMethod("onSeekedAudioStart", this.onSeekedAudioStartMethod);
        registerMethod("offSeekedAudio", this.offSeekedAudioMethod);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public ZZBMediaPlayer getMediaPlayer() {
        return Wx.createInnerAudioContext(this);
    }

    public ZZBMediaPlayer getZzbMediaPlayer() {
        return this.zzbMediaPlayer;
    }

    @Override // com.gen.mh.webapps.unity.Unity
    public void onShow() {
        super.onShow();
        ZZBMediaPlayer zZBMediaPlayer = this.zzbMediaPlayer;
        if (zZBMediaPlayer != null && this.isNeedResume) {
            this.isNeedResume = false;
            zZBMediaPlayer.wx_play();
        }
    }

    @Override // com.gen.mh.webapps.unity.Unity
    public void onHide() {
        super.onHide();
        ZZBMediaPlayer zZBMediaPlayer = this.zzbMediaPlayer;
        if (zZBMediaPlayer != null) {
            this.isNeedResume = zZBMediaPlayer.getmState() == CZMediaPlayer.State.STARTED;
            if (this.isNeedResume) {
                this.zzbMediaPlayer.wx_pause();
            }
        }
    }

    @Override // com.gen.mh.webapps.unity.Unity
    public void unload() {
        super.unload();
        ZZBMediaPlayer zZBMediaPlayer = this.zzbMediaPlayer;
        if (zZBMediaPlayer != null) {
            zZBMediaPlayer.wx_destroy();
        }
    }
}
