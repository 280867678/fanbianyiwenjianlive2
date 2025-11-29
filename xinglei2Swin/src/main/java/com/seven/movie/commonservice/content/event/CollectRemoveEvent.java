package com.seven.movie.commonservice.content.event;

import com.seven.movie.commonservice.content.bean.DeleteLikeq;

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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AnoCollectEvent{likeq=");
        stringBuilder.append(this.deleteLikeq);
        stringBuilder.append(", position=");
        stringBuilder.append(this.position);
        stringBuilder.append(" , eventTag='");
        stringBuilder.append(this.eventTag);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
