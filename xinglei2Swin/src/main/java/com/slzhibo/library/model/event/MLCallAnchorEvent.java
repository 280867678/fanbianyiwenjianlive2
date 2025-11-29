package com.slzhibo.library.model.event;

public class MLCallAnchorEvent extends BaseEvent {
    public String videoCallNo;

    public MLCallAnchorEvent(String str) {
        this.videoCallNo = str;
    }
}
