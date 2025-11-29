package com.seven.movie.commonservice.content.event;

import com.seven.movie.commonservice.content.bean.DeleteLikeq;

/* loaded from: classes10.dex */
public class CollectRemoveEvent {
    private DeleteLikeq deleteLikeq;
    private String eventTag;
    private int position;

    public DeleteLikeq getLikeq() {
        return this.deleteLikeq;
    }

    public void setLikeq(DeleteLikeq deleteLikeq) {
        this.deleteLikeq = deleteLikeq;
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
        return "AnoCollectEvent{likeq=" + this.deleteLikeq + ", position=" + this.position + " , eventTag='" + this.eventTag + "'}";
    }
}
