package com.slzhibo.library.slwebsocket.dispatch.message.event;

public class OnMessageEvent extends Event {
    private String text;

    public OnMessageEvent(String str) {
        super(5);
        this.text = str;
    }

    public String getText() {
        return this.text;
    }

    public void setText(String str) {
        this.text = str;
    }
}
