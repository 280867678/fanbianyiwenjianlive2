package com.slzhibo.library.slwebsocket.dispatch.message.command;

public class SendCmd extends Command {
    private String text;

    public SendCmd(String str) {
        super(4);
        this.text = str;
    }

    public String getText() {
        return this.text;
    }

    public void setText(String str) {
        this.text = str;
    }
}
