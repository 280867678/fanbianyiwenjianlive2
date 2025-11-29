package com.seven.movie.commonservice.content.event;

import com.seven.movie.commonservice.content.bean.Likeq;

/* loaded from: classes10.dex */
public class CollectEvent {
    private String eventTag;
    private Likeq likeq;
    private int position;

    public Likeq getLikeq() {
        return this.likeq;
    }

    public void setLikeq(Likeq likeq) {
        this.likeq = likeq;
    }

    public int getPosition() {
        return this.position;
    }

    public void setPosition(int i) {
        this.position = i;
    }

    public String getEventTag() {
        return this.eventTag;
    }

    public void setEventTag(String str) {
        this.eventTag = str;
    }

    public String toString() {
        return "AnoCollectEvent{likeq=" + this.likeq + ", position=" + this.position + " , eventTag='" + this.eventTag + "'}";
    }
}
