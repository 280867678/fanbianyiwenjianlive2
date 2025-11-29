package com.mh.webappStart.android_plugin_impl.plugins.plugin.unity;

import android.util.Log;
import androidx.annotation.NonNull;
import com.gen.mh.webapps.unity.Unity.Method;
import com.gen.mh.webapps.unity.Unity.MethodCallback;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.ResourcesLoader;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.Wx;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer$State;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.ZZBMediaPlayer;
import com.mh.webappStart.util.TransferUtil;
import com.slzhibo.library.analytics.AopConstants;

public class InnerAudioContextUnity extends BaseUnity {
    private final Method destroyAudioMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            objArr = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (objArr != null) {
                objArr.wx_destroy();
                InnerAudioContextUnity.this.zzbMediaPlayer = null;
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    private final Method getBufferedMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            objArr = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (objArr != null) {
                InnerAudioContextUnity.this.releaseLockWithCallBackSuccess(methodCallback, Float.valueOf(((float) objArr.wx_getBuffered()) / 1000.0f));
                return;
            }
            Logger.i("zzbMediaPlayer already destroyed");
            InnerAudioContextUnity.this.releaseLockWithCallBackFailure(methodCallback);
        }
    };
    private final Method getCurrentMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            objArr = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (objArr != null) {
                InnerAudioContextUnity.this.releaseLockWithCallBackSuccess(methodCallback, Integer.valueOf(objArr.wx_getCurrent()));
                return;
            }
            Logger.i("zzbMediaPlayer already destroyed");
            InnerAudioContextUnity.this.releaseLockWithCallBackFailure(methodCallback);
        }
    };
    private final Method getDurationMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            objArr = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (objArr != null) {
                InnerAudioContextUnity.this.releaseLockWithCallBackSuccess(methodCallback, Integer.valueOf(objArr.wx_getDuration()));
                return;
            }
            Logger.i("zzbMediaPlayer already destroyed");
            InnerAudioContextUnity.this.releaseLockWithCallBackFailure(methodCallback);
        }
    };
    private final Method getPausedMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            objArr = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (objArr != null) {
                InnerAudioContextUnity.this.releaseLockWithCallBackSuccess(methodCallback, Boolean.valueOf(objArr.isPlaying() ^ 1));
                return;
            }
            Logger.i("zzbMediaPlayer already destroyed");
            InnerAudioContextUnity.this.releaseLockWithCallBackFailure(methodCallback);
        }
    };
    boolean isNeedResume = false;
    private final Method offCanPlayAudioMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_offCanplay();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Method offEndAudioMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_offEnded();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Method offErrAudioMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_offError();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Method offPauseAudioMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_offPause();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Method offPlayAudioMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_offPlay();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Method offSeekAudioMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_offSeeking();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Method offSeekedAudioMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_offSeeked();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Method offStopAudioMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_offStop();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Method offUpdateAudioMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_offTimeUpdate();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Method offWaitAudioMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_offWaiting();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Method onCanPlayAudioStartMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_onCanplay();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Method onEndAudioStartMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_onEnded();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Method onErrAudioStartMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_onError();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Method onPauseAudioStartMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_onPause();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Method onPlayAudioStartMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_onPlay();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Method onSeekAudioStartMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_onSeeking();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Method onSeekedAudioStartMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_onSeeked();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Method onStopAudioStartMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_onStop();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Method onUpdateAudioStartMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_onTimeUpdate();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Method onWaitAudioStartMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            ZZBMediaPlayer zZBMediaPlayer = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.wx_onWaiting();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLockWithCallBack(methodCallback, objArr);
        }
    };
    private final Method pauseAudioMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            objArr = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (objArr != null) {
                objArr.wx_pause();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    private final Method playAudioMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            objArr = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (objArr != null) {
                objArr.wx_play();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    private final Method seekAudioMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            BaseUnity baseUnity = InnerAudioContextUnity.this;
            ZZBMediaPlayer zZBMediaPlayer = baseUnity.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.seekTo(TransferUtil.getIntFromDouble(baseUnity.getParamFromJs(AopConstants.TIME_KEY, objArr)));
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    private final Method setAutoPlayMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            BaseUnity baseUnity = InnerAudioContextUnity.this;
            ZZBMediaPlayer zZBMediaPlayer = baseUnity.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.setAutoplay(((Boolean) baseUnity.getParamFromJs("isAuto", objArr)).booleanValue());
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    private final Method setLoopMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            BaseUnity baseUnity = InnerAudioContextUnity.this;
            ZZBMediaPlayer zZBMediaPlayer = baseUnity.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.setWxLoop(((Boolean) baseUnity.getParamFromJs("isLoop", objArr)).booleanValue());
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    private final Method setSrcMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            BaseUnity baseUnity = InnerAudioContextUnity.this;
            if (baseUnity.zzbMediaPlayer != null) {
                objArr = (String) baseUnity.getParamFromJs("url", objArr);
                if (objArr.startsWith("/")) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("http://");
                    stringBuilder.append(ResourcesLoader.WORK_HOST);
                    stringBuilder.append(objArr);
                    objArr = stringBuilder.toString();
                }
                InnerAudioContextUnity.this.zzbMediaPlayer.setSrc(objArr);
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    private final Method setStartTimeMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            BaseUnity baseUnity = InnerAudioContextUnity.this;
            ZZBMediaPlayer zZBMediaPlayer = baseUnity.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.setStartTime(TransferUtil.getIntFromDouble(baseUnity.getParamFromJs(AopConstants.TIME_KEY, objArr)));
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    private final Method setVolumeMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            BaseUnity baseUnity = InnerAudioContextUnity.this;
            ZZBMediaPlayer zZBMediaPlayer = baseUnity.zzbMediaPlayer;
            if (zZBMediaPlayer != null) {
                zZBMediaPlayer.setVolume(TransferUtil.getFloatFromDouble(baseUnity.getParamFromJs("volume", objArr)));
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    private final Method stopAudioMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            objArr = InnerAudioContextUnity.this.zzbMediaPlayer;
            if (objArr != null) {
                objArr.wx_stop();
            } else {
                Logger.i("zzbMediaPlayer already destroyed");
            }
            InnerAudioContextUnity.this.releaseLock(methodCallback);
        }
    };
    protected ZZBMediaPlayer zzbMediaPlayer = getMediaPlayer();

    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        obj = this.TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onInitialize: ");
        stringBuilder.append(getWebViewFragment());
        Log.e(obj, stringBuilder.toString());
        this.zzbMediaPlayer.setWebViewFragment(getWebViewFragment());
        this.zzbMediaPlayer.setUnity(this);
        registerMethod();
    }

    protected void registerMethod() {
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

    @NonNull
    protected ZZBMediaPlayer getMediaPlayer() {
        return Wx.createInnerAudioContext(this);
    }

    public ZZBMediaPlayer getZzbMediaPlayer() {
        return this.zzbMediaPlayer;
    }

    public void onShow() {
        super.onShow();
        ZZBMediaPlayer zZBMediaPlayer = this.zzbMediaPlayer;
        if (zZBMediaPlayer != null && this.isNeedResume) {
            this.isNeedResume = false;
            zZBMediaPlayer.wx_play();
        }
    }

    public void onHide() {
        super.onHide();
        CZMediaPlayer cZMediaPlayer = this.zzbMediaPlayer;
        if (cZMediaPlayer != null) {
            this.isNeedResume = cZMediaPlayer.getmState() == CZMediaPlayer$State.STARTED;
            if (this.isNeedResume) {
                this.zzbMediaPlayer.wx_pause();
            }
        }
    }

    public void unload() {
        super.unload();
        ZZBMediaPlayer zZBMediaPlayer = this.zzbMediaPlayer;
        if (zZBMediaPlayer != null) {
            zZBMediaPlayer.wx_destroy();
        }
    }
}
