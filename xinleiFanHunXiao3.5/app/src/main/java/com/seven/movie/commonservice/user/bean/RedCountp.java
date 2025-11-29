package com.seven.movie.commonservice.user.bean;

/* loaded from: classes10.dex */
public class RedCountp {
    private DataBean data;
    private int resultCode;
    private String resultMsg;

    public int getResultCode() {
        return this.resultCode;
    }

    public void setResultCode(int i) {
        this.resultCode = i;
    }

    public String getResultMsg() {
        return this.resultMsg;
    }

    public void setResultMsg(String str) {
        this.resultMsg = str;
    }

    public DataBean getData() {
        return this.data;
    }

    public void setData(DataBean dataBean) {
        this.data = dataBean;
    }

    /* loaded from: classes10.dex */
    public static class DataBean {
        private boolean isKeep;
        private int messageCount;

        public boolean isKeep() {
            return this.isKeep;
        }

        public void setKeep(boolean z) {
            this.isKeep = z;
        }

        public int getMessageCount() {
            return this.messageCount;
        }

        public void setMessageCount(int i) {
            this.messageCount = i;
        }
    }
}
