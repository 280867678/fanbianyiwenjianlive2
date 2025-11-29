package com.qq.e.mediation.interfaces;

/* loaded from: classes6.dex */
public interface IBaseAd {
    int getECPM();

    String getReqId();

    void sendLossNotification(int i, int i2, String str);

    void sendWinNotification(int i);

    void setBidECPM(int i);
}
