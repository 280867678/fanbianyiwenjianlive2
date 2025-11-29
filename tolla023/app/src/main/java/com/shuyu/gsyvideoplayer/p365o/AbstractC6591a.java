package com.shuyu.gsyvideoplayer.p365o;

import com.shuyu.gsyvideoplayer.p364n.C6588a;

/* renamed from: com.shuyu.gsyvideoplayer.o.a */
/* loaded from: classes.dex */
public abstract class AbstractC6591a implements AbstractC6593c {
    protected AbstractC6592b mPlayerInitSuccessListener;

    /* renamed from: getPlayerPreparedSuccessListener */
    public AbstractC6592b m5090x9b79b003() {
        return this.mPlayerInitSuccessListener;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initSuccess(C6588a c6588a) {
        AbstractC6592b abstractC6592b = this.mPlayerInitSuccessListener;
        if (abstractC6592b != null) {
            abstractC6592b.m5089a(getMediaPlayer(), c6588a);
        }
    }

    public void setPlayerInitSuccessListener(AbstractC6592b abstractC6592b) {
        this.mPlayerInitSuccessListener = abstractC6592b;
    }
}
