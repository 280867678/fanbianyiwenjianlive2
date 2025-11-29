package com.tomatolive.library.model;

import java.io.Serializable;

/* loaded from: classes5.dex */
public class LiveAdEntity implements Serializable {
    public AdEntity adv;
    public LiveEntity live;
    public int type;

    public LiveEntity getLiveEntity() {
        if (this.type != 2 || this.adv == null) {
            return this.live;
        }
        LiveEntity liveEntity = new LiveEntity();
        liveEntity.isAd = true;
        liveEntity.f48993id = this.adv.f48979id;
        liveEntity.topic = this.adv.profiles;
        liveEntity.nickname = this.adv.name;
        liveEntity.liveCoverUrl = this.adv.img;
        liveEntity.label = this.adv.url;
        liveEntity.format = this.adv.method;
        liveEntity.role = this.adv.forwardScope;
        return liveEntity;
    }
}
