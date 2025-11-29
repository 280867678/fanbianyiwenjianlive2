package com.one.tomato.entity;

public class JCOrderMsg {
    public Msg msg;
    public int resultCode;
    public String resultMsg;

    public static class Msg {
        public boolean isKeep;
        public int messageCount;
    }
}
