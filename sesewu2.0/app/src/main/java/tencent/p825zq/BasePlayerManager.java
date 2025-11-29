package tencent.p825zq;

import tencent.p794yq.GSYModel;

/* renamed from: tencent.zq.a */
/* loaded from: classes.dex */
public abstract class BasePlayerManager implements IPlayerManager {
    public IPlayerInitSuccessListener mPlayerInitSuccessListener;

    public IPlayerInitSuccessListener getPlayerPreparedSuccessListener() {
        return this.mPlayerInitSuccessListener;
    }

    public void initSuccess(GSYModel aVar) {
        IPlayerInitSuccessListener bVar = this.mPlayerInitSuccessListener;
        if (bVar != null) {
            bVar.m33a(getMediaPlayer(), aVar);
        }
    }

    public void setPlayerInitSuccessListener(IPlayerInitSuccessListener bVar) {
        this.mPlayerInitSuccessListener = bVar;
    }
}
