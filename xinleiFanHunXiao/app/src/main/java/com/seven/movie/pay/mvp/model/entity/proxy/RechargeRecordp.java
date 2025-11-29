package com.seven.movie.pay.mvp.model.entity.proxy;

/* loaded from: classes2.dex */
public class RechargeRecordp {
    private int EvaluationState;
    private int ReadStatus;
    private String agent_nickname;
    private String chat_url;
    private String comment;
    private String create_time;
    private String money;
    private String orderid;
    private String status;
    private int type;
    private String upload_api;
    private String upload_url;
    private String userid;

    public String getOrderid() {
        return this.orderid;
    }

    public void setOrderid(String str) {
        this.orderid = str;
    }

    public String getMoney() {
        return this.money;
    }

    public void setMoney(String str) {
        this.money = str;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public String getCreate_time() {
        return this.create_time;
    }

    public void setCreate_time(String str) {
        this.create_time = str;
    }

    public String getUserid() {
        return this.userid;
    }

    public void setUserid(String str) {
        this.userid = str;
    }

    public String getAgent_nickname() {
        return this.agent_nickname;
    }

    public void setAgent_nickname(String str) {
        this.agent_nickname = str;
    }

    public String getChat_url() {
        return this.chat_url;
    }

    public void setChat_url(String str) {
        this.chat_url = str;
    }

    public String getUpload_url() {
        return this.upload_url;
    }

    public void setUpload_url(String str) {
        this.upload_url = str;
    }

    public String getUpload_api() {
        return this.upload_api;
    }

    public void setUpload_api(String str) {
        this.upload_api = str;
    }

    public int getReadStatus() {
        return this.ReadStatus;
    }

    public void setReadStatus(int i) {
        this.ReadStatus = i;
    }

    public String getComment() {
        return this.comment;
    }

    public void setComment(String str) {
        this.comment = str;
    }

    public int getEvaluationState() {
        return this.EvaluationState;
    }

    public void setEvaluationState(int i) {
        this.EvaluationState = i;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }
}
