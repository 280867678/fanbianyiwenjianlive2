package com.limit.cache.bean.chat.msg;

import java.io.Serializable;

/* loaded from: classes.dex */
public class SendMsgBean implements Serializable {
    private SendMsgDataBean data;
    private String type;

    public SendMsgDataBean getData() {
        return this.data;
    }

    public String getType() {
        return this.type;
    }

    public void setData(SendMsgDataBean sendMsgDataBean) {
        this.data = sendMsgDataBean;
    }

    public void setType(String str) {
        this.type = str;
    }
}
