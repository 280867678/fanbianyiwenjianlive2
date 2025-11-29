package com.shuyu.gsyvideoplayer.p360o;

import com.shuyu.gsyvideoplayer.p359n.C6246a;

/* renamed from: com.shuyu.gsyvideoplayer.o.a */
/* loaded from: classes.dex */
public abstract class AbstractC6249a implements AbstractC6251c {
    protected AbstractC6250b mPlayerInitSuccessListener;

    /* renamed from: getPlayerPreparedSuccessListener */
    public AbstractC6250b m4963x9b79b003() {
        return this.mPlayerInitSuccessListener;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initSuccess(C6246a c6246a) {
        AbstractC6250b abstractC6250b = this.mPlayerInitSuccessListener;
        if (abstractC6250b != null) {
            abstractC6250b.m4962a(getMediaPlayer(), c6246a);
        }
    }

    public void setPlayerInitSuccessListener(AbstractC6250b abstractC6250b) {
        this.mPlayerInitSuccessListener = abstractC6250b;
    }
}
