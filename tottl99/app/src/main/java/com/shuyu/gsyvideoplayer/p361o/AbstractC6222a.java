package com.shuyu.gsyvideoplayer.p361o;

import com.shuyu.gsyvideoplayer.p360n.C6219a;

/* renamed from: com.shuyu.gsyvideoplayer.o.a */
/* loaded from: classes.dex */
public abstract class AbstractC6222a implements AbstractC6224c {
    protected AbstractC6223b mPlayerInitSuccessListener;

    /* renamed from: getPlayerPreparedSuccessListener */
    public AbstractC6223b m32920x9b79b003() {
        return this.mPlayerInitSuccessListener;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initSuccess(C6219a c6219a) {
        AbstractC6223b abstractC6223b = this.mPlayerInitSuccessListener;
        if (abstractC6223b != null) {
            abstractC6223b.mo22607a(getMediaPlayer(), c6219a);
        }
    }

    public void setPlayerInitSuccessListener(AbstractC6223b abstractC6223b) {
        this.mPlayerInitSuccessListener = abstractC6223b;
    }
}
