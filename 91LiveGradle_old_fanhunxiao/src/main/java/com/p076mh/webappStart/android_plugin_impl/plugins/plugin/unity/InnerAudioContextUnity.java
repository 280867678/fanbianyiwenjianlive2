package com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity;

import android.support.annotation.NonNull;
import android.util.Log;
import com.gen.p060mh.webapps.unity.Unity;
import com.gen.p060mh.webapps.utils.Logger;
import com.gen.p060mh.webapps.utils.ResourcesLoader;
import com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.C2278Wx;
import com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer;
import com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.ZZBMediaPlayer;
import com.p076mh.webappStart.util.TransferUtil;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity */
public class InnerAudioContextUnity extends BaseUnity {
    private final Unity.Method destroyAudioMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C22555 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_destroy();
                InnerAudioContextUnity.this.zzbMediaPlayer = null;
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method getBufferedMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C222811 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                InnerAudioContextUnity.this.releaseLockWithCallBackSuccess(methodCallback, Float.valueOf(((float) zZBMediaPlayer.wx_getBuffered()) / 1000.0f));
                return;
            }
            Logger.m1711i("zzbMediaPlayer already destroyed");
            InnerAudioContextUnity.this.releaseLockWithCallBackFailure(methodCallback);
        }
    };
    private final Unity.Method getCurrentMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C22599 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                InnerAudioContextUnity.this.releaseLockWithCallBackSuccess(methodCallback, Integer.valueOf(zZBMediaPlayer.wx_getCurrent()));
                return;
            }
            Logger.m1711i("zzbMediaPlayer already destroyed");
            InnerAudioContextUnity.this.releaseLockWithCallBackFailure(methodCallback);
        }
    };
    private final Unity.Method getDurationMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C22588 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                InnerAudioContextUnity.this.releaseLockWithCallBackSuccess(methodCallback, Integer.valueOf(zZBMediaPlayer.wx_getDuration()));
                return;
            }
            Logger.m1711i("zzbMediaPlayer already destroyed");
            InnerAudioContextUnity.this.releaseLockWithCallBackFailure(methodCallback);
        }
    };
    private final Unity.Method getPausedMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C222710 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                InnerAudioContextUnity.this.releaseLockWithCallBackSuccess(methodCallback, Boolean.valueOf(!zZBMediaPlayer.isPlaying()));
                return;
            }
            Logger.m1711i("zzbMediaPlayer already destroyed");
            InnerAudioContextUnity.this.releaseLockWithCallBackFailure(methodCallback);
        }
    };
    boolean isNeedResume = false;
    private final Unity.Method offCanPlayAudioMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C223316 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_offCanplay();
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method offEndAudioMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C224224 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_offEnded();
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method offErrAudioMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C224628 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_offError();
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method offPauseAudioMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C223820 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_offPause();
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method offPlayAudioMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C223518 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_offPlay();
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method offSeekAudioMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C225132 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_offSeeking();
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method offSeekedAudioMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C225334 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_offSeeked();
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method offStopAudioMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C224022 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_offStop();
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method offUpdateAudioMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C224426 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_offTimeUpdate();
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method offWaitAudioMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C224930 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_offWaiting();
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method onCanPlayAudioStartMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C223215 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_onCanplay();
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method onEndAudioStartMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C224123 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_onEnded();
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method onErrAudioStartMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C224527 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_onError();
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method onPauseAudioStartMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C223619 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_onPause();
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method onPlayAudioStartMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C223417 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_onPlay();
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method onSeekAudioStartMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C225031 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_onSeeking();
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method onSeekedAudioStartMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C225233 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_onSeeked();
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method onStopAudioStartMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C223921 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_onStop();
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method onUpdateAudioStartMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C224325 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_onTimeUpdate();
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method onWaitAudioStartMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C224729 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_onWaiting();
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Unity.Method pauseAudioMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C22372 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_pause();
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method playAudioMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C22261 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_play();
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method seekAudioMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C22483 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            InnerAudioContextUnity innerAudioContextUnity = InnerAudioContextUnity.this;
            ZZBMediaPlayer zZBMediaPlayer = innerAudioContextUnity.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.seekTo(TransferUtil.getIntFromDouble(innerAudioContextUnity.getParamFromJs("time", objArr)));
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setAutoPlayMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C222912 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            InnerAudioContextUnity innerAudioContextUnity = InnerAudioContextUnity.this;
            ZZBMediaPlayer zZBMediaPlayer = innerAudioContextUnity.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.setAutoplay(((Boolean) innerAudioContextUnity.getParamFromJs("isAuto", objArr)).booleanValue());
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setLoopMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C223013 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            InnerAudioContextUnity innerAudioContextUnity = InnerAudioContextUnity.this;
            ZZBMediaPlayer zZBMediaPlayer = innerAudioContextUnity.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.setWxLoop(((Boolean) innerAudioContextUnity.getParamFromJs("isLoop", objArr)).booleanValue());
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setSrcMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C22566 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            InnerAudioContextUnity innerAudioContextUnity = InnerAudioContextUnity.this;
            if (innerAudioContextUnity.zzbMediaPlayer != null) {
                String str = (String) innerAudioContextUnity.getParamFromJs("url", objArr);
                if (str.startsWith("/")) {
                    str = "http://" + ResourcesLoader.WORK_HOST + str;
                }
                InnerAudioContextUnity.this.zzbMediaPlayer.setSrc(str);
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setStartTimeMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C22577 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            InnerAudioContextUnity innerAudioContextUnity = InnerAudioContextUnity.this;
            ZZBMediaPlayer zZBMediaPlayer = innerAudioContextUnity.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.setStartTime(TransferUtil.getIntFromDouble(innerAudioContextUnity.getParamFromJs("time", objArr)));
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method setVolumeMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C223114 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            InnerAudioContextUnity innerAudioContextUnity = InnerAudioContextUnity.this;
            ZZBMediaPlayer zZBMediaPlayer = innerAudioContextUnity.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.setVolume(TransferUtil.getFloatFromDouble(innerAudioContextUnity.getParamFromJs("volume", objArr)));
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    private final Unity.Method stopAudioMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity.C22544 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_stop();
            } else {
                Logger.m1711i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    protected ZZBMediaPlayer zzbMediaPlayer = getMediaPlayer();

    @Override // com.gen.p060mh.webapps.unity.Unity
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
        return C2278Wx.createInnerAudioContext(this);
    }

    public ZZBMediaPlayer getZzbMediaPlayer() {
        return this.zzbMediaPlayer;
    }

    @Override // com.gen.p060mh.webapps.unity.Unity
    public void onShow() {
        super.onShow();
        ZZBMediaPlayer zZBMediaPlayer = this.zzbMediaPlayer;
        if (zZBMediaPlayer != null && this.isNeedResume) {
            this.isNeedResume = false;
            zZBMediaPlayer.wx_play();
        }
    }

    @Override // com.gen.p060mh.webapps.unity.Unity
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

    @Override // com.gen.p060mh.webapps.unity.Unity
    public void unload() {
        super.unload();
        ZZBMediaPlayer zZBMediaPlayer = this.zzbMediaPlayer;
        if (zZBMediaPlayer != null) {
            zZBMediaPlayer.wx_destroy();
        }
    }
}
