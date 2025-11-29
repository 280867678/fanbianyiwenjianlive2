package com.seven.movie.commonservice.content.event;

import com.seven.movie.commonservice.content.bean.Likeq;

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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AnoCollectEvent{likeq=");
        stringBuilder.append(this.likeq);
        stringBuilder.append(", position=");
        stringBuilder.append(this.position);
        stringBuilder.append(" , eventTag='");
        stringBuilder.append(this.eventTag);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
