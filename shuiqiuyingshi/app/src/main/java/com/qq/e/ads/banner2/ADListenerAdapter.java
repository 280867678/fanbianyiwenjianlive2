package com.qq.e.ads.banner2;

import com.qq.e.comm.adevent.ADEvent;
import com.qq.e.comm.adevent.ADListener;
import com.qq.e.comm.listeners.NegativeFeedbackListener;
import com.qq.e.comm.util.AdErrorConvertor;

/* loaded from: classes6.dex */
class ADListenerAdapter implements ADListener {

    /* renamed from: a  reason: collision with root package name */
    private final UnifiedBannerADListener f4031a;

    /* renamed from: b  reason: collision with root package name */
    private NegativeFeedbackListener f4032b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ADListenerAdapter(UnifiedBannerADListener unifiedBannerADListener) {
        this.f4031a = unifiedBannerADListener;
    }

    @Override // com.qq.e.comm.adevent.ADListener
    public void onADEvent(ADEvent aDEvent) {
        UnifiedBannerADListener unifiedBannerADListener;
        NegativeFeedbackListener negativeFeedbackListener;
        if (aDEvent == null) {
            return;
        }
        int type = aDEvent.getType();
        if (type == 100) {
            UnifiedBannerADListener unifiedBannerADListener2 = this.f4031a;
            if (unifiedBannerADListener2 == null) {
                return;
            }
            unifiedBannerADListener2.onADReceive();
        } else if (type == 101) {
            Integer num = (Integer) aDEvent.getParam(Integer.class);
            if (num == null || (unifiedBannerADListener = this.f4031a) == null) {
                return;
            }
            unifiedBannerADListener.onNoAD(AdErrorConvertor.formatErrorCode(num.intValue()));
        } else if (type == 103) {
            UnifiedBannerADListener unifiedBannerADListener3 = this.f4031a;
            if (unifiedBannerADListener3 == null) {
                return;
            }
            unifiedBannerADListener3.onADExposure();
        } else if (type == 105) {
            UnifiedBannerADListener unifiedBannerADListener4 = this.f4031a;
            if (unifiedBannerADListener4 == null) {
                return;
            }
            unifiedBannerADListener4.onADClicked();
        } else if (type == 106) {
            UnifiedBannerADListener unifiedBannerADListener5 = this.f4031a;
            if (unifiedBannerADListener5 == null) {
                return;
            }
            unifiedBannerADListener5.onADClosed();
        } else if (type != 303) {
            if (type != 304 || (negativeFeedbackListener = this.f4032b) == null) {
                return;
            }
            negativeFeedbackListener.onComplainSuccess();
        } else {
            UnifiedBannerADListener unifiedBannerADListener6 = this.f4031a;
            if (unifiedBannerADListener6 == null) {
                return;
            }
            unifiedBannerADListener6.onADLeftApplication();
        }
    }

    public void setNegativeFeedbackListener(NegativeFeedbackListener negativeFeedbackListener) {
        this.f4032b = negativeFeedbackListener;
    }
}
