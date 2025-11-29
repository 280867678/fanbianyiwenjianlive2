package com.qq.e.ads.interstitial2;

import com.qq.e.ads.rewardvideo.ServerSideVerificationOptions;
import com.qq.e.comm.adevent.ADEvent;
import com.qq.e.comm.adevent.ADListener;
import com.qq.e.comm.adevent.AdEventType;
import com.qq.e.comm.listeners.NegativeFeedbackListener;
import com.qq.e.comm.util.AdErrorConvertor;
import com.qq.e.comm.util.a;
import java.util.HashMap;

/* loaded from: classes6.dex */
class ADListenerAdapter implements ADListener {

    /* renamed from: a  reason: collision with root package name */
    private final UnifiedInterstitialADListener f4053a;

    /* renamed from: b  reason: collision with root package name */
    private UnifiedInterstitialMediaListener f4054b;
    private ADRewardListener c;
    private NegativeFeedbackListener d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ADListenerAdapter(UnifiedInterstitialADListener unifiedInterstitialADListener) {
        this.f4053a = unifiedInterstitialADListener;
    }

    @Override // com.qq.e.comm.adevent.ADListener
    public void onADEvent(ADEvent aDEvent) {
        UnifiedInterstitialADListener unifiedInterstitialADListener;
        String str;
        if (aDEvent == null) {
            return;
        }
        int type = aDEvent.getType();
        if (type == 109) {
            UnifiedInterstitialADListener unifiedInterstitialADListener2 = this.f4053a;
            if (unifiedInterstitialADListener2 == null || !a.b(unifiedInterstitialADListener2)) {
                return;
            }
            this.f4053a.onRenderSuccess();
        } else if (type == 110) {
            UnifiedInterstitialADListener unifiedInterstitialADListener3 = this.f4053a;
            if (unifiedInterstitialADListener3 == null || !a.a(unifiedInterstitialADListener3)) {
                return;
            }
            this.f4053a.onRenderFail();
        } else if (type == 201) {
            UnifiedInterstitialADListener unifiedInterstitialADListener4 = this.f4053a;
            if (unifiedInterstitialADListener4 == null) {
                return;
            }
            unifiedInterstitialADListener4.onVideoCached();
        } else if (type == 202) {
            UnifiedInterstitialMediaListener unifiedInterstitialMediaListener = this.f4054b;
            if (unifiedInterstitialMediaListener == null) {
                return;
            }
            unifiedInterstitialMediaListener.onVideoStart();
        } else if (type == 204) {
            UnifiedInterstitialMediaListener unifiedInterstitialMediaListener2 = this.f4054b;
            if (unifiedInterstitialMediaListener2 == null) {
                return;
            }
            unifiedInterstitialMediaListener2.onVideoPause();
        } else if (type == 206) {
            UnifiedInterstitialMediaListener unifiedInterstitialMediaListener3 = this.f4054b;
            if (unifiedInterstitialMediaListener3 == null) {
                return;
            }
            unifiedInterstitialMediaListener3.onVideoComplete();
        } else if (type == 207) {
            Integer num = (Integer) aDEvent.getParam(Integer.class);
            UnifiedInterstitialMediaListener unifiedInterstitialMediaListener4 = this.f4054b;
            if (unifiedInterstitialMediaListener4 == null || num == null) {
                return;
            }
            unifiedInterstitialMediaListener4.onVideoError(AdErrorConvertor.formatErrorCode(num.intValue()));
        } else {
            switch (type) {
                case 100:
                    UnifiedInterstitialADListener unifiedInterstitialADListener5 = this.f4053a;
                    if (unifiedInterstitialADListener5 == null) {
                        return;
                    }
                    unifiedInterstitialADListener5.onADReceive();
                    return;
                case 101:
                    Integer num2 = (Integer) aDEvent.getParam(Integer.class);
                    if (num2 == null || (unifiedInterstitialADListener = this.f4053a) == null) {
                        return;
                    }
                    unifiedInterstitialADListener.onNoAD(AdErrorConvertor.formatErrorCode(num2.intValue()));
                    return;
                case 102:
                    UnifiedInterstitialADListener unifiedInterstitialADListener6 = this.f4053a;
                    if (unifiedInterstitialADListener6 == null) {
                        return;
                    }
                    unifiedInterstitialADListener6.onADOpened();
                    return;
                case 103:
                    UnifiedInterstitialADListener unifiedInterstitialADListener7 = this.f4053a;
                    if (unifiedInterstitialADListener7 == null) {
                        return;
                    }
                    unifiedInterstitialADListener7.onADExposure();
                    return;
                case 104:
                    if (this.c == null || (str = (String) aDEvent.getParam(String.class)) == null) {
                        return;
                    }
                    HashMap hashMap = new HashMap();
                    hashMap.put(ServerSideVerificationOptions.TRANS_ID, str);
                    this.c.onReward(hashMap);
                    return;
                case 105:
                    UnifiedInterstitialADListener unifiedInterstitialADListener8 = this.f4053a;
                    if (unifiedInterstitialADListener8 == null) {
                        return;
                    }
                    unifiedInterstitialADListener8.onADClicked();
                    return;
                case 106:
                    UnifiedInterstitialADListener unifiedInterstitialADListener9 = this.f4053a;
                    if (unifiedInterstitialADListener9 == null) {
                        return;
                    }
                    unifiedInterstitialADListener9.onADClosed();
                    return;
                default:
                    switch (type) {
                        case AdEventType.VIDEO_INIT /* 209 */:
                            UnifiedInterstitialMediaListener unifiedInterstitialMediaListener5 = this.f4054b;
                            if (unifiedInterstitialMediaListener5 == null) {
                                return;
                            }
                            unifiedInterstitialMediaListener5.onVideoInit();
                            return;
                        case AdEventType.VIDEO_READY /* 210 */:
                            Integer num3 = (Integer) aDEvent.getParam(Integer.class);
                            UnifiedInterstitialMediaListener unifiedInterstitialMediaListener6 = this.f4054b;
                            if (unifiedInterstitialMediaListener6 == null || num3 == null) {
                                return;
                            }
                            unifiedInterstitialMediaListener6.onVideoReady(num3.intValue());
                            return;
                        case AdEventType.VIDEO_LOADING /* 211 */:
                            UnifiedInterstitialMediaListener unifiedInterstitialMediaListener7 = this.f4054b;
                            if (unifiedInterstitialMediaListener7 == null) {
                                return;
                            }
                            unifiedInterstitialMediaListener7.onVideoLoading();
                            return;
                        default:
                            switch (type) {
                                case 301:
                                    UnifiedInterstitialMediaListener unifiedInterstitialMediaListener8 = this.f4054b;
                                    if (unifiedInterstitialMediaListener8 == null) {
                                        return;
                                    }
                                    unifiedInterstitialMediaListener8.onVideoPageOpen();
                                    return;
                                case 302:
                                    UnifiedInterstitialMediaListener unifiedInterstitialMediaListener9 = this.f4054b;
                                    if (unifiedInterstitialMediaListener9 == null) {
                                        return;
                                    }
                                    unifiedInterstitialMediaListener9.onVideoPageClose();
                                    return;
                                case 303:
                                    UnifiedInterstitialADListener unifiedInterstitialADListener10 = this.f4053a;
                                    if (unifiedInterstitialADListener10 == null) {
                                        return;
                                    }
                                    unifiedInterstitialADListener10.onADLeftApplication();
                                    return;
                                case 304:
                                    NegativeFeedbackListener negativeFeedbackListener = this.d;
                                    if (negativeFeedbackListener == null) {
                                        return;
                                    }
                                    negativeFeedbackListener.onComplainSuccess();
                                    return;
                                default:
                                    return;
                            }
                    }
            }
        }
    }

    public void setAdRewardListener(ADRewardListener aDRewardListener) {
        this.c = aDRewardListener;
    }

    public void setMediaListener(UnifiedInterstitialMediaListener unifiedInterstitialMediaListener) {
        this.f4054b = unifiedInterstitialMediaListener;
    }

    public void setNegativeFeedbackListener(NegativeFeedbackListener negativeFeedbackListener) {
        this.d = negativeFeedbackListener;
    }
}
