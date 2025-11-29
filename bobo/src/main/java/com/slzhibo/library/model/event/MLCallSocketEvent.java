package com.slzhibo.library.model.event;

public class MLCallSocketEvent extends BaseEvent {
    public boolean isDisconnect = false;
    public String videoCallAnchorId = null;

    public MLCallSocketEvent() {
    }

    public MLCallSocketEvent(boolean z, String str) {
        this.isDisconnect = z;
        this.videoCallAnchorId = str;
    }
}
