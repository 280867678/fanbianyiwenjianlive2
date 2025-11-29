package com.slzhibo.library.model;

public class TestEntity {
    public String code;
    public Holder data;
    public String msg;

    public static class Holder {
        public String appId;
        public String channelName;
        public String token;
        public String uid;

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Holder{channelName='");
            stringBuilder.append(this.channelName);
            stringBuilder.append('\'');
            stringBuilder.append(", appId='");
            stringBuilder.append(this.appId);
            stringBuilder.append('\'');
            stringBuilder.append(", token='");
            stringBuilder.append(this.token);
            stringBuilder.append('\'');
            stringBuilder.append(", uid='");
            stringBuilder.append(this.uid);
            stringBuilder.append('\'');
            stringBuilder.append('}');
            return stringBuilder.toString();
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TestEntity{code='");
        stringBuilder.append(this.code);
        stringBuilder.append('\'');
        stringBuilder.append(", msg='");
        stringBuilder.append(this.msg);
        stringBuilder.append('\'');
        stringBuilder.append(", data=");
        stringBuilder.append(this.data);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
