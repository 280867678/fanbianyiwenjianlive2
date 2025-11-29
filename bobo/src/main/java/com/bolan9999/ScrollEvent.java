package com.bolan9999;

import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.uimanager.events.RCTEventEmitter;

class ScrollEvent extends Event {
    private String evtName;
    private WritableMap param;

    ScrollEvent() {
    }

    public static ScrollEvent obtain(int i, String str, WritableMap writableMap) {
        ScrollEvent scrollEvent = new ScrollEvent();
        scrollEvent.init(i);
        scrollEvent.evtName = str;
        scrollEvent.param = writableMap;
        return scrollEvent;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public String getEventName() {
        return this.evtName;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public void dispatch(RCTEventEmitter rCTEventEmitter) {
        rCTEventEmitter.receiveEvent(getViewTag(), getEventName(), this.param);
    }
}
