package com.p060wj.rebound;

/* renamed from: com.wj.rebound.SpringListener */
/* loaded from: classes2.dex */
public interface SpringListener {
    void onSpringActivate(Spring spring);

    void onSpringAtRest(Spring spring);

    void onSpringEndStateChange(Spring spring);

    void onSpringUpdate(Spring spring);
}
