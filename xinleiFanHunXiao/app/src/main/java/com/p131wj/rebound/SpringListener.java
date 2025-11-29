package com.p131wj.rebound;

/* renamed from: com.wj.rebound.SpringListener */
/* loaded from: classes13.dex */
public interface SpringListener {
    void onSpringActivate(Spring spring);

    void onSpringAtRest(Spring spring);

    void onSpringEndStateChange(Spring spring);

    void onSpringUpdate(Spring spring);
}
