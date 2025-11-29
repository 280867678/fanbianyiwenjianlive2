package com.slzhibo.library.model;

/* loaded from: classes6.dex */
public class TestEntity {
    public String code;
    public C6301Holder data;
    public String msg;

    /* renamed from: com.slzhibo.library.model.TestEntity$Holder */
    /* loaded from: classes6.dex */
    public static class C6301Holder {
        public String appId;
        public String channelName;
        public String token;
        public String uid;

        public String toString() {
            return "Holder{channelName='" + this.channelName + "', appId='" + this.appId + "', token='" + this.token + "', uid='" + this.uid + "'}";
        }
    }

    public String toString() {
        return "TestEntity{code='" + this.code + "', msg='" + this.msg + "', data=" + this.data + '}';
    }
}
